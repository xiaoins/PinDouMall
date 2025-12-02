package com.pindoumall.payment.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.pindoumall.payment.enums.PaymentMethod;
import com.pindoumall.payment.enums.PaymentStatus;
import com.pindoumall.payment.enums.PaymentType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 支付记录实体类
 * 对应数据库表: t_payment
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@TableName("t_payment")
public class Payment {

    /**
     * 支付记录ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 支付单号（系统生成，唯一标识）
     * 格式: PAY + yyyyMMddHHmmss + 6位随机数
     * 示例: PAY202512031430001234567
     */
    private String paymentNo;

    /**
     * 业务订单号（关联的业务订单号）
     * 订单支付时为订单号，充值时为充值单号等
     */
    private String businessOrderNo;

    /**
     * 支付类型
     * @see PaymentType
     */
    private String paymentType;

    /**
     * 支付方式
     * @see PaymentMethod
     */
    private String paymentMethod;

    /**
     * 支付金额（实际支付金额，单位：元）
     */
    private BigDecimal amount;

    /**
     * 支付状态
     * @see PaymentStatus
     */
    private Integer status;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 支付渠道交易号（第三方支付平台的交易流水号）
     * 支付宝: trade_no
     * 微信: transaction_id
     */
    private String channelTradeNo;

    /**
     * 支付渠道订单号（商户订单号）
     * 发起支付时传给第三方的订单号，通常为paymentNo
     */
    private String channelOrderNo;

    /**
     * 支付渠道用户标识
     * 支付宝: buyer_id
     * 微信: openid
     */
    private String channelUserId;

    /**
     * 支付完成时间
     */
    private LocalDateTime paymentTime;

    /**
     * 支付过期时间
     */
    private LocalDateTime expireTime;

    /**
     * 退款金额（累计退款金额）
     */
    private BigDecimal refundAmount;

    /**
     * 退款次数
     */
    private Integer refundCount;

    /**
     * 支付描述（商品描述）
     */
    private String description;

    /**
     * 支付备注
     */
    private String remark;

    /**
     * 回调通知状态
     * 0: 未通知
     * 1: 通知成功
     * 2: 通知失败
     */
    private Integer notifyStatus;

    /**
     * 回调通知次数
     */
    private Integer notifyCount;

    /**
     * 最后一次回调时间
     */
    private LocalDateTime lastNotifyTime;

    /**
     * 客户端IP地址
     */
    private String clientIp;

    /**
     * 支付渠道返回的原始数据（JSON格式）
     */
    private String channelResponse;

    /**
     * 扩展字段（JSON格式，存储额外信息）
     */
    private String extendInfo;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记（0: 未删除, 1: 已删除）
     */
    @TableLogic
    private Integer deleted;

    /**
     * 版本号（乐观锁）
     */
    @Version
    private Integer version;
}
