package com.pindoumall.user.service;

import com.pindoumall.user.dto.UserLoginDTO;
import com.pindoumall.user.dto.UserRegisterDTO;
import com.pindoumall.user.entity.User;
import com.pindoumall.user.vo.UserLoginVO;

/**
 * 用户服务接口
 *
 * @author PinDou Mall Team
 * @since 2024-12-02
 */
public interface UserService {

    /**
     * 用户注册
     *
     * @param registerDTO 注册信息
     * @return 注册成功的用户信息
     */
    User register(UserRegisterDTO registerDTO);

    /**
     * 用户登录
     *
     * @param loginDTO 登录信息
     * @return 登录结果，包含Token和用户信息
     */
    UserLoginVO login(UserLoginDTO loginDTO);

    /**
     * 根据用户ID查询用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    User getUserById(Long userId);

    /**
     * 根据用户名查询用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    User getUserByUsername(String username);

    /**
     * 根据手机号查询用户信息
     *
     * @param mobile 手机号
     * @return 用户信息
     */
    User getUserByMobile(String mobile);

    /**
     * 更新用户信息
     *
     * @param user 用户信息
     * @return 是否更新成功
     */
    boolean updateUser(User user);

    /**
     * 检查用户名是否存在
     *
     * @param username 用户名
     * @return 是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 检查手机号是否存在
     *
     * @param mobile 手机号
     * @return 是否存在
     */
    boolean existsByMobile(String mobile);

    /**
     * 发送短信验证码
     *
     * @param mobile 手机号
     * @return 是否发送成功
     */
    boolean sendSmsCode(String mobile);

    /**
     * 验证短信验证码
     *
     * @param mobile 手机号
     * @param code 验证码
     * @return 是否验证通过
     */
    boolean verifySmsCode(String mobile, String code);
}
