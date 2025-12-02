package com.pindoumall.product.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.product.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 商品Mapper接口
 *
 * @author PinDou Mall Team
 * @since 2024-12-03
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    /**
     * 扣减库存（使用乐观锁）
     *
     * @param productId 商品ID
     * @param quantity 扣减数量
     * @return 影响行数
     */
    @Update("UPDATE t_product SET stock = stock - #{quantity}, sales_count = sales_count + #{quantity} " +
            "WHERE product_id = #{productId} AND stock >= #{quantity}")
    int reduceStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);

    /**
     * 增加库存（订单取消时恢复）
     *
     * @param productId 商品ID
     * @param quantity 增加数量
     * @return 影响行数
     */
    @Update("UPDATE t_product SET stock = stock + #{quantity}, sales_count = sales_count - #{quantity} " +
            "WHERE product_id = #{productId}")
    int increaseStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);
}
