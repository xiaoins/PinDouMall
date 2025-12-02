package com.pindoumall.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.user.dto.UserLoginDTO;
import com.pindoumall.user.dto.UserRegisterDTO;
import com.pindoumall.user.entity.User;
import com.pindoumall.user.mapper.UserMapper;
import com.pindoumall.user.service.UserService;
import com.pindoumall.user.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * 用户服务实现类
 *
 * @author PinDou Mall Team
 * @since 2024-12-02
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final RedisTemplate<String, Object> redisTemplate;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    /**
     * Redis Key前缀
     */
    private static final String SMS_CODE_PREFIX = "sms:code:";
    private static final String SMS_LIMIT_PREFIX = "sms:limit:";
    private static final String SESSION_PREFIX = "session:";

    /**
     * 验证码有效期（分钟）
     */
    private static final int SMS_CODE_EXPIRE_MINUTES = 5;

    /**
     * 短信发送限制（每小时）
     */
    private static final int SMS_SEND_LIMIT_PER_HOUR = 5;

    /**
     * Session有效期（天）
     */
    private static final int SESSION_EXPIRE_DAYS = 7;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User register(UserRegisterDTO registerDTO) {
        log.info("用户注册请求: username={}, mobile={}", registerDTO.getUsername(), registerDTO.getMobile());

        // 1. 验证验证码
        if (!verifySmsCode(registerDTO.getMobile(), registerDTO.getSmsCode())) {
            throw new RuntimeException("验证码错误或已过期");
        }

        // 2. 检查用户名是否已存在
        if (existsByUsername(registerDTO.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }

        // 3. 检查手机号是否已注册
        if (existsByMobile(registerDTO.getMobile())) {
            throw new RuntimeException("手机号已注册");
        }

        // 4. 创建用户对象
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setMobile(registerDTO.getMobile());
        user.setNickname(registerDTO.getNickname() != null ? registerDTO.getNickname() : registerDTO.getUsername());
        user.setPoints(0);
        user.setLevel(1);
        user.setStatus(1);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // 5. 保存到数据库
        userMapper.insert(user);

        // 6. 删除验证码
        redisTemplate.delete(SMS_CODE_PREFIX + registerDTO.getMobile());

        log.info("用户注册成功: userId={}, username={}", user.getUserId(), user.getUsername());
        return user;
    }

    @Override
    public UserLoginVO login(UserLoginDTO loginDTO) {
        log.info("用户登录请求: username={}", loginDTO.getUsername());

        // 1. 根据用户名查询用户
        User user = getUserByUsername(loginDTO.getUsername());
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 2. 验证密码（使用BCrypt）
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            log.warn("用户登录失败，密码错误: username={}", loginDTO.getUsername());
            throw new RuntimeException("用户名或密码错误");
        }

        // 3. 检查用户状态
        if (user.getStatus() != 1) {
            throw new RuntimeException("账号已被禁用，请联系客服");
        }

        // 4. 生成Token（使用UUID简化，生产环境应使用JWT）
        String token = generateToken(user.getUserId());

        // 5. 将Token存储到Redis
        redisTemplate.opsForValue().set(
                SESSION_PREFIX + user.getUserId(),
                token,
                SESSION_EXPIRE_DAYS,
                TimeUnit.DAYS
        );

        // 6. 构造返回结果
        UserLoginVO loginVO = new UserLoginVO();
        loginVO.setToken(token);
        loginVO.setUserId(user.getUserId());
        loginVO.setUsername(user.getUsername());
        loginVO.setNickname(user.getNickname());
        loginVO.setAvatar(user.getAvatar());
        loginVO.setMobile(user.getMobile());
        loginVO.setPoints(user.getPoints());
        loginVO.setLevel(user.getLevel());

        log.info("用户登录成功: userId={}, username={}", user.getUserId(), user.getUsername());
        return loginVO;
    }

    @Override
    public User getUserById(Long userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public User getUserByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return userMapper.selectOne(wrapper);
    }

    @Override
    public User getUserByMobile(String mobile) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getMobile, mobile);
        return userMapper.selectOne(wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUser(User user) {
        user.setUpdatedAt(LocalDateTime.now());
        return userMapper.updateById(user) > 0;
    }

    @Override
    public boolean existsByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return userMapper.selectCount(wrapper) > 0;
    }

    @Override
    public boolean existsByMobile(String mobile) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getMobile, mobile);
        return userMapper.selectCount(wrapper) > 0;
    }

    @Override
    public boolean sendSmsCode(String mobile) {
        log.info("发送短信验证码: mobile={}", mobile);

        // 1. 检查发送频率限制（每小时最多5次）
        String limitKey = SMS_LIMIT_PREFIX + mobile;
        Integer sendCount = (Integer) redisTemplate.opsForValue().get(limitKey);
        if (sendCount != null && sendCount >= SMS_SEND_LIMIT_PER_HOUR) {
            throw new RuntimeException("短信发送过于频繁，请稍后再试");
        }

        // 2. 生成6位随机验证码
        String code = String.format("%06d", (int) (Math.random() * 1000000));

        // 3. 存储验证码到Redis（5分钟过期）
        String codeKey = SMS_CODE_PREFIX + mobile;
        redisTemplate.opsForValue().set(codeKey, code, SMS_CODE_EXPIRE_MINUTES, TimeUnit.MINUTES);

        // 4. 更新发送次数计数器（1小时过期）
        if (sendCount == null) {
            redisTemplate.opsForValue().set(limitKey, 1, 1, TimeUnit.HOURS);
        } else {
            redisTemplate.opsForValue().increment(limitKey);
        }

        // 5. TODO: 调用第三方短信服务发送验证码（阿里云、腾讯云等）
        // smsService.send(mobile, code);
        log.info("短信验证码已生成（开发环境模拟）: mobile={}, code={}", mobile, code);

        // 开发环境：将验证码输出到日志（生产环境应删除）
        log.warn("【开发环境】验证码: {}", code);

        return true;
    }

    @Override
    public boolean verifySmsCode(String mobile, String code) {
        String codeKey = SMS_CODE_PREFIX + mobile;
        String storedCode = (String) redisTemplate.opsForValue().get(codeKey);

        if (storedCode == null) {
            log.warn("验证码不存在或已过期: mobile={}", mobile);
            return false;
        }

        if (!storedCode.equals(code)) {
            log.warn("验证码错误: mobile={}, inputCode={}, storedCode={}", mobile, code, storedCode);
            return false;
        }

        log.info("验证码验证成功: mobile={}", mobile);
        return true;
    }

    /**
     * 生成Token（简化版，生产环境应使用JWT）
     *
     * @param userId 用户ID
     * @return Token
     */
    private String generateToken(Long userId) {
        return "Bearer_" + UUID.randomUUID().toString().replace("-", "") + "_" + userId;
    }
}
