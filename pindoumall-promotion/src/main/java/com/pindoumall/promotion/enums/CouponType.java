package com.pindoumall.promotion.enums;

import lombok.Getter;

/**
 * 优惠券类型枚举
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum CouponType {

    /**
     * 满减券 - 满XX元减YY元
     */
    FULL_REDUCTION(1, "满减券"),

    /**
     * 折扣券 - 打折
     */
    DISCOUNT(2, "折扣券"),

    /**
     * 品类券 - 指定品类可用
     */
    CATEGORY(3, "品类券"),

    /**
     * 新人券 - 新用户专享
     */
    NEW_USER(4, "新人券"),

    /**
     * 通用券 - 全场可用
     */
    GENERAL(5, "通用券");

    private final Integer code;
    private final String description;

    CouponType(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static CouponType getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (CouponType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
