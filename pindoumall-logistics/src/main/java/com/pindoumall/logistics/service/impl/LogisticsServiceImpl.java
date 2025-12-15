package com.pindoumall.logistics.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.logistics.dto.LogisticsCreateDTO;
import com.pindoumall.logistics.entity.Logistics;
import com.pindoumall.logistics.enums.LogisticsStatus;
import com.pindoumall.logistics.mapper.LogisticsMapper;
import com.pindoumall.logistics.service.LogisticsService;
import com.pindoumall.logistics.vo.LogisticsVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 物流服务实现类
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LogisticsServiceImpl implements LogisticsService {

    private final LogisticsMapper logisticsMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createLogistics(LogisticsCreateDTO dto) {
        // 检查订单是否已有物流信息
        Logistics existing = logisticsMapper.selectOne(
                new LambdaQueryWrapper<Logistics>()
                        .eq(Logistics::getOrderId, dto.getOrderId())
        );
        if (existing != null) {
            throw new BusinessException("该订单已存在物流信息");
        }

        Logistics logistics = new Logistics();
        BeanUtils.copyProperties(dto, logistics);
        logistics.setStatus(LogisticsStatus.PENDING.getCode());

        logisticsMapper.insert(logistics);
        log.info("创建物流信息成功, orderId: {}, logisticsNo: {}", dto.getOrderId(), dto.getLogisticsNo());
        return logistics.getId();
    }

    @Override
    public LogisticsVO getByOrderId(Long orderId) {
        Logistics logistics = logisticsMapper.selectOne(
                new LambdaQueryWrapper<Logistics>()
                        .eq(Logistics::getOrderId, orderId)
        );
        return convertToVO(logistics);
    }

    @Override
    public LogisticsVO getByLogisticsNo(String logisticsNo) {
        Logistics logistics = logisticsMapper.selectOne(
                new LambdaQueryWrapper<Logistics>()
                        .eq(Logistics::getLogisticsNo, logisticsNo)
        );
        return convertToVO(logistics);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(Long orderId, Integer status) {
        Logistics logistics = getLogisticsByOrderId(orderId);
        logistics.setStatus(status);
        int rows = logisticsMapper.updateById(logistics);
        log.info("更新物流状态, orderId: {}, status: {}", orderId, status);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean ship(Long orderId) {
        Logistics logistics = getLogisticsByOrderId(orderId);
        if (!LogisticsStatus.PENDING.getCode().equals(logistics.getStatus())) {
            throw new BusinessException("当前状态不允许发货");
        }
        logistics.setStatus(LogisticsStatus.SHIPPED.getCode());
        int rows = logisticsMapper.updateById(logistics);
        log.info("物流发货成功, orderId: {}", orderId);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean sign(Long orderId) {
        Logistics logistics = getLogisticsByOrderId(orderId);
        if (LogisticsStatus.SIGNED.getCode().equals(logistics.getStatus())) {
            throw new BusinessException("物流已签收，请勿重复操作");
        }
        logistics.setStatus(LogisticsStatus.SIGNED.getCode());
        int rows = logisticsMapper.updateById(logistics);
        log.info("物流签收成功, orderId: {}", orderId);
        return rows > 0;
    }

    private Logistics getLogisticsByOrderId(Long orderId) {
        Logistics logistics = logisticsMapper.selectOne(
                new LambdaQueryWrapper<Logistics>()
                        .eq(Logistics::getOrderId, orderId)
        );
        if (logistics == null) {
            throw new BusinessException("物流信息不存在");
        }
        return logistics;
    }

    private LogisticsVO convertToVO(Logistics logistics) {
        if (logistics == null) {
            return null;
        }
        LogisticsVO vo = new LogisticsVO();
        BeanUtils.copyProperties(logistics, vo);
        LogisticsStatus status = LogisticsStatus.fromCode(logistics.getStatus());
        if (status != null) {
            vo.setStatusDesc(status.getDesc());
        }
        return vo;
    }
}
