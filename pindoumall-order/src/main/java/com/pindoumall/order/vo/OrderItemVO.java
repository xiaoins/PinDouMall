package com.pindoumall.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Schema(description = "订单明细响应")
public class OrderItemVO {
    private Long itemId;
    private Long orderId;
    private Long productId;
    private Long skuId;
    private String productName;
    private String productImage;
    private String skuAttr;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal totalAmount;
}
