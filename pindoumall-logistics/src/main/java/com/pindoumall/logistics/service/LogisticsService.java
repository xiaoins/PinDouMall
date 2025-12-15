package com.pindoumall.logistics.service;

import com.pindoumall.logistics.dto.LogisticsCreateDTO;
import com.pindoumall.logistics.vo.LogisticsVO;

/**
 * 物流服务接口
 *
 * @author PinDou Mall
 */
public interface LogisticsService {

    /**
     * 创建物流信息
     *
     * @param dto 物流创建请求
     * @return 物流ID
     */
    Long createLogistics(LogisticsCreateDTO dto);

    /**
     * 根据订单ID查询物流信息
     *
     * @param orderId 订单ID
     * @return 物流信息
     */
    LogisticsVO getByOrderId(Long orderId);

    /**
     * 根据物流单号查询物流信息
     *
     * @param logisticsNo 物流单号
     * @return 物流信息
     */
    LogisticsVO getByLogisticsNo(String logisticsNo);

    /**
     * 更新物流状态
     *
     * @param orderId 订单ID
     * @param status  状态
     * @return 是否更新成功
     */
    boolean updateStatus(Long orderId, Integer status);

    /**
     * 发货
     *
     * @param orderId 订单ID
     * @return 是否成功
     */
    boolean ship(Long orderId);

    /**
     * 签收
     *
     * @param orderId 订单ID
     * @return 是否成功
     */
    boolean sign(Long orderId);
}
