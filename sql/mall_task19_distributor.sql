-- ----------------------------
-- Task 19.1: mall_distributor (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task19_distributor.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_distributor;
CREATE TABLE mall_distributor (
  distributor_id    bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'distributor id',
  member_id         bigint(20)      NOT NULL                   COMMENT 'member id',
  commission_rate   decimal(4,2)    DEFAULT 0.05               COMMENT 'commission rate e.g. 0.05=5%',
  total_commission  decimal(10,2)   DEFAULT 0.00               COMMENT 'total commission earned',
  status            char(1)         DEFAULT '0'                COMMENT '0 normal 1 disabled',
  create_by         varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time       datetime                                   COMMENT 'create time',
  update_by         varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time       datetime                                   COMMENT 'update time',
  remark            varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (distributor_id),
  UNIQUE KEY uk_member_id (member_id),
  KEY idx_status (status)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='mall distributor';

-- Test data: members 1001/1002/1004 as active distributors, 1005 disabled
INSERT INTO mall_distributor (distributor_id, member_id, commission_rate, total_commission, status, create_by, create_time, remark) VALUES
(1, 1002, 0.08, 1432.64, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 25 DAY), CONVERT(UNHEX('E4BC98E8B4A8E58886E99480E59198') USING utf8mb4)),
(2, 1001, 0.05, 449.95,  '0', 'admin', DATE_SUB(sysdate(), INTERVAL 20 DAY), CONVERT(UNHEX('E699AEE9809AE58886E99480E59198') USING utf8mb4)),
(3, 1004, 0.03, 27.27,   '0', 'admin', DATE_SUB(sysdate(), INTERVAL 15 DAY), ''),
(4, 1005, 0.05, 0.00,    '1', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E794B3E8AFB7E5908EE79881E752A8') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3019 OR menu_id BETWEEN 3281 AND 3285;
DELETE FROM sys_menu WHERE menu_id = 3019 OR menu_id BETWEEN 3281 AND 3285;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3019, CONVERT(UNHEX('E58886E99480E59198') USING utf8mb4), 3000, 19, 'distributor', 'mall/distributor/index', '', '', 1, 0, 'C', '0', '0', 'mall:distributor:list', 'peoples', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3281, CONVERT(UNHEX('E58886E99480E59198E69FA5E8AFA2') USING utf8mb4), 3019, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:distributor:query',  '#', 'admin', sysdate(), ''),
(3282, CONVERT(UNHEX('E58886E99480E59198E696B0E5A29E') USING utf8mb4), 3019, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:distributor:add',    '#', 'admin', sysdate(), ''),
(3283, CONVERT(UNHEX('E58886E99480E59198E4BFAEE694B9') USING utf8mb4), 3019, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:distributor:edit',   '#', 'admin', sysdate(), ''),
(3284, CONVERT(UNHEX('E58886E99480E59198E588A0E999A4') USING utf8mb4), 3019, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:distributor:remove', '#', 'admin', sysdate(), ''),
(3285, CONVERT(UNHEX('E58886E99480E59198E5AFBCE587BA') USING utf8mb4), 3019, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:distributor:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3019), (1, 3281), (1, 3282), (1, 3283), (1, 3284), (1, 3285);
