package com.pindoumall.payment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 支付结果VO
 * 返回给前端的支付信息
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "支付结果")
public class PaymentVO {

    /**
     * 支付单号
     */
    @Schema(description = "支付单号", example = "PAY202512031430001234567")
    private String paymentNo;

    /**
     * 业务订单号
     */
    @Schema(description = "业务订单号", example = "ORD202512031430001234567")
    private String businessOrderNo;

    /**
     * 支付类型
     */
    @Schema(description = "支付类型", example = "order")
    private String paymentType;

    /**
     * 支付方式
     */
    @Schema(description = "支付方式", example = "alipay")
    private String paymentMethod;

    /**
     * 支付金额
     */
    @Schema(description = "支付金额（单位：元）", example = "99.99")
    private BigDecimal amount;

    /**
     * 支付状态
     * 0-待支付, 1-支付中, 2-支付成功, 3-支付失败, 4-已取消, 5-已关闭, 6-退款中, 7-已退款, 8-部分退款
     */
    @Schema(description = "支付状态", example = "0")
    private Integer status;

    /**
     * 支付状态描述
     */
    @Schema(description = "支付状态描述", example = "待支付")
    private String statusDesc;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID", example = "10001")
    private Long userId;

    /**
     * 支付渠道交易号
     */
    @Schema(description = "支付渠道交易号", example = "2025120322001234567890123456")
    private String channelTradeNo;

    /**
     * 支付完成时间
     */
    @Schema(description = "支付完成时间", example = "2025-12-03T14:30:00")
    private LocalDateTime paymentTime;

    /**
     * 支付过期时间
     */
    @Schema(description = "支付过期时间", example = "2025-12-03T14:45:00")
    private LocalDateTime expireTime;

    /**
     * 退款金额
     */
    @Schema(description = "退款金额（单位：元）", example = "0.00")
    private BigDecimal refundAmount;

    /**
     * 支付描述
     */
    @Schema(description = "支付描述", example = "拼豆商城-iPhone 15 Pro Max 256GB")
    private String description;

    /**
     * 支付跳转URL（用于前端跳转到支付页面）
     * 支付宝支付时，这里返回的是支付表单HTML或跳转URL
     */
    @Schema(description = "支付跳转URL或HTML表单")
    private String paymentUrl;

    /**
     * 二维码内容（用于生成支付二维码）
     * 当支付方式为扫码支付时返回
     */
    @Schema(description = "二维码内容", example = "https://qr.alipay.com/xxx")
    private String qrCode;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间", example = "2025-12-03T14:25:00")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间", example = "2025-12-03T14:30:00")
    private LocalDateTime updateTime;
}
