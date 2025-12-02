package com.pindoumall.payment.enums;

import lombok.Getter;

/**
 * 支付方式枚举
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum PaymentMethod {

    /**
     * 支付宝支付
     */
    ALIPAY("alipay", "支付宝支付"),

    /**
     * 微信支付
     */
    WECHAT("wechat", "微信支付"),

    /**
     * 银联支付
     */
    UNION_PAY("union_pay", "银联支付"),

    /**
     * 余额支付
     */
    BALANCE("balance", "余额支付"),

    /**
     * 积分支付
     */
    POINTS("points", "积分支付"),

    /**
     * 组合支付（多种支付方式组合）
     */
    COMBO("combo", "组合支付");

    /**
     * 支付方式代码
     */
    private final String code;

    /**
     * 支付方式描述
     */
    private final String description;

    PaymentMethod(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据代码获取枚举
     */
    public static PaymentMethod getByCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }
        for (PaymentMethod method : values()) {
            if (method.getCode().equals(code)) {
                return method;
            }
        }
        return null;
    }

    /**
     * 是否为第三方支付
     */
    public boolean isThirdParty() {
        return this == ALIPAY || this == WECHAT || this == UNION_PAY;
    }

    /**
     * 是否需要异步回调
     */
    public boolean needCallback() {
        return isThirdParty();
    }
}
