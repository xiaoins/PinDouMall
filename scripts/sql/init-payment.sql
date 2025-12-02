-- ====================================
-- 拼豆商城 - 支付服务数据库初始化脚本
-- 数据库: pindoumall_payment
-- 创建时间: 2025-12-03
-- ====================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `pindoumall_payment` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `pindoumall_payment`;

-- ====================================
-- 支付记录表
-- ====================================
DROP TABLE IF EXISTS `t_payment`;
CREATE TABLE `t_payment` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '支付记录ID',
    `payment_no` VARCHAR(64) NOT NULL COMMENT '支付单号',
    `business_order_no` VARCHAR(64) NOT NULL COMMENT '业务订单号',
    `payment_type` VARCHAR(32) NOT NULL COMMENT '支付类型: order-订单支付, recharge-充值支付, membership-会员支付',
    `payment_method` VARCHAR(32) NOT NULL COMMENT '支付方式: alipay-支付宝, wechat-微信, balance-余额',
    `amount` DECIMAL(10, 2) NOT NULL COMMENT '支付金额（单位：元）',
    `status` INT(2) NOT NULL DEFAULT 0 COMMENT '支付状态: 0-待支付, 1-支付中, 2-支付成功, 3-支付失败, 4-已取消, 5-已关闭, 6-退款中, 7-已退款, 8-部分退款',
    `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
    `channel_trade_no` VARCHAR(128) DEFAULT NULL COMMENT '支付渠道交易号（第三方支付平台的交易流水号）',
    `channel_order_no` VARCHAR(128) DEFAULT NULL COMMENT '支付渠道订单号（商户订单号）',
    `channel_user_id` VARCHAR(128) DEFAULT NULL COMMENT '支付渠道用户标识',
    `payment_time` DATETIME DEFAULT NULL COMMENT '支付完成时间',
    `expire_time` DATETIME DEFAULT NULL COMMENT '支付过期时间',
    `refund_amount` DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT '退款金额（累计退款金额）',
    `refund_count` INT(4) NOT NULL DEFAULT 0 COMMENT '退款次数',
    `description` VARCHAR(256) DEFAULT NULL COMMENT '支付描述（商品描述）',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '支付备注',
    `notify_status` INT(2) NOT NULL DEFAULT 0 COMMENT '回调通知状态: 0-未通知, 1-通知成功, 2-通知失败',
    `notify_count` INT(4) NOT NULL DEFAULT 0 COMMENT '回调通知次数',
    `last_notify_time` DATETIME DEFAULT NULL COMMENT '最后一次回调时间',
    `client_ip` VARCHAR(64) DEFAULT NULL COMMENT '客户端IP地址',
    `channel_response` TEXT DEFAULT NULL COMMENT '支付渠道返回的原始数据（JSON格式）',
    `extend_info` TEXT DEFAULT NULL COMMENT '扩展字段（JSON格式，存储额外信息）',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除标记: 0-未删除, 1-已删除',
    `version` INT(8) NOT NULL DEFAULT 0 COMMENT '版本号（乐观锁）',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_payment_no` (`payment_no`),
    KEY `idx_business_order_no` (`business_order_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_channel_trade_no` (`channel_trade_no`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='支付记录表';

-- ====================================
-- 初始化测试数据（可选，仅用于开发测试）
-- ====================================
-- 测试支付记录
INSERT INTO `t_payment` (
    `payment_no`, `business_order_no`, `payment_type`, `payment_method`, 
    `amount`, `status`, `user_id`, `description`, `client_ip`
) VALUES 
(
    'PAY202512030001000001', 
    'ORD202512030001000001', 
    'order', 
    'alipay', 
    99.99, 
    0, 
    1, 
    '拼豆商城-测试商品', 
    '192.168.1.100'
);

-- ====================================
-- 说明文档
-- ====================================
-- 1. 支付单号生成规则: PAY + yyyyMMddHHmmss + 6位随机数
-- 2. 支付状态流转:
--    待支付(0) -> 支付中(1) -> 支付成功(2)
--    待支付(0) -> 已取消(4)
--    待支付(0) -> 已关闭(5)
--    支付成功(2) -> 退款中(6) -> 已退款(7)
--    支付成功(2) -> 部分退款(8)
-- 3. 退款说明:
--    - 支持部分退款和多次退款
--    - refund_amount 记录累计退款金额
--    - refund_count 记录退款次数
-- 4. 回调通知:
--    - notify_status: 记录回调通知状态
--    - notify_count: 记录回调次数（支付宝会重复通知）
--    - 必须保证回调处理的幂等性
-- 5. 索引说明:
--    - payment_no: 唯一索引，用于快速查询支付单
--    - business_order_no: 普通索引，用于根据业务订单号查询
--    - user_id: 普通索引，用于查询用户的支付记录
--    - channel_trade_no: 普通索引，用于根据第三方交易号查询
--    - status: 普通索引，用于查询特定状态的支付记录
--    - create_time: 普通索引，用于按时间查询
