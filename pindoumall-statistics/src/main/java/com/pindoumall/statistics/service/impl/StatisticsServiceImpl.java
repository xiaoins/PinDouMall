package com.pindoumall.statistics.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.statistics.entity.StatisticsDaily;
import com.pindoumall.statistics.mapper.StatisticsDailyMapper;
import com.pindoumall.statistics.service.StatisticsService;
import com.pindoumall.statistics.vo.DashboardVO;
import com.pindoumall.statistics.vo.StatisticsDailyVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {

    private final StatisticsDailyMapper statisticsDailyMapper;

    @Override
    public StatisticsDailyVO getByDate(LocalDate date) {
        StatisticsDaily entity = statisticsDailyMapper.selectOne(
                new LambdaQueryWrapper<StatisticsDaily>().eq(StatisticsDaily::getStatDate, date)
        );
        return convertToVO(entity);
    }

    @Override
    public List<StatisticsDailyVO> listByDateRange(LocalDate startDate, LocalDate endDate) {
        List<StatisticsDaily> list = statisticsDailyMapper.selectList(
                new LambdaQueryWrapper<StatisticsDaily>()
                        .ge(StatisticsDaily::getStatDate, startDate)
                        .le(StatisticsDaily::getStatDate, endDate)
                        .orderByAsc(StatisticsDaily::getStatDate)
        );
        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public DashboardVO getDashboard() {
        LocalDate today = LocalDate.now();
        StatisticsDaily todayStats = statisticsDailyMapper.selectOne(
                new LambdaQueryWrapper<StatisticsDaily>().eq(StatisticsDaily::getStatDate, today)
        );

        // 查询所有统计数据计算总量
        List<StatisticsDaily> allStats = statisticsDailyMapper.selectList(null);

        DashboardVO vo = new DashboardVO();
        if (todayStats != null) {
            vo.setTodayOrders(todayStats.getOrderCount());
            vo.setTodaySales(todayStats.getOrderAmount());
            vo.setTodayUsers(todayStats.getUserCount());
        } else {
            vo.setTodayOrders(0);
            vo.setTodaySales(BigDecimal.ZERO);
            vo.setTodayUsers(0);
        }

        vo.setTotalOrders(allStats.stream().mapToInt(s -> s.getOrderCount() != null ? s.getOrderCount() : 0).sum());
        vo.setTotalSales(allStats.stream()
                .map(s -> s.getOrderAmount() != null ? s.getOrderAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        vo.setTotalUsers(allStats.stream().mapToInt(s -> s.getUserCount() != null ? s.getUserCount() : 0).sum());

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void generateDailyStatistics(LocalDate date) {
        // 检查是否已存在
        StatisticsDaily existing = statisticsDailyMapper.selectOne(
                new LambdaQueryWrapper<StatisticsDaily>().eq(StatisticsDaily::getStatDate, date)
        );
        
        // TODO: 实际应从各业务服务获取真实数据
        StatisticsDaily stats = new StatisticsDaily();
        stats.setStatDate(date);
        stats.setOrderCount(0);
        stats.setOrderAmount(BigDecimal.ZERO);
        stats.setUserCount(0);
        stats.setPv(0);
        stats.setUv(0);

        if (existing != null) {
            stats.setId(existing.getId());
            statisticsDailyMapper.updateById(stats);
        } else {
            statisticsDailyMapper.insert(stats);
        }
        log.info("生成日统计数据: date={}", date);
    }

    private StatisticsDailyVO convertToVO(StatisticsDaily entity) {
        if (entity == null) return null;
        StatisticsDailyVO vo = new StatisticsDailyVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}
