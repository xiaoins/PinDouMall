package com.pindoumall.logistics.enums;

import lombok.Getter;

/**
 * 物流状态枚举
 *
 * @author PinDou Mall
 */
@Getter
public enum LogisticsStatus {

    PENDING(0, "待发货"),
    SHIPPED(1, "已发货"),
    IN_TRANSIT(2, "运输中"),
    DELIVERING(3, "派送中"),
    SIGNED(4, "已签收");

    private final Integer code;
    private final String desc;

    LogisticsStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static LogisticsStatus fromCode(Integer code) {
        for (LogisticsStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
