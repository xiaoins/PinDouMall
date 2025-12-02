-- ====================================
-- 拼豆商城 - 积分服务数据库初始化脚本
-- 数据库: pindoumall_points
-- 创建时间: 2025-12-03
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_points` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_points`;

-- 积分账户表
DROP TABLE IF EXISTS `t_points_account`;
CREATE TABLE `t_points_account` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '账户ID',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `total_points` INT(11) NOT NULL DEFAULT 0 COMMENT '累计积分',
    `available_points` INT(11) NOT NULL DEFAULT 0 COMMENT '可用积分',
    `frozen_points` INT(11) NOT NULL DEFAULT 0 COMMENT '冻结积分',
    `level` INT(2) NOT NULL DEFAULT 1 COMMENT '会员等级',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分账户表';

-- 积分流水表
DROP TABLE IF EXISTS `t_points_record`;
CREATE TABLE `t_points_record` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '流水ID',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `points` INT(11) NOT NULL COMMENT '积分变动(正数增加，负数扣减)',
    `balance` INT(11) NOT NULL COMMENT '操作后余额',
    `type` INT(2) NOT NULL COMMENT '类型: 1-签到, 2-购物, 3-评价, 4-兑换, 5-过期, 6-退款',
    `relation_id` BIGINT(20) DEFAULT NULL COMMENT '关联业务ID',
    `description` VARCHAR(200) DEFAULT NULL COMMENT '说明',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分流水表';

-- 签到记录表
DROP TABLE IF EXISTS `t_sign_in`;
CREATE TABLE `t_sign_in` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `user_id` BIGINT(20) NOT NULL,
    `sign_date` DATE NOT NULL COMMENT '签到日期',
    `continuous_days` INT(4) NOT NULL DEFAULT 1 COMMENT '连续签到天数',
    `points` INT(11) NOT NULL COMMENT '获得积分',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_date` (`user_id`, `sign_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='签到记录表';

-- 初始化测试数据
INSERT INTO `t_points_account` (`user_id`, `total_points`, `available_points`) VALUES (1, 100, 100);
