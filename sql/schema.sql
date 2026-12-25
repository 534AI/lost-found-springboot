-- 创建数据库
CREATE DATABASE IF NOT EXISTS lost_found DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lost_found;
-- 用户表
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT 'BCrypt加密密码',
    role VARCHAR(30) NOT NULL COMMENT '角色 ROLE_USER/ROLE_ADMIN',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
-- 失物表
DROP TABLE IF EXISTS lost_item;
CREATE TABLE lost_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    create_user_id BIGINT NULL COMMENT '发布人ID',
    item_name VARCHAR(100) NOT NULL COMMENT '物品名称',
    item_desc VARCHAR(500) COMMENT '物品描述',
    place VARCHAR(100) COMMENT '丢失地点',
    lost_time DATETIME COMMENT '丢失时间',
    contact VARCHAR(50) COMMENT '联系方式',
    status TINYINT DEFAULT 0 COMMENT '0待认领 1已认领',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
-- 借用物品表
DROP TABLE IF EXISTS borrow_item;
CREATE TABLE borrow_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    create_user_id BIGINT NULL COMMENT '发布人ID',
    name VARCHAR(100) NOT NULL COMMENT '物品名称',
    num INT NOT NULL COMMENT '库存',
    location VARCHAR(100) COMMENT '存放位置',
    place VARCHAR(100) COMMENT '借用地点',
    item_desc VARCHAR(500) COMMENT '描述',
    status TINYINT DEFAULT 0 COMMENT '0借用中 1已归还',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;