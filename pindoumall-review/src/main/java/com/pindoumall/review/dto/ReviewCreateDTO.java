package com.pindoumall.review.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.*;

@Data
@Schema(description = "评价创建请求")
public class ReviewCreateDTO {

    @NotNull(message = "订单ID不能为空")
    @Schema(description = "订单ID")
    private Long orderId;

    @NotNull(message = "商品ID不能为空")
    @Schema(description = "商品ID")
    private Long productId;

    @NotNull(message = "用户ID不能为空")
    @Schema(description = "用户ID")
    private Long userId;

    @NotNull(message = "评分不能为空")
    @Min(1) @Max(5)
    @Schema(description = "评分1-5")
    private Integer rating;

    @NotBlank(message = "评价内容不能为空")
    @Schema(description = "评价内容")
    private String content;

    @Schema(description = "图片列表JSON")
    private String images;

    @Schema(description = "是否匿名")
    private Boolean isAnonymous = false;
}
