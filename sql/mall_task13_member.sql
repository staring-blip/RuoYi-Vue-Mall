-- ----------------------------
-- Task 13.1: mall_member (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task13_member.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_member;
CREATE TABLE mall_member (
  member_id       bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'member id',
  user_id         bigint(20)      DEFAULT 0                  COMMENT 'sys user id',
  nickname        varchar(50)     DEFAULT ''                 COMMENT 'nickname',
  phone           varchar(20)     NOT NULL                   COMMENT 'phone',
  avatar          varchar(255)    DEFAULT ''                 COMMENT 'avatar',
  level_id        bigint(20)      DEFAULT 1                  COMMENT 'member level id',
  total_amount    decimal(10,2)   DEFAULT 0.00               COMMENT 'total spent',
  points          int(11)         DEFAULT 0                  COMMENT 'points',
  balance         decimal(10,2)   DEFAULT 0.00               COMMENT 'balance',
  status          char(1)         DEFAULT '0'                COMMENT '0 normal 1 disabled',
  tags            varchar(200)    DEFAULT ''                 COMMENT 'tags comma separated',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (member_id),
  UNIQUE KEY uk_phone (phone),
  KEY idx_user_id (user_id),
  KEY idx_level_id (level_id)
) ENGINE=InnoDB AUTO_INCREMENT=1000 COMMENT='mall member';

INSERT INTO mall_member (member_id, user_id, nickname, phone, avatar, level_id, total_amount, points, balance, status, tags, create_by, create_time) VALUES
(1001, 0, CONVERT(UNHEX('E5BCA0E4B889') USING utf8mb4), '13800001001', '', 1, 8999.00, 900, 100.00, '0', CONVERT(UNHEX('E699AEE9809AE794A8E688B7') USING utf8mb4), 'admin', DATE_SUB(sysdate(), INTERVAL 30 DAY)),
(1002, 0, CONVERT(UNHEX('E69D8EE59B9B') USING utf8mb4), '13800001002', '', 2, 17908.00, 1800, 50.00, '0', CONVERT(UNHEX('564950E794A8E688B7') USING utf8mb4), 'admin', DATE_SUB(sysdate(), INTERVAL 20 DAY)),
(1003, 0, CONVERT(UNHEX('E78E8BE4BA94') USING utf8mb4), '13800001003', '', 1, 5999.00, 600, 0.00, '0', '', 'admin', DATE_SUB(sysdate(), INTERVAL 15 DAY)),
(1004, 0, CONVERT(UNHEX('E8B5B5E585AD') USING utf8mb4), '13800001004', '', 1, 909.00, 90, 200.00, '0', '', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY)),
(1005, 0, CONVERT(UNHEX('E5AD99E4B883') USING utf8mb4), '13800001005', '', 1, 0.00, 0, 0.00, '0', '', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY)),
(1006, 0, CONVERT(UNHEX('E591A8E585AB') USING utf8mb4), '13800001006', '', 1, 0.00, 0, 0.00, '1', '', 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3015 OR menu_id BETWEEN 3241 AND 3245;
DELETE FROM sys_menu WHERE menu_id = 3015 OR menu_id BETWEEN 3241 AND 3245;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3015, CONVERT(UNHEX('E4BC9AE59198E7AEA1E79086') USING utf8mb4), 3000, 15, 'member', 'mall/member/index', '', '', 1, 0, 'C', '0', '0', 'mall:member:list', 'peoples', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3241, CONVERT(UNHEX('E4BC9AE59198E7AEA1E79086E69FA5E8AFA2') USING utf8mb4), 3015, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:member:query',  '#', 'admin', sysdate(), ''),
(3242, CONVERT(UNHEX('E4BC9AE59198E7AEA1E79086E696B0E5A29E') USING utf8mb4), 3015, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:member:add',    '#', 'admin', sysdate(), ''),
(3243, CONVERT(UNHEX('E4BC9AE59198E7AEA1E79086E4BFAEE694B9') USING utf8mb4), 3015, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:member:edit',   '#', 'admin', sysdate(), ''),
(3244, CONVERT(UNHEX('E4BC9AE59198E7AEA1E79086E588A0E999A4') USING utf8mb4), 3015, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:member:remove', '#', 'admin', sysdate(), ''),
(3245, CONVERT(UNHEX('E4BC9AE59198E7AEA1E79086E5AFBCE587BA') USING utf8mb4), 3015, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:member:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3015), (1, 3241), (1, 3242), (1, 3243), (1, 3244), (1, 3245);
