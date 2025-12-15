package com.pindoumall.search.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "热搜词响应")
public class HotSearchVO {
    @Schema(description = "关键词")
    private String keyword;
    @Schema(description = "搜索次数")
    private Integer searchCount;
}
