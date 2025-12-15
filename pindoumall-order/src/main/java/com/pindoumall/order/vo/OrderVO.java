package com.pindoumall.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "订单响应")
public class OrderVO {
    private Long orderId;
    private String orderNo;
    private Long userId;
    private Long merchantId;
    private BigDecimal totalAmount;
    private BigDecimal payAmount;
    private BigDecimal discountAmount;
    private BigDecimal pointsAmount;
    private BigDecimal freightAmount;
    private Integer orderStatus;
    private String orderStatusDesc;
    private Integer payStatus;
    private String paymentMethod;
    private String receiverName;
    private String receiverPhone;
    private String receiverAddress;
    private String buyerMessage;
    private LocalDateTime paidAt;
    private LocalDateTime shippedAt;
    private LocalDateTime completedAt;
    private LocalDateTime createdAt;
    private List<OrderItemVO> items;
}
