-- ----------------------------
-- Task 10.1: mall_order_item (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task10_order_item.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_order_item;
CREATE TABLE mall_order_item (
  item_id         bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'item id',
  order_id        bigint(20)      NOT NULL                   COMMENT 'order id',
  product_id      bigint(20)      NOT NULL                   COMMENT 'product id',
  sku_id          bigint(20)      NOT NULL                   COMMENT 'sku id',
  product_name    varchar(200)    DEFAULT ''                 COMMENT 'product name snapshot',
  sku_name        varchar(200)    DEFAULT ''                 COMMENT 'sku name snapshot',
  pic             varchar(255)    DEFAULT ''                 COMMENT 'pic snapshot',
  price           decimal(10,2)   DEFAULT 0.00               COMMENT 'unit price',
  quantity        int(11)         DEFAULT 1                  COMMENT 'quantity',
  total_amount    decimal(10,2)   DEFAULT 0.00               COMMENT 'line total',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (item_id),
  KEY idx_order_id (order_id),
  KEY idx_product_id (product_id),
  KEY idx_sku_id (sku_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='order item';

INSERT INTO mall_order_item (item_id, order_id, product_id, sku_id, product_name, sku_name, pic, price, quantity, total_amount, create_by, create_time) VALUES
(1, 1, 1, 1, 'iPhone 15 Pro', CONVERT(UNHEX('323536472FE9BB91E889B2') USING utf8mb4), '', 8999.00, 1, 8999.00, 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY)),
(2, 2, 1, 1, 'iPhone 15 Pro', CONVERT(UNHEX('323536472FE9BB91E889B2') USING utf8mb4), '', 8999.00, 2, 17998.00, 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY)),
(3, 3, 3, 4, CONVERT(UNHEX('E5B08FE7B1B3313420556C747261') USING utf8mb4), CONVERT(UNHEX('323536472FE9BB91E889B2') USING utf8mb4), '', 5999.00, 1, 5999.00, 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY)),
(4, 4, 4, 5, CONVERT(UNHEX('E88090E5858B416972204D6178') USING utf8mb4), CONVERT(UNHEX('E7BAA22F4D') USING utf8mb4), '', 899.00, 1, 899.00, 'admin', DATE_SUB(sysdate(), INTERVAL 7 DAY));

DELETE FROM sys_role_menu WHERE menu_id = 3012 OR menu_id BETWEEN 3211 AND 3215;
DELETE FROM sys_menu WHERE menu_id = 3012 OR menu_id BETWEEN 3211 AND 3215;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3012, CONVERT(UNHEX('E8AEA2E58D95E6988EE7BB86') USING utf8mb4), 3000, 12, 'orderItem', 'mall/orderItem/index', '', '', 1, 0, 'C', '0', '0', 'mall:orderItem:list', 'list', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3211, CONVERT(UNHEX('E8AEA2E58D95E6988EE7BB86E69FA5E8AFA2') USING utf8mb4), 3012, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderItem:query',  '#', 'admin', sysdate(), ''),
(3212, CONVERT(UNHEX('E8AEA2E58D95E6988EE7BB86E696B0E5A29E') USING utf8mb4), 3012, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderItem:add',    '#', 'admin', sysdate(), ''),
(3213, CONVERT(UNHEX('E8AEA2E58D95E6988EE7BB86E4BFAEE694B9') USING utf8mb4), 3012, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderItem:edit',   '#', 'admin', sysdate(), ''),
(3214, CONVERT(UNHEX('E8AEA2E58D95E6988EE7BB86E588A0E999A4') USING utf8mb4), 3012, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderItem:remove', '#', 'admin', sysdate(), ''),
(3215, CONVERT(UNHEX('E8AEA2E58D95E6988EE7BB86E5AFBCE587BA') USING utf8mb4), 3012, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:orderItem:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3012), (1, 3211), (1, 3212), (1, 3213), (1, 3214), (1, 3215);
