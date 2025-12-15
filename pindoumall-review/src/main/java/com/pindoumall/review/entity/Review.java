package com.pindoumall.review.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商品评价实体类
 *
 * @author PinDou Mall
 */
@Data
@TableName("t_review")
public class Review implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 订单ID */
    private Long orderId;

    /** 商品ID */
    private Long productId;

    /** 用户ID */
    private Long userId;

    /** 评分(1-5星) */
    private Integer rating;

    /** 评价内容 */
    private String content;

    /** 晒单图片(JSON数组) */
    private String images;

    /** 是否匿名 */
    private Boolean isAnonymous;

    /** 商家回复 */
    private String replyContent;

    /** 回复时间 */
    private LocalDateTime replyTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
