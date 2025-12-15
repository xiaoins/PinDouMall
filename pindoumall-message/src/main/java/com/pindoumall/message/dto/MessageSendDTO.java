package com.pindoumall.message.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 消息发送DTO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "消息发送请求")
public class MessageSendDTO {

    @Schema(description = "用户ID", required = true)
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "消息标题", required = true)
    @NotBlank(message = "消息标题不能为空")
    private String title;

    @Schema(description = "消息内容", required = true)
    @NotBlank(message = "消息内容不能为空")
    private String content;

    @Schema(description = "消息类型: 1-系统通知, 2-订单消息, 3-活动消息", required = true)
    @NotNull(message = "消息类型不能为空")
    private Integer type;
}
