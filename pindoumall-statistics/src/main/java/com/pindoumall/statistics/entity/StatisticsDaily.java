package com.pindoumall.statistics.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("t_statistics_daily")
public class StatisticsDaily implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private LocalDate statDate;
    private Integer orderCount;
    private BigDecimal orderAmount;
    private Integer userCount;
    private Integer pv;
    private Integer uv;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
