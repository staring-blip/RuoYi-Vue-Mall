-- ----------------------------
-- 任务2：商品分类 mall_category（树表）
-- 数据库：ry
-- 执行后：侧边栏出现「商城管理 > 商品分类」
-- ----------------------------

DROP TABLE IF EXISTS mall_category;
CREATE TABLE mall_category (
  category_id    bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '分类ID',
  parent_id      bigint(20)      DEFAULT 0                  COMMENT '父分类ID',
  ancestors      varchar(500)    DEFAULT ''                 COMMENT '祖级列表',
  category_name  varchar(50)     NOT NULL                   COMMENT '分类名称',
  icon           varchar(255)    DEFAULT ''                 COMMENT '分类图标',
  sort           int(4)          DEFAULT 0                  COMMENT '显示顺序',
  status         char(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  seo_title      varchar(100)    DEFAULT ''                 COMMENT 'SEO标题',
  seo_keywords   varchar(200)    DEFAULT ''                 COMMENT 'SEO关键词',
  description    varchar(500)    DEFAULT ''                 COMMENT '分类描述',
  create_by      varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time    datetime                                   COMMENT '创建时间',
  update_by      varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time    datetime                                   COMMENT '更新时间',
  remark         varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (category_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='商品分类表';

-- ----------------------------
-- 初始化测试数据（三级分类示例）
-- ----------------------------
INSERT INTO mall_category VALUES (1, 0, '0', '全部商品', '', 0, '0', '', '', '商城根分类', 'admin', sysdate(), '', NULL, '');
INSERT INTO mall_category VALUES (2, 1, '0,1', '数码电器', '', 1, '0', '数码电器', '手机,电脑,数码', '数码家电大类', 'admin', sysdate(), '', NULL, '');
INSERT INTO mall_category VALUES (3, 1, '0,1', '服装鞋帽', '', 2, '0', '服装鞋帽', '男装,女装,鞋靴', '服饰大类', 'admin', sysdate(), '', NULL, '');
INSERT INTO mall_category VALUES (4, 2, '0,1,2', '手机通讯', '', 1, '0', '', '', '二级分类', 'admin', sysdate(), '', NULL, '');
INSERT INTO mall_category VALUES (5, 2, '0,1,2', '电脑办公', '', 2, '0', '', '', '二级分类', 'admin', sysdate(), '', NULL, '');
INSERT INTO mall_category VALUES (6, 4, '0,1,2,4', '智能手机', '', 1, '0', '', '', '三级分类', 'admin', sysdate(), '', NULL, '');
INSERT INTO mall_category VALUES (7, 3, '0,1,3', '男装', '', 1, '0', '', '', '二级分类', 'admin', sysdate(), '', NULL, '');

-- ----------------------------
-- 商城管理菜单（menu_id 从 3000 段起）
-- ----------------------------
DELETE FROM sys_role_menu WHERE menu_id BETWEEN 3000 AND 3105;
DELETE FROM sys_menu WHERE menu_id BETWEEN 3000 AND 3105;

-- 一级目录：商城管理
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3000, '商城管理', 0, 5, 'mall', NULL, '', '', 1, 0, 'M', '0', '0', '', 'shopping', 'admin', sysdate(), '商城管理目录');

-- 二级菜单：商品分类
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3001, '商品分类', 3000, 1, 'category', 'mall/category/index', '', '', 1, 0, 'C', '0', '0', 'mall:category:list', 'tree', 'admin', sysdate(), '商品分类菜单');

-- 按钮权限
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3101, '商品分类查询', 3001, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:category:query',  '#', 'admin', sysdate(), ''),
(3102, '商品分类新增', 3001, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:category:add',    '#', 'admin', sysdate(), ''),
(3103, '商品分类修改', 3001, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:category:edit',   '#', 'admin', sysdate(), ''),
(3104, '商品分类删除', 3001, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:category:remove', '#', 'admin', sysdate(), ''),
(3105, '商品分类导出', 3001, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:category:export', '#', 'admin', sysdate(), '');

-- 管理员角色授权
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3000), (1, 3001), (1, 3101), (1, 3102), (1, 3103), (1, 3104), (1, 3105);

-- ----------------------------
-- 代码生成器配置（可选：若依后台「导入」后可直接生成）
-- ----------------------------
DELETE c FROM gen_table_column c
INNER JOIN gen_table t ON c.table_id = t.table_id
WHERE t.table_name = 'mall_category';
DELETE FROM gen_table WHERE table_name = 'mall_category';

INSERT INTO gen_table (
  table_name, table_comment, class_name, tpl_category, tpl_web_type,
  package_name, module_name, business_name, function_name, function_author,
  form_col_num, gen_type, gen_path, options, create_by, create_time, remark
) VALUES (
  'mall_category', '商品分类表', 'MallCategory', 'tree', 'element-ui',
  'com.ruoyi.mall', 'mall', 'category', '商品分类', 'ruoyi',
  1, '0', '/', '{"treeCode":"category_id","treeParentCode":"parent_id","treeName":"category_name","parentMenuId":3000}', 'admin', sysdate(), '任务2-商品分类树表'
);

SET @table_id = LAST_INSERT_ID();

INSERT INTO gen_table_column (
  table_id, column_name, column_comment, column_type, java_type, java_field,
  is_pk, is_increment, is_required, is_insert, is_edit, is_list, is_query,
  query_type, html_type, dict_type, sort, create_by, create_time
) VALUES
(@table_id, 'category_id',   '分类ID',   'bigint(20)',   'Long',   'categoryId',   '1', '1', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   1,  'admin', sysdate()),
(@table_id, 'parent_id',     '父分类ID', 'bigint(20)',   'Long',   'parentId',     '0', '0', '0', '1', '1', '0', '0', 'EQ', 'input',       '',                   2,  'admin', sysdate()),
(@table_id, 'ancestors',     '祖级列表', 'varchar(500)', 'String', 'ancestors',    '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   3,  'admin', sysdate()),
(@table_id, 'category_name', '分类名称', 'varchar(50)',  'String', 'categoryName', '0', '0', '1', '1', '1', '1', '1', 'LIKE','input',       '',                   4,  'admin', sysdate()),
(@table_id, 'icon',          '分类图标', 'varchar(255)', 'String', 'icon',         '0', '0', '0', '1', '1', '1', '0', 'EQ', 'imageUpload', '',                   5,  'admin', sysdate()),
(@table_id, 'sort',          '显示顺序', 'int(4)',       'Integer','sort',         '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input',       '',                   6,  'admin', sysdate()),
(@table_id, 'status',        '状态',     'char(1)',      'String', 'status',       '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',       'sys_normal_disable', 7,  'admin', sysdate()),
(@table_id, 'seo_title',     'SEO标题',  'varchar(100)', 'String', 'seoTitle',     '0', '0', '0', '1', '1', '0', '0', 'EQ', 'input',       '',                   8,  'admin', sysdate()),
(@table_id, 'seo_keywords',  'SEO关键词','varchar(200)', 'String', 'seoKeywords',  '0', '0', '0', '1', '1', '0', '0', 'EQ', 'input',       '',                   9,  'admin', sysdate()),
(@table_id, 'description',   '分类描述', 'varchar(500)', 'String', 'description',  '0', '0', '0', '1', '1', '0', '0', 'EQ', 'textarea',    '',                   10, 'admin', sysdate()),
(@table_id, 'create_by',     '创建者',   'varchar(64)',  'String', 'createBy',     '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   11, 'admin', sysdate()),
(@table_id, 'create_time',   '创建时间', 'datetime',     'Date',   'createTime',   '0', '0', '0', '0', '0', '0', '0', 'EQ', 'datetime',    '',                   12, 'admin', sysdate()),
(@table_id, 'update_by',     '更新者',   'varchar(64)',  'String', 'updateBy',     '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input',       '',                   13, 'admin', sysdate()),
(@table_id, 'update_time',   '更新时间', 'datetime',     'Date',   'updateTime',   '0', '0', '0', '0', '0', '0', '0', 'EQ', 'datetime',    '',                   14, 'admin', sysdate()),
(@table_id, 'remark',        '备注',     'varchar(500)', 'String', 'remark',       '0', '0', '0', '1', '1', '0', '0', 'EQ', 'textarea',    '',                   15, 'admin', sysdate());
