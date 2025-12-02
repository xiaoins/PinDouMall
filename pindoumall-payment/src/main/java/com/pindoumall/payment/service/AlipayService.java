package com.pindoumall.payment.service;

import com.pindoumall.payment.dto.AlipayCallbackDTO;
import com.pindoumall.payment.dto.AlipayOrderDTO;
import com.pindoumall.payment.entity.Payment;
import com.pindoumall.payment.vo.PaymentVO;

import java.util.Map;

/**
 * 支付宝支付服务接口
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
public interface AlipayService {

    /**
     * 创建支付宝支付订单
     * 
     * 流程说明:
     * 1. 生成支付单号
     * 2. 创建支付记录（状态：待支付）
     * 3. 调用支付宝API创建支付订单
     * 4. 返回支付表单或跳转URL
     * 
     * @param dto 支付订单信息
     * @return 支付结果，包含支付表单或跳转URL
     * @throws Exception 支付创建失败时抛出异常
     */
    PaymentVO createPayment(AlipayOrderDTO dto) throws Exception;

    /**
     * 处理支付宝异步回调通知
     * 
     * 流程说明:
     * 1. 验证回调参数的签名（防止伪造）
     * 2. 校验业务参数（金额、订单号等）
     * 3. 更新支付记录状态
     * 4. 通知订单服务支付成功
     * 5. 返回"success"给支付宝（必须返回，否则支付宝会重复通知）
     * 
     * 注意:
     * - 回调接口可能会收到多次通知，需要保证幂等性
     * - 必须先验证签名再处理业务逻辑
     * - 处理成功必须返回"success"字符串
     * 
     * @param params 支付宝回调参数（原始Map格式）
     * @return "success"表示处理成功，"fail"表示处理失败
     */
    String handleCallback(Map<String, String> params);

    /**
     * 处理支付宝同步回调（用户支付完成后跳转）
     * 
     * 流程说明:
     * 1. 验证参数签名
     * 2. 查询支付状态
     * 3. 返回支付结果给前端展示
     * 
     * 注意:
     * - 同步回调不能作为支付成功的依据（可能被伪造）
     * - 只用于页面展示，业务处理以异步回调为准
     * 
     * @param params 支付宝回调参数
     * @return 支付结果
     */
    PaymentVO handleReturn(Map<String, String> params);

    /**
     * 查询支付状态
     * 
     * 流程说明:
     * 1. 先查询本地数据库的支付记录
     * 2. 如果支付状态不确定，调用支付宝查询接口
     * 3. 更新本地支付记录
     * 4. 返回最新的支付状态
     * 
     * @param paymentNo 支付单号
     * @return 支付结果
     */
    PaymentVO queryPayment(String paymentNo);

    /**
     * 根据业务订单号查询支付状态
     * 
     * @param businessOrderNo 业务订单号
     * @return 支付结果
     */
    PaymentVO queryPaymentByBusinessOrderNo(String businessOrderNo);

    /**
     * 关闭支付订单
     * 
     * 适用场景:
     * - 用户取消订单
     * - 订单超时未支付
     * 
     * 流程说明:
     * 1. 检查支付状态（只有待支付状态才能关闭）
     * 2. 调用支付宝关闭订单接口
     * 3. 更新本地支付记录状态为"已关闭"
     * 
     * @param paymentNo 支付单号
     * @return 是否关闭成功
     */
    boolean closePayment(String paymentNo);

    /**
     * 申请退款
     * 
     * 流程说明:
     * 1. 检查支付状态（只有支付成功的订单才能退款）
     * 2. 调用支付宝退款接口
     * 3. 更新本地支付记录（退款金额、退款次数、支付状态）
     * 4. 通知订单服务退款成功
     * 
     * @param paymentNo 支付单号
     * @param refundAmount 退款金额（单位：元）
     * @param refundReason 退款原因
     * @return 是否退款成功
     */
    boolean refund(String paymentNo, java.math.BigDecimal refundAmount, String refundReason);

    /**
     * 查询退款状态
     * 
     * @param paymentNo 支付单号
     * @param refundNo 退款单号（商户退款请求号）
     * @return 退款结果
     */
    Map<String, Object> queryRefund(String paymentNo, String refundNo);

    /**
     * 验证支付宝回调签名
     * 
     * 重要性: ★★★★★
     * 必须验证签名，防止伪造支付成功的回调
     * 
     * @param params 回调参数
     * @return 签名是否有效
     */
    boolean verifySign(Map<String, String> params);

    /**
     * 根据支付单号获取支付记录
     * 
     * @param paymentNo 支付单号
     * @return 支付记录
     */
    Payment getPaymentByNo(String paymentNo);

    /**
     * 根据业务订单号获取支付记录
     * 
     * @param businessOrderNo 业务订单号
     * @return 支付记录
     */
    Payment getPaymentByBusinessOrderNo(String businessOrderNo);
}
