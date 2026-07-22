-- ----------------------------
-- Task 22.1: mall_pay_log (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task22_pay_log.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_pay_log;
CREATE TABLE mall_pay_log (
  log_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'log id',
  order_id        bigint(20)      NOT NULL                   COMMENT 'order id',
  pay_no          varchar(64)     NOT NULL                   COMMENT 'payment serial no',
  pay_type        char(1)         NOT NULL                   COMMENT '1 wechat 2 alipay 3 balance 4 bank',
  amount          decimal(10,2)   NOT NULL                   COMMENT 'pay amount',
  pay_status      char(1)         DEFAULT '0'                COMMENT '0 pending 1 success 2 failed 3 refunded',
  refund_amount   decimal(10,2)   DEFAULT 0.00               COMMENT 'refund amount',
  pay_time        datetime                                   COMMENT 'pay time',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (log_id),
  UNIQUE KEY uk_pay_no (pay_no),
  KEY idx_order_id (order_id),
  KEY idx_pay_status (pay_status),
  KEY idx_pay_time (pay_time)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='payment log';

-- Test data aligned with mall_order (order 1 unpaid, 2~4 paid)
INSERT INTO mall_pay_log (log_id, order_id, pay_no, pay_type, amount, pay_status, refund_amount, pay_time, create_by, create_time, remark) VALUES
(1,  2, 'PAY202607080001', '1', 17908.00, '1', 0.00,    '2026-07-14 09:46:44', 'admin', DATE_SUB(sysdate(), INTERVAL 12 DAY), CONVERT(UNHEX('E5BEAEE4BFA1E694AFE4BB98') USING utf8mb4)),
(2,  3, 'PAY202607100001', '2',  5999.00, '1', 0.00,    '2026-07-12 09:46:44', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E694AFE4BB98E5AE9D') USING utf8mb4)),
(3,  4, 'PAY202607120001', '3',   909.00, '1', 100.00,  '2026-07-08 09:46:44', 'admin', DATE_SUB(sysdate(), INTERVAL 8 DAY),  CONVERT(UNHEX('E4BD99E9A29DE694AFE4BB98') USING utf8mb4)),
(4,  1, 'PAY202607010001', '1',  8999.00, '0', 0.00,    NULL,                  'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY),  CONVERT(UNHEX('E5BE85E694AFE4BB98') USING utf8mb4)),
(5,  1, 'PAY202607010002', '2',  8999.00, '2', 0.00,    NULL,                  'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY),  CONVERT(UNHEX('E694AFE4BB98E5A4B1E8B4A5') USING utf8mb4)),
(6,  4, 'REF202607150001', '1',   100.00, '3', 100.00,  '2026-07-15 10:00:00', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY),  CONVERT(UNHEX('E98080E6ACBEE6B581E6B0B4') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3024 OR menu_id BETWEEN 3331 AND 3335;
DELETE FROM sys_menu WHERE menu_id = 3024 OR menu_id BETWEEN 3331 AND 3335;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3024, CONVERT(UNHEX('E694AFE4BB98E6B581E6B0B4') USING utf8mb4), 3000, 24, 'payLog', 'mall/payLog/index', '', '', 1, 0, 'C', '0', '0', 'mall:payLog:list', 'money', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3331, CONVERT(UNHEX('E694AFE4BB98E6B581E6B0B4E69FA5E8AFA2') USING utf8mb4), 3024, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:payLog:query',  '#', 'admin', sysdate(), ''),
(3332, CONVERT(UNHEX('E694AFE4BB98E6B581E6B0B4E696B0E5A29E') USING utf8mb4), 3024, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:payLog:add',    '#', 'admin', sysdate(), ''),
(3333, CONVERT(UNHEX('E694AFE4BB98E6B581E6B0B4E4BFAEE694B9') USING utf8mb4), 3024, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:payLog:edit',   '#', 'admin', sysdate(), ''),
(3334, CONVERT(UNHEX('E694AFE4BB98E6B581E6B0B4E588A0E999A4') USING utf8mb4), 3024, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:payLog:remove', '#', 'admin', sysdate(), ''),
(3335, CONVERT(UNHEX('E694AFE4BB98E6B581E6B0B4E5AFBCE587BA') USING utf8mb4), 3024, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:payLog:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3024), (1, 3331), (1, 3332), (1, 3333), (1, 3334), (1, 3335);
