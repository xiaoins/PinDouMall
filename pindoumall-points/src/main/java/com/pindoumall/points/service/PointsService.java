package com.pindoumall.points.service;

import com.pindoumall.points.vo.PointsAccountVO;
import com.pindoumall.points.vo.PointsRecordVO;

import java.util.List;

/**
 * 积分服务接口
 *
 * @author PinDou Mall
 */
public interface PointsService {

    /**
     * 获取用户积分账户
     *
     * @param userId 用户ID
     * @return 积分账户信息
     */
    PointsAccountVO getAccount(Long userId);

    /**
     * 初始化积分账户
     *
     * @param userId 用户ID
     * @return 是否成功
     */
    boolean initAccount(Long userId);

    /**
     * 增加积分
     *
     * @param userId      用户ID
     * @param points      积分数量
     * @param type        类型
     * @param relationId  关联业务ID
     * @param description 说明
     * @return 是否成功
     */
    boolean addPoints(Long userId, Integer points, Integer type, Long relationId, String description);

    /**
     * 扣减积分
     *
     * @param userId      用户ID
     * @param points      积分数量
     * @param type        类型
     * @param relationId  关联业务ID
     * @param description 说明
     * @return 是否成功
     */
    boolean deductPoints(Long userId, Integer points, Integer type, Long relationId, String description);

    /**
     * 冻结积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @return 是否成功
     */
    boolean freezePoints(Long userId, Integer points);

    /**
     * 解冻积分
     *
     * @param userId 用户ID
     * @param points 积分数量
     * @return 是否成功
     */
    boolean unfreezePoints(Long userId, Integer points);

    /**
     * 获取积分流水
     *
     * @param userId 用户ID
     * @return 流水列表
     */
    List<PointsRecordVO> listRecords(Long userId);

    /**
     * 购物获得积分
     *
     * @param userId  用户ID
     * @param orderId 订单ID
     * @param amount  消费金额（分）
     * @return 获得的积分
     */
    int earnByOrder(Long userId, Long orderId, Long amount);
}
