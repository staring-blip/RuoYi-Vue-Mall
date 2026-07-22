-- ----------------------------
-- 任务3：品牌管理 mall_brand（单表 CRUD + LOGO）
-- 数据库：ry
-- 执行：cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p密码 ry < sql/mall_task03_brand.sql"
-- ----------------------------

DROP TABLE IF EXISTS mall_brand;
CREATE TABLE mall_brand (
  brand_id      bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '品牌ID',
  brand_name    varchar(50)     NOT NULL                   COMMENT '品牌名称',
  logo          varchar(255)    DEFAULT ''                 COMMENT '品牌LOGO',
  description   varchar(500)    DEFAULT ''                 COMMENT '品牌简介',
  sort          int(4)          DEFAULT 0                  COMMENT '显示顺序',
  status        char(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_by     varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time   datetime                                   COMMENT '创建时间',
  update_by     varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time   datetime                                   COMMENT '更新时间',
  remark        varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (brand_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='商品品牌表';

-- 测试数据（UTF-8 HEX，避免 Windows 乱码）
INSERT INTO mall_brand (brand_id, brand_name, logo, description, sort, status, create_by, create_time) VALUES
(1, CONVERT(UNHEX('E88BB9E69E9C') USING utf8mb4), '', CONVERT(UNHEX('E585A8E79083E79FA5E5908DE6B688E8B4B9E794B5E5AD90E59381E7898C') USING utf8mb4), 1, '0', 'admin', sysdate()),
(2, CONVERT(UNHEX('E58D8EE4B8BA') USING utf8mb4), '', CONVERT(UNHEX('E9809AE4BFA1E4B88EE699BAE883BDE7BB88E7ABAFE59381E7898C') USING utf8mb4), 2, '0', 'admin', sysdate()),
(3, CONVERT(UNHEX('E5B08FE7B1B3') USING utf8mb4), '', CONVERT(UNHEX('E4BA92E88194E7BD91E699BAE883BDE7A1ACE4BBB6E59381E7898C') USING utf8mb4), 3, '0', 'admin', sysdate()),
(4, CONVERT(UNHEX('E88090E5858B') USING utf8mb4), '', CONVERT(UNHEX('E8BF90E58AA8E69C8DE9A5B0E4B88EE99E8BE7B1BBE59381E7898C') USING utf8mb4), 4, '0', 'admin', sysdate()),
(5, CONVERT(UNHEX('E998BFE8BFAAE8BEBEE696AF') USING utf8mb4), '', CONVERT(UNHEX('E59BBDE99985E8BF90E58AA8E59381E7898C') USING utf8mb4), 5, '0', 'admin', sysdate());

-- 菜单（3002 段，不删除已有商品分类菜单）
DELETE FROM sys_role_menu WHERE menu_id BETWEEN 3002 AND 3002 OR menu_id BETWEEN 3111 AND 3115;
DELETE FROM sys_menu WHERE menu_id = 3002 OR menu_id BETWEEN 3111 AND 3115;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3002, CONVERT(UNHEX('E59381E7898CE7AEA1E79086') USING utf8mb4), 3000, 2, 'brand', 'mall/brand/index', '', '', 1, 0, 'C', '0', '0', 'mall:brand:list', 'star', 'admin', sysdate(), '品牌管理菜单');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3111, CONVERT(UNHEX('E59381E7898CE69FA5E8AFA2') USING utf8mb4), 3002, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:brand:query',  '#', 'admin', sysdate(), ''),
(3112, CONVERT(UNHEX('E59381E7898CE696B0E5A29E') USING utf8mb4), 3002, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:brand:add',    '#', 'admin', sysdate(), ''),
(3113, CONVERT(UNHEX('E59381E7898CE4BFAEE694B9') USING utf8mb4), 3002, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:brand:edit',   '#', 'admin', sysdate(), ''),
(3114, CONVERT(UNHEX('E59381E7898CE588A0E999A4') USING utf8mb4), 3002, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:brand:remove', '#', 'admin', sysdate(), ''),
(3115, CONVERT(UNHEX('E59381E7898CE5AFBCE587BA') USING utf8mb4), 3002, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:brand:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3002), (1, 3111), (1, 3112), (1, 3113), (1, 3114), (1, 3115);

-- 代码生成器配置
DELETE c FROM gen_table_column c
INNER JOIN gen_table t ON c.table_id = t.table_id
WHERE t.table_name = 'mall_brand';
DELETE FROM gen_table WHERE table_name = 'mall_brand';

INSERT INTO gen_table (
  table_name, table_comment, class_name, tpl_category, tpl_web_type,
  package_name, module_name, business_name, function_name, function_author,
  form_col_num, gen_type, gen_path, options, create_by, create_time, remark
) VALUES (
  'mall_brand', 'mall_brand', 'MallBrand', 'crud', 'element-ui',
  'com.ruoyi.mall', 'mall', 'brand', 'brand', 'ruoyi',
  1, '0', '/', '{"parentMenuId":3000}', 'admin', sysdate(), '任务3-品牌管理'
);

SET @table_id = LAST_INSERT_ID();

INSERT INTO gen_table_column (
  table_id, column_name, column_comment, column_type, java_type, java_field,
  is_pk, is_increment, is_required, is_insert, is_edit, is_list, is_query,
  query_type, html_type, dict_type, sort, create_by, create_time
) VALUES
(@table_id, 'brand_id',      '品牌ID',   'bigint(20)',   'Long',    'brandId',     '1', '1', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   1,  'admin', sysdate()),
(@table_id, 'brand_name',    '品牌名称', 'varchar(50)',  'String',  'brandName',   '0', '0', '1', '1', '1', '1', '1', 'LIKE','input',       '',                   2,  'admin', sysdate()),
(@table_id, 'logo',          '品牌LOGO', 'varchar(255)', 'String', 'logo',        '0', '0', '0', '1', '1', '1', '0', 'EQ', 'imageUpload', '',                   3,  'admin', sysdate()),
(@table_id, 'description',   '品牌简介', 'varchar(500)', 'String',  'description', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'textarea',    '',                   4,  'admin', sysdate()),
(@table_id, 'sort',          '显示顺序', 'int(4)',       'Integer', 'sort',        '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input',       '',                   5,  'admin', sysdate()),
(@table_id, 'status',        '状态',     'char(1)',      'String',  'status',      '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',       'sys_normal_disable', 6,  'admin', sysdate()),
(@table_id, 'create_by',     '创建者',   'varchar(64)',  'String',  'createBy',    '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   7,  'admin', sysdate()),
(@table_id, 'create_time',   '创建时间', 'datetime',     'Date',    'createTime',  '0', '0', '0', '0', '0', '0', '0', 'EQ', 'datetime',    '',                   8,  'admin', sysdate()),
(@table_id, 'update_by',     '更新者',   'varchar(64)',  'String',  'updateBy',    '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   9,  'admin', sysdate()),
(@table_id, 'update_time',   '更新时间', 'datetime',     'Date',    'updateTime',  '0', '0', '0', '0', '0', '0', '0', 'EQ', 'datetime',    '',                  10,  'admin', sysdate()),
(@table_id, 'remark',        '备注',     'varchar(500)', 'String',  'remark',      '0', '0', '0', '1', '1', '0', '0', 'EQ', 'textarea',    '',                  11,  'admin', sysdate());
