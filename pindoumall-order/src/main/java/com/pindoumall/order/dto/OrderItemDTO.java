package com.pindoumall.order.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Data
@Schema(description = "订单商品项")
public class OrderItemDTO {

    @NotNull(message = "商品ID不能为空")
    private Long productId;

    private Long skuId;

    @NotBlank(message = "商品名称不能为空")
    private String productName;

    private String productImage;

    private String skuAttr;

    @NotNull(message = "单价不能为空")
    private BigDecimal price;

    @NotNull(message = "数量不能为空")
    @Min(1)
    private Integer quantity;
}
