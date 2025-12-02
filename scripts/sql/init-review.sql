-- ====================================
-- 拼豆商城 - 评价服务数据库初始化脚本
-- 数据库: pindoumall_review
-- ====================================

CREATE DATABASE IF NOT EXISTS `pindoumall_review` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_review`;

-- 商品评价表
DROP TABLE IF EXISTS `t_review`;
CREATE TABLE `t_review` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `order_id` BIGINT(20) NOT NULL COMMENT '订单ID',
    `product_id` BIGINT(20) NOT NULL COMMENT '商品ID',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `rating` INT(1) NOT NULL COMMENT '评分(1-5星)',
    `content` TEXT NOT NULL COMMENT '评价内容',
    `images` TEXT DEFAULT NULL COMMENT '晒单图片(JSON数组)',
    `is_anonymous` TINYINT(1) DEFAULT 0 COMMENT '是否匿名',
    `reply_content` TEXT DEFAULT NULL COMMENT '商家回复',
    `reply_time` DATETIME DEFAULT NULL COMMENT '回复时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_product_id` (`product_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品评价表';
