package com.pindoumall.promotion.enums;

import lombok.Getter;

/**
 * 拼团状态枚举
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum GroupBuyStatus {

    /**
     * 待拼团 - 团长已创建拼团，等待其他人参团
     */
    WAITING(0, "待拼团"),

    /**
     * 拼团中 - 已有人参团，但未满员
     */
    ONGOING(1, "拼团中"),

    /**
     * 拼团成功 - 满员成功
     */
    SUCCESS(2, "拼团成功"),

    /**
     * 拼团失败 - 超时未满员
     */
    FAILED(3, "拼团失败"),

    /**
     * 已取消 - 团长取消或系统取消
     */
    CANCELLED(4, "已取消");

    private final Integer code;
    private final String description;

    GroupBuyStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static GroupBuyStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (GroupBuyStatus status : values()) {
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
        return this == SUCCESS || this == FAILED || this == CANCELLED;
    }

    /**
     * 是否可以参团
     */
    public boolean canJoin() {
        return this == WAITING || this == ONGOING;
    }
}
