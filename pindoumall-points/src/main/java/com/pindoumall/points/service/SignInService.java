package com.pindoumall.points.service;

import com.pindoumall.points.vo.SignInVO;

/**
 * 签到服务接口
 *
 * @author PinDou Mall
 */
public interface SignInService {

    /**
     * 每日签到
     *
     * @param userId 用户ID
     * @return 签到结果
     */
    SignInVO signIn(Long userId);

    /**
     * 获取签到状态
     *
     * @param userId 用户ID
     * @return 签到状态
     */
    SignInVO getSignInStatus(Long userId);

    /**
     * 获取连续签到天数
     *
     * @param userId 用户ID
     * @return 连续签到天数
     */
    int getContinuousDays(Long userId);
}
