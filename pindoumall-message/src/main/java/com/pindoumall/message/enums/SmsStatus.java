package com.pindoumall.message.enums;

import lombok.Getter;

/**
 * 短信发送状态枚举
 *
 * @author PinDou Mall
 */
@Getter
public enum SmsStatus {

    PENDING(0, "待发送"),
    SUCCESS(1, "发送成功"),
    FAILED(2, "发送失败");

    private final Integer code;
    private final String desc;

    SmsStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static SmsStatus fromCode(Integer code) {
        for (SmsStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
