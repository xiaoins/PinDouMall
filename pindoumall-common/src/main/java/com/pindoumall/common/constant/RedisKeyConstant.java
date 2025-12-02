package com.pindoumall.common.constant;

/**
 * Redis Key 常量类
 * 
 * @author PinDou Mall
 */
public class RedisKeyConstant {

    /**
     * 用户Session Key: session:{userId}
     */
    public static final String SESSION_KEY = "session:";

    /**
     * 短信验证码 Key: sms:code:{mobile}
     */
    public static final String SMS_CODE_KEY = "sms:code:";

    /**
     * 商品详情缓存 Key: product:detail:{productId}
     */
    public static final String PRODUCT_DETAIL_KEY = "product:detail:";

    /**
     * 商品库存 Key: product:stock:{productId}
     */
    public static final String PRODUCT_STOCK_KEY = "product:stock:";

    /**
     * 购物车 Key: cart:{userId}
     */
    public static final String CART_KEY = "cart:";

    /**
     * 热搜词 Key: search:hot:words
     */
    public static final String HOT_SEARCH_WORDS_KEY = "search:hot:words";

    /**
     * 限流计数 Key: ratelimit:{api}:{userId}
     */
    public static final String RATE_LIMIT_KEY = "ratelimit:";

    /**
     * 分布式锁 Key: lock:{resource}
     */
    public static final String LOCK_KEY = "lock:";

    /**
     * 拼团信息 Key: groupbuy:{groupId}
     */
    public static final String GROUP_BUY_KEY = "groupbuy:";

    /**
     * 秒杀库存 Key: seckill:stock:{activityId}
     */
    public static final String SECKILL_STOCK_KEY = "seckill:stock:";

    /**
     * 支付回调幂等性 Key: payment:callback:{requestId}
     */
    public static final String PAYMENT_CALLBACK_KEY = "payment:callback:";

    /**
     * 登录失败次数 Key: login:fail:{userId}
     */
    public static final String LOGIN_FAIL_KEY = "login:fail:";

    /**
     * Token黑名单 Key: token:blacklist:{token}
     */
    public static final String TOKEN_BLACKLIST_KEY = "token:blacklist:";
}
