package com.pindoumall.points.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 积分流水实体类
 *
 * @author PinDou Mall
 */
@Data
@TableName("t_points_record")
public class PointsRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 流水ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 积分变动(正数增加，负数扣减)
     */
    private Integer points;

    /**
     * 操作后余额
     */
    private Integer balance;

    /**
     * 类型: 1-签到, 2-购物, 3-评价, 4-兑换, 5-过期, 6-退款
     */
    private Integer type;

    /**
     * 关联业务ID
     */
    private Long relationId;

    /**
     * 说明
     */
    private String description;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
