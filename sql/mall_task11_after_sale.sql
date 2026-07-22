-- ----------------------------
-- Task 11.1: mall_after_sale (table + dict + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task11_after_sale.sql"
-- ----------------------------

USE ry;

DELETE FROM sys_dict_data WHERE dict_type IN ('mall_after_sale_type', 'mall_after_sale_status');
DELETE FROM sys_dict_type WHERE dict_type IN ('mall_after_sale_type', 'mall_after_sale_status');

INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, remark) VALUES
(14, CONVERT(UNHEX('E594AEE5908EE7B1BBE59E8B') USING utf8mb4), 'mall_after_sale_type', '0', 'admin', sysdate(), 'after sale type'),
(15, CONVERT(UNHEX('E594AEE5908EE78AB6E68081') USING utf8mb4), 'mall_after_sale_status', '0', 'admin', sysdate(), 'after sale status');

INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, list_class, is_default, status, create_by, create_time) VALUES
(41, 1, CONVERT(UNHEX('E4BB85E98080E6ACBE') USING utf8mb4), '1', 'mall_after_sale_type', 'warning', 'Y', '0', 'admin', sysdate()),
(42, 2, CONVERT(UNHEX('E98080E8B4A7E98080E6ACBE') USING utf8mb4), '2', 'mall_after_sale_type', 'primary', 'N', '0', 'admin', sysdate()),
(43, 3, CONVERT(UNHEX('E68DA2E8B4A7') USING utf8mb4), '3', 'mall_after_sale_type', 'info',    'N', '0', 'admin', sysdate()),
(44, 1, CONVERT(UNHEX('E5BE85E5AEA1E6A0B8') USING utf8mb4), '0', 'mall_after_sale_status', 'warning', 'Y', '0', 'admin', sysdate()),
(45, 2, CONVERT(UNHEX('E5B7B2E9809AE8BF87') USING utf8mb4), '1', 'mall_after_sale_status', 'success', 'N', '0', 'admin', sysdate()),
(46, 3, CONVERT(UNHEX('E5B7B2E68B92E7BB9D') USING utf8mb4), '2', 'mall_after_sale_status', 'danger',  'N', '0', 'admin', sysdate()),
(47, 4, CONVERT(UNHEX('E5B7B2E5AE8CE68890') USING utf8mb4), '3', 'mall_after_sale_status', 'info',    'N', '0', 'admin', sysdate());

DROP TABLE IF EXISTS mall_after_sale;
CREATE TABLE mall_after_sale (
  after_sale_id   bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'after sale id',
  order_id        bigint(20)      NOT NULL                   COMMENT 'order id',
  order_item_id   bigint(20)      DEFAULT NULL               COMMENT 'order item id',
  member_id       bigint(20)      DEFAULT 0                  COMMENT 'member id',
  type            char(1)         NOT NULL                   COMMENT '1 refund 2 return 3 exchange',
  reason          varchar(500)    DEFAULT ''                 COMMENT 'reason',
  amount          decimal(10,2)   DEFAULT 0.00               COMMENT 'refund amount',
  status          char(1)         DEFAULT '0'                COMMENT '0 pending 1 approved 2 rejected 3 done',
  pics            varchar(2000)   DEFAULT ''                 COMMENT 'proof pics',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (after_sale_id),
  KEY idx_order_id (order_id),
  KEY idx_member_id (member_id),
  KEY idx_status (status)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='after sale';

INSERT INTO mall_after_sale (after_sale_id, order_id, order_item_id, member_id, type, reason, amount, status, pics, create_by, create_time) VALUES
(1, 1, 1, 1001, '1', CONVERT(UNHEX('E4B88DE5969CE6ACA2E4BA86') USING utf8mb4), 8999.00, '0', '', 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY)),
(2, 2, 2, 1002, '2', CONVERT(UNHEX('E59586E59381E8B4A8E9878FE997AEE9A298') USING utf8mb4), 8999.00, '1', '', 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY)),
(3, 3, 3, 1003, '3', CONVERT(UNHEX('E5B0BAE7A081E4B88DE59088E98082') USING utf8mb4), 0.00, '0', '', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY)),
(4, 4, 4, 1004, '1', CONVERT(UNHEX('E5B18FE5B995E69C89E58892E79795') USING utf8mb4), 909.00, '3', '', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY));

DELETE FROM sys_role_menu WHERE menu_id = 3013 OR menu_id BETWEEN 3221 AND 3225;
DELETE FROM sys_menu WHERE menu_id = 3013 OR menu_id BETWEEN 3221 AND 3225;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3013, CONVERT(UNHEX('E594AEE5908EE7AEA1E79086') USING utf8mb4), 3000, 13, 'afterSale', 'mall/afterSale/index', '', '', 1, 0, 'C', '0', '0', 'mall:afterSale:list', 'form', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3221, CONVERT(UNHEX('E594AEE5908EE7AEA1E79086E69FA5E8AFA2') USING utf8mb4), 3013, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:afterSale:query',  '#', 'admin', sysdate(), ''),
(3222, CONVERT(UNHEX('E594AEE5908EE7AEA1E79086E696B0E5A29E') USING utf8mb4), 3013, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:afterSale:add',    '#', 'admin', sysdate(), ''),
(3223, CONVERT(UNHEX('E594AEE5908EE7AEA1E79086E4BFAEE694B9') USING utf8mb4), 3013, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:afterSale:edit',   '#', 'admin', sysdate(), ''),
(3224, CONVERT(UNHEX('E594AEE5908EE7AEA1E79086E588A0E999A4') USING utf8mb4), 3013, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:afterSale:remove', '#', 'admin', sysdate(), ''),
(3225, CONVERT(UNHEX('E594AEE5908EE7AEA1E79086E5AFBCE587BA') USING utf8mb4), 3013, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:afterSale:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3013), (1, 3221), (1, 3222), (1, 3223), (1, 3224), (1, 3225);
