package com.pindoumall.product.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.product.entity.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品分类Mapper接口
 *
 * @author PinDou Mall Team
 * @since 2024-12-03
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
}
