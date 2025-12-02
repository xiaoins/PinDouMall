-- ====================================
-- 拼豆商城 - 消息服务数据库初始化脚本
-- 数据库: pindoumall_message
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_message` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_message`;

-- 站内信表
DROP TABLE IF EXISTS `t_message`;
CREATE TABLE `t_message` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `title` VARCHAR(200) NOT NULL COMMENT '消息标题',
    `content` TEXT NOT NULL COMMENT '消息内容',
    `type` INT(2) NOT NULL COMMENT '消息类型: 1-系统通知, 2-订单消息, 3-活动消息',
    `is_read` TINYINT(1) DEFAULT 0 COMMENT '是否已读',
    `read_time` DATETIME DEFAULT NULL COMMENT '阅读时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_is_read` (`is_read`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='站内信表';

-- 短信发送记录表
DROP TABLE IF EXISTS `t_sms_log`;
CREATE TABLE `t_sms_log` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `mobile` VARCHAR(20) NOT NULL COMMENT '手机号',
    `content` VARCHAR(500) NOT NULL COMMENT '短信内容',
    `template_code` VARCHAR(50) DEFAULT NULL COMMENT '模板编码',
    `status` INT(2) NOT NULL COMMENT '状态: 0-待发送, 1-发送成功, 2-发送失败',
    `send_time` DATETIME DEFAULT NULL COMMENT '发送时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_mobile` (`mobile`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='短信发送记录表';
