-- ========================================
-- PinDou Mall - 订单服务数据库初始化脚本
-- 数据库名称: pindoumall_order
-- ========================================

CREATE DATABASE IF NOT EXISTS pindoumall_order DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE pindoumall_order;

-- ========================================
-- 订单表 (支持分表)
-- ========================================
CREATE TABLE IF NOT EXISTS `t_order` (
    `order_id` BIGINT PRIMARY KEY COMMENT '订单ID(雪花算法生成)',
    `order_no` VARCHAR(32) NOT NULL UNIQUE COMMENT '订单号',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `merchant_id` BIGINT NOT NULL COMMENT '商家ID',
    `total_amount` DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
    `pay_amount` DECIMAL(10,2) NOT NULL COMMENT '实付金额',
    `discount_amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '优惠金额',
    `points_amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '豆币抵扣金额',
    `freight_amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '运费',
    `order_status` TINYINT NOT NULL DEFAULT 10 COMMENT '订单状态: 10-待支付 20-待发货 30-待收货 40-已完成 50-已取消 60-售后中',
    `pay_status` TINYINT DEFAULT 0 COMMENT '支付状态: 0-未支付 1-已支付',
    `payment_method` VARCHAR(20) COMMENT '支付方式: WECHAT/ALIPAY/POINTS',
    `receiver_name` VARCHAR(50) NOT NULL COMMENT '收货人姓名',
    `receiver_phone` VARCHAR(11) NOT NULL COMMENT '收货人电话',
    `receiver_address` VARCHAR(500) NOT NULL COMMENT '收货地址',
    `buyer_message` VARCHAR(200) COMMENT '买家留言',
    `is_group_buy` TINYINT DEFAULT 0 COMMENT '是否拼团订单: 1-是 0-否',
    `group_buy_id` BIGINT COMMENT '拼团ID',
    `paid_at` TIMESTAMP NULL COMMENT '支付时间',
    `shipped_at` TIMESTAMP NULL COMMENT '发货时间',
    `completed_at` TIMESTAMP NULL COMMENT '完成时间',
    `cancel_reason` VARCHAR(200) COMMENT '取消原因',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_merchant_id` (`merchant_id`),
    INDEX `idx_order_status` (`order_status`),
    INDEX `idx_pay_status` (`pay_status`),
    INDEX `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ========================================
-- 订单明细表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_order_item` (
    `item_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '明细ID',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `sku_id` BIGINT COMMENT 'SKU ID',
    `product_name` VARCHAR(200) NOT NULL COMMENT '商品名称',
    `product_image` VARCHAR(255) COMMENT '商品图片',
    `sku_attr` VARCHAR(200) COMMENT '规格属性',
    `price` DECIMAL(10,2) NOT NULL COMMENT '商品单价',
    `quantity` INT NOT NULL COMMENT '购买数量',
    `total_amount` DECIMAL(10,2) NOT NULL COMMENT '小计金额',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX `idx_order_id` (`order_id`),
    INDEX `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

-- ========================================
-- 购物车表 (Redis主存储，MySQL备份)
-- ========================================
CREATE TABLE IF NOT EXISTS `t_cart` (
    `cart_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '购物车ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `sku_id` BIGINT COMMENT 'SKU ID',
    `quantity` INT NOT NULL DEFAULT 1 COMMENT '数量',
    `selected` TINYINT DEFAULT 1 COMMENT '是否选中: 1-是 0-否',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY `uk_user_sku` (`user_id`, `sku_id`),
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';
