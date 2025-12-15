package com.pindoumall.message.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.message.dto.MessageSendDTO;
import com.pindoumall.message.service.MessageService;
import com.pindoumall.message.vo.MessageVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 消息控制器
 *
 * @author PinDou Mall
 */
@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
@Tag(name = "消息管理", description = "站内信相关接口")
public class MessageController {

    private final MessageService messageService;

    @PostMapping("/send")
    @Operation(summary = "发送消息", description = "发送站内信")
    public Result<Long> send(@Validated @RequestBody MessageSendDTO dto) {
        Long id = messageService.send(dto);
        return Result.success(id);
    }

    @GetMapping("/list/{userId}")
    @Operation(summary = "获取消息列表", description = "获取用户的所有消息")
    public Result<List<MessageVO>> listByUserId(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        List<MessageVO> list = messageService.listByUserId(userId);
        return Result.success(list);
    }

    @GetMapping("/unread/{userId}")
    @Operation(summary = "获取未读消息", description = "获取用户的未读消息")
    public Result<List<MessageVO>> listUnread(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        List<MessageVO> list = messageService.listUnread(userId);
        return Result.success(list);
    }

    @GetMapping("/unread/count/{userId}")
    @Operation(summary = "获取未读数量", description = "获取用户的未读消息数量")
    public Result<Integer> countUnread(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        int count = messageService.countUnread(userId);
        return Result.success(count);
    }

    @PutMapping("/read/{id}")
    @Operation(summary = "标记已读", description = "标记消息为已读")
    public Result<Boolean> markRead(
            @Parameter(description = "消息ID") @PathVariable Long id) {
        boolean success = messageService.markRead(id);
        return Result.success(success);
    }

    @PutMapping("/read/all/{userId}")
    @Operation(summary = "全部已读", description = "标记所有消息为已读")
    public Result<Integer> markAllRead(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        int count = messageService.markAllRead(userId);
        return Result.success(count);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除消息", description = "删除指定消息")
    public Result<Boolean> delete(
            @Parameter(description = "消息ID") @PathVariable Long id) {
        boolean success = messageService.delete(id);
        return Result.success(success);
    }
}
