-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS trading_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE trading_platform;

-- 删除旧表（如果存在）
DROP TABLE IF EXISTS `orders`;
DROP TABLE IF EXISTS `product`;
DROP TABLE IF EXISTS `user`;
DROP TABLE IF EXISTS `category`;
DROP TABLE IF EXISTS `message`;

-- 用户表
CREATE TABLE `user` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `username` VARCHAR(50) NOT NULL UNIQUE,
  `password` VARCHAR(255) NOT NULL,
  `phone` VARCHAR(20) UNIQUE,
  `avatar` VARCHAR(255),
  `address` VARCHAR(255),
  `points` INT DEFAULT 0,
  `publish_count` INT DEFAULT 0,
  `sold_count` INT DEFAULT 0,
  `role` VARCHAR(20) DEFAULT 'user',
  `status` INT DEFAULT 1,
  `create_time` DATETIME,
  `last_login_time` DATETIME
);

-- 分类表
CREATE TABLE `category` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(50) NOT NULL
);

-- 商品表
CREATE TABLE `product` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `title` VARCHAR(255) NOT NULL,
  `description` VARCHAR(1000),
  `price` DECIMAL(10,2) NOT NULL,
  `user_id` BIGINT NOT NULL,
  `category_id` BIGINT NOT NULL,
  `images` VARCHAR(255),
  `view_count` INT DEFAULT 0,
  `favorite_count` INT DEFAULT 0,
  `status` VARCHAR(20) DEFAULT '在售',
  `stock` INT DEFAULT 1,
  `condition` VARCHAR(50),
  `location` VARCHAR(100),
  `create_time` DATETIME,
  `update_time` DATETIME
);

-- 订单表
CREATE TABLE `orders` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `order_no` VARCHAR(50) UNIQUE NOT NULL,
  `product_id` BIGINT NOT NULL,
  `buyer_id` BIGINT NOT NULL,
  `seller_id` BIGINT NOT NULL,
  `total_amount` DECIMAL(10,2) NOT NULL,
  `status` VARCHAR(20) DEFAULT '待付款',
  `receiver_name` VARCHAR(50),
  `receiver_phone` VARCHAR(20),
  `receiver_address` VARCHAR(255),
  `buyer_remark` VARCHAR(255),
  `seller_remark` VARCHAR(255),
  `pay_time` DATETIME,
  `ship_time` DATETIME,
  `confirm_time` DATETIME,
  `create_time` DATETIME
);

-- 消息表
CREATE TABLE `message` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `from_user_id` BIGINT NOT NULL,
  `to_user_id` BIGINT NOT NULL,
  `product_id` BIGINT,
  `content` TEXT NOT NULL,
  `is_read` TINYINT DEFAULT 0,
  `create_time` DATETIME
);

-- 插入默认分类
INSERT INTO `category` (`name`) VALUES 
('数码电子'), 
('家用电器'), 
('服装鞋包'), 
('图书影音'), 
('运动户外'), 
('家居生活'), 
('美妆个护'), 
('其他');

-- 验证表是否创建成功
SHOW TABLES;