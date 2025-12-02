package com.pindoumall.promotion.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券模板实体类
 * 对应数据库表: t_coupon_template
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@TableName("t_coupon_template")
public class CouponTemplate {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 优惠券名称
     */
    private String couponName;

    /**
     * 优惠券类型
     * @see com.pindoumall.promotion.enums.CouponType
     */
    private Integer couponType;

    /**
     * 减免金额（满减券使用）
     */
    private BigDecimal discountAmount;

    /**
     * 折扣率（折扣券使用，如0.9表示9折）
     */
    private BigDecimal discountRate;

    /**
     * 最低消费金额
     */
    private BigDecimal minAmount;

    /**
     * 最高优惠金额（折扣券使用）
     */
    private BigDecimal maxDiscount;

    /**
     * 发行总数量
     */
    private Integer totalCount;

    /**
     * 已使用数量
     */
    private Integer usedCount;

    /**
     * 每人限领数量
     */
    private Integer perUserLimit;

    /**
     * 有效天数（从领取日起）
     */
    private Integer validDays;

    /**
     * 适用品类ID列表（JSON格式）
     */
    private String categoryIds;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 状态: 0-禁用, 1-启用
     */
    private Integer status;

    /**
     * 优惠券描述
     */
    private String description;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;
}
