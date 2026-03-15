package com.cl.service;

import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.JiuzhentongzhiEntity;

import java.util.List;

/**
 * 通知发送服务
 */
public interface NoticeSendService extends IService<JiuzhentongzhiEntity> {

    /**
     * 发送就诊通知（立即发送所有提醒）
     */
    boolean sendAppointmentNotice(JiuzhentongzhiEntity jiuzhentongzhi);

    /**
     * 重试发送失败的通知
     */
    boolean retryFailedNotice(Long recordId);

    /**
     * 查询指定状态的通知记录
     */
    List<JiuzhentongzhiEntity> listNoticeByStatus(String status);
}