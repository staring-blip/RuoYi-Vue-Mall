-- ----------------------------
-- Task 21.1: mall_freight_template + mall_freight_rule (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task21_freight.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_freight_rule;
DROP TABLE IF EXISTS mall_freight_template;

CREATE TABLE mall_freight_template (
  template_id     bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'template id',
  template_name   varchar(50)     NOT NULL                   COMMENT 'template name',
  charge_type     char(1)         DEFAULT '1'                COMMENT '1 by piece 2 by weight',
  status          char(1)         DEFAULT '0'                COMMENT '0 normal 1 disabled',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (template_id)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='freight template';

CREATE TABLE mall_freight_rule (
  rule_id           bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'rule id',
  template_id       bigint(20)      NOT NULL                   COMMENT 'template id',
  region_names      varchar(500)    NOT NULL                   COMMENT 'region names comma separated',
  first_weight      decimal(10,2)   DEFAULT 1.00               COMMENT 'first unit kg or piece',
  first_fee         decimal(10,2)   DEFAULT 0.00               COMMENT 'first fee',
  continue_weight   decimal(10,2)   DEFAULT 1.00               COMMENT 'continue unit',
  continue_fee      decimal(10,2)   DEFAULT 0.00               COMMENT 'continue fee',
  free_amount       decimal(10,2)   DEFAULT 0.00               COMMENT 'free shipping threshold',
  create_by         varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time       datetime                                   COMMENT 'create time',
  update_by         varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time       datetime                                   COMMENT 'update time',
  remark            varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (rule_id),
  KEY idx_template_id (template_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='freight rule';

INSERT INTO mall_freight_template (template_id, template_name, charge_type, status, create_by, create_time, remark) VALUES
(1, CONVERT(UNHEX('E585A8E59BBDE58C85E982AE') USING utf8mb4), '1', '0', 'admin', sysdate(), CONVERT(UNHEX('E6BB913939E585A8E59BBDE58C85E982AE') USING utf8mb4)),
(2, CONVERT(UNHEX('E68C89E9878DE9878FE8AEA1E8B4B9') USING utf8mb4), '2', '0', 'admin', sysdate(), ''),
(3, CONVERT(UNHEX('E5818FE8BF9CE59CB0E58CBAE58AA0E4BBB7') USING utf8mb4), '2', '0', 'admin', sysdate(), '');

INSERT INTO mall_freight_rule (rule_id, template_id, region_names, first_weight, first_fee, continue_weight, continue_fee, free_amount, create_by, create_time, remark) VALUES
(1, 1, CONVERT(UNHEX('E585A8E59BBDE7BB9FE4B880') USING utf8mb4), 1.00, 0.00, 1.00, 0.00, 0.00, 'admin', sysdate(), CONVERT(UNHEX('E585A8E59BBDE58C85E982AE') USING utf8mb4)),
(2, 2, CONVERT(UNHEX('E58D8EE4B89CE59CB0E58CBA') USING utf8mb4), 1.00, 8.00, 1.00, 3.00, 99.00, 'admin', sysdate(), ''),
(3, 2, CONVERT(UNHEX('E585B6E4BB96E79C81E4BBBD') USING utf8mb4), 1.00, 12.00, 1.00, 5.00, 199.00, 'admin', sysdate(), ''),
(4, 3, CONVERT(UNHEX('E696B0E796862CE8A5BFE8978F2CE99D92E6B5B7') USING utf8mb4), 1.00, 20.00, 1.00, 10.00, 0.00, 'admin', sysdate(), CONVERT(UNHEX('E5818FE8BF9CE59CB0E58CBA') USING utf8mb4)),
(5, 3, CONVERT(UNHEX('E58685E89299E58FA4') USING utf8mb4), 1.00, 25.00, 1.00, 12.00, 0.00, 'admin', sysdate(), '');

DELETE FROM sys_role_menu WHERE menu_id IN (3022, 3023) OR menu_id BETWEEN 3311 AND 3315 OR menu_id BETWEEN 3321 AND 3325;
DELETE FROM sys_menu WHERE menu_id IN (3022, 3023) OR menu_id BETWEEN 3311 AND 3315 OR menu_id BETWEEN 3321 AND 3325;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3022, CONVERT(UNHEX('E8BF90E8B4B9E6A8A1E69DBF') USING utf8mb4), 3000, 22, 'freightTemplate', 'mall/freightTemplate/index', '', '', 1, 0, 'C', '0', '0', 'mall:freightTemplate:list', 'form', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3311, CONVERT(UNHEX('E8BF90E8B4B9E6A8A1E69DBFE69FA5E8AFA2') USING utf8mb4), 3022, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightTemplate:query',  '#', 'admin', sysdate(), ''),
(3312, CONVERT(UNHEX('E8BF90E8B4B9E6A8A1E69DBFE696B0E5A29E') USING utf8mb4), 3022, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightTemplate:add',    '#', 'admin', sysdate(), ''),
(3313, CONVERT(UNHEX('E8BF90E8B4B9E6A8A1E69DBFE4BFAEE694B9') USING utf8mb4), 3022, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightTemplate:edit',   '#', 'admin', sysdate(), ''),
(3314, CONVERT(UNHEX('E8BF90E8B4B9E6A8A1E69DBFE588A0E999A4') USING utf8mb4), 3022, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightTemplate:remove', '#', 'admin', sysdate(), ''),
(3315, CONVERT(UNHEX('E8BF90E8B4B9E6A8A1E69DBFE5AFBCE587BA') USING utf8mb4), 3022, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightTemplate:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3023, CONVERT(UNHEX('E8BF90E8B4B9E8A784E58899') USING utf8mb4), 3000, 23, 'freightRule', 'mall/freightRule/index', '', '', 1, 0, 'C', '0', '0', 'mall:freightRule:list', 'tree-table', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3321, CONVERT(UNHEX('E8BF90E8B4B9E8A784E58899E69FA5E8AFA2') USING utf8mb4), 3023, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightRule:query',  '#', 'admin', sysdate(), ''),
(3322, CONVERT(UNHEX('E8BF90E8B4B9E8A784E58899E696B0E5A29E') USING utf8mb4), 3023, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightRule:add',    '#', 'admin', sysdate(), ''),
(3323, CONVERT(UNHEX('E8BF90E8B4B9E8A784E58899E4BFAEE694B9') USING utf8mb4), 3023, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightRule:edit',   '#', 'admin', sysdate(), ''),
(3324, CONVERT(UNHEX('E8BF90E8B4B9E8A784E58899E588A0E999A4') USING utf8mb4), 3023, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightRule:remove', '#', 'admin', sysdate(), ''),
(3325, CONVERT(UNHEX('E8BF90E8B4B9E8A784E58899E5AFBCE587BA') USING utf8mb4), 3023, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:freightRule:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3022), (1, 3311), (1, 3312), (1, 3313), (1, 3314), (1, 3315),
(1, 3023), (1, 3321), (1, 3322), (1, 3323), (1, 3324), (1, 3325);
