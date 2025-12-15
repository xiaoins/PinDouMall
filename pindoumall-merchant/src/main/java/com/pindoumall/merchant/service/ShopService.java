package com.pindoumall.merchant.service;

import com.pindoumall.merchant.dto.ShopCreateDTO;
import com.pindoumall.merchant.vo.ShopVO;

import java.util.List;

/**
 * 店铺服务接口
 *
 * @author PinDou Mall
 */
public interface ShopService {

    /**
     * 创建店铺
     *
     * @param dto 店铺信息
     * @return 店铺ID
     */
    Long create(ShopCreateDTO dto);

    /**
     * 根据ID查询店铺
     *
     * @param id 店铺ID
     * @return 店铺信息
     */
    ShopVO getById(Long id);

    /**
     * 根据商家ID查询店铺列表
     *
     * @param merchantId 商家ID
     * @return 店铺列表
     */
    List<ShopVO> listByMerchantId(Long merchantId);

    /**
     * 更新店铺信息
     *
     * @param id   店铺ID
     * @param dto  店铺信息
     * @return 是否成功
     */
    boolean update(Long id, ShopCreateDTO dto);

    /**
     * 开店
     *
     * @param id 店铺ID
     * @return 是否成功
     */
    boolean open(Long id);

    /**
     * 关店
     *
     * @param id 店铺ID
     * @return 是否成功
     */
    boolean close(Long id);
}
