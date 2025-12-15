package com.pindoumall.search.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.search.service.SearchService;
import com.pindoumall.search.vo.HotSearchVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
@Tag(name = "搜索管理", description = "搜索相关接口")
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/hot")
    @Operation(summary = "热搜词列表")
    public Result<List<HotSearchVO>> getHotSearchList(
            @RequestParam(defaultValue = "10") int limit) {
        return Result.success(searchService.getHotSearchList(limit));
    }

    @GetMapping("/history/{userId}")
    @Operation(summary = "搜索历史")
    public Result<List<String>> getSearchHistory(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "10") int limit) {
        return Result.success(searchService.getSearchHistory(userId, limit));
    }

    @DeleteMapping("/history/{userId}")
    @Operation(summary = "清空搜索历史")
    public Result<Boolean> clearSearchHistory(@PathVariable Long userId) {
        searchService.clearSearchHistory(userId);
        return Result.success(true);
    }

    @PostMapping("/record")
    @Operation(summary = "记录搜索")
    public Result<Boolean> recordSearch(
            @RequestParam(required = false) Long userId,
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") Integer resultCount) {
        searchService.recordSearch(userId, keyword, resultCount);
        return Result.success(true);
    }
}
