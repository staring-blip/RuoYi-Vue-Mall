-- ----------------------------
-- Task 12.1: mall_order_config (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task12_order_config.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_order_config;
CREATE TABLE mall_order_config (
  config_id       bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'config id',
  config_key      varchar(64)     NOT NULL                   COMMENT 'config key',
  config_value    varchar(500)    DEFAULT ''                 COMMENT 'config value',
  config_name     varchar(200)    DEFAULT ''                 COMMENT 'config name',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (config_id),
  UNIQUE KEY uk_config_key (config_key)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='order config';

INSERT INTO mall_order_config (config_id, config_key, config_value, config_name, create_by, create_time) VALUES
(1, 'auto_close_minutes', '30', CONVERT(UNHEX('E69CAAE4BB98E6ACBEE887AAE58AA8E585B3E997ADE697B6E997B428E58886E9929F29') USING utf8mb4), 'admin', sysdate()),
(2, 'auto_confirm_days', '7', CONVERT(UNHEX('E887AAE58AA8E7A1AEE8AEA4E694B6E8B4A7E5A4A9E695B0') USING utf8mb4), 'admin', sysdate()),
(3, 'refund_deadline_days', '15', CONVERT(UNHEX('E594AEE5908EE794B3E8AFB7E69C9FE9999028E5A4A929') USING utf8mb4), 'admin', sysdate()),
(4, 'min_pay_amount', '0.01', CONVERT(UNHEX('E69C80E4BD8EE694AFE4BB98E98791E9A29D') USING utf8mb4), 'admin', sysdate()),
(5, 'default_freight', '10', CONVERT(UNHEX('E9BB98E8AEA4E8BF90E8B4B928E5858329') USING utf8mb4), 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3014 OR menu_id BETWEEN 3231 AND 3235;
DELETE FROM sys_menu WHERE menu_id = 3014 OR menu_id BETWEEN 3231 AND 3235;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3014, CONVERT(UNHEX('E8AEA2E58D95E58F82E695B0E9858DE7BDAE') USING utf8mb4), 3000, 14, 'orderConfig', 'mall/orderConfig/index', '', '', 1, 0, 'C', '0', '0', 'mall:orderConfig:list', 'edit', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3231, CONVERT(UNHEX('E8AEA2E58D95E58F82E695B0E69FA5E8AFA2') USING utf8mb4), 3014, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderConfig:query',  '#', 'admin', sysdate(), ''),
(3232, CONVERT(UNHEX('E8AEA2E58D95E58F82E695B0E696B0E5A29E') USING utf8mb4), 3014, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderConfig:add',    '#', 'admin', sysdate(), ''),
(3233, CONVERT(UNHEX('E8AEA2E58D95E58F82E695B0E4BFAEE694B9') USING utf8mb4), 3014, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderConfig:edit',   '#', 'admin', sysdate(), ''),
(3234, CONVERT(UNHEX('E8AEA2E58D95E58F82E695B0E588A0E999A4') USING utf8mb4), 3014, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderConfig:remove', '#', 'admin', sysdate(), ''),
(3235, CONVERT(UNHEX('E8AEA2E58D95E58F82E695B0E5AFBCE587BA') USING utf8mb4), 3014, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderConfig:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3014), (1, 3231), (1, 3232), (1, 3233), (1, 3234), (1, 3235);
