-- 任务6：SPU商品 mall_product（单表 + 多图 + 富文本详情）
USE ry;

DROP TABLE IF EXISTS mall_product;
CREATE TABLE mall_product (
  product_id          bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '商品ID',
  category_id         bigint(20)      NOT NULL                   COMMENT '分类ID',
  brand_id            bigint(20)      DEFAULT NULL               COMMENT '品牌ID',
  type_id             bigint(20)      DEFAULT NULL               COMMENT '商品类型ID',
  merchant_id         bigint(20)      DEFAULT 0                  COMMENT '商户ID',
  shop_id             bigint(20)      DEFAULT 0                  COMMENT '店铺ID',
  product_name        varchar(200)    NOT NULL                   COMMENT '商品名称',
  product_sn          varchar(64)     DEFAULT ''                 COMMENT '货号',
  pic                 varchar(255)    DEFAULT ''                 COMMENT '主图',
  album_pics          varchar(2000)   DEFAULT ''                 COMMENT '相册图(逗号分隔)',
  detail              text                                       COMMENT '详情',
  price               decimal(10,2)   DEFAULT 0.00               COMMENT '销售价',
  original_price      decimal(10,2)   DEFAULT 0.00               COMMENT '划线价',
  cost_price          decimal(10,2)   DEFAULT 0.00               COMMENT '成本价',
  stock               int(11)         DEFAULT 0                  COMMENT '库存',
  sale_count          int(11)         DEFAULT 0                  COMMENT '销量',
  unit                varchar(20)     DEFAULT ''                 COMMENT '单位',
  weight              decimal(10,2)   DEFAULT 0.00               COMMENT '重量kg',
  product_type        char(1)         DEFAULT '0'                COMMENT '0实物1虚拟',
  publish_status      char(1)         DEFAULT '0'                COMMENT '0下架1上架',
  verify_status       char(1)         DEFAULT '1'                COMMENT '0未审1通过2拒绝',
  freight_template_id bigint(20)      DEFAULT NULL               COMMENT '运费模板ID',
  keywords            varchar(200)    DEFAULT ''                 COMMENT '搜索关键词',
  sort                int(4)          DEFAULT 0                  COMMENT '排序',
  del_flag            char(1)         DEFAULT '0'                COMMENT '0存在2删除',
  create_by           varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time         datetime                                   COMMENT '创建时间',
  update_by           varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time         datetime                                   COMMENT '更新时间',
  remark              varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (product_id),
  KEY idx_category_id (category_id),
  KEY idx_brand_id (brand_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='SPU商品表';

INSERT INTO mall_product (product_id, category_id, brand_id, type_id, product_name, product_sn, price, original_price, cost_price, stock, sale_count, unit, publish_status, verify_status, keywords, sort, detail, create_by, create_time) VALUES
(1, 6, 1, 2, CONVERT(UNHEX('6950686F6E652031352050726F') USING utf8mb4), 'SN-IP15P-001', 8999.00, 9999.00, 6500.00, 100, 56, CONVERT(UNHEX('E58FB0') USING utf8mb4), '1', '1', 'iPhone,Apple,phone', 1, CONVERT(UNHEX('E6B58BE8AF95E59586E59381E8AFA6E68385') USING utf8mb4), 'admin', sysdate()),
(2, 6, 2, 2, CONVERT(UNHEX('E58D8EE4B8BA204D617465203630') USING utf8mb4), 'SN-HW-M60-001', 6999.00, 7999.00, 5200.00, 80, 42, CONVERT(UNHEX('E58FB0') USING utf8mb4), '1', '1', 'Huawei,Mate', 2, CONVERT(UNHEX('E6B58BE8AF95E59586E59381E8AFA6E68385') USING utf8mb4), 'admin', sysdate()),
(3, 6, 3, 2, CONVERT(UNHEX('E5B08FE7B1B3313420556C747261') USING utf8mb4), 'SN-MI14U-001', 5999.00, 6499.00, 4500.00, 120, 88, CONVERT(UNHEX('E58FB0') USING utf8mb4), '1', '1', 'Xiaomi,Ultra', 3, CONVERT(UNHEX('E6B58BE8AF95E59586E59381E8AFA6E68385') USING utf8mb4), 'admin', sysdate()),
(4, 7, 4, 1, CONVERT(UNHEX('E88090E5858B416972204D6178') USING utf8mb4), 'SN-NK-AM-001', 899.00, 1299.00, 450.00, 200, 120, CONVERT(UNHEX('E58F8C') USING utf8mb4), '1', '1', 'Nike,shoes', 4, CONVERT(UNHEX('E6B58BE8AF95E59586E59381E8AFA6E68385') USING utf8mb4), 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3006 OR menu_id BETWEEN 3151 AND 3155;
DELETE FROM sys_menu WHERE menu_id = 3006 OR menu_id BETWEEN 3151 AND 3155;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3006, CONVERT(UNHEX('E59586E59381E7AEA1E79086') USING utf8mb4), 3000, 6, 'product', 'mall/product/index', '', '', 1, 0, 'C', '0', '0', 'mall:product:list', 'shopping', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3151, CONVERT(UNHEX('E59586E59381E69FA5E8AFA2') USING utf8mb4), 3006, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:product:query',  '#', 'admin', sysdate(), ''),
(3152, CONVERT(UNHEX('E59586E59381E696B0E5A29E') USING utf8mb4), 3006, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:product:add',    '#', 'admin', sysdate(), ''),
(3153, CONVERT(UNHEX('E59586E59381E4BFAEE694B9') USING utf8mb4), 3006, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:product:edit',   '#', 'admin', sysdate(), ''),
(3154, CONVERT(UNHEX('E59586E59381E588A0E999A4') USING utf8mb4), 3006, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:product:remove', '#', 'admin', sysdate(), ''),
(3155, CONVERT(UNHEX('E59586E59381E5AFBCE587BA') USING utf8mb4), 3006, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:product:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1,3006),(1,3151),(1,3152),(1,3153),(1,3154),(1,3155);
