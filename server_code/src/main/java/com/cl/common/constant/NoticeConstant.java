package com.cl.common.constant;

/**
 * 就诊通知常量
 */
public class NoticeConstant {
    // 通知重试最大次数
    public static final int MAX_RETRY_COUNT = 3;
    // 通知类型：就诊提醒
    public static final String NOTICE_TYPE_APPOINTMENT = "APPOINTMENT";
    // 通知发送状态：待发送
    public static final String SEND_STATUS_PENDING = "PENDING";
    // 通知发送状态：发送成功
    public static final String SEND_STATUS_SUCCESS = "SUCCESS";
    // 通知发送状态：发送失败
    public static final String SEND_STATUS_FAILED = "FAILED";
}