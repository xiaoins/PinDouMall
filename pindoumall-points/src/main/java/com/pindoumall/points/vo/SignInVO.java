package com.pindoumall.points.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

/**
 * 签到结果VO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "签到结果响应")
public class SignInVO {

    @Schema(description = "签到日期")
    private LocalDate signDate;

    @Schema(description = "连续签到天数")
    private Integer continuousDays;

    @Schema(description = "获得积分")
    private Integer points;

    @Schema(description = "今日是否已签到")
    private Boolean signedToday;
}
