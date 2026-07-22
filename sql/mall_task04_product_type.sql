-- ----------------------------
-- 任务4：商品类型模板 mall_product_type（单表 CRUD）
-- 数据库：ry
-- ----------------------------

DROP TABLE IF EXISTS mall_product_type;
CREATE TABLE mall_product_type (
  type_id       bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '类型ID',
  type_name     varchar(50)     NOT NULL                   COMMENT '类型名称',
  description   varchar(500)    DEFAULT ''                 COMMENT '类型说明',
  sort          int(4)          DEFAULT 0                  COMMENT '显示顺序',
  status        char(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_by     varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time   datetime                                   COMMENT '创建时间',
  update_by     varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time   datetime                                   COMMENT '更新时间',
  remark        varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (type_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='商品类型模板表';

INSERT INTO mall_product_type (type_id, type_name, description, sort, status, create_by, create_time) VALUES
(1, CONVERT(UNHEX('E69C8DE8A385') USING utf8mb4), CONVERT(UNHEX('E69C8DE8A385E99E8BE5B8BDE7B1BBE59586E59381E6A8A1E69DBF') USING utf8mb4), 1, '0', 'admin', sysdate()),
(2, CONVERT(UNHEX('E695B0E7A081') USING utf8mb4), CONVERT(UNHEX('E695B0E7A081E794B5E599A8E7B1BBE59586E59381E6A8A1E69DBF') USING utf8mb4), 2, '0', 'admin', sysdate()),
(3, CONVERT(UNHEX('E9A39FE59381') USING utf8mb4), CONVERT(UNHEX('E9A39FE59381E9A5AEE69699E7B1BBE59586E59381E6A8A1E69DBF') USING utf8mb4), 3, '0', 'admin', sysdate()),
(4, CONVERT(UNHEX('E5AEB6E5B185') USING utf8mb4), CONVERT(UNHEX('E5AEB6E5B185E697A5E794A8E7B1BBE59586E59381E6A8A1E69DBF') USING utf8mb4), 4, '0', 'admin', sysdate()),
(5, CONVERT(UNHEX('E7BE8EE5A686') USING utf8mb4), CONVERT(UNHEX('E7BE8EE5A686E68AA4E882A4E7B1BBE59586E59381E6A8A1E69DBF') USING utf8mb4), 5, '0', 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3003 OR menu_id BETWEEN 3121 AND 3125;
DELETE FROM sys_menu WHERE menu_id = 3003 OR menu_id BETWEEN 3121 AND 3125;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3003, CONVERT(UNHEX('E59586E59381E7B1BBE59E8B') USING utf8mb4), 3000, 3, 'productType', 'mall/productType/index', '', '', 1, 0, 'C', '0', '0', 'mall:productType:list', 'component', 'admin', sysdate(), '商品类型菜单');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3121, CONVERT(UNHEX('E7B1BBE59E8BE69FA5E8AFA2') USING utf8mb4), 3003, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productType:query',  '#', 'admin', sysdate(), ''),
(3122, CONVERT(UNHEX('E7B1BBE59E8BE696B0E5A29E') USING utf8mb4), 3003, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productType:add',    '#', 'admin', sysdate(), ''),
(3123, CONVERT(UNHEX('E7B1BBE59E8BE4BFAEE694B9') USING utf8mb4), 3003, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productType:edit',   '#', 'admin', sysdate(), ''),
(3124, CONVERT(UNHEX('E7B1BBE59E8BE588A0E999A4') USING utf8mb4), 3003, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productType:remove', '#', 'admin', sysdate(), ''),
(3125, CONVERT(UNHEX('E7B1BBE59E8BE5AFBCE587BA') USING utf8mb4), 3003, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:productType:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3003), (1, 3121), (1, 3122), (1, 3123), (1, 3124), (1, 3125);

DELETE c FROM gen_table_column c INNER JOIN gen_table t ON c.table_id = t.table_id WHERE t.table_name = 'mall_product_type';
DELETE FROM gen_table WHERE table_name = 'mall_product_type';

INSERT INTO gen_table (
  table_name, table_comment, class_name, tpl_category, tpl_web_type,
  package_name, module_name, business_name, function_name, function_author,
  form_col_num, gen_type, gen_path, options, create_by, create_time, remark
) VALUES (
  'mall_product_type', 'mall_product_type', 'MallProductType', 'crud', 'element-ui',
  'com.ruoyi.mall', 'mall', 'productType', 'productType', 'ruoyi',
  1, '0', '/', '{"parentMenuId":3000}', 'admin', sysdate(), 'task4'
);
