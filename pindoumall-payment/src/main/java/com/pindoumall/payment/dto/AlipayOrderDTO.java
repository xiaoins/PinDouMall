package com.pindoumall.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 支付宝支付订单创建DTO
 * 用于接收前端创建支付订单的请求参数
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@Schema(description = "支付宝支付订单创建请求")
public class AlipayOrderDTO {

    /**
     * 业务订单号（必填）
     * 关联的订单号，用于后续查询和对账
     */
    @NotBlank(message = "业务订单号不能为空")
    @Size(max = 64, message = "业务订单号长度不能超过64个字符")
    @Schema(description = "业务订单号", example = "ORD202512031430001234567", required = true)
    private String businessOrderNo;

    /**
     * 支付类型（必填）
     * @see com.pindoumall.payment.enums.PaymentType
     */
    @NotBlank(message = "支付类型不能为空")
    @Schema(description = "支付类型: order-订单支付, recharge-充值支付, membership-会员支付", example = "order", required = true)
    private String paymentType;

    /**
     * 支付金额（必填，单位：元）
     * 必须大于0，最多2位小数
     */
    @NotNull(message = "支付金额不能为空")
    @DecimalMin(value = "0.01", message = "支付金额必须大于0.01元")
    @DecimalMax(value = "999999.99", message = "支付金额不能超过999999.99元")
    @Digits(integer = 6, fraction = 2, message = "支付金额最多6位整数和2位小数")
    @Schema(description = "支付金额（单位：元）", example = "99.99", required = true)
    private BigDecimal amount;

    /**
     * 商品描述（必填）
     * 会展示在支付宝支付页面
     */
    @NotBlank(message = "商品描述不能为空")
    @Size(max = 256, message = "商品描述长度不能超过256个字符")
    @Schema(description = "商品描述", example = "拼豆商城-iPhone 15 Pro Max 256GB", required = true)
    private String description;

    /**
     * 用户ID（必填）
     * 支付的用户ID
     */
    @NotNull(message = "用户ID不能为空")
    @Schema(description = "用户ID", example = "10001", required = true)
    private Long userId;

    /**
     * 支付超时时间（可选，单位：分钟）
     * 不填则使用配置文件中的默认值
     */
    @Min(value = 1, message = "支付超时时间不能小于1分钟")
    @Max(value = 1440, message = "支付超时时间不能超过1440分钟(24小时)")
    @Schema(description = "支付超时时间（单位：分钟）", example = "15")
    private Integer timeoutMinutes;

    /**
     * 客户端IP地址（可选）
     * 用于风控
     */
    @Size(max = 64, message = "客户端IP长度不能超过64个字符")
    @Schema(description = "客户端IP地址", example = "192.168.1.100")
    private String clientIp;

    /**
     * 支付成功后跳转的前端页面地址（可选）
     * 不填则使用配置文件中的默认returnUrl
     */
    @Size(max = 512, message = "回调地址长度不能超过512个字符")
    @Schema(description = "支付成功后跳转地址", example = "https://www.pindoumall.com/order/success")
    private String returnUrl;

    /**
     * 备注信息（可选）
     */
    @Size(max = 500, message = "备注信息长度不能超过500个字符")
    @Schema(description = "备注信息", example = "订单备注")
    private String remark;

    /**
     * 扩展信息（可选，JSON格式字符串）
     * 可存储额外的业务信息
     */
    @Size(max = 2000, message = "扩展信息长度不能超过2000个字符")
    @Schema(description = "扩展信息（JSON格式）", example = "{\"activityId\":12345}")
    private String extendInfo;
}
