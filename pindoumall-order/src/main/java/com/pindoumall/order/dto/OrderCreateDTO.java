package com.pindoumall.order.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "订单创建请求")
public class OrderCreateDTO {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "商家ID不能为空")
    private Long merchantId;

    @NotBlank(message = "收货人不能为空")
    private String receiverName;

    @NotBlank(message = "收货电话不能为空")
    private String receiverPhone;

    @NotBlank(message = "收货地址不能为空")
    private String receiverAddress;

    private String buyerMessage;

    @Schema(description = "积分抵扣金额")
    private BigDecimal pointsAmount;

    @NotNull(message = "订单明细不能为空")
    @Size(min = 1, message = "至少需要一个商品")
    private List<OrderItemDTO> items;
}
