-- ====================================
-- 拼豆商城 - 商家服务数据库初始化脚本
-- 数据库: pindoumall_merchant
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_merchant` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_merchant`;

-- 商家表
DROP TABLE IF EXISTS `t_merchant`;
CREATE TABLE `t_merchant` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `merchant_name` VARCHAR(100) NOT NULL COMMENT '商家名称',
    `contact_name` VARCHAR(50) NOT NULL COMMENT '联系人姓名',
    `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系人电话',
    `business_license` VARCHAR(100) NOT NULL COMMENT '营业执照号',
    `status` INT(2) NOT NULL DEFAULT 0 COMMENT '状态: 0-待审核, 1-审核通过, 2-审核拒绝, 3-已冻结',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家表';

-- 店铺表
DROP TABLE IF EXISTS `t_shop`;
CREATE TABLE `t_shop` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `merchant_id` BIGINT(20) NOT NULL COMMENT '商家ID',
    `shop_name` VARCHAR(100) NOT NULL COMMENT '店铺名称',
    `shop_logo` VARCHAR(255) DEFAULT NULL COMMENT '店铺Logo',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '店铺描述',
    `status` INT(2) NOT NULL DEFAULT 1 COMMENT '状态: 0-关闭, 1-营业中',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店铺表';
