package com.pindoumall.statistics.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "日统计数据响应")
public class StatisticsDailyVO {
    private LocalDate statDate;
    private Integer orderCount;
    private BigDecimal orderAmount;
    private Integer userCount;
    private Integer pv;
    private Integer uv;
}
