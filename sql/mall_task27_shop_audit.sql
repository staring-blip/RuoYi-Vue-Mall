-- ----------------------------
-- Task 27.1: mall_shop + mall_product_audit (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task27_shop_audit.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_product_audit;
DROP TABLE IF EXISTS mall_shop;

CREATE TABLE mall_shop (
  shop_id         bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'shop id',
  merchant_id     bigint(20)      NOT NULL                   COMMENT 'merchant id',
  shop_name       varchar(100)    NOT NULL                   COMMENT 'shop name',
  logo            varchar(255)    DEFAULT ''                 COMMENT 'shop logo url',
  description     varchar(500)    DEFAULT ''                 COMMENT 'shop description',
  expire_time     datetime                                   COMMENT 'expire time',
  status          char(1)         DEFAULT '0'                COMMENT '0 open 1 closed',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (shop_id),
  KEY idx_merchant_id (merchant_id),
  KEY idx_status (status)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='shop';

CREATE TABLE mall_product_audit (
  audit_id        bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'audit id',
  product_id      bigint(20)      NOT NULL                   COMMENT 'product id',
  merchant_id     bigint(20)      NOT NULL                   COMMENT 'merchant id',
  audit_status    char(1)         DEFAULT '0'                COMMENT '0 pending 1 approved 2 rejected',
  audit_remark    varchar(500)    DEFAULT ''                 COMMENT 'audit remark',
  audit_by        varchar(64)     DEFAULT ''                 COMMENT 'audit by',
  audit_time      datetime                                   COMMENT 'audit time',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (audit_id),
  KEY idx_product_id (product_id),
  KEY idx_merchant_id (merchant_id),
  KEY idx_audit_status (audit_status)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='product audit';

INSERT INTO mall_shop (shop_id, merchant_id, shop_name, logo, description, expire_time, status, create_by, create_time, remark) VALUES
(1, 1, CONVERT(UNHEX('E58D8EE4B89CE695B0E7A081E5AE98E696B9E5BA97') USING utf8mb4), '', CONVERT(UNHEX('E4BC98E8B4A8E695B0E7A081E4BAA7E59381') USING utf8mb4), '2027-12-31 23:59:59', '0', 'admin', DATE_SUB(sysdate(), INTERVAL 25 DAY), CONVERT(UNHEX('E5AE98E696B9E5BA97') USING utf8mb4)),
(2, 2, CONVERT(UNHEX('E69F90E69F90E69C8DE9A5B0E5BA97') USING utf8mb4), '', CONVERT(UNHEX('E697B6E5B0AEE69C8DE9A5B0E7B2BEE98089') USING utf8mb4), '2027-06-30 23:59:59', '0', 'admin', DATE_SUB(sysdate(), INTERVAL 12 DAY), ''),
(3, 4, CONVERT(UNHEX('E6B599E699BAE5AEB6E5B185E5BA97') USING utf8mb4), '', CONVERT(UNHEX('E699BAE883BDE5AEB6E5B185') USING utf8mb4), '2026-12-31 23:59:59', '1', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY),  CONVERT(UNHEX('E5B7B2E585B3E997AD') USING utf8mb4));

INSERT INTO mall_product_audit (audit_id, product_id, merchant_id, audit_status, audit_remark, audit_by, audit_time, create_by, create_time, remark) VALUES
(1, 1, 1, '0', CONVERT(UNHEX('E5BE85E5B9B3E58FB0E5AEA1E6A0B8') USING utf8mb4), '', NULL, 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY), CONVERT(UNHEX('E696B0E4B88AE69EB6E59586E59381') USING utf8mb4)),
(2, 2, 1, '1', CONVERT(UNHEX('E5AEA1E6A0B8E9809AE8BF87') USING utf8mb4), 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY), 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY), ''),
(3, 3, 2, '2', CONVERT(UNHEX('E59586E59381E68F8FE8BFB0E4B88DE5AE8CE695B4') USING utf8mb4), 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY), 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY), ''),
(4, 4, 1, '0', CONVERT(UNHEX('E5BE85E5B9B3E58FB0E5AEA1E6A0B8') USING utf8mb4), '', NULL, 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY), '');

DELETE FROM sys_role_menu WHERE menu_id IN (3028, 3029) OR menu_id BETWEEN 3371 AND 3375 OR menu_id BETWEEN 3381 AND 3385;
DELETE FROM sys_menu WHERE menu_id IN (3028, 3029) OR menu_id BETWEEN 3371 AND 3375 OR menu_id BETWEEN 3381 AND 3385;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3028, CONVERT(UNHEX('E5BA97E993BAE7AEA1E79086') USING utf8mb4), 3000, 28, 'shop', 'mall/shop/index', '', '', 1, 0, 'C', '0', '0', 'mall:shop:list', 'shopping', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3371, CONVERT(UNHEX('E5BA97E993BAE7AEA1E79086E69FA5E8AFA2') USING utf8mb4), 3028, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:shop:query',  '#', 'admin', sysdate(), ''),
(3372, CONVERT(UNHEX('E5BA97E993BAE7AEA1E79086E696B0E5A29E') USING utf8mb4), 3028, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:shop:add',    '#', 'admin', sysdate(), ''),
(3373, CONVERT(UNHEX('E5BA97E993BAE7AEA1E79086E4BFAEE694B9') USING utf8mb4), 3028, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:shop:edit',   '#', 'admin', sysdate(), ''),
(3374, CONVERT(UNHEX('E5BA97E993BAE7AEA1E79086E588A0E999A4') USING utf8mb4), 3028, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:shop:remove', '#', 'admin', sysdate(), ''),
(3375, CONVERT(UNHEX('E5BA97E993BAE7AEA1E79086E5AFBCE587BA') USING utf8mb4), 3028, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:shop:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3029, CONVERT(UNHEX('E59586E59381E5AEA1E6A0B8') USING utf8mb4), 3000, 29, 'productAudit', 'mall/productAudit/index', '', '', 1, 0, 'C', '0', '0', 'mall:productAudit:list', 'edit', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3381, CONVERT(UNHEX('E59586E59381E5AEA1E6A0B8E69FA5E8AFA2') USING utf8mb4), 3029, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productAudit:query',  '#', 'admin', sysdate(), ''),
(3382, CONVERT(UNHEX('E59586E59381E5AEA1E6A0B8E696B0E5A29E') USING utf8mb4), 3029, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productAudit:add',    '#', 'admin', sysdate(), ''),
(3383, CONVERT(UNHEX('E59586E59381E5AEA1E6A0B8E4BFAEE694B9') USING utf8mb4), 3029, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productAudit:edit',   '#', 'admin', sysdate(), ''),
(3384, CONVERT(UNHEX('E59586E59381E5AEA1E6A0B8E588A0E999A4') USING utf8mb4), 3029, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productAudit:remove', '#', 'admin', sysdate(), ''),
(3385, CONVERT(UNHEX('E59586E59381E5AEA1E6A0B8E5AFBCE587BA') USING utf8mb4), 3029, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productAudit:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3028), (1, 3371), (1, 3372), (1, 3373), (1, 3374), (1, 3375),
(1, 3029), (1, 3381), (1, 3382), (1, 3383), (1, 3384), (1, 3385);
