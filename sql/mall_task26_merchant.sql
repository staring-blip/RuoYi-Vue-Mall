-- ----------------------------
-- Task 26.1: mall_merchant (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task26_merchant.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_merchant;
CREATE TABLE mall_merchant (
  merchant_id     bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'merchant id',
  merchant_name   varchar(100)    NOT NULL                   COMMENT 'merchant name',
  contact         varchar(50)     NOT NULL                   COMMENT 'contact person',
  phone           varchar(20)     NOT NULL                   COMMENT 'contact phone',
  license_no      varchar(30)     NOT NULL                   COMMENT 'business license no',
  license_pic     varchar(255)    DEFAULT ''                 COMMENT 'license image url',
  deposit         decimal(10,2)   DEFAULT 0.00               COMMENT 'deposit amount',
  status          char(1)         DEFAULT '0'                COMMENT '0 pending 1 approved 2 rejected',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (merchant_id),
  UNIQUE KEY uk_license_no (license_no),
  KEY idx_status (status),
  KEY idx_phone (phone)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='merchant';

INSERT INTO mall_merchant (merchant_id, merchant_name, contact, phone, license_no, license_pic, deposit, status, create_by, create_time, remark) VALUES
(1, CONVERT(UNHEX('E58D8EE4B89CE695B0E7A081E4B893E890A5E5BA97') USING utf8mb4), CONVERT(UNHEX('E5BCA0E4B889') USING utf8mb4), '13800001001', '91310000MA1K10001', '', 10000.00, '1', 'admin', DATE_SUB(sysdate(), INTERVAL 30 DAY), CONVERT(UNHEX('E5AEA1E6A0B8E9809AE8BF87') USING utf8mb4)),
(2, CONVERT(UNHEX('E69F90E69F90E69C8DE9A5B0E69797E888B0E5BA97') USING utf8mb4), CONVERT(UNHEX('E69D8EE59B9B') USING utf8mb4), '13800002002', '91310000MA1K20002', '',  5000.00, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 15 DAY), CONVERT(UNHEX('E5BE85E5AEA1E6A0B8') USING utf8mb4)),
(3, CONVERT(UNHEX('E58C97E696B9E9A39FE59381E689B9E58F91') USING utf8mb4), CONVERT(UNHEX('E78E8BE4BA94') USING utf8mb4), '13800003003', '91310000MA1K30003', '',  8000.00, '2', 'admin', DATE_SUB(sysdate(), INTERVAL 10 DAY), CONVERT(UNHEX('E8B584E8B4A8E4B88DE585A8') USING utf8mb4)),
(4, CONVERT(UNHEX('E6B599E699BAE5AEB6E5B185E794A8E59381') USING utf8mb4), CONVERT(UNHEX('E8B5B5E585AD') USING utf8mb4), '13800004004', '91310000MA1K40004', '',  3000.00, '0', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY),  CONVERT(UNHEX('E696B0E794B3E58BA5') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3027 OR menu_id BETWEEN 3361 AND 3365;
DELETE FROM sys_menu WHERE menu_id = 3027 OR menu_id BETWEEN 3361 AND 3365;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3027, CONVERT(UNHEX('E59586E688B7E7AEA1E79086') USING utf8mb4), 3000, 27, 'merchant', 'mall/merchant/index', '', '', 1, 0, 'C', '0', '0', 'mall:merchant:list', 'peoples', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3361, CONVERT(UNHEX('E59586E688B7E7AEA1E79086E69FA5E8AFA2') USING utf8mb4), 3027, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:merchant:query',  '#', 'admin', sysdate(), ''),
(3362, CONVERT(UNHEX('E59586E688B7E7AEA1E79086E696B0E5A29E') USING utf8mb4), 3027, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:merchant:add',    '#', 'admin', sysdate(), ''),
(3363, CONVERT(UNHEX('E59586E688B7E7AEA1E79086E4BFAEE694B9') USING utf8mb4), 3027, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:merchant:edit',   '#', 'admin', sysdate(), ''),
(3364, CONVERT(UNHEX('E59586E688B7E7AEA1E79086E588A0E999A4') USING utf8mb4), 3027, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:merchant:remove', '#', 'admin', sysdate(), ''),
(3365, CONVERT(UNHEX('E59586E688B7E7AEA1E79086E5AFBCE587BA') USING utf8mb4), 3027, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:merchant:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3027), (1, 3361), (1, 3362), (1, 3363), (1, 3364), (1, 3365);
