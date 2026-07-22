-- ----------------------------
-- Task 16.1: mall_balance_log (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task16_balance_log.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_balance_log;
CREATE TABLE mall_balance_log (
  log_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'log id',
  member_id       bigint(20)      NOT NULL                   COMMENT 'member id',
  change_type     char(1)         NOT NULL                   COMMENT '0 recharge 1 consume 2 refund',
  change_amount   decimal(10,2)   NOT NULL                   COMMENT 'change amount (positive)',
  before_balance  decimal(10,2)   DEFAULT 0.00               COMMENT 'balance before change',
  after_balance   decimal(10,2)   DEFAULT 0.00               COMMENT 'balance after change',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (log_id),
  KEY idx_member_id (member_id),
  KEY idx_change_type (change_type),
  KEY idx_create_time (create_time)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='member balance log';

-- Test data aligned with mall_member.balance (1001=100, 1002=50, 1003=0, 1004=200)
INSERT INTO mall_balance_log (log_id, member_id, change_type, change_amount, before_balance, after_balance, create_by, create_time, remark) VALUES
(1,  1001, '0', 200.00,   0.00, 200.00, 'admin', DATE_SUB(sysdate(), INTERVAL 28 DAY), CONVERT(UNHEX('E4BD99E9A29DE58585E580BC') USING utf8mb4)),
(2,  1001, '1', 150.00, 200.00,  50.00, 'admin', DATE_SUB(sysdate(), INTERVAL 25 DAY), CONVERT(UNHEX('E8AEA2E58D95E694AFE4BB98') USING utf8mb4)),
(3,  1001, '0',  50.00,  50.00, 100.00, 'admin', DATE_SUB(sysdate(), INTERVAL 20 DAY), CONVERT(UNHEX('E4BD99E9A29DE58585E580BC') USING utf8mb4)),
(4,  1002, '0', 300.00,   0.00, 300.00, 'admin', DATE_SUB(sysdate(), INTERVAL 18 DAY), CONVERT(UNHEX('E4BD99E9A29DE58585E580BC') USING utf8mb4)),
(5,  1002, '1', 280.00, 300.00,  20.00, 'admin', DATE_SUB(sysdate(), INTERVAL 15 DAY), CONVERT(UNHEX('E8AEA2E58D95E694AFE4BB98') USING utf8mb4)),
(6,  1002, '2',  30.00,  20.00,  50.00, 'admin', DATE_SUB(sysdate(), INTERVAL 12 DAY), CONVERT(UNHEX('E594AEE5908EE98080E6ACBE') USING utf8mb4)),
(7,  1003, '0', 100.00,   0.00, 100.00, 'admin', DATE_SUB(sysdate(), INTERVAL 14 DAY), CONVERT(UNHEX('E4BD99E9A29DE58585E580BC') USING utf8mb4)),
(8,  1003, '1', 100.00, 100.00,   0.00, 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E8AEA2E58D95E694AFE4BB98') USING utf8mb4)),
(9,  1004, '0', 500.00,   0.00, 500.00, 'admin', DATE_SUB(sysdate(), INTERVAL 11 DAY), CONVERT(UNHEX('E4BD99E9A29DE58585E580BC') USING utf8mb4)),
(10, 1004, '1', 300.00, 500.00, 200.00, 'admin', DATE_SUB(sysdate(), INTERVAL 8 DAY),  CONVERT(UNHEX('E8AEA2E58D95E694AFE4BB98') USING utf8mb4)),
(11, 1004, '2',  50.00, 200.00, 250.00, 'admin', DATE_SUB(sysdate(), INTERVAL 6 DAY),  CONVERT(UNHEX('E98080E6ACBEE8BF94E8BF98') USING utf8mb4)),
(12, 1004, '1',  50.00, 250.00, 200.00, 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY),  CONVERT(UNHEX('E8AEA2E58D95E694AFE4BB98') USING utf8mb4)),
(13, 1001, '2',  20.00, 100.00, 120.00, 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY),  CONVERT(UNHEX('E98080E6ACBEE8BF94E8BF98') USING utf8mb4)),
(14, 1001, '1',  20.00, 120.00, 100.00, 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY),  CONVERT(UNHEX('E7AEA1E79086E59198E8B083E695B4') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3018 OR menu_id BETWEEN 3271 AND 3275;
DELETE FROM sys_menu WHERE menu_id = 3018 OR menu_id BETWEEN 3271 AND 3275;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3018, CONVERT(UNHEX('E4BD99E9A29DE6B581E6B0B4') USING utf8mb4), 3000, 18, 'balanceLog', 'mall/balanceLog/index', '', '', 1, 0, 'C', '0', '0', 'mall:balanceLog:list', 'money', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3271, CONVERT(UNHEX('E4BD99E9A29DE6B581E6B0B4E69FA5E8AFA2') USING utf8mb4), 3018, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:balanceLog:query',  '#', 'admin', sysdate(), ''),
(3272, CONVERT(UNHEX('E4BD99E9A29DE6B581E6B0B4E696B0E5A29E') USING utf8mb4), 3018, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:balanceLog:add',    '#', 'admin', sysdate(), ''),
(3273, CONVERT(UNHEX('E4BD99E9A29DE6B581E6B0B4E4BFAEE694B9') USING utf8mb4), 3018, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:balanceLog:edit',   '#', 'admin', sysdate(), ''),
(3274, CONVERT(UNHEX('E4BD99E9A29DE6B581E6B0B4E588A0E999A4') USING utf8mb4), 3018, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:balanceLog:remove', '#', 'admin', sysdate(), ''),
(3275, CONVERT(UNHEX('E4BD99E9A29DE6B581E6B0B4E5AFBCE587BA') USING utf8mb4), 3018, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:balanceLog:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3018), (1, 3271), (1, 3272), (1, 3273), (1, 3274), (1, 3275);
