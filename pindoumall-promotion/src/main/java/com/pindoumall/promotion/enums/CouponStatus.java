package com.pindoumall.promotion.enums;

import lombok.Getter;

/**
 * 优惠券状态枚举
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum CouponStatus {

    /**
     * 未使用 - 已领取但未使用
     */
    UNUSED(0, "未使用"),

    /**
     * 已使用 - 已在订单中使用
     */
    USED(1, "已使用"),

    /**
     * 已过期 - 超过有效期
     */
    EXPIRED(2, "已过期"),

    /**
     * 已冻结 - 系统冻结或用户违规
     */
    FROZEN(3, "已冻结");

    private final Integer code;
    private final String description;

    CouponStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static CouponStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (CouponStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 是否可以使用
     */
    public boolean canUse() {
        return this == UNUSED;
    }
}
