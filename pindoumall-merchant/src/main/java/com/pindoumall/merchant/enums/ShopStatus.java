package com.pindoumall.merchant.enums;

import lombok.Getter;

/**
 * 店铺状态枚举
 *
 * @author PinDou Mall
 */
@Getter
public enum ShopStatus {

    CLOSED(0, "关闭"),
    OPEN(1, "营业中");

    private final Integer code;
    private final String desc;

    ShopStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static ShopStatus fromCode(Integer code) {
        for (ShopStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
