-- ============================================
-- MT5 后台管理系统 - 数据库初始化脚本
-- ============================================

SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS mt5_admin DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE mt5_admin;

-- 管理员表
DROP TABLE IF EXISTS t_admin;
CREATE TABLE t_admin (
    id            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    username      VARCHAR(64)  NOT NULL COMMENT '登录账号',
    password      VARCHAR(128) NOT NULL COMMENT '登录密码',
    created_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    last_login_time DATETIME     DEFAULT NULL COMMENT '最后登录时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 初始化默认管理员 (账号: admin, 密码: 123456)
INSERT INTO t_admin (username, password) VALUES ('admin', '123456');

-- 用户表
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id                    BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    serial_number         VARCHAR(32)  DEFAULT NULL COMMENT '序号',
    account_number        VARCHAR(64)  NOT NULL COMMENT '账号',
    username              VARCHAR(64)  DEFAULT NULL COMMENT '用户名',
    real_name             VARCHAR(64)  DEFAULT NULL COMMENT '真实姓名',
    email                 VARCHAR(128) DEFAULT NULL COMMENT '邮箱',
    phone                 VARCHAR(32)  DEFAULT NULL COMMENT '电话号码',
    id_type               VARCHAR(16)  DEFAULT NULL COMMENT '证件类型: 身份证/护照',
    id_number             VARCHAR(64)  DEFAULT NULL COMMENT '证件号（脱敏）',
    date_of_birth         DATE         DEFAULT NULL COMMENT '出生年月',
    nationality           VARCHAR(32)  DEFAULT NULL COMMENT '国籍',
    city                  VARCHAR(64)  DEFAULT NULL COMMENT '城市',
    state                 VARCHAR(64)  DEFAULT NULL COMMENT '洲/省',
    district              VARCHAR(64)  DEFAULT NULL COMMENT '县/区',
    street_house_number   VARCHAR(128) DEFAULT NULL COMMENT '街道门牌号',
    account_type          VARCHAR(16)  DEFAULT '真实' COMMENT '账户类型: 真实/模拟/代理',
    account_status        VARCHAR(16)  DEFAULT '正常' COMMENT '账户状态: 正常/冻结/禁用/归档',
    leverage_ratio        VARCHAR(16)  DEFAULT '1:100' COMMENT '杠杆倍数',
    net_asset_value       DECIMAL(18,2) DEFAULT 0.00 COMMENT '净值',
    available_margin      DECIMAL(18,2) DEFAULT 0.00 COMMENT '可用保证金',
    current_balance       DECIMAL(18,2) DEFAULT 0.00 COMMENT '当前余额',
    affiliated_agent      VARCHAR(64)  DEFAULT NULL COMMENT '所属代理',
    invitation_code       VARCHAR(32)  DEFAULT NULL COMMENT '邀请码',
    registration_time     DATETIME     DEFAULT NULL COMMENT '注册时间',
    account_opening_time  DATETIME     DEFAULT NULL COMMENT '开户时间',
    last_login_time       DATETIME     DEFAULT NULL COMMENT '最后登录时间',
    PRIMARY KEY (id),
    INDEX idx_account_number (account_number),
    INDEX idx_username (username),
    INDEX idx_account_status (account_status),
    INDEX idx_registration_time (registration_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 初始化 8 条示例数据
-- ============================================
INSERT INTO t_user (serial_number, account_number, username, real_name, email, phone, id_type, id_number, date_of_birth, nationality, city, state, district, street_house_number, account_type, account_status, leverage_ratio, net_asset_value, available_margin, current_balance, affiliated_agent, invitation_code, registration_time, account_opening_time, last_login_time) VALUES
('SN001', '10001', 'zhangsan', '张三', 'zhangsan@example.com', '+86138****1234', '身份证', '110101****1234', '1990-05-15', 'China', '北京', '北京市', '朝阳区', '建国路88号', '真实', '正常', '1:100', 52360.50, 31200.00, 48500.00, 'Agent_A01', 'INV001', '2024-01-10 09:30:00', '2024-01-12 14:00:00', '2026-02-27 08:15:00'),
('SN002', '10002', 'lisi', '李四', 'lisi@example.com', '+86139****5678', '身份证', '310101****5678', '1988-11-20', 'China', '上海', '上海市', '浦东新区', '陆家嘴环路100号', '真实', '正常', '1:200', 128900.00, 85600.00, 120000.00, 'Agent_A01', 'INV002', '2024-02-05 11:00:00', '2024-02-06 10:30:00', '2026-02-26 19:45:00'),
('SN003', '10003', 'wangwu', '王五', 'wangwu@example.com', '+1312****9012', '护照', 'E12****90', '1992-03-08', 'United States', 'New York', 'New York', 'Manhattan', '5th Ave 200', '真实', '冻结', '1:100', 8750.20, 3200.00, 7500.00, 'Agent_B02', 'INV003', '2024-03-15 16:20:00', '2024-03-18 09:00:00', '2026-01-10 12:30:00'),
('SN004', '10004', 'zhaoliu', '赵六', 'zhaoliu@example.com', '+86137****3456', '身份证', '440101****3456', '1995-07-22', 'China', '广州', '广东省', '天河区', '天河路385号', '模拟', '正常', '1:100', 100000.00, 100000.00, 100000.00, 'Agent_A01', 'INV004', '2024-04-01 08:45:00', NULL, '2026-02-25 14:20:00'),
('SN005', '10005', 'sunqi', '孙七', 'sunqi@example.com', '+86136****7890', '身份证', '320101****7890', '1985-12-01', 'China', '南京', '江苏省', '鼓楼区', '中山路18号', '真实', '正常', '1:50', 256800.00, 180000.00, 240000.00, 'Agent_C03', 'INV005', '2024-04-20 13:10:00', '2024-04-22 11:00:00', '2026-02-27 10:00:00'),
('SN006', '10006', 'zhouba', '周八', 'zhouba@example.com', '+86135****2345', '护照', 'G88****23', '1991-09-14', 'China', '深圳', '广东省', '南山区', '科技园南路58号', '真实', '禁用', '1:100', 0.00, 0.00, 0.00, 'Agent_B02', 'INV006', '2024-05-08 10:50:00', '2024-05-10 15:30:00', '2025-12-20 09:00:00'),
('SN007', '10007', 'wujiu', '吴九', 'wujiu@example.com', '+86134****6789', '身份证', '510101****6789', '1993-06-30', 'China', '成都', '四川省', '武侯区', '人民南路四段1号', '代理', '正常', '1:100', 520000.00, 350000.00, 500000.00, NULL, 'INV007', '2024-06-12 09:00:00', '2024-06-14 10:00:00', '2026-02-27 11:30:00'),
('SN008', '10008', 'zhengshi', '郑十', 'zhengshi@example.com', '+86133****0123', '身份证', '330101****0123', '1998-02-18', 'China', '杭州', '浙江省', '西湖区', '文三路269号', '真实', '归档', '1:100', 15600.00, 8200.00, 12000.00, 'Agent_A01', 'INV008', '2024-07-01 14:30:00', '2024-07-03 16:00:00', '2025-11-15 17:45:00');


DROP TABLE IF EXISTS t_auth;
CREATE TABLE t_auth (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    real_name VARCHAR(128) DEFAULT NULL COMMENT '真实姓名',
    id_number VARCHAR(128) DEFAULT NULL COMMENT '证件号',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='开户认证表';
INSERT INTO t_auth (real_name, id_number, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_freeze;
CREATE TABLE t_freeze (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    username VARCHAR(128) DEFAULT NULL COMMENT '用户名',
    reason VARCHAR(128) DEFAULT NULL COMMENT '冻结原因',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户冻结表';
INSERT INTO t_freeze (username, reason, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_bindcard;
CREATE TABLE t_bindcard (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    bank_name VARCHAR(128) DEFAULT NULL COMMENT '银行名称',
    card_number VARCHAR(128) DEFAULT NULL COMMENT '银行卡号',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='绑卡申请表';
INSERT INTO t_bindcard (bank_name, card_number, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_invite;
CREATE TABLE t_invite (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    inviter VARCHAR(128) DEFAULT NULL COMMENT '邀请人',
    invitee VARCHAR(128) DEFAULT NULL COMMENT '被邀请人',
    reward VARCHAR(128) DEFAULT NULL COMMENT '奖励金',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='邀请记录表';
INSERT INTO t_invite (inviter, invitee, reward) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_finance;
CREATE TABLE t_finance (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    type VARCHAR(128) DEFAULT NULL COMMENT '类型(出/入金)',
    amount DECIMAL(18,2) DEFAULT NULL COMMENT '金额',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='财务总览表';
INSERT INTO t_finance (type, amount, status) VALUES ('测试数据', 100.00, '测试数据');


DROP TABLE IF EXISTS t_trade;
CREATE TABLE t_trade (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    symbol VARCHAR(128) DEFAULT NULL COMMENT '交易对',
    buy_sell VARCHAR(128) DEFAULT NULL COMMENT '买/卖',
    volume DECIMAL(18,2) DEFAULT NULL COMMENT '交易量',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='交易总览表';
INSERT INTO t_trade (symbol, buy_sell, volume) VALUES ('测试数据', '测试数据', 100.00);


DROP TABLE IF EXISTS t_agent;
CREATE TABLE t_agent (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    agent_name VARCHAR(128) DEFAULT NULL COMMENT '代理名称',
    level VARCHAR(128) DEFAULT NULL COMMENT '代理级别',
    commission DECIMAL(18,2) DEFAULT NULL COMMENT '佣金比例',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代理总览表';
INSERT INTO t_agent (agent_name, level, commission) VALUES ('测试数据', '测试数据', 100.00);


DROP TABLE IF EXISTS t_settlement;
CREATE TABLE t_settlement (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    agent_name VARCHAR(128) DEFAULT NULL COMMENT '代理名称',
    amount DECIMAL(18,2) DEFAULT NULL COMMENT '结算金额',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='结算总览表';
INSERT INTO t_settlement (agent_name, amount, status) VALUES ('测试数据', 100.00, '测试数据');


DROP TABLE IF EXISTS t_marketing;
CREATE TABLE t_marketing (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    campaign_name VARCHAR(128) DEFAULT NULL COMMENT '活动名称',
    type VARCHAR(128) DEFAULT NULL COMMENT '活动类型',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='营销总览表';
INSERT INTO t_marketing (campaign_name, type, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_banner;
CREATE TABLE t_banner (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    title VARCHAR(128) DEFAULT NULL COMMENT '标题',
    img_url VARCHAR(128) DEFAULT NULL COMMENT '图片地址',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Banner总览表';
INSERT INTO t_banner (title, img_url, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_menu;
CREATE TABLE t_menu (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    menu_name VARCHAR(128) DEFAULT NULL COMMENT '菜单名称',
    path VARCHAR(128) DEFAULT NULL COMMENT '路由地址',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单总览表';
INSERT INTO t_menu (menu_name, path, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_permission;
CREATE TABLE t_permission (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    role_name VARCHAR(128) DEFAULT NULL COMMENT '角色名称',
    perm_code VARCHAR(128) DEFAULT NULL COMMENT '权限标示',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='权限总览表';
INSERT INTO t_permission (role_name, perm_code, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_role;
CREATE TABLE t_role (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    role_name VARCHAR(128) DEFAULT NULL COMMENT '角色名称',
    remark VARCHAR(128) DEFAULT NULL COMMENT '备注',
    status VARCHAR(128) DEFAULT NULL COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色总览表';
INSERT INTO t_role (role_name, remark, status) VALUES ('测试数据', '测试数据', '测试数据');


DROP TABLE IF EXISTS t_fund_flow;
CREATE TABLE t_fund_flow (
    id              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    user_id         BIGINT        NOT NULL COMMENT '用户 ID',
    account_number  VARCHAR(64)   NOT NULL COMMENT '用户账号',
    username        VARCHAR(64)   DEFAULT NULL COMMENT '用户名',
    flow_type       VARCHAR(32)   NOT NULL COMMENT '流水类型: 充值/提现/调账/手续费/其他/期初余额',
    amount          DECIMAL(18,2) NOT NULL COMMENT '变动金额(正为收入,负为支出)',
    balance_before  DECIMAL(18,2) NOT NULL COMMENT '变动前余额',
    balance_after   DECIMAL(18,2) NOT NULL COMMENT '变动后余额',
    operator        VARCHAR(64)   DEFAULT NULL COMMENT '操作人',
    reason          VARCHAR(512)  DEFAULT NULL COMMENT '操作原因/备注',
    create_time     DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
    PRIMARY KEY (id),
    INDEX idx_user_id (user_id),
    INDEX idx_account_number (account_number),
    INDEX idx_flow_type (flow_type),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资金流水表';


DROP TABLE IF EXISTS t_system;
CREATE TABLE t_system (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
    config_key VARCHAR(128) DEFAULT NULL COMMENT '配置键',
    config_value VARCHAR(128) DEFAULT NULL COMMENT '配置值',
    remark VARCHAR(128) DEFAULT NULL COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统总览表';
INSERT INTO t_system (config_key, config_value, remark) VALUES ('测试数据', '测试数据', '测试数据');
