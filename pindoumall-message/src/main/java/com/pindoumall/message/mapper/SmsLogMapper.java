package com.pindoumall.message.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pindoumall.message.entity.SmsLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 短信日志Mapper
 *
 * @author PinDou Mall
 */
@Mapper
public interface SmsLogMapper extends BaseMapper<SmsLog> {
}
