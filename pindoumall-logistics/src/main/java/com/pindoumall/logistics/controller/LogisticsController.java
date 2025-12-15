package com.pindoumall.logistics.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.logistics.dto.LogisticsCreateDTO;
import com.pindoumall.logistics.service.LogisticsService;
import com.pindoumall.logistics.vo.LogisticsVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 物流控制器
 *
 * @author PinDou Mall
 */
@RestController
@RequestMapping("/logistics")
@RequiredArgsConstructor
@Tag(name = "物流管理", description = "物流信息相关接口")
public class LogisticsController {

    private final LogisticsService logisticsService;

    @PostMapping
    @Operation(summary = "创建物流信息", description = "创建订单的物流信息")
    public Result<Long> create(@Validated @RequestBody LogisticsCreateDTO dto) {
        Long id = logisticsService.createLogistics(dto);
        return Result.success(id);
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "根据订单ID查询物流", description = "根据订单ID查询物流信息")
    public Result<LogisticsVO> getByOrderId(
            @Parameter(description = "订单ID") @PathVariable Long orderId) {
        LogisticsVO vo = logisticsService.getByOrderId(orderId);
        return Result.success(vo);
    }

    @GetMapping("/no/{logisticsNo}")
    @Operation(summary = "根据物流单号查询", description = "根据物流单号查询物流信息")
    public Result<LogisticsVO> getByLogisticsNo(
            @Parameter(description = "物流单号") @PathVariable String logisticsNo) {
        LogisticsVO vo = logisticsService.getByLogisticsNo(logisticsNo);
        return Result.success(vo);
    }

    @PutMapping("/ship/{orderId}")
    @Operation(summary = "发货", description = "订单发货")
    public Result<Boolean> ship(
            @Parameter(description = "订单ID") @PathVariable Long orderId) {
        boolean success = logisticsService.ship(orderId);
        return Result.success(success);
    }

    @PutMapping("/sign/{orderId}")
    @Operation(summary = "签收", description = "确认签收")
    public Result<Boolean> sign(
            @Parameter(description = "订单ID") @PathVariable Long orderId) {
        boolean success = logisticsService.sign(orderId);
        return Result.success(success);
    }

    @PutMapping("/status/{orderId}")
    @Operation(summary = "更新物流状态", description = "更新物流状态")
    public Result<Boolean> updateStatus(
            @Parameter(description = "订单ID") @PathVariable Long orderId,
            @Parameter(description = "状态") @RequestParam Integer status) {
        boolean success = logisticsService.updateStatus(orderId, status);
        return Result.success(success);
    }
}
