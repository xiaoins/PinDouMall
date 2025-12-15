package com.pindoumall.review.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.review.dto.ReviewCreateDTO;
import com.pindoumall.review.service.ReviewService;
import com.pindoumall.review.vo.ReviewVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/review")
@RequiredArgsConstructor
@Tag(name = "评价管理", description = "商品评价相关接口")
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    @Operation(summary = "创建评价")
    public Result<Long> create(@Validated @RequestBody ReviewCreateDTO dto) {
        return Result.success(reviewService.create(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询评价")
    public Result<ReviewVO> getById(@PathVariable Long id) {
        return Result.success(reviewService.getById(id));
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "商品评价列表")
    public Result<List<ReviewVO>> listByProductId(@PathVariable Long productId) {
        return Result.success(reviewService.listByProductId(productId));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "用户评价列表")
    public Result<List<ReviewVO>> listByUserId(@PathVariable Long userId) {
        return Result.success(reviewService.listByUserId(userId));
    }

    @PostMapping("/reply/{id}")
    @Operation(summary = "商家回复")
    public Result<Boolean> reply(@PathVariable Long id, @RequestParam String content) {
        return Result.success(reviewService.reply(id, content));
    }

    @GetMapping("/rating/{productId}")
    @Operation(summary = "商品平均评分")
    public Result<Double> getAverageRating(@PathVariable Long productId) {
        return Result.success(reviewService.getAverageRating(productId));
    }
}
