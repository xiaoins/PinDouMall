-- ====================================
-- 拼豆商城 - 营销服务数据库初始化脚本
-- 数据库: pindoumall_promotion
-- 创建时间: 2025-12-03
-- ====================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `pindoumall_promotion` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_promotion`;

-- ====================================
-- 拼团活动表
-- ====================================
DROP TABLE IF EXISTS `t_group_buy`;
CREATE TABLE `t_group_buy` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '拼团ID',
    `group_no` VARCHAR(64) NOT NULL COMMENT '拼团编号',
    `product_id` BIGINT(20) NOT NULL COMMENT '商品ID',
    `product_name` VARCHAR(200) NOT NULL COMMENT '商品名称',
    `original_price` DECIMAL(10, 2) NOT NULL COMMENT '原价',
    `group_price` DECIMAL(10, 2) NOT NULL COMMENT '拼团价',
    `required_count` INT(4) NOT NULL COMMENT '成团人数',
    `current_count` INT(4) NOT NULL DEFAULT 0 COMMENT '当前人数',
    `leader_user_id` BIGINT(20) NOT NULL COMMENT '团长用户ID',
    `status` INT(2) NOT NULL DEFAULT 0 COMMENT '拼团状态: 0-待拼团, 1-拼团中, 2-拼团成功, 3-拼团失败, 4-已取消',
    `start_time` DATETIME NOT NULL COMMENT '拼团开始时间',
    `end_time` DATETIME NOT NULL COMMENT '拼团结束时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_group_no` (`group_no`),
    KEY `idx_product_id` (`product_id`),
    KEY `idx_leader_user_id` (`leader_user_id`),
    KEY `idx_status` (`status`),
    KEY `idx_end_time` (`end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='拼团活动表';

-- ====================================
-- 拼团参与记录表
-- ====================================
DROP TABLE IF EXISTS `t_group_buy_user`;
CREATE TABLE `t_group_buy_user` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `group_id` BIGINT(20) NOT NULL COMMENT '拼团ID',
    `group_no` VARCHAR(64) NOT NULL COMMENT '拼团编号',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `order_id` BIGINT(20) DEFAULT NULL COMMENT '订单ID',
    `is_leader` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否团长: 0-否, 1-是',
    `join_time` DATETIME NOT NULL COMMENT '参团时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_group_id` (`group_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='拼团参与记录表';

-- ====================================
-- 优惠券模板表
-- ====================================
DROP TABLE IF EXISTS `t_coupon_template`;
CREATE TABLE `t_coupon_template` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '优惠券模板ID',
    `coupon_name` VARCHAR(100) NOT NULL COMMENT '优惠券名称',
    `coupon_type` INT(2) NOT NULL COMMENT '优惠券类型: 1-满减券, 2-折扣券, 3-品类券, 4-新人券, 5-通用券',
    `discount_amount` DECIMAL(10, 2) DEFAULT NULL COMMENT '减免金额（满减券使用）',
    `discount_rate` DECIMAL(5, 2) DEFAULT NULL COMMENT '折扣率（折扣券使用，如0.9表示9折）',
    `min_amount` DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT '最低消费金额',
    `max_discount` DECIMAL(10, 2) DEFAULT NULL COMMENT '最高优惠金额（折扣券使用）',
    `total_count` INT(8) NOT NULL COMMENT '发行总数量',
    `used_count` INT(8) NOT NULL DEFAULT 0 COMMENT '已使用数量',
    `per_user_limit` INT(4) NOT NULL DEFAULT 1 COMMENT '每人限领数量',
    `valid_days` INT(4) NOT NULL COMMENT '有效天数（从领取日起）',
    `category_ids` VARCHAR(500) DEFAULT NULL COMMENT '适用品类ID列表（JSON格式）',
    `start_time` DATETIME NOT NULL COMMENT '开始时间',
    `end_time` DATETIME NOT NULL COMMENT '结束时间',
    `status` TINYINT(1) NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '优惠券描述',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_coupon_type` (`coupon_type`),
    KEY `idx_status` (`status`),
    KEY `idx_start_time` (`start_time`),
    KEY `idx_end_time` (`end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='优惠券模板表';

-- ====================================
-- 用户优惠券表
-- ====================================
DROP TABLE IF EXISTS `t_user_coupon`;
CREATE TABLE `t_user_coupon` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '用户优惠券ID',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `template_id` BIGINT(20) NOT NULL COMMENT '优惠券模板ID',
    `coupon_code` VARCHAR(32) NOT NULL COMMENT '优惠券码',
    `status` INT(2) NOT NULL DEFAULT 0 COMMENT '状态: 0-未使用, 1-已使用, 2-已过期, 3-已冻结',
    `receive_time` DATETIME NOT NULL COMMENT '领取时间',
    `use_time` DATETIME DEFAULT NULL COMMENT '使用时间',
    `order_id` BIGINT(20) DEFAULT NULL COMMENT '使用订单ID',
    `expire_time` DATETIME NOT NULL COMMENT '过期时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_coupon_code` (`coupon_code`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_template_id` (`template_id`),
    KEY `idx_status` (`status`),
    KEY `idx_expire_time` (`expire_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户优惠券表';

-- ====================================
-- 秒杀活动表
-- ====================================
DROP TABLE IF EXISTS `t_seckill`;
CREATE TABLE `t_seckill` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '秒杀活动ID',
    `seckill_name` VARCHAR(100) NOT NULL COMMENT '秒杀活动名称',
    `product_id` BIGINT(20) NOT NULL COMMENT '商品ID',
    `product_name` VARCHAR(200) NOT NULL COMMENT '商品名称',
    `original_price` DECIMAL(10, 2) NOT NULL COMMENT '原价',
    `seckill_price` DECIMAL(10, 2) NOT NULL COMMENT '秒杀价',
    `stock_count` INT(8) NOT NULL COMMENT '库存数量',
    `sold_count` INT(8) NOT NULL DEFAULT 0 COMMENT '已售数量',
    `limit_per_user` INT(4) NOT NULL DEFAULT 1 COMMENT '每人限购数量',
    `start_time` DATETIME NOT NULL COMMENT '开始时间',
    `end_time` DATETIME NOT NULL COMMENT '结束时间',
    `status` INT(2) NOT NULL DEFAULT 0 COMMENT '状态: 0-未开始, 1-进行中, 2-已结束, 3-已取消, 4-已售罄',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_product_id` (`product_id`),
    KEY `idx_status` (`status`),
    KEY `idx_start_time` (`start_time`),
    KEY `idx_end_time` (`end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='秒杀活动表';

-- ====================================
-- 秒杀订单记录表
-- ====================================
DROP TABLE IF EXISTS `t_seckill_order`;
CREATE TABLE `t_seckill_order` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `seckill_id` BIGINT(20) NOT NULL COMMENT '秒杀活动ID',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `order_id` BIGINT(20) NOT NULL COMMENT '订单ID',
    `product_id` BIGINT(20) NOT NULL COMMENT '商品ID',
    `quantity` INT(4) NOT NULL COMMENT '购买数量',
    `seckill_price` DECIMAL(10, 2) NOT NULL COMMENT '秒杀价',
    `total_amount` DECIMAL(10, 2) NOT NULL COMMENT '总金额',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_seckill_id` (`seckill_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='秒杀订单记录表';

-- ====================================
-- 初始化测试数据
-- ====================================

-- 优惠券模板测试数据
INSERT INTO `t_coupon_template` (`coupon_name`, `coupon_type`, `discount_amount`, `min_amount`, `total_count`, `per_user_limit`, `valid_days`, `start_time`, `end_time`, `description`) VALUES
('新人专享券', 4, 10.00, 50.00, 10000, 1, 7, '2025-01-01 00:00:00', '2025-12-31 23:59:59', '新用户注册立享10元优惠'),
('全场满100减20', 1, 20.00, 100.00, 5000, 3, 30, '2025-01-01 00:00:00', '2025-12-31 23:59:59', '全场商品满100元减20元'),
('全场9折券', 2, NULL, 50.00, 3000, 2, 15, '2025-01-01 00:00:00', '2025-12-31 23:59:59', '全场商品9折优惠');

UPDATE `t_coupon_template` SET `discount_rate` = 0.90, `max_discount` = 50.00 WHERE `coupon_type` = 2;

-- 说明文档
-- 1. 拼团流程:
--    团长发起拼团 → 其他用户参团 → 满员成功 → 统一发货
--    超时未满员 → 拼团失败 → 自动退款
--
-- 2. 优惠券类型:
--    满减券: 满XX元减YY元（discount_amount字段）
--    折扣券: 打折（discount_rate字段，如0.9表示9折）
--    品类券: 指定品类可用（category_ids字段存储JSON）
--    新人券: 新用户专享
--    通用券: 全场可用
--
-- 3. 秒杀机制:
--    Redis预扣库存 → Kafka异步处理 → 订单创建
--    使用分布式锁防止超卖
--
-- 4. 优惠叠加规则:
--    - 优惠券和拼团不可叠加
--    - 优惠券和积分可以叠加
--    - 每个订单只能使用一张优惠券

