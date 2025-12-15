package com.pindoumall.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "购物车项响应")
public class CartItemVO {
    private Long cartId;
    private Long userId;
    private Long productId;
    private Long skuId;
    private Integer quantity;
    private Boolean selected;
    // 以下字段需要通过商品服务获取
    @Schema(description = "商品名称")
    private String productName;
    @Schema(description = "商品图片")
    private String productImage;
    @Schema(description = "商品价格")
    private Long price;
    @Schema(description = "SKU属性")
    private String skuAttr;
}
