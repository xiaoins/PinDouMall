package com.pindoumall.promotion.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 拼团活动实体类
 * 对应数据库表: t_group_buy
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Data
@TableName("t_group_buy")
public class GroupBuy {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 拼团编号
     */
    private String groupNo;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 拼团价
     */
    private BigDecimal groupPrice;

    /**
     * 成团人数
     */
    private Integer requiredCount;

    /**
     * 当前人数
     */
    private Integer currentCount;

    /**
     * 团长用户ID
     */
    private Long leaderUserId;

    /**
     * 拼团状态
     * @see com.pindoumall.promotion.enums.GroupBuyStatus
     */
    private Integer status;

    /**
     * 拼团开始时间
     */
    private LocalDateTime startTime;

    /**
     * 拼团结束时间
     */
    private LocalDateTime endTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;
}
