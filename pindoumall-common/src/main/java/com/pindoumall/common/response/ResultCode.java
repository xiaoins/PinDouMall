package com.pindoumall.common.response;

import lombok.Getter;

/**
 * 响应状态码枚举
 * 
 * @author PinDou Mall
 */
@Getter
public enum ResultCode {

    // ==================== 通用状态码 (200-299) ====================
    SUCCESS(200, "操作成功"),
    FAIL(400, "操作失败"),

    // ==================== 业务异常 (40001-40099) ====================
    BUSINESS_ERROR(40001, "业务异常"),
    PARAM_INVALID(40002, "参数校验失败"),
    STOCK_INSUFFICIENT(40003, "商品库存不足"),
    COUPON_EXPIRED(40004, "优惠券已过期"),
    COUPON_STOCK_INSUFFICIENT(40005, "优惠券库存不足"),
    POINTS_INSUFFICIENT(40006, "积分余额不足"),
    ORDER_NOT_EXIST(40007, "订单不存在"),
    ORDER_STATUS_ERROR(40008, "订单状态异常"),
    PRODUCT_NOT_EXIST(40009, "商品不存在"),
    PRODUCT_OFF_SHELF(40010, "商品已下架"),

    // ==================== 认证授权 (40100-40199) ====================
    UNAUTHORIZED(40101, "用户未登录"),
    TOKEN_INVALID(40102, "Token无效"),
    TOKEN_EXPIRED(40103, "Token已过期"),
    FORBIDDEN(40301, "无权限访问"),
    USER_LOCKED(40104, "账号已被锁定"),
    LOGIN_FAIL(40105, "用户名或密码错误"),
    USER_NOT_EXIST(40106, "用户不存在"),
    USER_ALREADY_EXIST(40107, "用户已存在"),
    VERIFY_CODE_ERROR(40108, "验证码错误"),
    VERIFY_CODE_EXPIRED(40109, "验证码已过期"),

    // ==================== 资源不存在 (40400-40499) ====================
    NOT_FOUND(40401, "资源不存在"),
    
    // ==================== 系统异常 (50000-50099) ====================
    INTERNAL_ERROR(50001, "系统内部错误"),
    SERVICE_UNAVAILABLE(50003, "服务暂不可用"),
    GATEWAY_TIMEOUT(50004, "网关超时"),
    DATABASE_ERROR(50011, "数据库操作异常"),
    REDIS_ERROR(50012, "缓存操作异常"),
    MQ_ERROR(50013, "消息队列异常"),
    FEIGN_ERROR(50014, "远程调用异常"),
    
    // ==================== 支付相关 (60000-60099) ====================
    PAYMENT_ERROR(60001, "支付失败"),
    PAYMENT_TIMEOUT(60002, "支付超时"),
    PAYMENT_AMOUNT_ERROR(60003, "支付金额异常"),
    REFUND_ERROR(60011, "退款失败"),
    
    // ==================== 限流熔断 (70000-70099) ====================
    RATE_LIMIT(70001, "访问过于频繁，请稍后再试"),
    CIRCUIT_BREAKER(70002, "服务降级中"),
    ;

    /**
     * 响应码
     */
    private final Integer code;

    /**
     * 响应消息
     */
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
