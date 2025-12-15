package com.pindoumall.logistics.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 物流信息VO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "物流信息响应")
public class LogisticsVO {

    @Schema(description = "物流ID")
    private Long id;

    @Schema(description = "订单ID")
    private Long orderId;

    @Schema(description = "物流公司")
    private String logisticsCompany;

    @Schema(description = "物流单号")
    private String logisticsNo;

    @Schema(description = "发件人姓名")
    private String senderName;

    @Schema(description = "发件人电话")
    private String senderPhone;

    @Schema(description = "收件人姓名")
    private String receiverName;

    @Schema(description = "收件人电话")
    private String receiverPhone;

    @Schema(description = "收件人地址")
    private String receiverAddress;

    @Schema(description = "状态: 0-待发货, 1-已发货, 2-运输中, 3-派送中, 4-已签收")
    private Integer status;

    @Schema(description = "状态描述")
    private String statusDesc;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
