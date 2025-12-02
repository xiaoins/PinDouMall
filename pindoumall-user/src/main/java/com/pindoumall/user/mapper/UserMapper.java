package com.pindoumall.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.user.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper
 * 
 * @author PinDou Mall
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
