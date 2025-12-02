package com.pindoumall.payment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.payment.config.AlipayConfig;
import com.pindoumall.payment.dto.AlipayOrderDTO;
import com.pindoumall.payment.entity.Payment;
import com.pindoumall.payment.enums.PaymentMethod;
import com.pindoumall.payment.enums.PaymentStatus;
import com.pindoumall.payment.mapper.PaymentMapper;
import com.pindoumall.payment.service.AlipayService;
import com.pindoumall.payment.vo.PaymentVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 支付宝支付服务实现类
 * 
 * TODO: 集成支付宝SDK步骤
 * 1. 在pom.xml中添加支付宝SDK依赖:
 *    <dependency>
 *        <groupId>com.alipay.sdk</groupId>
 *        <artifactId>alipay-sdk-java</artifactId>
 *        <version>4.38.157.ALL</version>
 *    </dependency>
 * 
 * 2. 在application.yml中配置支付宝参数:
 *    alipay:
 *      app-id: 你的APPID
 *      private-key: 你的应用私钥
 *      alipay-public-key: 支付宝公钥
 *      notify-url: http://yourdomain.com/api/payment/alipay/callback
 *      return-url: http://yourdomain.com/payment/success
 *      sandbox: true  # 开发环境使用沙箱
 * 
 * 3. 取消注释本类中标注为 "TODO: 取消注释" 的代码块
 * 
 * 4. 实现具体的支付宝API调用逻辑
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AlipayServiceImpl implements AlipayService {

    private final AlipayConfig alipayConfig;
    private final PaymentMapper paymentMapper;

    // TODO: 取消注释 - 引入支付宝SDK客户端
    // private AlipayClient alipayClient;
    // 
    // @PostConstruct
    // public void init() {
    //     // 初始化支付宝客户端
    //     alipayClient = new DefaultAlipayClient(
    //         alipayConfig.getFullGatewayUrl(),
    //         alipayConfig.getAppId(),
    //         alipayConfig.getPrivateKey(),
    //         alipayConfig.getFormat(),
    //         alipayConfig.getCharset(),
    //         alipayConfig.getAlipayPublicKey(),
    //         alipayConfig.getSignType()
    //     );
    //     log.info("支付宝客户端初始化完成");
    // }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaymentVO createPayment(AlipayOrderDTO dto) throws Exception {
        log.info("创建支付宝支付订单, 业务订单号: {}, 金额: {}", dto.getBusinessOrderNo(), dto.getAmount());

        // 1. 校验配置
        alipayConfig.validate();

        // 2. 检查是否已存在支付记录
        Payment existPayment = getPaymentByBusinessOrderNo(dto.getBusinessOrderNo());
        if (existPayment != null && existPayment.getStatus().equals(PaymentStatus.SUCCESS.getCode())) {
            throw new RuntimeException("该订单已支付成功，不能重复支付");
        }

        // 3. 生成支付单号
        String paymentNo = generatePaymentNo();

        // 4. 创建支付记录
        Payment payment = new Payment();
        payment.setPaymentNo(paymentNo);
        payment.setBusinessOrderNo(dto.getBusinessOrderNo());
        payment.setPaymentType(dto.getPaymentType());
        payment.setPaymentMethod(PaymentMethod.ALIPAY.getCode());
        payment.setAmount(dto.getAmount());
        payment.setStatus(PaymentStatus.PENDING.getCode());
        payment.setUserId(dto.getUserId());
        payment.setDescription(dto.getDescription());
        payment.setClientIp(dto.getClientIp());
        payment.setRemark(dto.getRemark());
        payment.setExtendInfo(dto.getExtendInfo());
        payment.setNotifyStatus(0);
        payment.setNotifyCount(0);
        payment.setRefundAmount(BigDecimal.ZERO);
        payment.setRefundCount(0);
        
        // 设置过期时间
        int timeoutMinutes = dto.getTimeoutMinutes() != null ? dto.getTimeoutMinutes() : 15;
        payment.setExpireTime(LocalDateTime.now().plusMinutes(timeoutMinutes));

        paymentMapper.insert(payment);
        log.info("支付记录创建成功, 支付单号: {}", paymentNo);

        // 5. 调用支付宝API创建支付订单
        String paymentUrl = createAlipayOrder(payment, dto);

        // 6. 构建返回结果
        return PaymentVO.builder()
                .paymentNo(paymentNo)
                .businessOrderNo(dto.getBusinessOrderNo())
                .paymentType(dto.getPaymentType())
                .paymentMethod(PaymentMethod.ALIPAY.getCode())
                .amount(dto.getAmount())
                .status(PaymentStatus.PENDING.getCode())
                .statusDesc(PaymentStatus.PENDING.getDescription())
                .userId(dto.getUserId())
                .expireTime(payment.getExpireTime())
                .description(dto.getDescription())
                .paymentUrl(paymentUrl)
                .createTime(payment.getCreateTime())
                .build();
    }

    /**
     * 调用支付宝API创建支付订单
     * 
     * TODO: 取消注释并实现支付宝支付
     */
    private String createAlipayOrder(Payment payment, AlipayOrderDTO dto) throws Exception {
        log.info("调用支付宝API创建支付订单, 支付单号: {}", payment.getPaymentNo());

        // TODO: 取消注释 - 实现支付宝电脑网站支付
        // try {
        //     // 创建支付宝支付请求
        //     AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        //     
        //     // 设置回调地址
        //     request.setNotifyUrl(alipayConfig.getNotifyUrl());
        //     request.setReturnUrl(dto.getReturnUrl() != null ? dto.getReturnUrl() : alipayConfig.getReturnUrl());
        //     
        //     // 设置请求参数
        //     JSONObject bizContent = new JSONObject();
        //     bizContent.put("out_trade_no", payment.getPaymentNo());  // 商户订单号
        //     bizContent.put("total_amount", payment.getAmount());      // 订单金额
        //     bizContent.put("subject", payment.getDescription());      // 订单标题
        //     bizContent.put("product_code", alipayConfig.getProductCode());  // 产品代码
        //     bizContent.put("timeout_express", alipayConfig.getTimeout());   // 超时时间
        //     
        //     request.setBizContent(bizContent.toString());
        //     
        //     // 执行请求，获取支付表单HTML
        //     AlipayTradePagePayResponse response = alipayClient.pageExecute(request);
        //     
        //     if (response.isSuccess()) {
        //         log.info("支付宝订单创建成功, 支付单号: {}", payment.getPaymentNo());
        //         return response.getBody();  // 返回支付表单HTML
        //     } else {
        //         log.error("支付宝订单创建失败, code: {}, msg: {}", response.getCode(), response.getMsg());
        //         throw new RuntimeException("创建支付宝订单失败: " + response.getMsg());
        //     }
        // } catch (AlipayApiException e) {
        //     log.error("调用支付宝API异常", e);
        //     throw new RuntimeException("调用支付宝API异常: " + e.getMessage());
        // }

        // 临时返回（用于开发测试，实际使用时应该返回支付宝的支付表单）
        return "https://openapi.alipaydev.com/gateway.do?支付宝支付表单HTML（需要集成SDK后生成）";
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String handleCallback(Map<String, String> params) {
        log.info("收到支付宝异步回调通知: {}", params);

        try {
            // 1. 验证签名
            if (!verifySign(params)) {
                log.error("支付宝回调签名验证失败");
                return "fail";
            }

            // 2. 获取回调参数
            String outTradeNo = params.get("out_trade_no");  // 商户订单号（支付单号）
            String tradeNo = params.get("trade_no");          // 支付宝交易号
            String tradeStatus = params.get("trade_status");  // 交易状态
            String totalAmount = params.get("total_amount");  // 订单金额
            String buyerId = params.get("buyer_id");          // 买家支付宝账号ID

            // 3. 查询支付记录
            Payment payment = getPaymentByNo(outTradeNo);
            if (payment == null) {
                log.error("支付记录不存在, 支付单号: {}", outTradeNo);
                return "fail";
            }

            // 4. 校验金额
            if (!payment.getAmount().toString().equals(totalAmount)) {
                log.error("支付金额不匹配, 预期: {}, 实际: {}", payment.getAmount(), totalAmount);
                return "fail";
            }

            // 5. 幂等性校验（如果已经处理过，直接返回成功）
            if (payment.getStatus().equals(PaymentStatus.SUCCESS.getCode())) {
                log.info("支付已处理过，直接返回成功, 支付单号: {}", outTradeNo);
                return "success";
            }

            // 6. 根据交易状态更新支付记录
            if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                // 支付成功
                payment.setStatus(PaymentStatus.SUCCESS.getCode());
                payment.setPaymentTime(LocalDateTime.now());
                payment.setChannelTradeNo(tradeNo);
                payment.setChannelOrderNo(outTradeNo);
                payment.setChannelUserId(buyerId);
                payment.setNotifyStatus(1);
                payment.setNotifyCount(payment.getNotifyCount() + 1);
                payment.setLastNotifyTime(LocalDateTime.now());
                paymentMapper.updateById(payment);

                log.info("支付成功，支付单号: {}, 支付宝交易号: {}", outTradeNo, tradeNo);

                // TODO: 发送消息通知订单服务支付成功
                // notifyOrderService(payment);

                return "success";
            } else if ("TRADE_CLOSED".equals(tradeStatus)) {
                // 交易关闭
                payment.setStatus(PaymentStatus.CLOSED.getCode());
                payment.setNotifyCount(payment.getNotifyCount() + 1);
                payment.setLastNotifyTime(LocalDateTime.now());
                paymentMapper.updateById(payment);

                log.info("支付关闭，支付单号: {}", outTradeNo);
                return "success";
            } else {
                // 其他状态
                log.warn("未处理的交易状态: {}, 支付单号: {}", tradeStatus, outTradeNo);
                return "success";
            }
        } catch (Exception e) {
            log.error("处理支付宝回调异常", e);
            return "fail";
        }
    }

    @Override
    public PaymentVO handleReturn(Map<String, String> params) {
        log.info("收到支付宝同步回调: {}", params);

        // 1. 验证签名
        if (!verifySign(params)) {
            log.error("支付宝同步回调签名验证失败");
            throw new RuntimeException("签名验证失败");
        }

        // 2. 获取支付单号并查询支付状态
        String outTradeNo = params.get("out_trade_no");
        return queryPayment(outTradeNo);
    }

    @Override
    public PaymentVO queryPayment(String paymentNo) {
        log.info("查询支付状态, 支付单号: {}", paymentNo);

        Payment payment = getPaymentByNo(paymentNo);
        if (payment == null) {
            throw new RuntimeException("支付记录不存在");
        }

        // TODO: 如果本地状态不确定，可以调用支付宝查询接口获取最新状态
        // queryAlipayTradeStatus(paymentNo);

        return convertToVO(payment);
    }

    @Override
    public PaymentVO queryPaymentByBusinessOrderNo(String businessOrderNo) {
        log.info("根据业务订单号查询支付状态, 业务订单号: {}", businessOrderNo);

        Payment payment = getPaymentByBusinessOrderNo(businessOrderNo);
        if (payment == null) {
            throw new RuntimeException("支付记录不存在");
        }

        return convertToVO(payment);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean closePayment(String paymentNo) {
        log.info("关闭支付订单, 支付单号: {}", paymentNo);

        Payment payment = getPaymentByNo(paymentNo);
        if (payment == null) {
            throw new RuntimeException("支付记录不存在");
        }

        // 只有待支付状态才能关闭
        if (!payment.getStatus().equals(PaymentStatus.PENDING.getCode())) {
            log.warn("支付状态不是待支付，不能关闭, 支付单号: {}, 当前状态: {}", paymentNo, payment.getStatus());
            return false;
        }

        // TODO: 取消注释 - 调用支付宝关闭订单接口
        // try {
        //     AlipayTradeCloseRequest request = new AlipayTradeCloseRequest();
        //     JSONObject bizContent = new JSONObject();
        //     bizContent.put("out_trade_no", paymentNo);
        //     request.setBizContent(bizContent.toString());
        //     
        //     AlipayTradeCloseResponse response = alipayClient.execute(request);
        //     if (!response.isSuccess()) {
        //         log.error("关闭支付宝订单失败, code: {}, msg: {}", response.getCode(), response.getMsg());
        //         return false;
        //     }
        // } catch (AlipayApiException e) {
        //     log.error("调用支付宝关闭订单接口异常", e);
        //     return false;
        // }

        // 更新本地状态
        payment.setStatus(PaymentStatus.CLOSED.getCode());
        paymentMapper.updateById(payment);

        log.info("支付订单关闭成功, 支付单号: {}", paymentNo);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean refund(String paymentNo, BigDecimal refundAmount, String refundReason) {
        log.info("申请退款, 支付单号: {}, 退款金额: {}, 退款原因: {}", paymentNo, refundAmount, refundReason);

        Payment payment = getPaymentByNo(paymentNo);
        if (payment == null) {
            throw new RuntimeException("支付记录不存在");
        }

        // 检查支付状态
        PaymentStatus status = PaymentStatus.getByCode(payment.getStatus());
        if (status == null || !status.canRefund()) {
            throw new RuntimeException("当前支付状态不支持退款");
        }

        // 检查退款金额
        BigDecimal totalRefunded = payment.getRefundAmount() != null ? payment.getRefundAmount() : BigDecimal.ZERO;
        if (totalRefunded.add(refundAmount).compareTo(payment.getAmount()) > 0) {
            throw new RuntimeException("退款金额超过支付金额");
        }

        // TODO: 取消注释 - 调用支付宝退款接口
        // try {
        //     AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
        //     JSONObject bizContent = new JSONObject();
        //     bizContent.put("out_trade_no", paymentNo);
        //     bizContent.put("refund_amount", refundAmount);
        //     bizContent.put("refund_reason", refundReason);
        //     bizContent.put("out_request_no", generateRefundNo());  // 退款请求号
        //     request.setBizContent(bizContent.toString());
        //     
        //     AlipayTradeRefundResponse response = alipayClient.execute(request);
        //     if (!response.isSuccess()) {
        //         log.error("支付宝退款失败, code: {}, msg: {}", response.getCode(), response.getMsg());
        //         return false;
        //     }
        // } catch (AlipayApiException e) {
        //     log.error("调用支付宝退款接口异常", e);
        //     return false;
        // }

        // 更新支付记录
        payment.setRefundAmount(totalRefunded.add(refundAmount));
        payment.setRefundCount(payment.getRefundCount() + 1);

        // 判断是否全额退款
        if (payment.getRefundAmount().compareTo(payment.getAmount()) >= 0) {
            payment.setStatus(PaymentStatus.REFUNDED.getCode());
        } else {
            payment.setStatus(PaymentStatus.PARTIAL_REFUNDED.getCode());
        }

        paymentMapper.updateById(payment);

        log.info("退款成功, 支付单号: {}, 退款金额: {}", paymentNo, refundAmount);

        // TODO: 通知订单服务退款成功
        // notifyOrderServiceRefund(payment);

        return true;
    }

    @Override
    public Map<String, Object> queryRefund(String paymentNo, String refundNo) {
        log.info("查询退款状态, 支付单号: {}, 退款单号: {}", paymentNo, refundNo);

        // TODO: 取消注释 - 调用支付宝退款查询接口
        // try {
        //     AlipayTradeFastpayRefundQueryRequest request = new AlipayTradeFastpayRefundQueryRequest();
        //     JSONObject bizContent = new JSONObject();
        //     bizContent.put("out_trade_no", paymentNo);
        //     bizContent.put("out_request_no", refundNo);
        //     request.setBizContent(bizContent.toString());
        //     
        //     AlipayTradeFastpayRefundQueryResponse response = alipayClient.execute(request);
        //     if (response.isSuccess()) {
        //         Map<String, Object> result = new HashMap<>();
        //         result.put("refund_status", response.getRefundStatus());
        //         result.put("refund_amount", response.getRefundAmount());
        //         return result;
        //     }
        // } catch (AlipayApiException e) {
        //     log.error("查询退款状态异常", e);
        // }

        return new HashMap<>();
    }

    @Override
    public boolean verifySign(Map<String, String> params) {
        // TODO: 取消注释 - 使用支付宝SDK验证签名
        // try {
        //     return AlipaySignature.rsaCheckV1(
        //         params,
        //         alipayConfig.getAlipayPublicKey(),
        //         alipayConfig.getCharset(),
        //         alipayConfig.getSignType()
        //     );
        // } catch (AlipayApiException e) {
        //     log.error("验证支付宝签名异常", e);
        //     return false;
        // }

        // 临时返回true（开发测试用，生产环境必须验证签名）
        log.warn("签名验证未实现，临时返回true，生产环境必须实现签名验证！");
        return true;
    }

    @Override
    public Payment getPaymentByNo(String paymentNo) {
        LambdaQueryWrapper<Payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Payment::getPaymentNo, paymentNo);
        return paymentMapper.selectOne(wrapper);
    }

    @Override
    public Payment getPaymentByBusinessOrderNo(String businessOrderNo) {
        LambdaQueryWrapper<Payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Payment::getBusinessOrderNo, businessOrderNo);
        wrapper.orderByDesc(Payment::getCreateTime);
        wrapper.last("LIMIT 1");
        return paymentMapper.selectOne(wrapper);
    }

    /**
     * 生成支付单号
     * 格式: PAY + yyyyMMddHHmmss + 6位随机数
     */
    private String generatePaymentNo() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String random = String.format("%06d", new Random().nextInt(1000000));
        return "PAY" + timestamp + random;
    }

    /**
     * 生成退款单号
     * 格式: REF + yyyyMMddHHmmss + 6位随机数
     */
    private String generateRefundNo() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String random = String.format("%06d", new Random().nextInt(1000000));
        return "REF" + timestamp + random;
    }

    /**
     * 转换为VO
     */
    private PaymentVO convertToVO(Payment payment) {
        PaymentStatus status = PaymentStatus.getByCode(payment.getStatus());
        return PaymentVO.builder()
                .paymentNo(payment.getPaymentNo())
                .businessOrderNo(payment.getBusinessOrderNo())
                .paymentType(payment.getPaymentType())
                .paymentMethod(payment.getPaymentMethod())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .statusDesc(status != null ? status.getDescription() : "未知")
                .userId(payment.getUserId())
                .channelTradeNo(payment.getChannelTradeNo())
                .paymentTime(payment.getPaymentTime())
                .expireTime(payment.getExpireTime())
                .refundAmount(payment.getRefundAmount())
                .description(payment.getDescription())
                .createTime(payment.getCreateTime())
                .updateTime(payment.getUpdateTime())
                .build();
    }
}
