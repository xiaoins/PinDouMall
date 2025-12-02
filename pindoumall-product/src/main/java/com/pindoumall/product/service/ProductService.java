package com.pindoumall.product.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pindoumall.product.entity.Product;

import java.util.List;

/**
 * 商品服务接口
 *
 * @author PinDou Mall Team
 * @since 2024-12-03
 */
public interface ProductService {

    /**
     * 分页查询商品列表
     *
     * @param page 当前页
     * @param size 每页大小
     * @param categoryId 分类ID（可选）
     * @param keyword 搜索关键词（可选）
     * @return 商品分页数据
     */
    Page<Product> getProductPage(Integer page, Integer size, Long categoryId, String keyword);

    /**
     * 根据商品ID查询商品详情
     *
     * @param productId 商品ID
     * @return 商品详情
     */
    Product getProductById(Long productId);

    /**
     * 创建商品
     *
     * @param product 商品信息
     * @return 创建成功的商品
     */
    Product createProduct(Product product);

    /**
     * 更新商品信息
     *
     * @param product 商品信息
     * @return 是否更新成功
     */
    boolean updateProduct(Product product);

    /**
     * 删除商品（逻辑删除，修改状态为下架）
     *
     * @param productId 商品ID
     * @return 是否删除成功
     */
    boolean deleteProduct(Long productId);

    /**
     * 上架商品
     *
     * @param productId 商品ID
     * @return 是否操作成功
     */
    boolean onShelf(Long productId);

    /**
     * 下架商品
     *
     * @param productId 商品ID
     * @return 是否操作成功
     */
    boolean offShelf(Long productId);

    /**
     * 扣减库存（支持分布式锁）
     *
     * @param productId 商品ID
     * @param quantity 扣减数量
     * @return 是否扣减成功
     */
    boolean reduceStock(Long productId, Integer quantity);

    /**
     * 增加库存（订单取消时恢复）
     *
     * @param productId 商品ID
     * @param quantity 增加数量
     * @return 是否增加成功
     */
    boolean increaseStock(Long productId, Integer quantity);

    /**
     * 批量查询商品信息
     *
     * @param productIds 商品ID列表
     * @return 商品列表
     */
    List<Product> getProductsByIds(List<Long> productIds);

    /**
     * 查询热门商品（按销量排序）
     *
     * @param limit 查询数量
     * @return 商品列表
     */
    List<Product> getHotProducts(Integer limit);

    /**
     * 查询拼团商品列表
     *
     * @return 商品列表
     */
    List<Product> getGroupBuyProducts();
}
