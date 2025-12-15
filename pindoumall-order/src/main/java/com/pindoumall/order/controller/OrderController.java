package com.pindoumall.order.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.order.dto.OrderCreateDTO;
import com.pindoumall.order.service.OrderService;
import com.pindoumall.order.vo.OrderVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
@Tag(name = "订单管理", description = "订单相关接口")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "创建订单")
    public Result<String> create(@Validated @RequestBody OrderCreateDTO dto) {
        return Result.success(orderService.createOrder(dto));
    }

    @GetMapping("/no/{orderNo}")
    @Operation(summary = "根据订单号查询")
    public Result<OrderVO> getByOrderNo(@PathVariable String orderNo) {
        return Result.success(orderService.getByOrderNo(orderNo));
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "根据订单ID查询")
    public Result<OrderVO> getByOrderId(@PathVariable Long orderId) {
        return Result.success(orderService.getByOrderId(orderId));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "用户订单列表")
    public Result<List<OrderVO>> listByUserId(@PathVariable Long userId) {
        return Result.success(orderService.listByUserId(userId));
    }

    @GetMapping("/user/{userId}/status/{status}")
    @Operation(summary = "按状态查询用户订单")
    public Result<List<OrderVO>> listByUserIdAndStatus(
            @PathVariable Long userId, @PathVariable Integer status) {
        return Result.success(orderService.listByUserIdAndStatus(userId, status));
    }

    @PostMapping("/pay/{orderNo}")
    @Operation(summary = "订单支付")
    public Result<Boolean> pay(@PathVariable String orderNo, @RequestParam String paymentMethod) {
        return Result.success(orderService.payOrder(orderNo, paymentMethod));
    }

    @PostMapping("/cancel/{orderNo}")
    @Operation(summary = "取消订单")
    public Result<Boolean> cancel(@PathVariable String orderNo, @RequestParam(required = false) String reason) {
        return Result.success(orderService.cancelOrder(orderNo, reason));
    }

    @PostMapping("/ship/{orderNo}")
    @Operation(summary = "订单发货")
    public Result<Boolean> ship(@PathVariable String orderNo) {
        return Result.success(orderService.shipOrder(orderNo));
    }

    @PostMapping("/confirm/{orderNo}")
    @Operation(summary = "确认收货")
    public Result<Boolean> confirm(@PathVariable String orderNo) {
        return Result.success(orderService.confirmReceipt(orderNo));
    }
}
