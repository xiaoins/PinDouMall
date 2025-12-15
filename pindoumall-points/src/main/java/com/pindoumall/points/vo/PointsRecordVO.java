package com.pindoumall.points.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 积分流水VO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "积分流水响应")
public class PointsRecordVO {

    @Schema(description = "流水ID")
    private Long id;

    @Schema(description = "积分变动")
    private Integer points;

    @Schema(description = "操作后余额")
    private Integer balance;

    @Schema(description = "类型")
    private Integer type;

    @Schema(description = "类型描述")
    private String typeDesc;

    @Schema(description = "说明")
    private String description;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
