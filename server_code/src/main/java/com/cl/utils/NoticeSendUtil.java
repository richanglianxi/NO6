package com.cl.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 通知发送工具（模拟短信发送，实际需替换为真实短信接口）
 */
@Slf4j
@Component
public class NoticeSendUtil {

    /**
     * 发送短信通知
     * @param phone 手机号
     * @param content 内容
     * @return 发送结果
     */
    public boolean sendSms(String phone, String content) {
        try {
            // ========== 模拟短信接口调用 ==========
            // 实际项目中替换为阿里云/腾讯云短信API
            log.info("发送短信至{}:{}", phone, content);
            // 模拟随机失败（便于测试重试机制）
            // return Math.random() > 0.2; // 80%成功率
            return true; // 测试完成后改为true
            // ========== 真实接口示例 ==========
            // SmsClient client = new SmsClient("accessKey", "secret");
            // SendSmsRequest request = new SendSmsRequest();
            // request.setPhoneNumbers(phone);
            // request.setSignName("医院管理系统");
            // request.setTemplateCode("SMS_123456789");
            // request.setTemplateParam("{\"content\":\"" + content + "\"}");
            // SendSmsResponse response = client.sendSms(request);
            // return "OK".equals(response.getCode());
        } catch (Exception e) {
            log.error("短信发送异常", e);
            return false;
        }
    }
}