package com.pindoumall.promotion.enums;

import lombok.Getter;

/**
 * 秒杀活动状态枚举
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Getter
public enum SeckillStatus {

    /**
     * 未开始 - 活动未到开始时间
     */
    NOT_STARTED(0, "未开始"),

    /**
     * 进行中 - 活动正在进行
     */
    ONGOING(1, "进行中"),

    /**
     * 已结束 - 活动已结束
     */
    ENDED(2, "已结束"),

    /**
     * 已取消 - 活动被取消
     */
    CANCELLED(3, "已取消"),

    /**
     * 已售罄 - 商品已抢完
     */
    SOLD_OUT(4, "已售罄");

    private final Integer code;
    private final String description;

    SeckillStatus(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static SeckillStatus getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (SeckillStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 是否可以参与秒杀
     */
    public boolean canParticipate() {
        return this == ONGOING;
    }
}
