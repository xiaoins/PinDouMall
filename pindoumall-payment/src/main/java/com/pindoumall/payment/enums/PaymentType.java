package com.pindoumall.payment.enums;

import lombok.Getter;

/**
 * 支付类型枚举
 * 区分不同业务场景的支付
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum PaymentType {

    /**
     * 订单支付 - 用户购买商品的支付
     */
    ORDER("order", "订单支付"),

    /**
     * 充值支付 - 用户账户充值
     */
    RECHARGE("recharge", "充值支付"),

    /**
     * 会员支付 - 购买会员服务
     */
    MEMBERSHIP("membership", "会员支付"),

    /**
     * 押金支付 - 支付押金
     */
    DEPOSIT("deposit", "押金支付"),

    /**
     * 预付款 - 预付定金
     */
    ADVANCE("advance", "预付款"),

    /**
     * 尾款支付 - 支付订单尾款
     */
    FINAL_PAYMENT("final_payment", "尾款支付");

    /**
     * 类型代码
     */
    private final String code;

    /**
     * 类型描述
     */
    private final String description;

    PaymentType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据代码获取枚举
     */
    public static PaymentType getByCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }
        for (PaymentType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
