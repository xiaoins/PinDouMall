package com.pindoumall.message.service;

import com.pindoumall.message.dto.MessageSendDTO;
import com.pindoumall.message.vo.MessageVO;

import java.util.List;

/**
 * 消息服务接口
 *
 * @author PinDou Mall
 */
public interface MessageService {

    /**
     * 发送站内信
     *
     * @param dto 消息信息
     * @return 消息ID
     */
    Long send(MessageSendDTO dto);

    /**
     * 批量发送站内信
     *
     * @param userIds 用户ID列表
     * @param title   标题
     * @param content 内容
     * @param type    类型
     * @return 发送数量
     */
    int batchSend(List<Long> userIds, String title, String content, Integer type);

    /**
     * 获取用户消息列表
     *
     * @param userId 用户ID
     * @return 消息列表
     */
    List<MessageVO> listByUserId(Long userId);

    /**
     * 获取用户未读消息列表
     *
     * @param userId 用户ID
     * @return 消息列表
     */
    List<MessageVO> listUnread(Long userId);

    /**
     * 获取未读消息数量
     *
     * @param userId 用户ID
     * @return 未读数量
     */
    int countUnread(Long userId);

    /**
     * 标记消息已读
     *
     * @param id 消息ID
     * @return 是否成功
     */
    boolean markRead(Long id);

    /**
     * 标记所有消息已读
     *
     * @param userId 用户ID
     * @return 标记数量
     */
    int markAllRead(Long userId);

    /**
     * 删除消息
     *
     * @param id 消息ID
     * @return 是否成功
     */
    boolean delete(Long id);
}
