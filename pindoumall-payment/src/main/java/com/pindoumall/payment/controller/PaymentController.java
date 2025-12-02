package com.pindoumall.payment.controller;

import com.pindoumall.payment.dto.AlipayOrderDTO;
import com.pindoumall.payment.service.AlipayService;
import com.pindoumall.payment.vo.PaymentVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 支付控制器
 * 提供支付宝支付相关接口
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Slf4j
@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
@Validated
@Tag(name = "支付管理", description = "支付宝支付相关接口")
public class PaymentController {

    private final AlipayService alipayService;

    /**
     * 创建支付宝支付订单
     * 
     * 接口说明:
     * - 用于创建支付宝支付订单，返回支付表单或跳转URL
     * - 前端收到paymentUrl后，可以将HTML写入页面或跳转到该URL
     * - 支付成功后会跳转到returnUrl（同步回调）
     * - 支付宝服务器会调用notifyUrl（异步回调，以此为准）
     * 
     * 测试步骤:
     * 1. 在支付宝开放平台创建沙箱应用
     * 2. 配置应用的密钥和回调地址
     * 3. 使用沙箱账号进行支付测试
     * 
     * @param dto 支付订单信息
     * @return 支付结果，包含支付跳转URL
     */
    @PostMapping("/alipay/create")
    @Operation(summary = "创建支付宝支付订单", description = "创建支付宝支付订单，返回支付表单或跳转URL")
    public PaymentVO createAlipayOrder(@Valid @RequestBody AlipayOrderDTO dto) {
        try {
            log.info("创建支付宝支付订单请求: {}", dto);
            return alipayService.createPayment(dto);
        } catch (Exception e) {
            log.error("创建支付宝支付订单失败", e);
            throw new RuntimeException("创建支付订单失败: " + e.getMessage());
        }
    }

    /**
     * 支付宝异步回调通知
     * 
     * 重要说明:
     * 1. 这是支付宝服务器调用的接口，不是前端调用
     * 2. 必须是公网可访问的地址
     * 3. 必须返回"success"或"fail"字符串
     * 4. 支付宝会重复通知多次，直到收到"success"
     * 5. 需要保证幂等性
     * 
     * 安全要点:
     * 1. 必须验证签名（防止伪造）
     * 2. 必须验证金额（防止篡改）
     * 3. 必须检查支付状态（防止重复处理）
     * 
     * @param request HTTP请求对象，用于获取所有回调参数
     * @return "success"表示处理成功，"fail"表示处理失败
     */
    @PostMapping("/alipay/callback")
    @Operation(summary = "支付宝异步回调通知", description = "支付宝支付成功后的异步通知接口")
    public String alipayCallback(HttpServletRequest request) {
        log.info("收到支付宝异步回调通知");

        try {
            // 获取支付宝POST过来的所有参数
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            
            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            // 处理回调
            return alipayService.handleCallback(params);
        } catch (Exception e) {
            log.error("处理支付宝异步回调异常", e);
            return "fail";
        }
    }

    /**
     * 支付宝同步回调（用户支付完成后跳转）
     * 
     * 说明:
     * - 这是用户支付完成后浏览器跳转的页面
     * - 仅用于页面展示，不能作为支付成功的依据
     * - 真正的支付结果以异步回调为准
     * 
     * @param request HTTP请求对象
     * @return 支付结果
     */
    @GetMapping("/alipay/return")
    @Operation(summary = "支付宝同步回调", description = "用户支付完成后跳转的页面")
    public PaymentVO alipayReturn(HttpServletRequest request) {
        log.info("收到支付宝同步回调");

        try {
            // 获取支付宝GET过来的所有参数
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            
            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            return alipayService.handleReturn(params);
        } catch (Exception e) {
            log.error("处理支付宝同步回调异常", e);
            throw new RuntimeException("处理同步回调失败: " + e.getMessage());
        }
    }

    /**
     * 查询支付状态（根据支付单号）
     * 
     * 用途:
     * - 前端轮询查询支付状态
     * - 订单详情页查询支付状态
     * 
     * @param paymentNo 支付单号
     * @return 支付结果
     */
    @GetMapping("/query/{paymentNo}")
    @Operation(summary = "查询支付状态", description = "根据支付单号查询支付状态")
    public PaymentVO queryPayment(
            @Parameter(description = "支付单号", example = "PAY202512031430001234567")
            @PathVariable @NotBlank(message = "支付单号不能为空") String paymentNo) {
        log.info("查询支付状态, 支付单号: {}", paymentNo);
        return alipayService.queryPayment(paymentNo);
    }

    /**
     * 查询支付状态（根据业务订单号）
     * 
     * @param businessOrderNo 业务订单号
     * @return 支付结果
     */
    @GetMapping("/query/business/{businessOrderNo}")
    @Operation(summary = "根据业务订单号查询支付状态", description = "根据业务订单号（如订单号）查询支付状态")
    public PaymentVO queryPaymentByBusinessOrderNo(
            @Parameter(description = "业务订单号", example = "ORD202512031430001234567")
            @PathVariable @NotBlank(message = "业务订单号不能为空") String businessOrderNo) {
        log.info("根据业务订单号查询支付状态, 业务订单号: {}", businessOrderNo);
        return alipayService.queryPaymentByBusinessOrderNo(businessOrderNo);
    }

    /**
     * 关闭支付订单
     * 
     * 适用场景:
     * - 用户取消订单
     * - 订单超时未支付
     * 
     * @param paymentNo 支付单号
     * @return 是否关闭成功
     */
    @PostMapping("/close/{paymentNo}")
    @Operation(summary = "关闭支付订单", description = "关闭未支付的订单")
    public Map<String, Object> closePayment(
            @Parameter(description = "支付单号", example = "PAY202512031430001234567")
            @PathVariable @NotBlank(message = "支付单号不能为空") String paymentNo) {
        log.info("关闭支付订单, 支付单号: {}", paymentNo);
        
        boolean success = alipayService.closePayment(paymentNo);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        result.put("message", success ? "订单关闭成功" : "订单关闭失败");
        return result;
    }

    /**
     * 申请退款
     * 
     * 注意:
     * - 支付宝退款是实时到账的
     * - 可以部分退款
     * - 需要记录退款原因
     * 
     * @param paymentNo 支付单号
     * @param refundAmount 退款金额
     * @param refundReason 退款原因
     * @return 是否退款成功
     */
    @PostMapping("/refund/{paymentNo}")
    @Operation(summary = "申请退款", description = "对已支付的订单申请退款")
    public Map<String, Object> refund(
            @Parameter(description = "支付单号", example = "PAY202512031430001234567")
            @PathVariable @NotBlank(message = "支付单号不能为空") String paymentNo,
            
            @Parameter(description = "退款金额", example = "99.99")
            @RequestParam BigDecimal refundAmount,
            
            @Parameter(description = "退款原因", example = "用户申请退款")
            @RequestParam(required = false, defaultValue = "用户申请退款") String refundReason) {
        
        log.info("申请退款, 支付单号: {}, 退款金额: {}, 退款原因: {}", paymentNo, refundAmount, refundReason);
        
        boolean success = alipayService.refund(paymentNo, refundAmount, refundReason);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        result.put("message", success ? "退款成功" : "退款失败");
        return result;
    }

    /**
     * 查询退款状态
     * 
     * @param paymentNo 支付单号
     * @param refundNo 退款单号
     * @return 退款状态
     */
    @GetMapping("/refund/query")
    @Operation(summary = "查询退款状态", description = "查询退款处理状态")
    public Map<String, Object> queryRefund(
            @Parameter(description = "支付单号", example = "PAY202512031430001234567")
            @RequestParam @NotBlank(message = "支付单号不能为空") String paymentNo,
            
            @Parameter(description = "退款单号", example = "REF202512031430001234567")
            @RequestParam @NotBlank(message = "退款单号不能为空") String refundNo) {
        
        log.info("查询退款状态, 支付单号: {}, 退款单号: {}", paymentNo, refundNo);
        return alipayService.queryRefund(paymentNo, refundNo);
    }
}
