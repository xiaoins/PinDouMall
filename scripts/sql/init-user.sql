-- ========================================
-- PinDou Mall - 用户服务数据库初始化脚本
-- 数据库名称: pindoumall_user
-- ========================================

CREATE DATABASE IF NOT EXISTS pindoumall_user DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE pindoumall_user;

-- ========================================
-- 用户表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_user` (
    `user_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(BCrypt加密)',
    `mobile` VARCHAR(11) UNIQUE COMMENT '手机号',
    `email` VARCHAR(100) COMMENT '邮箱',
    `nickname` VARCHAR(50) COMMENT '昵称',
    `avatar` VARCHAR(255) DEFAULT 'https://cdn.pindoumall.com/default-avatar.png' COMMENT '头像',
    `gender` TINYINT DEFAULT 0 COMMENT '性别: 0-未知 1-男 2-女',
    `birthday` DATE COMMENT '生日',
    `points` INT DEFAULT 0 COMMENT '豆币积分',
    `level` TINYINT DEFAULT 1 COMMENT '会员等级: 1-新手 2-银牌 3-金牌 4-钻石 5-至尊',
    `total_amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '累计消费金额',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 1-正常 0-禁用',
    `last_login_ip` VARCHAR(50) COMMENT '最后登录IP',
    `last_login_time` TIMESTAMP NULL COMMENT '最后登录时间',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_mobile` (`mobile`),
    INDEX `idx_email` (`email`),
    INDEX `idx_status` (`status`),
    INDEX `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ========================================
-- 用户收货地址表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_user_address` (
    `address_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '地址ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `receiver_name` VARCHAR(50) NOT NULL COMMENT '收货人姓名',
    `receiver_phone` VARCHAR(11) NOT NULL COMMENT '收货人手机号',
    `province` VARCHAR(50) NOT NULL COMMENT '省份',
    `city` VARCHAR(50) NOT NULL COMMENT '城市',
    `district` VARCHAR(50) NOT NULL COMMENT '区/县',
    `detail_address` VARCHAR(200) NOT NULL COMMENT '详细地址',
    `postcode` VARCHAR(10) COMMENT '邮编',
    `is_default` TINYINT DEFAULT 0 COMMENT '是否默认: 1-是 0-否',
    `tag` VARCHAR(20) COMMENT '地址标签: 家/公司/学校',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_is_default` (`is_default`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户收货地址表';

-- ========================================
-- 用户登录日志表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_user_login_log` (
    `log_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `login_type` TINYINT NOT NULL COMMENT '登录方式: 1-密码 2-验证码 3-微信 4-支付宝',
    `login_ip` VARCHAR(50) COMMENT '登录IP',
    `login_location` VARCHAR(100) COMMENT '登录地点',
    `user_agent` VARCHAR(500) COMMENT 'User-Agent',
    `status` TINYINT NOT NULL COMMENT '登录状态: 1-成功 0-失败',
    `fail_reason` VARCHAR(200) COMMENT '失败原因',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '登录时间',
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户登录日志表';

-- ========================================
-- 会员等级配置表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_user_level_config` (
    `level_id` TINYINT PRIMARY KEY COMMENT '等级ID',
    `level_name` VARCHAR(20) NOT NULL COMMENT '等级名称',
    `upgrade_amount` DECIMAL(10,2) NOT NULL COMMENT '升级所需累计消费金额',
    `discount_rate` DECIMAL(3,2) DEFAULT 1.00 COMMENT '折扣率: 0.95表示9.5折',
    `points_rate` DECIMAL(3,2) DEFAULT 0.01 COMMENT '积分返还率',
    `free_shipping` TINYINT DEFAULT 0 COMMENT '是否包邮: 1-是 0-否',
    `description` VARCHAR(500) COMMENT '权益描述',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会员等级配置表';

-- ========================================
-- 初始化会员等级数据
-- ========================================
INSERT INTO `t_user_level_config` (`level_id`, `level_name`, `upgrade_amount`, `discount_rate`, `points_rate`, `free_shipping`, `description`) VALUES
(1, '新手会员', 0.00, 1.00, 0.01, 0, '注册即得，享受基础购物权限'),
(2, '银牌会员', 1000.00, 0.95, 0.012, 0, '累计消费1000元，享受9.5折优惠、生日礼包'),
(3, '金牌会员', 5000.00, 0.90, 0.015, 0, '累计消费5000元，享受9折优惠、专属客服'),
(4, '钻石会员', 20000.00, 0.85, 0.018, 1, '累计消费20000元，享受8.5折优惠、免运费'),
(5, '至尊会员', 50000.00, 0.80, 0.02, 1, '累计消费50000元，享受8折优惠、全部特权');

-- ========================================
-- 初始化测试用户数据
-- ========================================
-- 密码: test123456 (BCrypt加密)
INSERT INTO `t_user` (`username`, `password`, `mobile`, `email`, `nickname`, `gender`, `points`, `level`, `status`) VALUES
('testuser', '$2a$12$6ZOLnVqZ4gLKxQJcL/OIUOwH.7hDvxJN9VY9q8vY0rWJU7dOzHO3K', '13800138000', 'test@pindoumall.com', '测试用户', 1, 100, 1, 1);
