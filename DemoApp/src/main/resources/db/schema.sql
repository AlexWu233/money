-- 创建数据库
CREATE DATABASE IF NOT EXISTS demo_app DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE mobile_approval_db;

-- 用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '电话',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 审批数据表
CREATE TABLE IF NOT EXISTS `approval_data` (
    `tid` BIGINT NOT NULL AUTO_INCREMENT COMMENT '审批编号',
    `nid` BIGINT DEFAULT NULL COMMENT '节点编号',
    `trade_id` VARCHAR(50) DEFAULT NULL COMMENT '交易编号',
    `ty` VARCHAR(10) DEFAULT NULL COMMENT '交易方向',
    `or_date` DATE DEFAULT NULL COMMENT '交易日期',
    `cash_direction` VARCHAR(10) DEFAULT NULL COMMENT '资金流向：IN-流入，OUT-流出',
    `counterparty` VARCHAR(100) DEFAULT NULL COMMENT '交易对手',
    `internal_code` VARCHAR(50) DEFAULT NULL COMMENT '内证',
    `market` VARCHAR(20) DEFAULT NULL COMMENT '交易市场',
    `bond` VARCHAR(50) DEFAULT NULL COMMENT '债券',
    `amount` DECIMAL(18,2) DEFAULT NULL COMMENT '金额',
    `status` VARCHAR(20) DEFAULT 'PENDING' COMMENT '状态：PENDING-待审批，APPROVED-已审批，REJECTED-已拒绝',
    `group_code` VARCHAR(20) DEFAULT NULL COMMENT '组合编码',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`tid`),
    KEY `idx_group_code` (`group_code`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批数据表';

-- 审批流程表
CREATE TABLE IF NOT EXISTS `approval_flow` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `tid` BIGINT NOT NULL COMMENT '审批编号',
    `parent_id` BIGINT DEFAULT 0 COMMENT '父节点ID',
    `node_name` VARCHAR(50) DEFAULT NULL COMMENT '节点名称',
    `node_code` VARCHAR(50) DEFAULT NULL COMMENT '节点编码',
    `level` INT DEFAULT 1 COMMENT '层级',
    `status` VARCHAR(20) DEFAULT 'PENDING' COMMENT '状态：PENDING-待处理，COMPLETED-已完成',
    `operator` VARCHAR(50) DEFAULT NULL COMMENT '操作人',
    `operation_time` DATETIME DEFAULT NULL COMMENT '操作时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    KEY `idx_tid` (`tid`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批流程表';

-- 审批日志表
CREATE TABLE IF NOT EXISTS `approval_log` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `tid` BIGINT NOT NULL COMMENT '审批编号',
    `operation` VARCHAR(50) DEFAULT NULL COMMENT '操作',
    `operator` VARCHAR(50) DEFAULT NULL COMMENT '操作人',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `operation_time` DATETIME DEFAULT NULL COMMENT '操作时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    KEY `idx_tid` (`tid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批日志表';

-- 限额检查表
CREATE TABLE IF NOT EXISTS `limit_check` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `limit_type` VARCHAR(20) DEFAULT NULL COMMENT '限额类型',
    `limit_code` VARCHAR(50) NOT NULL COMMENT '限额编码',
    `limit_amount` DECIMAL(18,2) DEFAULT NULL COMMENT '限额金额',
    `used_amount` DECIMAL(18,2) DEFAULT 0 COMMENT '已用金额',
    `available_amount` DECIMAL(18,2) DEFAULT NULL COMMENT '可用金额',
    `status` VARCHAR(20) DEFAULT 'ACTIVE' COMMENT '状态：ACTIVE-有效，INACTIVE-无效',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_limit_code` (`limit_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='限额检查表';

-- 审批分组表
CREATE TABLE IF NOT EXISTS `approval_group` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `group_code` VARCHAR(20) NOT NULL COMMENT '组合编码',
    `group_name` VARCHAR(50) DEFAULT NULL COMMENT '组合名称',
    `data_count` INT DEFAULT 0 COMMENT '数据数量',
    `status` VARCHAR(20) DEFAULT 'ACTIVE' COMMENT '状态',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_group_code` (`group_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批分组表';
