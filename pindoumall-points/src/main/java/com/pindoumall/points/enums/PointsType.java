package com.pindoumall.points.enums;

import lombok.Getter;

/**
 * 积分类型枚举
 *
 * @author PinDou Mall
 */
@Getter
public enum PointsType {

    SIGN_IN(1, "签到"),
    SHOPPING(2, "购物"),
    REVIEW(3, "评价"),
    EXCHANGE(4, "兑换"),
    EXPIRED(5, "过期"),
    REFUND(6, "退款");

    private final Integer code;
    private final String desc;

    PointsType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static PointsType fromCode(Integer code) {
        for (PointsType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
