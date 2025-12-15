package com.pindoumall.statistics.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Schema(description = "数据概览响应")
public class DashboardVO {
    @Schema(description = "今日订单数")
    private Integer todayOrders;
    @Schema(description = "今日销售额")
    private BigDecimal todaySales;
    @Schema(description = "今日新增用户")
    private Integer todayUsers;
    @Schema(description = "总用户数")
    private Integer totalUsers;
    @Schema(description = "总订单数")
    private Integer totalOrders;
    @Schema(description = "总销售额")
    private BigDecimal totalSales;
}
