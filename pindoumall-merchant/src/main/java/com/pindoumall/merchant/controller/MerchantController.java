package com.pindoumall.merchant.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.merchant.dto.MerchantApplyDTO;
import com.pindoumall.merchant.service.MerchantService;
import com.pindoumall.merchant.vo.MerchantVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商家控制器
 *
 * @author PinDou Mall
 */
@RestController
@RequestMapping("/merchant")
@RequiredArgsConstructor
@Tag(name = "商家管理", description = "商家入驻与管理相关接口")
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping("/apply")
    @Operation(summary = "商家入驻申请", description = "提交商家入驻申请")
    public Result<Long> apply(@Validated @RequestBody MerchantApplyDTO dto) {
        Long id = merchantService.apply(dto);
        return Result.success(id);
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询商家信息", description = "根据ID查询商家信息")
    public Result<MerchantVO> getById(
            @Parameter(description = "商家ID") @PathVariable Long id) {
        MerchantVO vo = merchantService.getById(id);
        return Result.success(vo);
    }

    @GetMapping("/list")
    @Operation(summary = "查询所有商家", description = "查询所有商家列表")
    public Result<List<MerchantVO>> listAll() {
        List<MerchantVO> list = merchantService.listAll();
        return Result.success(list);
    }

    @GetMapping("/list/status/{status}")
    @Operation(summary = "按状态查询商家", description = "根据状态查询商家列表")
    public Result<List<MerchantVO>> listByStatus(
            @Parameter(description = "状态") @PathVariable Integer status) {
        List<MerchantVO> list = merchantService.listByStatus(status);
        return Result.success(list);
    }

    @PutMapping("/approve/{id}")
    @Operation(summary = "审核通过", description = "商家审核通过")
    public Result<Boolean> approve(
            @Parameter(description = "商家ID") @PathVariable Long id) {
        boolean success = merchantService.approve(id);
        return Result.success(success);
    }

    @PutMapping("/reject/{id}")
    @Operation(summary = "审核拒绝", description = "商家审核拒绝")
    public Result<Boolean> reject(
            @Parameter(description = "商家ID") @PathVariable Long id) {
        boolean success = merchantService.reject(id);
        return Result.success(success);
    }

    @PutMapping("/freeze/{id}")
    @Operation(summary = "冻结商家", description = "冻结商家账号")
    public Result<Boolean> freeze(
            @Parameter(description = "商家ID") @PathVariable Long id) {
        boolean success = merchantService.freeze(id);
        return Result.success(success);
    }

    @PutMapping("/unfreeze/{id}")
    @Operation(summary = "解冻商家", description = "解冻商家账号")
    public Result<Boolean> unfreeze(
            @Parameter(description = "商家ID") @PathVariable Long id) {
        boolean success = merchantService.unfreeze(id);
        return Result.success(success);
    }
}
