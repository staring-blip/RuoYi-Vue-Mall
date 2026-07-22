-- ----------------------------
-- ????8.1???????? mall_stock_log?????? + ???????? + ?????
-- ?????ry
-- ??��?cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p???? ry < sql/mall_task08_stock_log.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_stock_log;
CREATE TABLE mall_stock_log (
  log_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '???ID',
  sku_id          bigint(20)      NOT NULL                   COMMENT 'SKU ID',
  product_id      bigint(20)      NOT NULL                   COMMENT '???ID',
  change_type     char(1)         NOT NULL                   COMMENT '???????0??? 1????',
  change_num      int(11)         NOT NULL                   COMMENT '??????',
  before_stock    int(11)         DEFAULT 0                  COMMENT '??????',
  after_stock     int(11)         DEFAULT 0                  COMMENT '??????',
  operator        varchar(64)     DEFAULT ''                 COMMENT '??????',
  create_by       varchar(64)     DEFAULT ''                 COMMENT '??????',
  create_time     datetime                                   COMMENT '???????',
  update_by       varchar(64)     DEFAULT ''                 COMMENT '??????',
  update_time     datetime                                   COMMENT '???????',
  remark          varchar(500)    DEFAULT NULL               COMMENT '???',
  PRIMARY KEY (log_id),
  KEY idx_sku_id (sku_id),
  KEY idx_product_id (product_id),
  KEY idx_create_time (create_time)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='????????';

-- ????????????????? SKU 1-7 / ??? 1-4??
INSERT INTO mall_stock_log (log_id, sku_id, product_id, change_type, change_num, before_stock, after_stock, operator, create_by, create_time, remark) VALUES
(1,  1, 1, '0', 50,  0,  50, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 7 DAY), CONVERT(UNHEX('E5889DE5A78BE585A5E5BA93') USING utf8mb4)),
(2,  1, 1, '1', 10, 50,  40, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY), CONVERT(UNHEX('E99480E594AEE587BAE5BA93') USING utf8mb4)),
(3,  2, 1, '0', 30,  0,  30, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 6 DAY), CONVERT(UNHEX('E5889DE5A78BE585A5E5BA93') USING utf8mb4)),
(4,  3, 2, '0', 40,  0,  40, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY), CONVERT(UNHEX('E5889DE5A78BE585A5E5BA93') USING utf8mb4)),
(5,  3, 2, '1', 5,  40,  35, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY), CONVERT(UNHEX('E99480E594AEE587BAE5BA93') USING utf8mb4)),
(6,  4, 3, '0', 60,  0,  60, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY), CONVERT(UNHEX('E5889DE5A78BE585A5E5BA93') USING utf8mb4)),
(7,  5, 4, '0', 80,  0,  80, 'admin', 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY), CONVERT(UNHEX('E5889DE5A78BE585A5E5BA93') USING utf8mb4)),
(8,  5, 4, '1', 20, 80,  60, 'admin', 'admin', sysdate(), CONVERT(UNHEX('E99480E594AEE587BAE5BA93') USING utf8mb4)),
(9,  6, 4, '0', 70,  0,  70, 'admin', 'admin', sysdate(), CONVERT(UNHEX('E5889DE5A78BE585A5E5BA93') USING utf8mb4)),
(10, 7, 4, '1', 3,  50,  47, 'admin', 'admin', sysdate(), CONVERT(UNHEX('E79B98E782B9E8B083E695B4') USING utf8mb4));

-- ??? 3008 ???????????????????? 8.2 ????
DELETE FROM sys_role_menu WHERE menu_id = 3008 OR menu_id BETWEEN 3171 AND 3175;
DELETE FROM sys_menu WHERE menu_id = 3008 OR menu_id BETWEEN 3171 AND 3175;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3008, CONVERT(UNHEX('E5BA93E5AD98E697A5E5BF97') USING utf8mb4), 3000, 8, 'stockLog', 'mall/stockLog/index', '', '', 1, 0, 'C', '0', '0', 'mall:stockLog:list', 'log', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3171, CONVERT(UNHEX('E5BA93E5AD98E697A5E5BF97E69FA5E8AFA2') USING utf8mb4), 3008, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:stockLog:query',  '#', 'admin', sysdate(), ''),
(3172, CONVERT(UNHEX('E5BA93E5AD98E697A5E5BF97E696B0E5A29E') USING utf8mb4), 3008, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:stockLog:add',    '#', 'admin', sysdate(), ''),
(3173, CONVERT(UNHEX('E5BA93E5AD98E697A5E5BF97E4BFAEE694B9') USING utf8mb4), 3008, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:stockLog:edit',   '#', 'admin', sysdate(), ''),
(3174, CONVERT(UNHEX('E5BA93E5AD98E697A5E5BF97E588A0E999A4') USING utf8mb4), 3008, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:stockLog:remove', '#', 'admin', sysdate(), ''),
(3175, CONVERT(UNHEX('E5BA93E5AD98E697A5E5BF97E5AFBCE587BA') USING utf8mb4), 3008, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:stockLog:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3008), (1, 3171), (1, 3172), (1, 3173), (1, 3174), (1, 3175);
