package com.pindoumall.points.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.points.entity.SignIn;
import com.pindoumall.points.enums.PointsType;
import com.pindoumall.points.mapper.SignInMapper;
import com.pindoumall.points.service.PointsService;
import com.pindoumall.points.service.SignInService;
import com.pindoumall.points.vo.SignInVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * 签到服务实现类
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SignInServiceImpl implements SignInService {

    private final SignInMapper signInMapper;
    private final PointsService pointsService;

    /**
     * 签到积分规则：
     * 连续签到1天: 5积分
     * 连续签到2天: 8积分
     * 连续签到3天: 10积分
     * 连续签到4天: 12积分
     * 连续签到5天: 15积分
     * 连续签到6天: 18积分
     * 连续签到7天及以上: 20积分
     */
    private static final int[] SIGN_IN_POINTS = {5, 8, 10, 12, 15, 18, 20};

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SignInVO signIn(Long userId) {
        LocalDate today = LocalDate.now();
        
        // 检查今日是否已签到
        SignIn todaySign = signInMapper.selectOne(
                new LambdaQueryWrapper<SignIn>()
                        .eq(SignIn::getUserId, userId)
                        .eq(SignIn::getSignDate, today)
        );
        if (todaySign != null) {
            throw new BusinessException("今日已签到");
        }

        // 查询昨日签到记录
        LocalDate yesterday = today.minusDays(1);
        SignIn yesterdaySign = signInMapper.selectOne(
                new LambdaQueryWrapper<SignIn>()
                        .eq(SignIn::getUserId, userId)
                        .eq(SignIn::getSignDate, yesterday)
        );

        // 计算连续签到天数
        int continuousDays = 1;
        if (yesterdaySign != null) {
            continuousDays = yesterdaySign.getContinuousDays() + 1;
        }

        // 计算积分
        int pointsIndex = Math.min(continuousDays - 1, SIGN_IN_POINTS.length - 1);
        int points = SIGN_IN_POINTS[pointsIndex];

        // 保存签到记录
        SignIn signIn = new SignIn();
        signIn.setUserId(userId);
        signIn.setSignDate(today);
        signIn.setContinuousDays(continuousDays);
        signIn.setPoints(points);
        signInMapper.insert(signIn);

        // 增加积分
        pointsService.addPoints(userId, points, PointsType.SIGN_IN.getCode(), signIn.getId(), "每日签到");

        log.info("签到成功, userId: {}, continuousDays: {}, points: {}", userId, continuousDays, points);

        SignInVO vo = new SignInVO();
        vo.setSignDate(today);
        vo.setContinuousDays(continuousDays);
        vo.setPoints(points);
        vo.setSignedToday(true);
        return vo;
    }

    @Override
    public SignInVO getSignInStatus(Long userId) {
        LocalDate today = LocalDate.now();
        SignIn todaySign = signInMapper.selectOne(
                new LambdaQueryWrapper<SignIn>()
                        .eq(SignIn::getUserId, userId)
                        .eq(SignIn::getSignDate, today)
        );

        SignInVO vo = new SignInVO();
        vo.setSignDate(today);
        if (todaySign != null) {
            vo.setContinuousDays(todaySign.getContinuousDays());
            vo.setPoints(todaySign.getPoints());
            vo.setSignedToday(true);
        } else {
            vo.setContinuousDays(getContinuousDays(userId));
            vo.setSignedToday(false);
        }
        return vo;
    }

    @Override
    public int getContinuousDays(Long userId) {
        // 查询昨日签到记录来确定连续天数
        LocalDate yesterday = LocalDate.now().minusDays(1);
        SignIn yesterdaySign = signInMapper.selectOne(
                new LambdaQueryWrapper<SignIn>()
                        .eq(SignIn::getUserId, userId)
                        .eq(SignIn::getSignDate, yesterday)
        );
        return yesterdaySign != null ? yesterdaySign.getContinuousDays() : 0;
    }
}
