package com.pindoumall.merchant.enums;

import lombok.Getter;

/**
 * 商家状态枚举
 *
 * @author PinDou Mall
 */
@Getter
public enum MerchantStatus {

    PENDING(0, "待审核"),
    APPROVED(1, "审核通过"),
    REJECTED(2, "审核拒绝"),
    FROZEN(3, "已冻结");

    private final Integer code;
    private final String desc;

    MerchantStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static MerchantStatus fromCode(Integer code) {
        for (MerchantStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
