package com.pindoumall.payment.enums;

import lombok.Getter;

/**
 * 支付状态枚举
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum PaymentStatus {

    /**
     * 待支付 - 订单已创建，等待用户支付
     */
    PENDING(0, "待支付"),

    /**
     * 支付中 - 用户已提交支付，等待支付结果
     */
    PROCESSING(1, "支付中"),

    /**
     * 支付成功 - 支付已完成
     */
    SUCCESS(2, "支付成功"),

    /**
     * 支付失败 - 支付过程中出现错误
     */
    FAILED(3, "支付失败"),

    /**
     * 已取消 - 用户主动取消支付或订单超时取消
     */
    CANCELLED(4, "已取消"),

    /**
     * 已关闭 - 订单已关闭，不可再支付
     */
    CLOSED(5, "已关闭"),

    /**
     * 退款中 - 退款申请已提交，等待退款结果
     */
    REFUNDING(6, "退款中"),

    /**
     * 已退款 - 退款成功
     */
    REFUNDED(7, "已退款"),

    /**
     * 部分退款 - 订单部分金额已退款
     */
    PARTIAL_REFUNDED(8, "部分退款");

    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 状态描述
     */
    private final String description;

    PaymentStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据状态码获取枚举
     */
    public static PaymentStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PaymentStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 是否为最终状态（不可再变更）
     */
    public boolean isFinalStatus() {
        return this == SUCCESS || this == FAILED || this == CLOSED || this == REFUNDED;
    }

    /**
     * 是否可以退款
     */
    public boolean canRefund() {
        return this == SUCCESS || this == PARTIAL_REFUNDED;
    }
}
