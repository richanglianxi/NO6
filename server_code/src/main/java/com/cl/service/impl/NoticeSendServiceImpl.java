package com.cl.service.impl;

import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.common.constant.NoticeConstant;
import com.cl.common.exception.NoticeSendException;
import com.cl.dao.JiuzhentongzhiDao;
import com.cl.entity.JiuzhentongzhiEntity;
import com.cl.service.NoticeSendService;
import com.cl.utils.NoticeSendUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 通知发送服务实现
 */
@Slf4j
@Service("NoticeSendService")
public class NoticeSendServiceImpl extends ServiceImpl<JiuzhentongzhiDao, JiuzhentongzhiEntity>  implements NoticeSendService {

    @Autowired
    private NoticeSendUtil noticeSendUtil;
    @Autowired
    private JiuzhentongzhiServiceImpl jiuzhentongzhiService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean sendAppointmentNotice(JiuzhentongzhiEntity jiuzhentongzhi) {
        // 1. 构建通知内容（合并所有后续提醒为一条立即发送）
        String content = String.format(
                "【就诊提醒】您已成功预约%s的就诊服务,就诊编号：%s,就诊时间：%s,请准时前往。",
                jiuzhentongzhi.getYishengzhanghao(),
                jiuzhentongzhi.getTongzhibianhao(),
                jiuzhentongzhi.getJiuzhenshijian()
        );
        Date date = new Date();
        // 2. 构建发送记录
        JiuzhentongzhiEntity record = new JiuzhentongzhiEntity();
        record.setAddtime(date);
        record.setTongzhibianhao(jiuzhentongzhi.getTongzhibianhao());
        record.setNoticeType(NoticeConstant.NOTICE_TYPE_APPOINTMENT);
        record.setNoticeStatus(NoticeConstant.SEND_STATUS_PENDING);
        record.setShouji(jiuzhentongzhi.getShouji());
        record.setTongzhibeizhu(content);
        record.setRetryCount(0);
        record.setNoticeStatus(null);
        record.setFailReason(null);

        // 3. 保存发送记录
        jiuzhentongzhiService.insert(record);

        // 4. 立即发送通知
        boolean sendSuccess = false;
        String failReason = null;
        try {
            // 调用发送工具（短信/站内信）
            sendSuccess = noticeSendUtil.sendSms(jiuzhentongzhi.getShouji(), content);
            if (!sendSuccess) {
                throw new NoticeSendException("短信发送返回失败");
            }
        } catch (Exception e) {
            log.error("发送就诊通知失败", e);
            failReason = e.getMessage();
            sendSuccess = false;
        }

        // 5. 更新发送记录状态
        record.setLastSendTime(date);
        record.setNoticeStatus(sendSuccess ? NoticeConstant.SEND_STATUS_SUCCESS : NoticeConstant.SEND_STATUS_FAILED);
        record.setFailReason(failReason);
        jiuzhentongzhiService.updateById(record);

        return sendSuccess;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean retryFailedNotice(Long recordId) {
        // 1. 查询失败记录
        JiuzhentongzhiEntity record = jiuzhentongzhiService.selectById(recordId);
        if (record == null) {
            log.error("通知记录不存在,ID:{}", recordId);
            return false;
        }

        // 2. 检查重试次数是否超限
        if (record.getRetryCount() >= NoticeConstant.MAX_RETRY_COUNT) {
            log.error("通知{}重试次数已达上限,ID:{}", record.getYishengzhanghao(), recordId);
            return false;
        }

        // 3. 重试发送
        boolean sendSuccess = false;
        String failReason = null;
        try {
            sendSuccess = noticeSendUtil.sendSms(record.getDianhua(), record.getTongzhibeizhu());
            if (!sendSuccess) {
                throw new NoticeSendException("重试发送失败");
            }
        } catch (Exception e) {
            log.error("重试通知发送失败,ID:{}", recordId, e);
            failReason = e.getMessage();
            sendSuccess = false;
        }

        // 4. 更新记录
        record.setRetryCount(record.getRetryCount() + 1);
        record.setLastSendTime(new Date());
        record.setNoticeStatus(sendSuccess ? NoticeConstant.SEND_STATUS_SUCCESS : NoticeConstant.SEND_STATUS_FAILED);
        record.setFailReason(failReason);
        jiuzhentongzhiService.updateById(record);

        return sendSuccess;
    }

    @Override
    public List<JiuzhentongzhiEntity> listNoticeByStatus(String status) {
        JiuzhentongzhiEntity record = new JiuzhentongzhiEntity();
        record.setNoticeStatus(status);
        return jiuzhentongzhiService.selectCount(record);
    }
}