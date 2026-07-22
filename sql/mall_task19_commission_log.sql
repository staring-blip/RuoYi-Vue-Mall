-- ----------------------------
-- Task 19.3: mall_commission_log (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task19_commission_log.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_commission_log;
CREATE TABLE mall_commission_log (
  log_id              bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'log id',
  distributor_id      bigint(20)      NOT NULL                   COMMENT 'distributor id',
  order_id            bigint(20)      NOT NULL                   COMMENT 'order id',
  commission_amount   decimal(10,2)   NOT NULL                   COMMENT 'commission amount',
  status              char(1)         DEFAULT '0'                COMMENT '0 pending 1 settled',
  create_by           varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time         datetime                                   COMMENT 'create time',
  update_by           varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time         datetime                                   COMMENT 'update time',
  remark              varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (log_id),
  KEY idx_distributor_id (distributor_id),
  KEY idx_order_id (order_id),
  KEY idx_status (status),
  KEY idx_create_time (create_time)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='distributor commission log';

-- Settled logs match distributor total_commission; pending logs for demo
INSERT INTO mall_commission_log (log_id, distributor_id, order_id, commission_amount, status, create_by, create_time, remark) VALUES
(1, 1, 2, 1432.64, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 15 DAY), CONVERT(UNHEX('E8AEA2E58D95E58886E99480E4BDA3E98791') USING utf8mb4)),
(2, 2, 1,  449.95, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 25 DAY), CONVERT(UNHEX('E8AEA2E58D95E58886E99480E4BDA3E98791') USING utf8mb4)),
(3, 3, 4,   27.27, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 8 DAY),  CONVERT(UNHEX('E8AEA2E58D95E58886E99480E4BDA3E98791') USING utf8mb4)),
(4, 1, 3,  479.92, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E5BE85E7BB93E7AE97') USING utf8mb4)),
(5, 2, 4,   45.45, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 7 DAY),  CONVERT(UNHEX('E5BE85E7BB93E7AE97') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3020 OR menu_id BETWEEN 3291 AND 3295;
DELETE FROM sys_menu WHERE menu_id = 3020 OR menu_id BETWEEN 3291 AND 3295;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3020, CONVERT(UNHEX('E4BDA3E98791E6B581E6B0B4') USING utf8mb4), 3000, 20, 'commissionLog', 'mall/commissionLog/index', '', '', 1, 0, 'C', '0', '0', 'mall:commissionLog:list', 'money', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3291, CONVERT(UNHEX('E4BDA3E98791E6B581E6B0B4E69FA5E8AFA2') USING utf8mb4), 3020, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:commissionLog:query',  '#', 'admin', sysdate(), ''),
(3292, CONVERT(UNHEX('E4BDA3E98791E6B581E6B0B4E696B0E5A29E') USING utf8mb4), 3020, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:commissionLog:add',    '#', 'admin', sysdate(), ''),
(3293, CONVERT(UNHEX('E4BDA3E98791E6B581E6B0B4E4BFAEE694B9') USING utf8mb4), 3020, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:commissionLog:edit',   '#', 'admin', sysdate(), ''),
(3294, CONVERT(UNHEX('E4BDA3E98791E6B581E6B0B4E588A0E999A4') USING utf8mb4), 3020, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:commissionLog:remove', '#', 'admin', sysdate(), ''),
(3295, CONVERT(UNHEX('E4BDA3E98791E6B581E6B0B4E5AFBCE587BA') USING utf8mb4), 3020, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:commissionLog:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3020), (1, 3291), (1, 3292), (1, 3293), (1, 3294), (1, 3295);
