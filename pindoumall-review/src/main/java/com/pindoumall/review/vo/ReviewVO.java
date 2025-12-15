package com.pindoumall.review.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Schema(description = "评价响应")
public class ReviewVO {

    private Long id;
    private Long orderId;
    private Long productId;
    private Long userId;
    private Integer rating;
    private String content;
    private String images;
    private Boolean isAnonymous;
    private String replyContent;
    private LocalDateTime replyTime;
    private LocalDateTime createTime;
}
