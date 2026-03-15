package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;

import java.util.Date;

/**
 * 通知发送记录实体
 */
@TableName("notice_send_record")
public class NoticeSendRecord {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键
    private Date addtime; // 创建时间
    private String jiuzhenbianhao; // 关联就诊编号
    private String noticeType; // 通知类型
    private String sendStatus; // 发送状态
    private String receiver; // 接收人（手机号/账号）
    private String content; // 通知内容
    private Integer retryCount; // 已重试次数
    private Date sendTime; // 发送时间
    private String failReason; // 失败原因

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtime(Date addtime) {
        this.addtime = addtime;
    }

    public String getJiuzhenbianhao() {
        return jiuzhenbianhao;
    }

    public void setJiuzhenbianhao(String jiuzhenbianhao) {
        this.jiuzhenbianhao = jiuzhenbianhao;
    }

    public String getNoticeType() {
        return noticeType;
    }

    public void setNoticeType(String noticeType) {
        this.noticeType = noticeType;
    }

    public String getSendStatus() {
        return sendStatus;
    }

    public void setSendStatus(String sendStatus) {
        this.sendStatus = sendStatus;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public Date getSendTime() {
        return sendTime;
    }

    public void setSendTime(Date sendTime) {
        this.sendTime = sendTime;
    }

    public String getFailReason() {
        return failReason;
    }

    public void setFailReason(String failReason) {
        this.failReason = failReason;
    }
}