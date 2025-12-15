package com.pindoumall.merchant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 店铺创建DTO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "店铺创建请求")
public class ShopCreateDTO {

    @Schema(description = "商家ID", required = true)
    @NotNull(message = "商家ID不能为空")
    private Long merchantId;

    @Schema(description = "店铺名称", required = true)
    @NotBlank(message = "店铺名称不能为空")
    private String shopName;

    @Schema(description = "店铺Logo")
    private String shopLogo;

    @Schema(description = "店铺描述")
    private String description;
}
