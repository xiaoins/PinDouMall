package com.pindoumall.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.merchant.dto.MerchantApplyDTO;
import com.pindoumall.merchant.entity.Merchant;
import com.pindoumall.merchant.enums.MerchantStatus;
import com.pindoumall.merchant.mapper.MerchantMapper;
import com.pindoumall.merchant.service.MerchantService;
import com.pindoumall.merchant.vo.MerchantVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商家服务实现类
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {

    private final MerchantMapper merchantMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long apply(MerchantApplyDTO dto) {
        // 检查营业执照是否已注册
        Merchant existing = merchantMapper.selectOne(
                new LambdaQueryWrapper<Merchant>()
                        .eq(Merchant::getBusinessLicense, dto.getBusinessLicense())
        );
        if (existing != null) {
            throw new BusinessException("该营业执照已注册");
        }

        Merchant merchant = new Merchant();
        BeanUtils.copyProperties(dto, merchant);
        merchant.setStatus(MerchantStatus.PENDING.getCode());

        merchantMapper.insert(merchant);
        log.info("商家入驻申请成功, merchantName: {}", dto.getMerchantName());
        return merchant.getId();
    }

    @Override
    public MerchantVO getById(Long id) {
        Merchant merchant = merchantMapper.selectById(id);
        return convertToVO(merchant);
    }

    @Override
    public List<MerchantVO> listAll() {
        List<Merchant> merchants = merchantMapper.selectList(null);
        return merchants.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<MerchantVO> listByStatus(Integer status) {
        List<Merchant> merchants = merchantMapper.selectList(
                new LambdaQueryWrapper<Merchant>()
                        .eq(Merchant::getStatus, status)
        );
        return merchants.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean approve(Long id) {
        Merchant merchant = getMerchantById(id);
        if (!MerchantStatus.PENDING.getCode().equals(merchant.getStatus())) {
            throw new BusinessException("当前状态不允许审核");
        }
        merchant.setStatus(MerchantStatus.APPROVED.getCode());
        int rows = merchantMapper.updateById(merchant);
        log.info("商家审核通过, merchantId: {}", id);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean reject(Long id) {
        Merchant merchant = getMerchantById(id);
        if (!MerchantStatus.PENDING.getCode().equals(merchant.getStatus())) {
            throw new BusinessException("当前状态不允许审核");
        }
        merchant.setStatus(MerchantStatus.REJECTED.getCode());
        int rows = merchantMapper.updateById(merchant);
        log.info("商家审核拒绝, merchantId: {}", id);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean freeze(Long id) {
        Merchant merchant = getMerchantById(id);
        if (!MerchantStatus.APPROVED.getCode().equals(merchant.getStatus())) {
            throw new BusinessException("只有审核通过的商家才能冻结");
        }
        merchant.setStatus(MerchantStatus.FROZEN.getCode());
        int rows = merchantMapper.updateById(merchant);
        log.info("商家已冻结, merchantId: {}", id);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean unfreeze(Long id) {
        Merchant merchant = getMerchantById(id);
        if (!MerchantStatus.FROZEN.getCode().equals(merchant.getStatus())) {
            throw new BusinessException("只有已冻结的商家才能解冻");
        }
        merchant.setStatus(MerchantStatus.APPROVED.getCode());
        int rows = merchantMapper.updateById(merchant);
        log.info("商家已解冻, merchantId: {}", id);
        return rows > 0;
    }

    private Merchant getMerchantById(Long id) {
        Merchant merchant = merchantMapper.selectById(id);
        if (merchant == null) {
            throw new BusinessException("商家不存在");
        }
        return merchant;
    }

    private MerchantVO convertToVO(Merchant merchant) {
        if (merchant == null) {
            return null;
        }
        MerchantVO vo = new MerchantVO();
        BeanUtils.copyProperties(merchant, vo);
        MerchantStatus status = MerchantStatus.fromCode(merchant.getStatus());
        if (status != null) {
            vo.setStatusDesc(status.getDesc());
        }
        return vo;
    }
}
