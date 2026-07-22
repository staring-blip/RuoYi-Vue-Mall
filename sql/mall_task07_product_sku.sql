-- 任务7：SKU规格 mall_product_sku
USE ry;

DROP TABLE IF EXISTS mall_product_sku;
CREATE TABLE mall_product_sku (
  sku_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'SKU ID',
  product_id      bigint(20)      NOT NULL                   COMMENT 'SPU商品ID',
  sku_code        varchar(64)     DEFAULT ''                 COMMENT 'SKU编码',
  sku_name        varchar(200)    NOT NULL                   COMMENT '规格名称',
  spec_json       varchar(500)    DEFAULT ''                 COMMENT '规格JSON',
  pic             varchar(255)    DEFAULT ''                 COMMENT 'SKU图片',
  price           decimal(10,2)   DEFAULT 0.00               COMMENT '销售价',
  original_price  decimal(10,2)   DEFAULT 0.00               COMMENT '划线价',
  cost_price      decimal(10,2)   DEFAULT 0.00               COMMENT '成本价',
  stock           int(11)         DEFAULT 0                  COMMENT '库存',
  warn_stock      int(11)         DEFAULT 0                  COMMENT '预警库存',
  sale_count      int(11)         DEFAULT 0                  COMMENT '销量',
  status          char(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_by       varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time     datetime                                   COMMENT '创建时间',
  update_by       varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time     datetime                                   COMMENT '更新时间',
  remark          varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (sku_id),
  KEY idx_product_id (product_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='SKU规格表';

INSERT INTO mall_product_sku (sku_id, product_id, sku_code, sku_name, spec_json, price, original_price, cost_price, stock, warn_stock, sale_count, status, create_by, create_time) VALUES
(1, 1, 'IP15P-256-BK', '256G/黑色', '{"内存":"256G","颜色":"黑色"}', 8999.00, 9999.00, 6500.00, 50, 10, 30, '0', 'admin', sysdate()),
(2, 1, 'IP15P-512-BK', '512G/黑色', '{"内存":"512G","颜色":"黑色"}', 9999.00, 10999.00, 7200.00, 30, 5, 20, '0', 'admin', sysdate()),
(3, 2, 'HWM60-256-WH', '256G/白色', '{"内存":"256G","颜色":"白色"}', 6999.00, 7999.00, 5200.00, 40, 8, 25, '0', 'admin', sysdate()),
(4, 3, 'MI14U-256-BK', '256G/黑色', '{"内存":"256G","颜色":"黑色"}', 5999.00, 6499.00, 4500.00, 60, 10, 45, '0', 'admin', sysdate()),
(5, 4, 'NKAM-RED-M', '红/M', '{"颜色":"红","尺码":"M"}', 899.00, 1299.00, 450.00, 80, 15, 50, '0', 'admin', sysdate()),
(6, 4, 'NKAM-RED-L', '红/L', '{"颜色":"红","尺码":"L"}', 899.00, 1299.00, 450.00, 70, 15, 40, '0', 'admin', sysdate()),
(7, 4, 'NKAM-BK-XL', '黑色/XL', '{"颜色":"黑色","尺码":"XL"}', 899.00, 1299.00, 450.00, 50, 10, 30, '0', 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3007 OR menu_id BETWEEN 3161 AND 3165;
DELETE FROM sys_menu WHERE menu_id = 3007 OR menu_id BETWEEN 3161 AND 3165;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3007, CONVERT(UNHEX('534B55E7AEA1E79086') USING utf8mb4), 3000, 7, 'productSku', 'mall/productSku/index', '', '', 1, 0, 'C', '0', '0', 'mall:productSku:list', 'component', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3161, CONVERT(UNHEX('534B55E69FA5E8AFA2') USING utf8mb4), 3007, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productSku:query',  '#', 'admin', sysdate(), ''),
(3162, CONVERT(UNHEX('534B55E696B0E5A29E') USING utf8mb4), 3007, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productSku:add',    '#', 'admin', sysdate(), ''),
(3163, CONVERT(UNHEX('534B55E4BFAEE694B9') USING utf8mb4), 3007, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productSku:edit',   '#', 'admin', sysdate(), ''),
(3164, CONVERT(UNHEX('534B55E588A0E999A4') USING utf8mb4), 3007, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productSku:remove', '#', 'admin', sysdate(), ''),
(3165, CONVERT(UNHEX('534B55E5AFBCE587BA') USING utf8mb4), 3007, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productSku:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1,3007),(1,3161),(1,3162),(1,3163),(1,3164),(1,3165);
