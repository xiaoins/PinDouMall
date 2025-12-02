package com.pindoumall.payment.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 支付宝支付配置类
 * <p>
 * 配置项说明：
 * 1. 在application.yml中配置支付宝相关参数
 * 2. 支付宝开放平台地址: https://open.alipay.com/
 * 3. 需要创建应用并配置密钥才能使用
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "alipay")
public class AlipayConfig {

    /**
     * 支付宝分配的应用ID
     * 获取方式: 登录支付宝开放平台 -> 控制台 -> 应用列表 -> 查看应用APPID
     */
    private String appId;

    /**
     * 应用私钥
     * 注意：请妥善保管私钥，不要泄露
     * 生成方式: 使用支付宝提供的密钥生成工具生成RSA2(SHA256)密钥对
     */
    private String privateKey;

    /**
     * 支付宝公钥
     * 获取方式: 在支付宝开放平台上传应用公钥后，会返回支付宝公钥
     * 注意：不是应用公钥，是支付宝公钥
     */
    private String alipayPublicKey;

    /**
     * 支付宝网关地址
     * 正式环境: https://openapi.alipay.com/gateway.do
     * 沙箱环境: https://openapi.alipaydev.com/gateway.do
     */
    private String gatewayUrl = "https://openapi.alipaydev.com/gateway.do";

    /**
     * 签名方式
     * 推荐使用 RSA2(SHA256)，更安全
     */
    private String signType = "RSA2";

    /**
     * 字符编码格式
     */
    private String charset = "UTF-8";

    /**
     * 返回数据格式
     */
    private String format = "json";

    /**
     * 支付成功后的同步回调地址
     * 用户支付成功后跳转的页面地址
     * 示例: http://yourwebsite.com/payment/return
     */
    private String returnUrl;

    /**
     * 支付成功后的异步回调地址
     * 支付宝服务器主动通知商户服务器的地址，必须是公网地址
     * 示例: http://yourwebsite.com/api/payment/alipay/callback
     */
    private String notifyUrl;

    /**
     * 支付超时时间
     * 格式: 90m (90分钟), 1h (1小时), 1d (1天)
     * 默认: 15m (15分钟)
     */
    private String timeout = "15m";

    /**
     * 是否启用沙箱环境
     * true: 使用沙箱环境进行测试
     * false: 使用正式环境
     */
    private Boolean sandbox = true;

    /**
     * 卖家支付宝账号ID
     * 可选，如果配置了，会在支付时校验
     */
    private String sellerId;

    /**
     * 产品代码
     * FAST_INSTANT_TRADE_PAY: 即时到账 (PC支付)
     * QUICK_MSECURITY_PAY: 无线快捷支付 (手机网站支付)
     * QUICK_WAP_WAY: 手机网站支付
     */
    private String productCode = "FAST_INSTANT_TRADE_PAY";

    /**
     * 获取完整的支付宝网关地址
     */
    public String getFullGatewayUrl() {
        return sandbox ? "https://openapi.alipaydev.com/gateway.do" : "https://openapi.alipay.com/gateway.do";
    }

    /**
     * 配置校验
     */
    public void validate() {
        if (appId == null || appId.trim().isEmpty()) {
            throw new IllegalArgumentException("支付宝配置错误: appId不能为空");
        }
        if (privateKey == null || privateKey.trim().isEmpty()) {
            throw new IllegalArgumentException("支付宝配置错误: privateKey不能为空");
        }
        if (alipayPublicKey == null || alipayPublicKey.trim().isEmpty()) {
            throw new IllegalArgumentException("支付宝配置错误: alipayPublicKey不能为空");
        }
        if (notifyUrl == null || notifyUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("支付宝配置错误: notifyUrl不能为空，必须配置异步回调地址");
        }
    }
}
