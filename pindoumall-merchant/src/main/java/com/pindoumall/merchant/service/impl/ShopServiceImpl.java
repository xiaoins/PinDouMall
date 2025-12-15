package com.pindoumall.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.merchant.dto.ShopCreateDTO;
import com.pindoumall.merchant.entity.Merchant;
import com.pindoumall.merchant.entity.Shop;
import com.pindoumall.merchant.enums.MerchantStatus;
import com.pindoumall.merchant.enums.ShopStatus;
import com.pindoumall.merchant.mapper.MerchantMapper;
import com.pindoumall.merchant.mapper.ShopMapper;
import com.pindoumall.merchant.service.ShopService;
import com.pindoumall.merchant.vo.ShopVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 店铺服务实现类
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ShopServiceImpl implements ShopService {

    private final ShopMapper shopMapper;
    private final MerchantMapper merchantMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(ShopCreateDTO dto) {
        // 验证商家是否存在且已审核通过
        Merchant merchant = merchantMapper.selectById(dto.getMerchantId());
        if (merchant == null) {
            throw new BusinessException("商家不存在");
        }
        if (!MerchantStatus.APPROVED.getCode().equals(merchant.getStatus())) {
            throw new BusinessException("商家未审核通过，无法创建店铺");
        }

        Shop shop = new Shop();
        BeanUtils.copyProperties(dto, shop);
        shop.setStatus(ShopStatus.OPEN.getCode());

        shopMapper.insert(shop);
        log.info("创建店铺成功, shopName: {}, merchantId: {}", dto.getShopName(), dto.getMerchantId());
        return shop.getId();
    }

    @Override
    public ShopVO getById(Long id) {
        Shop shop = shopMapper.selectById(id);
        return convertToVO(shop);
    }

    @Override
    public List<ShopVO> listByMerchantId(Long merchantId) {
        List<Shop> shops = shopMapper.selectList(
                new LambdaQueryWrapper<Shop>()
                        .eq(Shop::getMerchantId, merchantId)
        );
        return shops.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(Long id, ShopCreateDTO dto) {
        Shop shop = getShopById(id);
        shop.setShopName(dto.getShopName());
        shop.setShopLogo(dto.getShopLogo());
        shop.setDescription(dto.getDescription());
        int rows = shopMapper.updateById(shop);
        log.info("更新店铺信息成功, shopId: {}", id);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean open(Long id) {
        Shop shop = getShopById(id);
        if (ShopStatus.OPEN.getCode().equals(shop.getStatus())) {
            throw new BusinessException("店铺已是营业状态");
        }
        shop.setStatus(ShopStatus.OPEN.getCode());
        int rows = shopMapper.updateById(shop);
        log.info("店铺开店成功, shopId: {}", id);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean close(Long id) {
        Shop shop = getShopById(id);
        if (ShopStatus.CLOSED.getCode().equals(shop.getStatus())) {
            throw new BusinessException("店铺已是关闭状态");
        }
        shop.setStatus(ShopStatus.CLOSED.getCode());
        int rows = shopMapper.updateById(shop);
        log.info("店铺关闭成功, shopId: {}", id);
        return rows > 0;
    }

    private Shop getShopById(Long id) {
        Shop shop = shopMapper.selectById(id);
        if (shop == null) {
            throw new BusinessException("店铺不存在");
        }
        return shop;
    }

    private ShopVO convertToVO(Shop shop) {
        if (shop == null) {
            return null;
        }
        ShopVO vo = new ShopVO();
        BeanUtils.copyProperties(shop, vo);
        ShopStatus status = ShopStatus.fromCode(shop.getStatus());
        if (status != null) {
            vo.setStatusDesc(status.getDesc());
        }
        return vo;
    }
}
