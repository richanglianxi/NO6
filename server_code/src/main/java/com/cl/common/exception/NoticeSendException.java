package com.cl.common.exception;

/**
 * 通知发送异常
 */
public class NoticeSendException extends RuntimeException {
    public NoticeSendException(String message) {
        super(message);
    }

    public NoticeSendException(String message, Throwable cause) {
        super(message, cause);
    }
}