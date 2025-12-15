package com.pindoumall.message.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 短信发送DTO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "短信发送请求")
public class SmsSendDTO {

    @Schema(description = "手机号", required = true)
    @NotBlank(message = "手机号不能为空")
    private String mobile;

    @Schema(description = "短信内容", required = true)
    @NotBlank(message = "短信内容不能为空")
    private String content;

    @Schema(description = "模板编码")
    private String templateCode;
}
