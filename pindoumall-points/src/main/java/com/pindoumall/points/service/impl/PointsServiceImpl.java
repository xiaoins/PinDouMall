package com.pindoumall.points.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.points.entity.PointsAccount;
import com.pindoumall.points.entity.PointsRecord;
import com.pindoumall.points.enums.PointsType;
import com.pindoumall.points.mapper.PointsAccountMapper;
import com.pindoumall.points.mapper.PointsRecordMapper;
import com.pindoumall.points.service.PointsService;
import com.pindoumall.points.vo.PointsAccountVO;
import com.pindoumall.points.vo.PointsRecordVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 积分服务实现类
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PointsServiceImpl implements PointsService {

    private final PointsAccountMapper pointsAccountMapper;
    private final PointsRecordMapper pointsRecordMapper;

    @Override
    public PointsAccountVO getAccount(Long userId) {
        PointsAccount account = getOrCreateAccount(userId);
        PointsAccountVO vo = new PointsAccountVO();
        BeanUtils.copyProperties(account, vo);
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean initAccount(Long userId) {
        PointsAccount existing = pointsAccountMapper.selectOne(
                new LambdaQueryWrapper<PointsAccount>()
                        .eq(PointsAccount::getUserId, userId)
        );
        if (existing != null) {
            return true;
        }
        PointsAccount account = new PointsAccount();
        account.setUserId(userId);
        account.setTotalPoints(0);
        account.setAvailablePoints(0);
        account.setFrozenPoints(0);
        account.setLevel(1);
        pointsAccountMapper.insert(account);
        log.info("初始化积分账户成功, userId: {}", userId);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addPoints(Long userId, Integer points, Integer type, Long relationId, String description) {
        if (points <= 0) {
            throw new BusinessException("积分数量必须大于0");
        }
        PointsAccount account = getOrCreateAccount(userId);
        account.setTotalPoints(account.getTotalPoints() + points);
        account.setAvailablePoints(account.getAvailablePoints() + points);
        pointsAccountMapper.updateById(account);

        // 记录流水
        PointsRecord record = new PointsRecord();
        record.setUserId(userId);
        record.setPoints(points);
        record.setBalance(account.getAvailablePoints());
        record.setType(type);
        record.setRelationId(relationId);
        record.setDescription(description);
        pointsRecordMapper.insert(record);

        log.info("增加积分成功, userId: {}, points: {}, type: {}", userId, points, type);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deductPoints(Long userId, Integer points, Integer type, Long relationId, String description) {
        if (points <= 0) {
            throw new BusinessException("积分数量必须大于0");
        }
        PointsAccount account = getOrCreateAccount(userId);
        if (account.getAvailablePoints() < points) {
            throw new BusinessException("可用积分不足");
        }
        account.setAvailablePoints(account.getAvailablePoints() - points);
        pointsAccountMapper.updateById(account);

        // 记录流水
        PointsRecord record = new PointsRecord();
        record.setUserId(userId);
        record.setPoints(-points);
        record.setBalance(account.getAvailablePoints());
        record.setType(type);
        record.setRelationId(relationId);
        record.setDescription(description);
        pointsRecordMapper.insert(record);

        log.info("扣减积分成功, userId: {}, points: {}, type: {}", userId, points, type);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean freezePoints(Long userId, Integer points) {
        if (points <= 0) {
            throw new BusinessException("积分数量必须大于0");
        }
        PointsAccount account = getOrCreateAccount(userId);
        if (account.getAvailablePoints() < points) {
            throw new BusinessException("可用积分不足");
        }
        account.setAvailablePoints(account.getAvailablePoints() - points);
        account.setFrozenPoints(account.getFrozenPoints() + points);
        pointsAccountMapper.updateById(account);
        log.info("冻结积分成功, userId: {}, points: {}", userId, points);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean unfreezePoints(Long userId, Integer points) {
        if (points <= 0) {
            throw new BusinessException("积分数量必须大于0");
        }
        PointsAccount account = getOrCreateAccount(userId);
        if (account.getFrozenPoints() < points) {
            throw new BusinessException("冻结积分不足");
        }
        account.setFrozenPoints(account.getFrozenPoints() - points);
        account.setAvailablePoints(account.getAvailablePoints() + points);
        pointsAccountMapper.updateById(account);
        log.info("解冻积分成功, userId: {}, points: {}", userId, points);
        return true;
    }

    @Override
    public List<PointsRecordVO> listRecords(Long userId) {
        List<PointsRecord> records = pointsRecordMapper.selectList(
                new LambdaQueryWrapper<PointsRecord>()
                        .eq(PointsRecord::getUserId, userId)
                        .orderByDesc(PointsRecord::getCreateTime)
        );
        return records.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int earnByOrder(Long userId, Long orderId, Long amount) {
        // 消费金额的1%转换为积分，1元=1积分
        int points = (int) (amount / 100);
        if (points > 0) {
            addPoints(userId, points, PointsType.SHOPPING.getCode(), orderId, "购物获得积分");
        }
        return points;
    }

    private PointsAccount getOrCreateAccount(Long userId) {
        PointsAccount account = pointsAccountMapper.selectOne(
                new LambdaQueryWrapper<PointsAccount>()
                        .eq(PointsAccount::getUserId, userId)
        );
        if (account == null) {
            account = new PointsAccount();
            account.setUserId(userId);
            account.setTotalPoints(0);
            account.setAvailablePoints(0);
            account.setFrozenPoints(0);
            account.setLevel(1);
            pointsAccountMapper.insert(account);
        }
        return account;
    }

    private PointsRecordVO convertToVO(PointsRecord record) {
        PointsRecordVO vo = new PointsRecordVO();
        BeanUtils.copyProperties(record, vo);
        PointsType type = PointsType.fromCode(record.getType());
        if (type != null) {
            vo.setTypeDesc(type.getDesc());
        }
        return vo;
    }
}
