package com.pindoumall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pindoumall.product.entity.Product;
import com.pindoumall.product.mapper.ProductMapper;
import com.pindoumall.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * 商品服务实现类
 *
 * @author PinDou Mall Team
 * @since 2024-12-03
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final RedisTemplate<String, Object> redisTemplate;
    private final RedissonClient redissonClient;

    /**
     * Redis Key前缀
     */
    private static final String PRODUCT_CACHE_PREFIX = "product:detail:";
    private static final String PRODUCT_STOCK_PREFIX = "product:stock:";
    private static final String HOT_PRODUCTS_KEY = "product:hot:list";
    private static final String STOCK_LOCK_PREFIX = "lock:stock:";

    /**
     * 缓存过期时间
     */
    private static final int PRODUCT_CACHE_EXPIRE_HOURS = 1;
    private static final int HOT_PRODUCTS_EXPIRE_HOURS = 24;

    @Override
    public Page<Product> getProductPage(Integer page, Integer size, Long categoryId, String keyword) {
        log.info("分页查询商品列表: page={}, size={}, categoryId={}, keyword={}", page, size, categoryId, keyword);

        Page<Product> productPage = new Page<>(page, size);
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();

        // 只查询上架商品
        wrapper.eq(Product::getStatus, 1);

        // 分类筛选
        if (categoryId != null && categoryId > 0) {
            wrapper.eq(Product::getCategoryId, categoryId);
        }

        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w
                    .like(Product::getProductName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
            );
        }

        // 按销量降序排序
        wrapper.orderByDesc(Product::getSalesCount);

        return productMapper.selectPage(productPage, wrapper);
    }

    @Override
    public Product getProductById(Long productId) {
        log.info("查询商品详情: productId={}", productId);

        // 1. 先从Redis缓存中查询
        String cacheKey = PRODUCT_CACHE_PREFIX + productId;
        Product product = (Product) redisTemplate.opsForValue().get(cacheKey);

        if (product != null) {
            log.info("从缓存获取商品详情: productId={}", productId);
            return product;
        }

        // 2. 缓存未命中，从数据库查询
        product = productMapper.selectById(productId);
        if (product == null) {
            log.warn("商品不存在: productId={}", productId);
            return null;
        }

        // 3. 查询成功，写入Redis缓存
        redisTemplate.opsForValue().set(
                cacheKey,
                product,
                PRODUCT_CACHE_EXPIRE_HOURS,
                TimeUnit.HOURS
        );

        log.info("商品详情已缓存: productId={}", productId);
        return product;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Product createProduct(Product product) {
        log.info("创建商品: productName={}", product.getProductName());

        // 1. 生成SPU编码
        if (!StringUtils.hasText(product.getSpuCode())) {
            product.setSpuCode("SPU" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }

        // 2. 设置默认值
        if (product.getStock() == null) {
            product.setStock(0);
        }
        if (product.getSalesCount() == null) {
            product.setSalesCount(0);
        }
        if (product.getStatus() == null) {
            product.setStatus(0); // 默认下架
        }
        if (product.getIsGroupBuy() == null) {
            product.setIsGroupBuy(0);
        }

        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        // 3. 保存到数据库
        productMapper.insert(product);

        log.info("商品创建成功: productId={}, spuCode={}", product.getProductId(), product.getSpuCode());
        return product;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateProduct(Product product) {
        log.info("更新商品信息: productId={}", product.getProductId());

        product.setUpdatedAt(LocalDateTime.now());
        int rows = productMapper.updateById(product);

        if (rows > 0) {
            // 删除缓存
            String cacheKey = PRODUCT_CACHE_PREFIX + product.getProductId();
            redisTemplate.delete(cacheKey);
            log.info("商品信息更新成功，缓存已删除: productId={}", product.getProductId());
        }

        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteProduct(Long productId) {
        log.info("删除商品（下架）: productId={}", productId);

        Product product = new Product();
        product.setProductId(productId);
        product.setStatus(0); // 状态改为下架
        product.setUpdatedAt(LocalDateTime.now());

        int rows = productMapper.updateById(product);

        if (rows > 0) {
            // 删除缓存
            String cacheKey = PRODUCT_CACHE_PREFIX + productId;
            redisTemplate.delete(cacheKey);
            log.info("商品已下架，缓存已删除: productId={}", productId);
        }

        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean onShelf(Long productId) {
        log.info("上架商品: productId={}", productId);

        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new RuntimeException("商品不存在");
        }

        // 检查商品信息是否完整
        if (!StringUtils.hasText(product.getProductName())) {
            throw new RuntimeException("商品名称不能为空");
        }
        if (product.getPrice() == null || product.getPrice().doubleValue() <= 0) {
            throw new RuntimeException("商品价格必须大于0");
        }
        if (product.getStock() == null || product.getStock() <= 0) {
            throw new RuntimeException("商品库存不足，无法上架");
        }

        product.setStatus(1);
        product.setUpdatedAt(LocalDateTime.now());
        int rows = productMapper.updateById(product);

        if (rows > 0) {
            // 删除缓存
            String cacheKey = PRODUCT_CACHE_PREFIX + productId;
            redisTemplate.delete(cacheKey);
            log.info("商品已上架: productId={}", productId);
        }

        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean offShelf(Long productId) {
        log.info("下架商品: productId={}", productId);
        return deleteProduct(productId);
    }

    @Override
    public boolean reduceStock(Long productId, Integer quantity) {
        log.info("扣减库存: productId={}, quantity={}", productId, quantity);

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("扣减数量必须大于0");
        }

        // 使用Redisson分布式锁防止超卖
        String lockKey = STOCK_LOCK_PREFIX + productId;
        RLock lock = redissonClient.getLock(lockKey);

        try {
            // 尝试获取锁，最多等待5秒，锁的过期时间10秒
            boolean locked = lock.tryLock(5, 10, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取库存锁失败: productId={}", productId);
                throw new RuntimeException("系统繁忙，请稍后再试");
            }

            // 1. 先从Redis查询库存
            String stockKey = PRODUCT_STOCK_PREFIX + productId;
            Integer stock = (Integer) redisTemplate.opsForValue().get(stockKey);

            if (stock == null) {
                // Redis中没有，从数据库加载
                Product product = productMapper.selectById(productId);
                if (product == null) {
                    throw new RuntimeException("商品不存在");
                }
                stock = product.getStock();
                // 写入Redis
                redisTemplate.opsForValue().set(stockKey, stock, 1, TimeUnit.DAYS);
            }

            // 2. 检查库存是否充足
            if (stock < quantity) {
                log.warn("库存不足: productId={}, stock={}, quantity={}", productId, stock, quantity);
                throw new RuntimeException("商品库存不足");
            }

            // 3. 扣减数据库库存（乐观锁）
            int rows = productMapper.reduceStock(productId, quantity);
            if (rows == 0) {
                log.warn("扣减库存失败（乐观锁）: productId={}, quantity={}", productId, quantity);
                throw new RuntimeException("库存扣减失败，请重试");
            }

            // 4. 扣减Redis库存
            redisTemplate.opsForValue().decrement(stockKey, quantity);

            // 5. 删除商品详情缓存
            String cacheKey = PRODUCT_CACHE_PREFIX + productId;
            redisTemplate.delete(cacheKey);

            log.info("库存扣减成功: productId={}, quantity={}", productId, quantity);
            return true;

        } catch (InterruptedException e) {
            log.error("获取库存锁被中断: productId={}", productId, e);
            Thread.currentThread().interrupt();
            throw new RuntimeException("系统异常");
        } finally {
            // 释放锁
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean increaseStock(Long productId, Integer quantity) {
        log.info("增加库存（订单取消）: productId={}, quantity={}", productId, quantity);

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("增加数量必须大于0");
        }

        // 1. 增加数据库库存
        int rows = productMapper.increaseStock(productId, quantity);

        if (rows > 0) {
            // 2. 增加Redis库存
            String stockKey = PRODUCT_STOCK_PREFIX + productId;
            redisTemplate.opsForValue().increment(stockKey, quantity);

            // 3. 删除商品详情缓存
            String cacheKey = PRODUCT_CACHE_PREFIX + productId;
            redisTemplate.delete(cacheKey);

            log.info("库存恢复成功: productId={}, quantity={}", productId, quantity);
        }

        return rows > 0;
    }

    @Override
    public List<Product> getProductsByIds(List<Long> productIds) {
        log.info("批量查询商品: productIds={}", productIds);

        if (productIds == null || productIds.isEmpty()) {
            return List.of();
        }

        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Product::getProductId, productIds);
        wrapper.eq(Product::getStatus, 1); // 只查询上架商品

        return productMapper.selectList(wrapper);
    }

    @Override
    public List<Product> getHotProducts(Integer limit) {
        log.info("查询热门商品: limit={}", limit);

        // 1. 先从Redis缓存查询
        List<Product> hotProducts = (List<Product>) redisTemplate.opsForValue().get(HOT_PRODUCTS_KEY);

        if (hotProducts != null && !hotProducts.isEmpty()) {
            log.info("从缓存获取热门商品: size={}", hotProducts.size());
            return hotProducts.stream().limit(limit).toList();
        }

        // 2. 缓存未命中，从数据库查询
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1);
        wrapper.orderByDesc(Product::getSalesCount);
        wrapper.last("LIMIT " + limit);

        hotProducts = productMapper.selectList(wrapper);

        // 3. 写入Redis缓存（24小时过期）
        if (!hotProducts.isEmpty()) {
            redisTemplate.opsForValue().set(
                    HOT_PRODUCTS_KEY,
                    hotProducts,
                    HOT_PRODUCTS_EXPIRE_HOURS,
                    TimeUnit.HOURS
            );
            log.info("热门商品已缓存: size={}", hotProducts.size());
        }

        return hotProducts;
    }

    @Override
    public List<Product> getGroupBuyProducts() {
        log.info("查询拼团商品列表");

        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1);
        wrapper.eq(Product::getIsGroupBuy, 1);
        wrapper.orderByDesc(Product::getSalesCount);

        return productMapper.selectList(wrapper);
    }
}

