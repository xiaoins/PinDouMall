package com.pindoumall.merchant.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 商家信息VO
 *
 * @author PinDou Mall
 */
@Data
@Schema(description = "商家信息响应")
public class MerchantVO {

    @Schema(description = "商家ID")
    private Long id;

    @Schema(description = "商家名称")
    private String merchantName;

    @Schema(description = "联系人姓名")
    private String contactName;

    @Schema(description = "联系人电话")
    private String contactPhone;

    @Schema(description = "营业执照号")
    private String businessLicense;

    @Schema(description = "状态: 0-待审核, 1-审核通过, 2-审核拒绝, 3-已冻结")
    private Integer status;

    @Schema(description = "状态描述")
    private String statusDesc;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
