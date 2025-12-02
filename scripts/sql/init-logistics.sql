-- ====================================
-- 拼豆商城 - 物流服务数据库初始化脚本
-- 数据库: pindoumall_logistics
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_logistics` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_logistics`;

-- 物流信息表
DROP TABLE IF EXISTS `t_logistics`;
CREATE TABLE `t_logistics` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `order_id` BIGINT(20) NOT NULL COMMENT '订单ID',
    `logistics_company` VARCHAR(50) NOT NULL COMMENT '物流公司',
    `logistics_no` VARCHAR(100) NOT NULL COMMENT '物流单号',
    `sender_name` VARCHAR(50) DEFAULT NULL COMMENT '发件人姓名',
    `sender_phone` VARCHAR(20) DEFAULT NULL COMMENT '发件人电话',
    `receiver_name` VARCHAR(50) NOT NULL COMMENT '收件人姓名',
    `receiver_phone` VARCHAR(20) NOT NULL COMMENT '收件人电话',
    `receiver_address` VARCHAR(500) NOT NULL COMMENT '收件人地址',
    `status` INT(2) NOT NULL DEFAULT 0 COMMENT '状态: 0-待发货, 1-已发货, 2-运输中, 3-派送中, 4-已签收',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_id` (`order_id`),
    KEY `idx_logistics_no` (`logistics_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物流信息表';
