package com.pindoumall.statistics.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.statistics.service.StatisticsService;
import com.pindoumall.statistics.vo.DashboardVO;
import com.pindoumall.statistics.vo.StatisticsDailyVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/statistics")
@RequiredArgsConstructor
@Tag(name = "统计管理", description = "数据统计相关接口")
public class StatisticsController {

    private final StatisticsService statisticsService;

    @GetMapping("/dashboard")
    @Operation(summary = "数据概览")
    public Result<DashboardVO> getDashboard() {
        return Result.success(statisticsService.getDashboard());
    }

    @GetMapping("/daily/{date}")
    @Operation(summary = "查询日统计")
    public Result<StatisticsDailyVO> getByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return Result.success(statisticsService.getByDate(date));
    }

    @GetMapping("/range")
    @Operation(summary = "查询日期范围统计")
    public Result<List<StatisticsDailyVO>> listByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return Result.success(statisticsService.listByDateRange(startDate, endDate));
    }

    @PostMapping("/generate/{date}")
    @Operation(summary = "生成日统计")
    public Result<Boolean> generateDailyStatistics(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        statisticsService.generateDailyStatistics(date);
        return Result.success(true);
    }
}
