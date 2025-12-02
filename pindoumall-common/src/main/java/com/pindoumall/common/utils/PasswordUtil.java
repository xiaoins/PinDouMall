package com.pindoumall.common.utils;

import at.favre.lib.crypto.bcrypt.BCrypt;

/**
 * 密码加密工具类
 * 
 * @author PinDou Mall
 */
public class PasswordUtil {

    /**
     * BCrypt加密成本系数(2^12次方)
     */
    private static final int BCRYPT_COST = 12;

    /**
     * 加密密码
     *
     * @param rawPassword 原始密码
     * @return 加密后的密码
     */
    public static String encode(String rawPassword) {
        return BCrypt.withDefaults().hashToString(BCRYPT_COST, rawPassword.toCharArray());
    }

    /**
     * 验证密码
     *
     * @param rawPassword     原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        BCrypt.Result result = BCrypt.verifyer().verify(rawPassword.toCharArray(), encodedPassword);
        return result.verified;
    }
}
