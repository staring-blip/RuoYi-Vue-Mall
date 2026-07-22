-- ----------------------------
-- Task 9.1: mall_order (table + dict + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task09_order.sql"
-- ----------------------------

USE ry;

-- dict types
DELETE FROM sys_dict_data WHERE dict_type IN ('mall_order_status', 'mall_pay_type', 'mall_pay_status');
DELETE FROM sys_dict_type WHERE dict_type IN ('mall_order_status', 'mall_pay_type', 'mall_pay_status');

INSERT INTO sys_dict_type (dict_id, dict_name, dict_type, status, create_by, create_time, remark) VALUES
(11, CONVERT(UNHEX('E8AEA2E58D95E78AB6E68081') USING utf8mb4), 'mall_order_status', '0', 'admin', sysdate(), 'mall order status'),
(12, CONVERT(UNHEX('E694AFE4BB98E696B9E5BC8F') USING utf8mb4), 'mall_pay_type', '0', 'admin', sysdate(), 'mall pay type'),
(13, CONVERT(UNHEX('E694AFE4BB98E78AB6E68081') USING utf8mb4), 'mall_pay_status', '0', 'admin', sysdate(), 'mall pay status');

INSERT INTO sys_dict_data (dict_code, dict_sort, dict_label, dict_value, dict_type, list_class, is_default, status, create_by, create_time) VALUES
(30, 1, CONVERT(UNHEX('E5BE85E4BB98E6ACBE') USING utf8mb4), '0', 'mall_order_status', 'warning', 'Y', '0', 'admin', sysdate()),
(31, 2, CONVERT(UNHEX('E5BE85E58F91E8B4A7') USING utf8mb4), '1', 'mall_order_status', 'primary', 'N', '0', 'admin', sysdate()),
(32, 3, CONVERT(UNHEX('E5BE85E694B6E8B4A7') USING utf8mb4), '2', 'mall_order_status', 'info',    'N', '0', 'admin', sysdate()),
(33, 4, CONVERT(UNHEX('E5B7B2E5AE8CE68890') USING utf8mb4), '3', 'mall_order_status', 'success', 'N', '0', 'admin', sysdate()),
(34, 5, CONVERT(UNHEX('E5B7B2E58F96E6B688') USING utf8mb4), '4', 'mall_order_status', 'info',    'N', '0', 'admin', sysdate()),
(35, 6, CONVERT(UNHEX('E98080E6ACBEE4B8AD') USING utf8mb4), '5', 'mall_order_status', 'danger',  'N', '0', 'admin', sysdate()),
(36, 1, CONVERT(UNHEX('E5BEAEE4BFA1E694AFE4BB98') USING utf8mb4), '1', 'mall_pay_type', '', 'Y', '0', 'admin', sysdate()),
(37, 2, CONVERT(UNHEX('E694AFE4BB98E5AE9D') USING utf8mb4), '2', 'mall_pay_type', '', 'N', '0', 'admin', sysdate()),
(38, 3, CONVERT(UNHEX('E4BD99E9A29DE694AFE4BB98') USING utf8mb4), '3', 'mall_pay_type', '', 'N', '0', 'admin', sysdate()),
(39, 1, CONVERT(UNHEX('E69CAAE694AFE4BB98') USING utf8mb4), '0', 'mall_pay_status', 'danger',  'Y', '0', 'admin', sysdate()),
(40, 2, CONVERT(UNHEX('E5B7B2E694AFE4BB98') USING utf8mb4), '1', 'mall_pay_status', 'success', 'N', '0', 'admin', sysdate());

DROP TABLE IF EXISTS mall_order;
CREATE TABLE mall_order (
  order_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'order id',
  order_no          varchar(32)     NOT NULL                   COMMENT 'order no',
  member_id         bigint(20)      DEFAULT 0                  COMMENT 'member id',
  merchant_id       bigint(20)      DEFAULT 0                  COMMENT 'merchant id',
  shop_id           bigint(20)      DEFAULT 0                  COMMENT 'shop id',
  total_amount      decimal(10,2)   DEFAULT 0.00               COMMENT 'total amount',
  freight_amount    decimal(10,2)   DEFAULT 0.00               COMMENT 'freight',
  discount_amount   decimal(10,2)   DEFAULT 0.00               COMMENT 'discount',
  pay_amount        decimal(10,2)   DEFAULT 0.00               COMMENT 'pay amount',
  pay_type          char(1)         DEFAULT '1'                COMMENT '1 wechat 2 alipay 3 balance',
  pay_status        char(1)         DEFAULT '0'                COMMENT '0 unpaid 1 paid',
  order_status      char(1)         DEFAULT '0'                COMMENT '0-5 order status',
  receiver_name     varchar(50)     DEFAULT ''                 COMMENT 'receiver name',
  receiver_phone    varchar(20)     DEFAULT ''                 COMMENT 'receiver phone',
  receiver_address  varchar(255)    DEFAULT ''                 COMMENT 'receiver address',
  express_company   varchar(50)     DEFAULT ''                 COMMENT 'express company',
  express_no        varchar(64)     DEFAULT ''                 COMMENT 'express no',
  pay_time          datetime        DEFAULT NULL               COMMENT 'pay time',
  delivery_time     datetime        DEFAULT NULL               COMMENT 'delivery time',
  receive_time      datetime        DEFAULT NULL               COMMENT 'receive time',
  note              varchar(500)    DEFAULT ''                 COMMENT 'buyer note',
  create_by         varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time       datetime                                   COMMENT 'create time',
  update_by         varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time       datetime                                   COMMENT 'update time',
  remark            varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (order_id),
  UNIQUE KEY uk_order_no (order_no),
  KEY idx_member_id (member_id),
  KEY idx_order_status (order_status)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='mall order';

INSERT INTO mall_order (order_id, order_no, member_id, total_amount, freight_amount, discount_amount, pay_amount, pay_type, pay_status, order_status, receiver_name, receiver_phone, receiver_address, express_company, express_no, pay_time, delivery_time, receive_time, note, create_by, create_time) VALUES
(1, 'ORD202607010001', 1001, 8999.00, 0.00, 0.00, 8999.00, '1', '0', '0', CONVERT(UNHEX('E5BCA0E4B889') USING utf8mb4), '13800001001', CONVERT(UNHEX('E58C97E4BAACE5B882E69C9DE998B3E58CBA787878') USING utf8mb4), '', '', NULL, NULL, NULL, CONVERT(UNHEX('E8AFB7E5B0BDE5BFABE58F91E8B4A7') USING utf8mb4), 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY)),
(2, 'ORD202607080002', 1002, 17998.00, 10.00, 100.00, 17908.00, '2', '1', '1', CONVERT(UNHEX('E69D8EE59B9B') USING utf8mb4), '13800001002', CONVERT(UNHEX('E4B88AE6B5B7E5B882E6B5A6E4B89CE696B0E58CBA797979') USING utf8mb4), '', '', DATE_SUB(sysdate(), INTERVAL 1 DAY), NULL, NULL, '', 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY)),
(3, 'ORD202607100003', 1003, 5999.00, 0.00, 0.00, 5999.00, '1', '1', '2', CONVERT(UNHEX('E7898BE4BA94') USING utf8mb4), '13800001003', CONVERT(UNHEX('E5B9BFE5B79EE5B882E5A4A9E6B2B3E58CBA7A7A7A') USING utf8mb4), CONVERT(UNHEX('E9A1BAE4B8B0E9809FE8BF90') USING utf8mb4), 'SF1234567890', DATE_SUB(sysdate(), INTERVAL 3 DAY), DATE_SUB(sysdate(), INTERVAL 1 DAY), NULL, '', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY)),
(4, 'ORD202607120004', 1004, 899.00, 10.00, 0.00, 909.00, '3', '1', '3', CONVERT(UNHEX('E5BCA0E4B889') USING utf8mb4), '13800001004', CONVERT(UNHEX('E58C97E4BAACE5B882E69C9DE998B3E58CBA787878') USING utf8mb4), CONVERT(UNHEX('E59C86E9809AE9809FE98092') USING utf8mb4), 'YT9876543210', DATE_SUB(sysdate(), INTERVAL 7 DAY), DATE_SUB(sysdate(), INTERVAL 5 DAY), DATE_SUB(sysdate(), INTERVAL 2 DAY), '', 'admin', DATE_SUB(sysdate(), INTERVAL 7 DAY));

DELETE FROM sys_role_menu WHERE menu_id = 3011 OR menu_id BETWEEN 3201 AND 3207;
DELETE FROM sys_menu WHERE menu_id = 3011 OR menu_id BETWEEN 3201 AND 3207;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3011, CONVERT(UNHEX('E8AEA2E58D95E7AEA1E79086') USING utf8mb4), 3000, 11, 'order', 'mall/order/index', '', '', 1, 0, 'C', '0', '0', 'mall:order:list', 'shopping', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3201, CONVERT(UNHEX('E8AEA2E58D95E7AEA1E79086E69FA5E8AFA2') USING utf8mb4), 3011, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:query',  '#', 'admin', sysdate(), ''),
(3202, CONVERT(UNHEX('E8AEA2E58D95E7AEA1E79086E696B0E5A29E') USING utf8mb4), 3011, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:add',    '#', 'admin', sysdate(), ''),
(3203, CONVERT(UNHEX('E8AEA2E58D95E7AEA1E79086E4BFAEE694B9') USING utf8mb4), 3011, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:edit',   '#', 'admin', sysdate(), ''),
(3204, CONVERT(UNHEX('E8AEA2E58D95E7AEA1E79086E588A0E999A4') USING utf8mb4), 3011, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:remove', '#', 'admin', sysdate(), ''),
(3205, CONVERT(UNHEX('E8AEA2E58D95E7AEA1E79086E5AFBCE587BA') USING utf8mb4), 3011, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:export', '#', 'admin', sysdate(), ''),
(3206, CONVERT(UNHEX('E8AEA2E58D95E58F91E8B4A7') USING utf8mb4), 3011, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:ship',   '#', 'admin', sysdate(), ''),
(3207, CONVERT(UNHEX('E8AEA2E58D95E4BD9CE5BA9F') USING utf8mb4), 3011, 7, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:order:cancel', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3011), (1, 3201), (1, 3202), (1, 3203), (1, 3204), (1, 3205), (1, 3206), (1, 3207);
