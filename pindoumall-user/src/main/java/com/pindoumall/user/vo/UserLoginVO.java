package com.pindoumall.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录响应VO
 * 
 * @author PinDou Mall
 */
@Data
@Schema(description = "用户登录响应")
public class UserLoginVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "会员等级")
    private Integer level;

    @Schema(description = "豆币积分")
    private Integer points;

    @Schema(description = "访问Token")
    private String token;
}
