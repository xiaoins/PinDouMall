package com.pindoumall.payment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.payment.entity.Payment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 支付记录Mapper接口
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Mapper
public interface PaymentMapper extends BaseMapper<Payment> {
    
    // 继承BaseMapper，已经包含了常用的CRUD方法：
    // - insert: 插入一条记录
    // - deleteById: 根据ID删除
    // - updateById: 根据ID更新
    // - selectById: 根据ID查询
    // - selectOne: 查询一条记录
    // - selectList: 查询列表
    // - selectPage: 分页查询
    // 等等...
    
    // 如果需要自定义SQL，可以在这里添加方法
    // 并在 resources/mapper/PaymentMapper.xml 中编写对应的SQL语句
}
