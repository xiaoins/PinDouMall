package com.pindoumall.user.controller;

import com.pindoumall.common.response.Result;
import com.pindoumall.user.dto.UserLoginDTO;
import com.pindoumall.user.dto.UserRegisterDTO;
import com.pindoumall.user.entity.User;
import com.pindoumall.user.service.UserService;
import com.pindoumall.user.vo.UserLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 *
 * @author PinDou Mall Team
 * @since 2024-12-02
 */
@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "用户管理", description = "用户注册、登录、信息管理等接口")
public class UserController {

    private final UserService userService;

    /**
     * 发送短信验证码
     */
    @PostMapping("/sms/send")
    @Operation(summary = "发送短信验证码", description = "发送注册或登录所需的短信验证码")
    public Result<Void> sendSmsCode(
            @Parameter(description = "手机号", required = true)
            @RequestParam String mobile) {
        log.info("发送验证码请求: mobile={}", mobile);

        // 简单的手机号格式验证
        if (!mobile.matches("^1[3-9]\\d{9}$")) {
            return Result.fail("手机号格式不正确");
        }

        userService.sendSmsCode(mobile);
        return Result.success("验证码发送成功，5分钟内有效", null);
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "新用户注册接口，需要手机号验证码")
    public Result<User> register(@Validated @RequestBody UserRegisterDTO registerDTO) {
        log.info("用户注册请求: username={}, mobile={}", registerDTO.getUsername(), registerDTO.getMobile());

        try {
            User user = userService.register(registerDTO);
            // 不返回密码
            user.setPassword(null);
            return Result.success("注册成功", user);
        } catch (Exception e) {
            log.error("用户注册失败", e);
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户名密码登录")
    public Result<UserLoginVO> login(@Validated @RequestBody UserLoginDTO loginDTO) {
        log.info("用户登录请求: username={}", loginDTO.getUsername());

        try {
            UserLoginVO loginVO = userService.login(loginDTO);
            return Result.success("登录成功", loginVO);
        } catch (Exception e) {
            log.error("用户登录失败", e);
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/{userId}")
    @Operation(summary = "获取用户信息", description = "根据用户ID获取用户详细信息")
    public Result<User> getUserInfo(
            @Parameter(description = "用户ID", required = true)
            @PathVariable Long userId) {
        log.info("查询用户信息: userId={}", userId);

        User user = userService.getUserById(userId);
        if (user == null) {
            return Result.fail("用户不存在");
        }

        // 不返回密码
        user.setPassword(null);
        return Result.success(user);
    }

    /**
     * 检查用户名是否存在
     */
    @GetMapping("/check/username")
    @Operation(summary = "检查用户名", description = "检查用户名是否已被注册")
    public Result<Boolean> checkUsername(
            @Parameter(description = "用户名", required = true)
            @RequestParam String username) {
        boolean exists = userService.existsByUsername(username);
        return Result.success(exists ? "用户名已存在" : "用户名可用", exists);
    }

    /**
     * 检查手机号是否存在
     */
    @GetMapping("/check/mobile")
    @Operation(summary = "检查手机号", description = "检查手机号是否已被注册")
    public Result<Boolean> checkMobile(
            @Parameter(description = "手机号", required = true)
            @RequestParam String mobile) {
        boolean exists = userService.existsByMobile(mobile);
        return Result.success(exists ? "手机号已注册" : "手机号可用", exists);
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/{userId}")
    @Operation(summary = "更新用户信息", description = "更新用户的昵称、头像等信息")
    public Result<Void> updateUser(
            @Parameter(description = "用户ID", required = true)
            @PathVariable Long userId,
            @RequestBody User user) {
        log.info("更新用户信息: userId={}", userId);

        user.setUserId(userId);
        // 不允许通过此接口修改敏感信息
        user.setUsername(null);
        user.setPassword(null);
        user.setMobile(null);
        user.setPoints(null);
        user.setLevel(null);

        boolean success = userService.updateUser(user);
        if (success) {
            return Result.success("更新成功", null);
        } else {
            return Result.fail("更新失败");
        }
    }
}
