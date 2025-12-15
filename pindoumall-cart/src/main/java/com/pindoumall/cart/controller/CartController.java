package com.pindoumall.cart.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.cart.dto.CartAddDTO;
import com.pindoumall.cart.service.CartService;
import com.pindoumall.cart.vo.CartItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@Tag(name = "购物车管理", description = "购物车相关接口")
public class CartController {

    private final CartService cartService;

    @PostMapping
    @Operation(summary = "添加购物车")
    public Result<Long> add(@Validated @RequestBody CartAddDTO dto) {
        return Result.success(cartService.add(dto));
    }

    @GetMapping("/{userId}")
    @Operation(summary = "获取购物车列表")
    public Result<List<CartItemVO>> list(@PathVariable Long userId) {
        return Result.success(cartService.listByUserId(userId));
    }

    @PutMapping("/{cartId}/quantity")
    @Operation(summary = "更新数量")
    public Result<Boolean> updateQuantity(@PathVariable Long cartId, @RequestParam Integer quantity) {
        return Result.success(cartService.updateQuantity(cartId, quantity));
    }

    @PutMapping("/{cartId}/selected")
    @Operation(summary = "更新选中状态")
    public Result<Boolean> updateSelected(@PathVariable Long cartId, @RequestParam Boolean selected) {
        return Result.success(cartService.updateSelected(cartId, selected));
    }

    @PutMapping("/select-all/{userId}")
    @Operation(summary = "全选/取消全选")
    public Result<Boolean> selectAll(@PathVariable Long userId, @RequestParam Boolean selected) {
        return Result.success(cartService.selectAll(userId, selected));
    }

    @DeleteMapping("/{cartId}")
    @Operation(summary = "删除购物车项")
    public Result<Boolean> delete(@PathVariable Long cartId) {
        return Result.success(cartService.delete(cartId));
    }

    @DeleteMapping("/selected/{userId}")
    @Operation(summary = "删除选中项")
    public Result<Boolean> deleteSelected(@PathVariable Long userId) {
        return Result.success(cartService.deleteSelected(userId));
    }

    @DeleteMapping("/clear/{userId}")
    @Operation(summary = "清空购物车")
    public Result<Boolean> clearCart(@PathVariable Long userId) {
        return Result.success(cartService.clearCart(userId));
    }

    @GetMapping("/count/{userId}")
    @Operation(summary = "购物车数量")
    public Result<Integer> countItems(@PathVariable Long userId) {
        return Result.success(cartService.countItems(userId));
    }
}
