package com.pindoumall.points.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.points.service.PointsService;
import com.pindoumall.points.service.SignInService;
import com.pindoumall.points.vo.PointsAccountVO;
import com.pindoumall.points.vo.PointsRecordVO;
import com.pindoumall.points.vo.SignInVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 积分控制器
 *
 * @author PinDou Mall
 */
@RestController
@RequestMapping("/points")
@RequiredArgsConstructor
@Tag(name = "积分管理", description = "积分相关接口")
public class PointsController {

    private final PointsService pointsService;
    private final SignInService signInService;

    @GetMapping("/account/{userId}")
    @Operation(summary = "查询积分账户", description = "查询用户积分账户信息")
    public Result<PointsAccountVO> getAccount(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        PointsAccountVO vo = pointsService.getAccount(userId);
        return Result.success(vo);
    }

    @GetMapping("/records/{userId}")
    @Operation(summary = "查询积分流水", description = "查询用户积分变动记录")
    public Result<List<PointsRecordVO>> listRecords(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        List<PointsRecordVO> list = pointsService.listRecords(userId);
        return Result.success(list);
    }

    @PostMapping("/sign-in/{userId}")
    @Operation(summary = "每日签到", description = "用户每日签到获取积分")
    public Result<SignInVO> signIn(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        SignInVO vo = signInService.signIn(userId);
        return Result.success(vo);
    }

    @GetMapping("/sign-in/status/{userId}")
    @Operation(summary = "签到状态", description = "获取用户签到状态")
    public Result<SignInVO> getSignInStatus(
            @Parameter(description = "用户ID") @PathVariable Long userId) {
        SignInVO vo = signInService.getSignInStatus(userId);
        return Result.success(vo);
    }

    @PostMapping("/deduct/{userId}")
    @Operation(summary = "扣减积分", description = "扣减用户积分（用于兑换等）")
    public Result<Boolean> deductPoints(
            @Parameter(description = "用户ID") @PathVariable Long userId,
            @Parameter(description = "积分数量") @RequestParam Integer points,
            @Parameter(description = "说明") @RequestParam(required = false) String description) {
        boolean success = pointsService.deductPoints(userId, points, 4, null, 
                description != null ? description : "积分兑换");
        return Result.success(success);
    }
}
