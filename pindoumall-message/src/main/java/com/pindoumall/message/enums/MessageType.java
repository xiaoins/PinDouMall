package com.pindoumall.message.enums;

import lombok.Getter;

/**
 * 消息类型枚举
 *
 * @author PinDou Mall
 */
@Getter
public enum MessageType {

    SYSTEM(1, "系统通知"),
    ORDER(2, "订单消息"),
    ACTIVITY(3, "活动消息");

    private final Integer code;
    private final String desc;

    MessageType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static MessageType fromCode(Integer code) {
        for (MessageType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
