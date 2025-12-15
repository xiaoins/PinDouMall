package com.pindoumall.merchant.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.merchant.dto.ShopCreateDTO;
import com.pindoumall.merchant.service.ShopService;
import com.pindoumall.merchant.vo.ShopVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 店铺控制器
 *
 * @author PinDou Mall
 */
@RestController
@RequestMapping("/shop")
@RequiredArgsConstructor
@Tag(name = "店铺管理", description = "店铺相关接口")
public class ShopController {

    private final ShopService shopService;

    @PostMapping
    @Operation(summary = "创建店铺", description = "创建新店铺")
    public Result<Long> create(@Validated @RequestBody ShopCreateDTO dto) {
        Long id = shopService.create(dto);
        return Result.success(id);
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询店铺", description = "根据ID查询店铺信息")
    public Result<ShopVO> getById(
            @Parameter(description = "店铺ID") @PathVariable Long id) {
        ShopVO vo = shopService.getById(id);
        return Result.success(vo);
    }

    @GetMapping("/merchant/{merchantId}")
    @Operation(summary = "查询商家店铺", description = "根据商家ID查询店铺列表")
    public Result<List<ShopVO>> listByMerchantId(
            @Parameter(description = "商家ID") @PathVariable Long merchantId) {
        List<ShopVO> list = shopService.listByMerchantId(merchantId);
        return Result.success(list);
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新店铺", description = "更新店铺信息")
    public Result<Boolean> update(
            @Parameter(description = "店铺ID") @PathVariable Long id,
            @Validated @RequestBody ShopCreateDTO dto) {
        boolean success = shopService.update(id, dto);
        return Result.success(success);
    }

    @PutMapping("/open/{id}")
    @Operation(summary = "开店", description = "店铺开始营业")
    public Result<Boolean> open(
            @Parameter(description = "店铺ID") @PathVariable Long id) {
        boolean success = shopService.open(id);
        return Result.success(success);
    }

    @PutMapping("/close/{id}")
    @Operation(summary = "关店", description = "店铺停止营业")
    public Result<Boolean> close(
            @Parameter(description = "店铺ID") @PathVariable Long id) {
        boolean success = shopService.close(id);
        return Result.success(success);
    }
}
