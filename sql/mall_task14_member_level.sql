-- ----------------------------
-- Task 14.1: mall_member_level (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task14_member_level.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_member_level;
CREATE TABLE mall_member_level (
  level_id        bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'level id',
  level_name      varchar(50)     NOT NULL                   COMMENT 'level name',
  min_amount      decimal(10,2)   DEFAULT 0.00               COMMENT 'min spent amount',
  discount_rate   decimal(4,2)    DEFAULT 1.00               COMMENT 'discount rate e.g. 0.95',
  benefits        varchar(500)    DEFAULT ''                 COMMENT 'benefits',
  sort            int(4)          DEFAULT 0                  COMMENT 'sort order',
  status          char(1)         DEFAULT '0'                COMMENT '0 normal 1 disabled',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (level_id)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='member level';

INSERT INTO mall_member_level (level_id, level_name, min_amount, discount_rate, benefits, sort, status, create_by, create_time) VALUES
(1, CONVERT(UNHEX('E699AEE9809AE4BC9AE59198') USING utf8mb4), 0.00,    1.00, '', 1, '0', 'admin', sysdate()),
(2, CONVERT(UNHEX('E799BDE993B6E4BC9AE59198') USING utf8mb4), 1000.00, 0.95, CONVERT(UNHEX('E585A8E59CBA3935E68A98') USING utf8mb4), 2, '0', 'admin', sysdate()),
(3, CONVERT(UNHEX('E9BB84E98791E4BC9AE59198') USING utf8mb4), 5000.00, 0.90, CONVERT(UNHEX('E585A8E59CBA39E68A98') USING utf8mb4), 3, '0', 'admin', sysdate()),
(4, CONVERT(UNHEX('E992BBE79FB3E4BC9AE59198') USING utf8mb4), 20000.00, 0.85, CONVERT(UNHEX('E4B893E5B19EE5AEA2E69C8D2BE58C85E982AE') USING utf8mb4), 4, '0', 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3016 OR menu_id BETWEEN 3251 AND 3255;
DELETE FROM sys_menu WHERE menu_id = 3016 OR menu_id BETWEEN 3251 AND 3255;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3016, CONVERT(UNHEX('E4BC9AE59198E7AD89E7BAA7') USING utf8mb4), 3000, 16, 'memberLevel', 'mall/memberLevel/index', '', '', 1, 0, 'C', '0', '0', 'mall:memberLevel:list', 'skill', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3251, CONVERT(UNHEX('E4BC9AE59198E7AD89E7BAA7E69FA5E8AFA2') USING utf8mb4), 3016, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:memberLevel:query',  '#', 'admin', sysdate(), ''),
(3252, CONVERT(UNHEX('E4BC9AE59198E7AD89E7BAA7E696B0E5A29E') USING utf8mb4), 3016, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:memberLevel:add',    '#', 'admin', sysdate(), ''),
(3253, CONVERT(UNHEX('E4BC9AE59198E7AD89E7BAA7E4BFAEE694B9') USING utf8mb4), 3016, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:memberLevel:edit',   '#', 'admin', sysdate(), ''),
(3254, CONVERT(UNHEX('E4BC9AE59198E7AD89E7BAA7E588A0E999A4') USING utf8mb4), 3016, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:memberLevel:remove', '#', 'admin', sysdate(), ''),
(3255, CONVERT(UNHEX('E4BC9AE59198E7AD89E7BAA7E5AFBCE587BA') USING utf8mb4), 3016, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:memberLevel:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3016), (1, 3251), (1, 3252), (1, 3253), (1, 3254), (1, 3255);
