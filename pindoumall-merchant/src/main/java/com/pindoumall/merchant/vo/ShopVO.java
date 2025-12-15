package com.pindoumall.merchant.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 店铺信息VO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "店铺信息响应")
public class ShopVO {

    @Schema(description = "店铺ID")
    private Long id;

    @Schema(description = "商家ID")
    private Long merchantId;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "店铺Logo")
    private String shopLogo;

    @Schema(description = "店铺描述")
    private String description;

    @Schema(description = "状态: 0-关闭, 1-营业中")
    private Integer status;

    @Schema(description = "状态描述")
    private String statusDesc;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
