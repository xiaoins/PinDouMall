-- ====================================
-- 拼豆商城 - 统计服务数据库初始化脚本
-- 数据库: pindoumall_statistics
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_statistics` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_statistics`;

-- 日统计表
DROP TABLE IF EXISTS `t_statistics_daily`;
CREATE TABLE `t_statistics_daily` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `stat_date` DATE NOT NULL COMMENT '统计日期',
    `order_count` INT(8) DEFAULT 0 COMMENT '订单数',
    `order_amount` DECIMAL(12, 2) DEFAULT 0.00 COMMENT '订单金额',
    `user_count` INT(8) DEFAULT 0 COMMENT '新增用户数',
    `pv` INT(8) DEFAULT 0 COMMENT '页面浏览量',
    `uv` INT(8) DEFAULT 0 COMMENT '独立访客数',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_stat_date` (`stat_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='日统计表';
