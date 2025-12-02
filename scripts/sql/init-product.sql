-- ========================================
-- PinDou Mall - 商品服务数据库初始化脚本
-- 数据库名称: pindoumall_product
-- ========================================

CREATE DATABASE IF NOT EXISTS pindoumall_product DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE pindoumall_product;

-- ========================================
-- 商品分类表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_category` (
    `category_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
    `category_name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `parent_id` BIGINT DEFAULT 0 COMMENT '父分类ID, 0表示一级分类',
    `level` TINYINT DEFAULT 1 COMMENT '分类层级: 1-一级 2-二级 3-三级',
    `sort_order` INT DEFAULT 0 COMMENT '排序号',
    `icon` VARCHAR(255) COMMENT '分类图标',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_parent_id` (`parent_id`),
    INDEX `idx_level` (`level`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类表';

-- ========================================
-- 品牌表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_brand` (
    `brand_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '品牌ID',
    `brand_name` VARCHAR(100) NOT NULL COMMENT '品牌名称',
    `brand_logo` VARCHAR(255) COMMENT '品牌Logo',
    `brand_desc` VARCHAR(500) COMMENT '品牌描述',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='品牌表';

-- ========================================
-- 商品表 (SPU)
-- ========================================
CREATE TABLE IF NOT EXISTS `t_product` (
    `product_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '商品ID',
    `spu_code` VARCHAR(50) NOT NULL UNIQUE COMMENT 'SPU编码',
    `product_name` VARCHAR(200) NOT NULL COMMENT '商品名称',
    `category_id` BIGINT NOT NULL COMMENT '分类ID',
    `brand_id` BIGINT COMMENT '品牌ID',
    `merchant_id` BIGINT NOT NULL COMMENT '商家ID',
    `price` DECIMAL(10,2) NOT NULL COMMENT '售价',
    `original_price` DECIMAL(10,2) COMMENT '原价',
    `stock` INT DEFAULT 0 COMMENT '库存数量',
    `sales_count` INT DEFAULT 0 COMMENT '销量',
    `main_image` VARCHAR(255) COMMENT '主图URL',
    `images` TEXT COMMENT '商品图片(JSON数组)',
    `description` TEXT COMMENT '商品描述',
    `detail` TEXT COMMENT '商品详情(富文本)',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 1-上架 0-下架',
    `is_group_buy` TINYINT DEFAULT 0 COMMENT '是否支持拼团: 1-是 0-否',
    `group_price` DECIMAL(10,2) COMMENT '拼团价',
    `group_num` INT DEFAULT 2 COMMENT '成团人数',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_category_id` (`category_id`),
    INDEX `idx_brand_id` (`brand_id`),
    INDEX `idx_merchant_id` (`merchant_id`),
    INDEX `idx_status` (`status`),
    INDEX `idx_is_group_buy` (`is_group_buy`),
    INDEX `idx_sales_count` (`sales_count`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表(SPU)';

-- ========================================
-- 商品SKU表
-- ========================================
CREATE TABLE IF NOT EXISTS `t_product_sku` (
    `sku_id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'SKU_ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `sku_code` VARCHAR(50) NOT NULL UNIQUE COMMENT 'SKU编码',
    `sku_name` VARCHAR(200) NOT NULL COMMENT 'SKU名称',
    `sku_attr` VARCHAR(200) COMMENT '规格属性(JSON)',
    `price` DECIMAL(10,2) NOT NULL COMMENT '售价',
    `stock` INT DEFAULT 0 COMMENT '库存',
    `image` VARCHAR(255) COMMENT 'SKU图片',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 1-启用 0-禁用',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品SKU表';

-- ========================================
-- 初始化分类数据
-- ========================================
INSERT INTO `t_category` (`category_name`, `parent_id`, `level`, `sort_order`) VALUES
('数码电器', 0, 1, 1),
('手机通讯', 1, 2, 1),
('电脑办公', 1, 2, 2),
('家用电器', 0, 1, 2),
('服饰鞋包', 0, 1, 3),
('食品生鲜', 0, 1, 4);

-- ========================================
-- 初始化品牌数据
-- ========================================
INSERT INTO `t_brand` (`brand_name`, `brand_desc`) VALUES
('Apple', '苹果品牌'),
('Huawei', '华为品牌'),
('Xiaomi', '小米品牌'),
('Nike', '耐克品牌'),
('Adidas', '阿迪达斯品牌');

-- ========================================
-- 初始化测试商品数据
-- ========================================
INSERT INTO `t_product` (`spu_code`, `product_name`, `category_id`, `brand_id`, `merchant_id`, `price`, `original_price`, `stock`, `sales_count`, `main_image`, `status`, `is_group_buy`, `group_price`, `group_num`) VALUES
('SPU001', 'iPhone 15 Pro 256GB', 2, 1, 1, 7999.00, 8999.00, 100, 50, 'https://cdn.pindoumall.com/iphone15.jpg', 1, 1, 7699.00, 3),
('SPU002', 'Huawei Mate 60 Pro 512GB', 2, 2, 1, 6999.00, 7999.00, 80, 30, 'https://cdn.pindoumall.com/mate60.jpg', 1, 1, 6699.00, 2),
('SPU003', '小米14 Ultra 16GB+512GB', 2, 3, 1, 5999.00, 6499.00, 150, 100, 'https://cdn.pindoumall.com/mi14.jpg', 1, 0, NULL, NULL);
