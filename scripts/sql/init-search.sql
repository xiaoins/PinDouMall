-- ====================================
-- 拼豆商城 - 搜索服务数据库初始化脚本
-- 数据库: pindoumall_search
-- 注意：搜索服务主要使用Elasticsearch，此数据库用于存储搜索日志和热词统计
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_search` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_search`;

-- 搜索日志表
DROP TABLE IF EXISTS `t_search_log`;
CREATE TABLE `t_search_log` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `user_id` BIGINT(20) DEFAULT NULL COMMENT '用户ID',
    `keyword` VARCHAR(100) NOT NULL COMMENT '搜索关键词',
    `result_count` INT(8) DEFAULT 0 COMMENT '结果数量',
    `search_time` DATETIME NOT NULL COMMENT '搜索时间',
    PRIMARY KEY (`id`),
    KEY `idx_keyword` (`keyword`),
    KEY `idx_search_time` (`search_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='搜索日志表';

-- 热搜词表
DROP TABLE IF EXISTS `t_hot_search`;
CREATE TABLE `t_hot_search` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `keyword` VARCHAR(100) NOT NULL COMMENT '搜索关键词',
    `search_count` INT(8) NOT NULL DEFAULT 0 COMMENT '搜索次数',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_keyword` (`keyword`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='热搜词表';
