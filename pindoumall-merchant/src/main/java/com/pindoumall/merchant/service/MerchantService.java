package com.pindoumall.merchant.service;

import com.pindoumall.merchant.dto.MerchantApplyDTO;
import com.pindoumall.merchant.vo.MerchantVO;

import java.util.List;

/**
 * 商家服务接口
 *
 * @author PinDou Mall
 */
public interface MerchantService {

    /**
     * 商家入驻申请
     *
     * @param dto 申请信息
     * @return 商家ID
     */
    Long apply(MerchantApplyDTO dto);

    /**
     * 根据ID查询商家信息
     *
     * @param id 商家ID
     * @return 商家信息
     */
    MerchantVO getById(Long id);

    /**
     * 查询所有商家列表
     *
     * @return 商家列表
     */
    List<MerchantVO> listAll();

    /**
     * 根据状态查询商家列表
     *
     * @param status 状态
     * @return 商家列表
     */
    List<MerchantVO> listByStatus(Integer status);

    /**
     * 审核通过
     *
     * @param id 商家ID
     * @return 是否成功
     */
    boolean approve(Long id);

    /**
     * 审核拒绝
     *
     * @param id 商家ID
     * @return 是否成功
     */
    boolean reject(Long id);

    /**
     * 冻结商家
     *
     * @param id 商家ID
     * @return 是否成功
     */
    boolean freeze(Long id);

    /**
     * 解冻商家
     *
     * @param id 商家ID
     * @return 是否成功
     */
    boolean unfreeze(Long id);
}
