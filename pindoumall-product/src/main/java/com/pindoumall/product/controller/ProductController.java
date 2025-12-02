package com.pindoumall.product.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pindoumall.common.result.Result;
import com.pindoumall.product.entity.Product;
import com.pindoumall.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品控制器
 *
 * @author PinDou Mall Team
 * @since 2024-12-03
 */
@Slf4j
@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@Tag(name = "商品管理", description = "商品查询、创建、库存管理等接口")
public class ProductController {

    private final ProductService productService;

    /**
     * 分页查询商品列表
     */
    @GetMapping("/list")
    @Operation(summary = "商品列表", description = "分页查询商品，支持分类和关键词筛选")
    public Result<Page<Product>> getProductList(
            @Parameter(description = "当前页") @RequestParam(defaultValue = "1") Integer page,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "10") Integer size,
            @Parameter(description = "分类ID") @RequestParam(required = false) Long categoryId,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {
        log.info("查询商品列表: page={}, size={}, categoryId={}, keyword={}", page, size, categoryId, keyword);

        try {
            Page<Product> productPage = productService.getProductPage(page, size, categoryId, keyword);
            return Result.success(productPage);
        } catch (Exception e) {
            log.error("查询商品列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询商品详情
     */
    @GetMapping("/{productId}")
    @Operation(summary = "商品详情", description = "根据商品ID查询商品详细信息")
    public Result<Product> getProductDetail(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId) {
        log.info("查询商品详情: productId={}", productId);

        try {
            Product product = productService.getProductById(productId);
            if (product == null) {
                return Result.error("商品不存在");
            }
            return Result.success(product);
        } catch (Exception e) {
            log.error("查询商品详情失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 创建商品
     */
    @PostMapping
    @Operation(summary = "创建商品", description = "商家创建新商品")
    public Result<Product> createProduct(@RequestBody Product product) {
        log.info("创建商品: productName={}", product.getProductName());

        try {
            Product createdProduct = productService.createProduct(product);
            return Result.success(createdProduct, "商品创建成功");
        } catch (Exception e) {
            log.error("创建商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新商品信息
     */
    @PutMapping("/{productId}")
    @Operation(summary = "更新商品", description = "更新商品信息")
    public Result<Void> updateProduct(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId,
            @RequestBody Product product) {
        log.info("更新商品: productId={}", productId);

        try {
            product.setProductId(productId);
            boolean success = productService.updateProduct(product);
            if (success) {
                return Result.success("商品更新成功");
            } else {
                return Result.error("商品更新失败");
            }
        } catch (Exception e) {
            log.error("更新商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除商品（下架）
     */
    @DeleteMapping("/{productId}")
    @Operation(summary = "删除商品", description = "逻辑删除商品（修改状态为下架）")
    public Result<Void> deleteProduct(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId) {
        log.info("删除商品: productId={}", productId);

        try {
            boolean success = productService.deleteProduct(productId);
            if (success) {
                return Result.success("商品已下架");
            } else {
                return Result.error("商品下架失败");
            }
        } catch (Exception e) {
            log.error("删除商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 上架商品
     */
    @PutMapping("/{productId}/onShelf")
    @Operation(summary = "上架商品", description = "将商品状态修改为上架")
    public Result<Void> onShelf(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId) {
        log.info("上架商品: productId={}", productId);

        try {
            boolean success = productService.onShelf(productId);
            if (success) {
                return Result.success("商品已上架");
            } else {
                return Result.error("商品上架失败");
            }
        } catch (Exception e) {
            log.error("上架商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 下架商品
     */
    @PutMapping("/{productId}/offShelf")
    @Operation(summary = "下架商品", description = "将商品状态修改为下架")
    public Result<Void> offShelf(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId) {
        log.info("下架商品: productId={}", productId);

        try {
            boolean success = productService.offShelf(productId);
            if (success) {
                return Result.success("商品已下架");
            } else {
                return Result.error("商品下架失败");
            }
        } catch (Exception e) {
            log.error("下架商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 批量查询商品
     */
    @PostMapping("/batch")
    @Operation(summary = "批量查询商品", description = "根据商品ID列表批量查询商品信息")
    public Result<List<Product>> getProductsByIds(@RequestBody List<Long> productIds) {
        log.info("批量查询商品: productIds={}", productIds);

        try {
            List<Product> products = productService.getProductsByIds(productIds);
            return Result.success(products);
        } catch (Exception e) {
            log.error("批量查询商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询热门商品
     */
    @GetMapping("/hot")
    @Operation(summary = "热门商品", description = "查询热销商品列表")
    public Result<List<Product>> getHotProducts(
            @Parameter(description = "查询数量") @RequestParam(defaultValue = "10") Integer limit) {
        log.info("查询热门商品: limit={}", limit);

        try {
            List<Product> products = productService.getHotProducts(limit);
            return Result.success(products);
        } catch (Exception e) {
            log.error("查询热门商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询拼团商品
     */
    @GetMapping("/groupBuy")
    @Operation(summary = "拼团商品", description = "查询支持拼团的商品列表")
    public Result<List<Product>> getGroupBuyProducts() {
        log.info("查询拼团商品列表");

        try {
            List<Product> products = productService.getGroupBuyProducts();
            return Result.success(products);
        } catch (Exception e) {
            log.error("查询拼团商品失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 扣减库存（供内部服务调用）
     */
    @PostMapping("/{productId}/stock/reduce")
    @Operation(summary = "扣减库存", description = "订单服务调用，扣减商品库存")
    public Result<Void> reduceStock(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId,
            @Parameter(description = "扣减数量", required = true) @RequestParam Integer quantity) {
        log.info("扣减库存: productId={}, quantity={}", productId, quantity);

        try {
            boolean success = productService.reduceStock(productId, quantity);
            if (success) {
                return Result.success("库存扣减成功");
            } else {
                return Result.error("库存扣减失败");
            }
        } catch (Exception e) {
            log.error("扣减库存失败", e);
            return Result.error(e.getMessage());
        }
    }

    /**
     * 增加库存（供内部服务调用）
     */
    @PostMapping("/{productId}/stock/increase")
    @Operation(summary = "增加库存", description = "订单取消时，恢复商品库存")
    public Result<Void> increaseStock(
            @Parameter(description = "商品ID", required = true) @PathVariable Long productId,
            @Parameter(description = "增加数量", required = true) @RequestParam Integer quantity) {
        log.info("增加库存: productId={}, quantity={}", productId, quantity);

        try {
            boolean success = productService.increaseStock(productId, quantity);
            if (success) {
                return Result.success("库存恢复成功");
            } else {
                return Result.error("库存恢复失败");
            }
        } catch (Exception e) {
            log.error("增加库存失败", e);
            return Result.error(e.getMessage());
        }
    }
}
