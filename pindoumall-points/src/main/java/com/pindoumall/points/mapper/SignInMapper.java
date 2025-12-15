package com.pindoumall.points.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.points.entity.SignIn;
import org.apache.ibatis.annotations.Mapper;

/**
 * 签到记录Mapper
 *
 * @author PinDou Mall
 */
@Mapper
public interface SignInMapper extends BaseMapper<SignIn> {
}
