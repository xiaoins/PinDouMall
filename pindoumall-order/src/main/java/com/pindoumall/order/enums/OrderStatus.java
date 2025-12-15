package com.pindoumall.order.enums;

import lombok.Getter;

@Getter
public enum OrderStatus {
    PENDING_PAYMENT(10, "待支付"),
    PENDING_SHIPMENT(20, "待发货"),
    PENDING_RECEIPT(30, "待收货"),
    COMPLETED(40, "已完成"),
    CANCELLED(50, "已取消"),
    AFTER_SALE(60, "售后中");

    private final Integer code;
    private final String desc;

    OrderStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static OrderStatus fromCode(Integer code) {
        for (OrderStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
