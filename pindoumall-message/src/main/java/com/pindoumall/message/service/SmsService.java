package com.pindoumall.message.service;

import com.pindoumall.message.dto.SmsSendDTO;

/**
 * 短信服务接口
 *
 * @author PinDou Mall
 */
public interface SmsService {

    /**
     * 发送短信
     *
     * @param dto 短信信息
     * @return 是否发送成功
     */
    boolean send(SmsSendDTO dto);

    /**
     * 发送验证码
     *
     * @param mobile 手机号
     * @param code   验证码
     * @return 是否发送成功
     */
    boolean sendVerifyCode(String mobile, String code);

    /**
     * 发送订单通知
     *
     * @param mobile  手机号
     * @param orderNo 订单号
     * @param content 通知内容
     * @return 是否发送成功
     */
    boolean sendOrderNotify(String mobile, String orderNo, String content);
}
