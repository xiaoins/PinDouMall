package com.pindoumall.message.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.pindoumall.message.dto.MessageSendDTO;
import com.pindoumall.message.entity.Message;
import com.pindoumall.message.enums.MessageType;
import com.pindoumall.message.mapper.MessageMapper;
import com.pindoumall.message.service.MessageService;
import com.pindoumall.message.vo.MessageVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 消息服务实现类
 *
 * @author PinDou Mall
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageMapper messageMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long send(MessageSendDTO dto) {
        Message message = new Message();
        BeanUtils.copyProperties(dto, message);
        message.setIsRead(false);
        messageMapper.insert(message);
        log.info("发送站内信成功, userId: {}, title: {}", dto.getUserId(), dto.getTitle());
        return message.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int batchSend(List<Long> userIds, String title, String content, Integer type) {
        int count = 0;
        for (Long userId : userIds) {
            Message message = new Message();
            message.setUserId(userId);
            message.setTitle(title);
            message.setContent(content);
            message.setType(type);
            message.setIsRead(false);
            messageMapper.insert(message);
            count++;
        }
        log.info("批量发送站内信成功, 数量: {}", count);
        return count;
    }

    @Override
    public List<MessageVO> listByUserId(Long userId) {
        List<Message> messages = messageMapper.selectList(
                new LambdaQueryWrapper<Message>()
                        .eq(Message::getUserId, userId)
                        .orderByDesc(Message::getCreateTime)
        );
        return messages.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<MessageVO> listUnread(Long userId) {
        List<Message> messages = messageMapper.selectList(
                new LambdaQueryWrapper<Message>()
                        .eq(Message::getUserId, userId)
                        .eq(Message::getIsRead, false)
                        .orderByDesc(Message::getCreateTime)
        );
        return messages.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public int countUnread(Long userId) {
        Long count = messageMapper.selectCount(
                new LambdaQueryWrapper<Message>()
                        .eq(Message::getUserId, userId)
                        .eq(Message::getIsRead, false)
        );
        return count.intValue();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean markRead(Long id) {
        Message message = messageMapper.selectById(id);
        if (message == null) {
            return false;
        }
        message.setIsRead(true);
        message.setReadTime(LocalDateTime.now());
        int rows = messageMapper.updateById(message);
        return rows > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int markAllRead(Long userId) {
        int count = messageMapper.update(null,
                new LambdaUpdateWrapper<Message>()
                        .eq(Message::getUserId, userId)
                        .eq(Message::getIsRead, false)
                        .set(Message::getIsRead, true)
                        .set(Message::getReadTime, LocalDateTime.now())
        );
        log.info("标记全部已读成功, userId: {}, count: {}", userId, count);
        return count;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Long id) {
        int rows = messageMapper.deleteById(id);
        return rows > 0;
    }

    private MessageVO convertToVO(Message message) {
        if (message == null) {
            return null;
        }
        MessageVO vo = new MessageVO();
        BeanUtils.copyProperties(message, vo);
        MessageType type = MessageType.fromCode(message.getType());
        if (type != null) {
            vo.setTypeDesc(type.getDesc());
        }
        return vo;
    }
}
