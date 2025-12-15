package com.pindoumall.message.service.impl;

import com.pindoumall.message.dto.SmsSendDTO;
import com.pindoumall.message.entity.SmsLog;
import com.pindoumall.message.enums.SmsStatus;
import com.pindoumall.message.mapper.SmsLogMapper;
import com.pindoumall.message.service.SmsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 短信服务实现类
 * 注意：实际生产环境需要对接短信平台（如阿里云、腾讯云等）
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsServiceImpl implements SmsService {

    private final SmsLogMapper smsLogMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean send(SmsSendDTO dto) {
        SmsLog smsLog = new SmsLog();
        smsLog.setMobile(dto.getMobile());
        smsLog.setContent(dto.getContent());
        smsLog.setTemplateCode(dto.getTemplateCode());
        smsLog.setStatus(SmsStatus.PENDING.getCode());
        smsLogMapper.insert(smsLog);

        // TODO: 对接实际短信平台发送短信
        // 这里模拟发送成功
        boolean success = doSend(dto.getMobile(), dto.getContent());
        
        smsLog.setStatus(success ? SmsStatus.SUCCESS.getCode() : SmsStatus.FAILED.getCode());
        smsLog.setSendTime(LocalDateTime.now());
        smsLogMapper.updateById(smsLog);
        
        log.info("发送短信, mobile: {}, success: {}", dto.getMobile(), success);
        return success;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean sendVerifyCode(String mobile, String code) {
        String content = String.format("【拼豆商城】您的验证码是：%s，5分钟内有效，请勿泄露给他人。", code);
        SmsSendDTO dto = new SmsSendDTO();
        dto.setMobile(mobile);
        dto.setContent(content);
        dto.setTemplateCode("SMS_VERIFY_CODE");
        return send(dto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean sendOrderNotify(String mobile, String orderNo, String content) {
        String fullContent = String.format("【拼豆商城】订单%s%s", orderNo, content);
        SmsSendDTO dto = new SmsSendDTO();
        dto.setMobile(mobile);
        dto.setContent(fullContent);
        dto.setTemplateCode("SMS_ORDER_NOTIFY");
        return send(dto);
    }

    /**
     * 实际发送短信（模拟）
     */
    private boolean doSend(String mobile, String content) {
        // TODO: 对接短信平台SDK
        // 这里只是模拟，实际需要调用短信平台API
        log.info("模拟发送短信到 {}: {}", mobile, content);
        return true;
    }
}
