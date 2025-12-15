package com.pindoumall.points.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 积分账户VO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "积分账户响应")
public class PointsAccountVO {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "累计积分")
    private Integer totalPoints;

    @Schema(description = "可用积分")
    private Integer availablePoints;

    @Schema(description = "冻结积分")
    private Integer frozenPoints;

    @Schema(description = "会员等级")
    private Integer level;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
