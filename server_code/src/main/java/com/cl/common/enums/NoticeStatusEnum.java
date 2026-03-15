package com.cl.common.enums;


import lombok.Getter;

/**
 * 通知状态枚举
 */
@Getter
public enum NoticeStatusEnum {
    PENDING("PENDING", "待发送"),
    SUCCESS("SUCCESS", "发送成功"),
    FAILED("FAILED", "发送失败");

    private final String code;
    private final String desc;

    NoticeStatusEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    // 根据code获取枚举
    public static NoticeStatusEnum getByCode(String code) {
        for (NoticeStatusEnum e : values()) {
            if (e.code.equals(code)) {
                return e;
            }
        }
        return null;
    }
}