-- ----------------------------
-- Task 15.1: mall_points_log (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task15_points_log.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_points_log;
CREATE TABLE mall_points_log (
  log_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'log id',
  member_id       bigint(20)      NOT NULL                   COMMENT 'member id',
  change_type     char(1)         NOT NULL                   COMMENT '0 increase 1 decrease',
  change_points   int(11)         NOT NULL                   COMMENT 'change points (positive)',
  before_points   int(11)         DEFAULT 0                  COMMENT 'points before change',
  after_points    int(11)         DEFAULT 0                  COMMENT 'points after change',
  source_type     char(1)         DEFAULT '0'                COMMENT '1 order 2 sign 3 admin 4 exchange 5 refund',
  source_id       bigint(20)      DEFAULT 0                  COMMENT 'source biz id',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (log_id),
  KEY idx_member_id (member_id),
  KEY idx_source (source_type, source_id),
  KEY idx_create_time (create_time)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='member points log';

-- Test data aligned with mall_member.points (1001=900, 1002=1800, 1003=600, 1004=90)
INSERT INTO mall_points_log (log_id, member_id, change_type, change_points, before_points, after_points, source_type, source_id, create_by, create_time, remark) VALUES
(1,  1001, '0', 100,   0,  100, '2', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 28 DAY), CONVERT(UNHEX('E6B3A8E5868CE8B4A0E98081') USING utf8mb4)),
(2,  1001, '0', 899, 100,  999, '1', 1, 'admin', DATE_SUB(sysdate(), INTERVAL 25 DAY), CONVERT(UNHEX('E8AEA2E58D95E6B688E8B4B9E8B4A0E98081') USING utf8mb4)),
(3,  1001, '1',  99, 999,  900, '4', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 20 DAY), CONVERT(UNHEX('E7A7AFE58886E58591E68DA2') USING utf8mb4)),
(4,  1002, '0', 200,   0,  200, '2', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 18 DAY), CONVERT(UNHEX('E7ADBEE588B0E8B4A0E98081') USING utf8mb4)),
(5,  1002, '0', 1600, 200, 1800, '1', 2, 'admin', DATE_SUB(sysdate(), INTERVAL 15 DAY), CONVERT(UNHEX('E8AEA2E58D95E6B688E8B4B9E8B4A0E98081') USING utf8mb4)),
(6,  1003, '0', 600,   0,  600, '1', 3, 'admin', DATE_SUB(sysdate(), INTERVAL 12 DAY), CONVERT(UNHEX('E8AEA2E58D95E6B688E8B4B9E8B4A0E98081') USING utf8mb4)),
(7,  1003, '0',  50, 600,  650, '3', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E7AEA1E79086E59198E8B083E695B4') USING utf8mb4)),
(8,  1003, '1',  50, 650,  600, '3', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 8 DAY),  CONVERT(UNHEX('E7AEA1E79086E59198E8B083E695B4') USING utf8mb4)),
(9,  1004, '0', 100,   0,  100, '2', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 11 DAY), CONVERT(UNHEX('E6B3A8E5868CE8B4A0E98081') USING utf8mb4)),
(10, 1004, '0', 200, 100,  300, '1', 4, 'admin', DATE_SUB(sysdate(), INTERVAL 9 DAY),  CONVERT(UNHEX('E8AEA2E58D95E6B688E8B4B9E8B4A0E98081') USING utf8mb4)),
(11, 1004, '1', 210, 300,   90, '4', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 7 DAY),  CONVERT(UNHEX('E7A7AFE58886E58591E68DA2') USING utf8mb4)),
(12, 1002, '0', 100, 1800, 1900, '5', 2, 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY),  CONVERT(UNHEX('E98080E6ACBEE8BF94E8BF98') USING utf8mb4)),
(13, 1002, '1', 100, 1900, 1800, '3', 0, 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY),  CONVERT(UNHEX('E7A7AFE58886E8BF87E69C9FE689A3E5878F') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3017 OR menu_id BETWEEN 3261 AND 3265;
DELETE FROM sys_menu WHERE menu_id = 3017 OR menu_id BETWEEN 3261 AND 3265;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3017, CONVERT(UNHEX('E7A7AFE58886E6B581E6B0B4') USING utf8mb4), 3000, 17, 'pointsLog', 'mall/pointsLog/index', '', '', 1, 0, 'C', '0', '0', 'mall:pointsLog:list', 'star', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3261, CONVERT(UNHEX('E7A7AFE58886E6B581E6B0B4E69FA5E8AFA2') USING utf8mb4), 3017, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:pointsLog:query',  '#', 'admin', sysdate(), ''),
(3262, CONVERT(UNHEX('E7A7AFE58886E6B581E6B0B4E696B0E5A29E') USING utf8mb4), 3017, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:pointsLog:add',    '#', 'admin', sysdate(), ''),
(3263, CONVERT(UNHEX('E7A7AFE58886E6B581E6B0B4E4BFAEE694B9') USING utf8mb4), 3017, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:pointsLog:edit',   '#', 'admin', sysdate(), ''),
(3264, CONVERT(UNHEX('E7A7AFE58886E6B581E6B0B4E588A0E999A4') USING utf8mb4), 3017, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:pointsLog:remove', '#', 'admin', sysdate(), ''),
(3265, CONVERT(UNHEX('E7A7AFE58886E6B581E6B0B4E5AFBCE587BA') USING utf8mb4), 3017, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:pointsLog:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3017), (1, 3261), (1, 3262), (1, 3263), (1, 3264), (1, 3265);
