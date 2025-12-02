package com.pindoumall.common.constant;

/**
 * 公共常量类
 * 
 * @author PinDou Mall
 */
public class CommonConstant {

    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * 成功标记
     */
    public static final Integer SUCCESS = 200;

    /**
     * 失败标记
     */
    public static final Integer FAIL = 400;

    /**
     * 登录用户在Redis中的Key前缀
     */
    public static final String LOGIN_USER_KEY = "login:user:";

    /**
     * 短信验证码Key前缀
     */
    public static final String SMS_CODE_KEY = "sms:code:";

    /**
     * 限流Key前缀
     */
    public static final String RATE_LIMIT_KEY = "rate_limit:";

    /**
     * Token请求头名称
     */
    public static final String TOKEN_HEADER = "Authorization";

    /**
     * Token前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";

    /**
     * JWT密钥
     */
    public static final String JWT_SECRET = "PinDouMall_Secret_Key_2024";

    /**
     * JWT过期时间(7天)
     */
    public static final Long JWT_EXPIRATION = 7 * 24 * 60 * 60 * 1000L;

    /**
     * 验证码过期时间(5分钟)
     */
    public static final Long VERIFY_CODE_EXPIRATION = 5 * 60L;

    /**
     * Session过期时间(7天)
     */
    public static final Long SESSION_EXPIRATION = 7 * 24 * 60 * 60L;

    /**
     * 默认页码
     */
    public static final Integer DEFAULT_PAGE_NUM = 1;

    /**
     * 默认每页数量
     */
    public static final Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大每页数量
     */
    public static final Integer MAX_PAGE_SIZE = 100;
}
