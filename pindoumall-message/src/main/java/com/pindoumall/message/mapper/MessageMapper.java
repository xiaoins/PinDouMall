package com.pindoumall.message.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.message.entity.Message;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息Mapper
 *
 * @author PinDou Mall
 */
@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}
