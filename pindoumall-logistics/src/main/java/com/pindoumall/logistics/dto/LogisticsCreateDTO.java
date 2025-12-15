package com.pindoumall.logistics.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 物流创建DTO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "物流创建请求")
public class LogisticsCreateDTO {

    @Schema(description = "订单ID", required = true)
    @NotNull(message = "订单ID不能为空")
    private Long orderId;

    @Schema(description = "物流公司", required = true)
    @NotBlank(message = "物流公司不能为空")
    private String logisticsCompany;

    @Schema(description = "物流单号", required = true)
    @NotBlank(message = "物流单号不能为空")
    private String logisticsNo;

    @Schema(description = "发件人姓名")
    private String senderName;

    @Schema(description = "发件人电话")
    private String senderPhone;

    @Schema(description = "收件人姓名", required = true)
    @NotBlank(message = "收件人姓名不能为空")
    private String receiverName;

    @Schema(description = "收件人电话", required = true)
    @NotBlank(message = "收件人电话不能为空")
    private String receiverPhone;

    @Schema(description = "收件人地址", required = true)
    @NotBlank(message = "收件人地址不能为空")
    private String receiverAddress;
}
