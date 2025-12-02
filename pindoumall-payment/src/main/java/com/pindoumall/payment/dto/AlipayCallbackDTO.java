package com.pindoumall.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 支付宝支付回调DTO
 * 接收支付宝异步回调通知的参数
 * 
 * 注意：这里只列出常用字段，完整的回调参数请参考支付宝官方文档
 * 文档地址: https://opendocs.alipay.com/open/270/105902
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@Schema(description = "支付宝支付回调参数")
public class AlipayCallbackDTO {

    /**
     * 通知时间
     * 格式: yyyy-MM-dd HH:mm:ss
     */
    @Schema(description = "通知时间", example = "2025-12-03 14:30:00")
    private String notify_time;

    /**
     * 通知类型
     * trade_status_sync: 交易状态同步通知
     */
    @Schema(description = "通知类型", example = "trade_status_sync")
    private String notify_type;

    /**
     * 通知校验ID
     */
    @Schema(description = "通知校验ID")
    private String notify_id;

    /**
     * 支付宝分配给开发者的应用ID
     */
    @Schema(description = "应用ID")
    private String app_id;

    /**
     * 编码格式
     */
    @Schema(description = "编码格式", example = "UTF-8")
    private String charset;

    /**
     * 接口版本
     */
    @Schema(description = "接口版本", example = "1.0")
    private String version;

    /**
     * 签名类型
     */
    @Schema(description = "签名类型", example = "RSA2")
    private String sign_type;

    /**
     * 签名
     * 用于验证通知的真实性
     */
    @Schema(description = "签名")
    private String sign;

    /**
     * 支付宝交易号
     * 支付宝交易凭证号
     */
    @Schema(description = "支付宝交易号", example = "2025120322001234567890123456")
    private String trade_no;

    /**
     * 商户订单号
     * 原支付请求的商户订单号
     */
    @Schema(description = "商户订单号", example = "PAY202512031430001234567")
    private String out_trade_no;

    /**
     * 商户业务号
     * 商户业务ID，主要是退款通知中返回退款申请的流水号
     */
    @Schema(description = "商户业务号")
    private String out_biz_no;

    /**
     * 买家支付宝账号ID
     */
    @Schema(description = "买家支付宝账号ID", example = "2088102177787777")
    private String buyer_id;

    /**
     * 买家支付宝账号
     */
    @Schema(description = "买家支付宝账号", example = "159****5620")
    private String buyer_logon_id;

    /**
     * 卖家支付宝用户ID
     */
    @Schema(description = "卖家支付宝用户ID", example = "2088101117955555")
    private String seller_id;

    /**
     * 卖家支付宝账号
     */
    @Schema(description = "卖家支付宝账号", example = "test@pindoumall.com")
    private String seller_email;

    /**
     * 交易状态
     * WAIT_BUYER_PAY: 交易创建，等待买家付款
     * TRADE_CLOSED: 未付款交易超时关闭，或支付完成后全额退款
     * TRADE_SUCCESS: 交易支付成功
     * TRADE_FINISHED: 交易结束，不可退款
     */
    @Schema(description = "交易状态", example = "TRADE_SUCCESS")
    private String trade_status;

    /**
     * 订单金额
     * 单位：元，精确到小数点后两位
     */
    @Schema(description = "订单金额", example = "99.99")
    private String total_amount;

    /**
     * 实收金额
     * 商家在交易中实际收到的款项，单位：元
     */
    @Schema(description = "实收金额", example = "99.99")
    private String receipt_amount;

    /**
     * 开票金额
     */
    @Schema(description = "开票金额")
    private String invoice_amount;

    /**
     * 付款金额
     */
    @Schema(description = "付款金额", example = "99.99")
    private String buyer_pay_amount;

    /**
     * 交易创建时间
     * 格式: yyyy-MM-dd HH:mm:ss
     */
    @Schema(description = "交易创建时间", example = "2025-12-03 14:25:00")
    private String gmt_create;

    /**
     * 交易付款时间
     * 格式: yyyy-MM-dd HH:mm:ss
     */
    @Schema(description = "交易付款时间", example = "2025-12-03 14:30:00")
    private String gmt_payment;

    /**
     * 交易退款时间
     * 格式: yyyy-MM-dd HH:mm:ss
     */
    @Schema(description = "交易退款时间")
    private String gmt_refund;

    /**
     * 交易结束时间
     * 格式: yyyy-MM-dd HH:mm:ss
     */
    @Schema(description = "交易结束时间")
    private String gmt_close;

    /**
     * 商品标题/交易标题/订单标题/订单关键字等
     */
    @Schema(description = "商品标题", example = "拼豆商城-iPhone 15 Pro Max 256GB")
    private String subject;

    /**
     * 商品描述
     */
    @Schema(description = "商品描述")
    private String body;

    /**
     * 退款金额
     * 单位：元
     */
    @Schema(description = "退款金额")
    private String refund_fee;

    /**
     * 公共回传参数
     * 如果请求时传递了该参数，则返回给商户时会在异步通知时将该参数原样返回
     */
    @Schema(description = "公共回传参数")
    private String passback_params;
}
