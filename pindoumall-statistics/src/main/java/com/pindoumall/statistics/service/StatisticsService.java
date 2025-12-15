package com.pindoumall.statistics.service;

import com.pindoumall.statistics.vo.DashboardVO;
import com.pindoumall.statistics.vo.StatisticsDailyVO;
import java.time.LocalDate;
import java.util.List;

public interface StatisticsService {
    StatisticsDailyVO getByDate(LocalDate date);
    List<StatisticsDailyVO> listByDateRange(LocalDate startDate, LocalDate endDate);
    DashboardVO getDashboard();
    void generateDailyStatistics(LocalDate date);
}
