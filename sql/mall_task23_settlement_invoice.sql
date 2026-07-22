-- ----------------------------
-- Task 23.1: mall_settlement + mall_invoice (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task23_settlement_invoice.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_invoice;
DROP TABLE IF EXISTS mall_settlement;

CREATE TABLE mall_settlement (
  settlement_id     bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'settlement id',
  merchant_id       bigint(20)      NOT NULL                   COMMENT 'merchant id',
  period            varchar(20)     NOT NULL                   COMMENT 'settlement period e.g. 2026-07',
  order_amount      decimal(12,2)   DEFAULT 0.00               COMMENT 'total order amount',
  commission_amount decimal(12,2)   DEFAULT 0.00               COMMENT 'platform commission',
  settle_amount     decimal(12,2)   DEFAULT 0.00               COMMENT 'amount to settle',
  status            char(1)         DEFAULT '0'                COMMENT '0 pending 1 settled 2 rejected',
  create_by         varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time       datetime                                   COMMENT 'create time',
  update_by         varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time       datetime                                   COMMENT 'update time',
  remark            varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (settlement_id),
  KEY idx_merchant_id (merchant_id),
  KEY idx_period (period),
  KEY idx_status (status)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='merchant settlement';

CREATE TABLE mall_invoice (
  invoice_id        bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'invoice id',
  order_id          bigint(20)      NOT NULL                   COMMENT 'order id',
  member_id         bigint(20)      NOT NULL                   COMMENT 'member id',
  invoice_type      char(1)         DEFAULT '1'                COMMENT '1 personal 2 company',
  title             varchar(100)    NOT NULL                   COMMENT 'invoice title',
  tax_no            varchar(30)     DEFAULT ''                 COMMENT 'tax number for company',
  amount            decimal(10,2)   NOT NULL                   COMMENT 'invoice amount',
  status            char(1)         DEFAULT '0'                COMMENT '0 pending 1 issued 2 rejected',
  create_by         varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time       datetime                                   COMMENT 'create time',
  update_by         varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time       datetime                                   COMMENT 'update time',
  remark            varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (invoice_id),
  KEY idx_order_id (order_id),
  KEY idx_member_id (member_id),
  KEY idx_status (status)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='invoice request';

-- merchant_id 1~3 are placeholders until task 26
INSERT INTO mall_settlement (settlement_id, merchant_id, period, order_amount, commission_amount, settle_amount, status, create_by, create_time, remark) VALUES
(1, 1, '2026-06', 50000.00, 5000.00, 45000.00, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 20 DAY), CONVERT(UNHEX('E585ADE69C88E7BB93E7AE97') USING utf8mb4)),
(2, 2, '2026-06', 30000.00, 3000.00, 27000.00, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 18 DAY), CONVERT(UNHEX('E585ADE69C88E7BB93E7AE97') USING utf8mb4)),
(3, 1, '2026-07', 25000.00, 2500.00, 22500.00, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E4B883E69C88E7BB93E7AE97') USING utf8mb4)),
(4, 3, '2026-07', 12000.00, 1200.00, 10800.00, '2', 'admin', DATE_SUB(sysdate(), INTERVAL 8 DAY),  CONVERT(UNHEX('E695B0E68DAEE5BC82E5B8B8') USING utf8mb4));

INSERT INTO mall_invoice (invoice_id, order_id, member_id, invoice_type, title, tax_no, amount, status, create_by, create_time, remark) VALUES
(1, 2, 1002, '1', CONVERT(UNHEX('E69D8EE59B9B') USING utf8mb4), '', 17908.00, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 12 DAY), CONVERT(UNHEX('E794B5E5AD90E699AEE9809AE58F91E794A8') USING utf8mb4)),
(2, 3, 1003, '2', CONVERT(UNHEX('E69F90E69F90E7A791E68A80E69C89E99990E585ACE58FB8') USING utf8mb4), '91310000MA1K3XXX', 5999.00, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), ''),
(3, 4, 1004, '1', CONVERT(UNHEX('E8B5B5E585AD') USING utf8mb4), '', 909.00, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 6 DAY),  CONVERT(UNHEX('E5BE85E5BC80E7A5A8') USING utf8mb4)),
(4, 2, 1002, '2', CONVERT(UNHEX('E69D8EE59B9BE4BC81E4B89A') USING utf8mb4), '91310000MA2K5YYY', 17908.00, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY),  CONVERT(UNHEX('E5BE85E5BC80E7A5A8') USING utf8mb4)),
(5, 3, 1003, '1', CONVERT(UNHEX('E78E8BE4BA94') USING utf8mb4), '', 5999.00, '2', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY),  CONVERT(UNHEX('E4BFE1E681AFE99499E8AFAF') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id IN (3025, 3026) OR menu_id BETWEEN 3341 AND 3345 OR menu_id BETWEEN 3351 AND 3355;
DELETE FROM sys_menu WHERE menu_id IN (3025, 3026) OR menu_id BETWEEN 3341 AND 3345 OR menu_id BETWEEN 3351 AND 3355;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3025, CONVERT(UNHEX('E7BB93E7AE97E58D95') USING utf8mb4), 3000, 25, 'settlement', 'mall/settlement/index', '', '', 1, 0, 'C', '0', '0', 'mall:settlement:list', 'chart', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3341, CONVERT(UNHEX('E7BB93E7AE97E58D95E69FA5E8AFA2') USING utf8mb4), 3025, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:settlement:query',  '#', 'admin', sysdate(), ''),
(3342, CONVERT(UNHEX('E7BB93E7AE97E58D95E696B0E5A29E') USING utf8mb4), 3025, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:settlement:add',    '#', 'admin', sysdate(), ''),
(3343, CONVERT(UNHEX('E7BB93E7AE97E58D95E4BFAEE694B9') USING utf8mb4), 3025, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:settlement:edit',   '#', 'admin', sysdate(), ''),
(3344, CONVERT(UNHEX('E7BB93E7AE97E58D95E588A0E999A4') USING utf8mb4), 3025, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:settlement:remove', '#', 'admin', sysdate(), ''),
(3345, CONVERT(UNHEX('E7BB93E7AE97E58D95E5AFBCE587BA') USING utf8mb4), 3025, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:settlement:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3026, CONVERT(UNHEX('E58F91E7A5A8E7AEA1E79086') USING utf8mb4), 3000, 26, 'invoice', 'mall/invoice/index', '', '', 1, 0, 'C', '0', '0', 'mall:invoice:list', 'documentation', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3351, CONVERT(UNHEX('E58F91E7A5A8E7AEA1E79086E69FA5E8AFA2') USING utf8mb4), 3026, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:invoice:query',  '#', 'admin', sysdate(), ''),
(3352, CONVERT(UNHEX('E58F91E7A5A8E7AEA1E79086E696B0E5A29E') USING utf8mb4), 3026, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:invoice:add',    '#', 'admin', sysdate(), ''),
(3353, CONVERT(UNHEX('E58F91E7A5A8E7AEA1E79086E4BFAEE694B9') USING utf8mb4), 3026, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:invoice:edit',   '#', 'admin', sysdate(), ''),
(3354, CONVERT(UNHEX('E58F91E7A5A8E7AEA1E79086E588A0E999A4') USING utf8mb4), 3026, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:invoice:remove', '#', 'admin', sysdate(), ''),
(3355, CONVERT(UNHEX('E58F91E7A5A8E7AEA1E79086E5AFBCE587BA') USING utf8mb4), 3026, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:invoice:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3025), (1, 3341), (1, 3342), (1, 3343), (1, 3344), (1, 3345),
(1, 3026), (1, 3351), (1, 3352), (1, 3353), (1, 3354), (1, 3355);
