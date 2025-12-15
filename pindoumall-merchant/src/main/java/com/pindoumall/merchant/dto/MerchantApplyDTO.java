package com.pindoumall.merchant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 商家入驻申请DTO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "商家入驻申请")
public class MerchantApplyDTO {

    @Schema(description = "商家名称", required = true)
    @NotBlank(message = "商家名称不能为空")
    private String merchantName;

    @Schema(description = "联系人姓名", required = true)
    @NotBlank(message = "联系人姓名不能为空")
    private String contactName;

    @Schema(description = "联系人电话", required = true)
    @NotBlank(message = "联系人电话不能为空")
    private String contactPhone;

    @Schema(description = "营业执照号", required = true)
    @NotBlank(message = "营业执照号不能为空")
    private String businessLicense;
}
