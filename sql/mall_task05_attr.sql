-- 任务5：商品属性 mall_attr + 属性值 mall_attr_value
USE ry;

DROP TABLE IF EXISTS mall_attr_value;
DROP TABLE IF EXISTS mall_attr;

CREATE TABLE mall_attr (
  attr_id       bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '属性ID',
  type_id       bigint(20)      NOT NULL                   COMMENT '商品类型ID',
  attr_name     varchar(50)     NOT NULL                   COMMENT '属性名称',
  attr_type     char(1)         DEFAULT '0'                COMMENT '属性类型（0销售属性 1基础属性）',
  sort          int(4)          DEFAULT 0                  COMMENT '显示顺序',
  status        char(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_by     varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time   datetime                                   COMMENT '创建时间',
  update_by     varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time   datetime                                   COMMENT '更新时间',
  remark        varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (attr_id),
  KEY idx_type_id (type_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='商品属性表';

CREATE TABLE mall_attr_value (
  value_id      bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '属性值ID',
  attr_id       bigint(20)      NOT NULL                   COMMENT '属性ID',
  value_name    varchar(50)     NOT NULL                   COMMENT '属性值',
  sort          int(4)          DEFAULT 0                  COMMENT '显示顺序',
  status        char(1)         DEFAULT '0'                COMMENT '状态（0正常 1停用）',
  create_by     varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time   datetime                                   COMMENT '创建时间',
  update_by     varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time   datetime                                   COMMENT '更新时间',
  remark        varchar(500)    DEFAULT NULL               COMMENT '备注',
  PRIMARY KEY (value_id),
  KEY idx_attr_id (attr_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='商品属性值表';

-- 属性测试数据
INSERT INTO mall_attr (attr_id, type_id, attr_name, attr_type, sort, status, create_by, create_time) VALUES
(1, 1, CONVERT(UNHEX('E9A29CE889B2') USING utf8mb4), '0', 1, '0', 'admin', sysdate()),
(2, 1, CONVERT(UNHEX('E5B0BAE5AFB8') USING utf8mb4), '0', 2, '0', 'admin', sysdate()),
(3, 2, CONVERT(UNHEX('E58685E5AD98') USING utf8mb4), '0', 1, '0', 'admin', sysdate()),
(4, 2, CONVERT(UNHEX('E9A29CE889B2') USING utf8mb4), '0', 2, '0', 'admin', sysdate()),
(5, 3, CONVERT(UNHEX('E8A784E6A0BC') USING utf8mb4), '0', 1, '0', 'admin', sysdate()),
(6, 3, CONVERT(UNHEX('E4BAA7E59CB0') USING utf8mb4), '1', 2, '0', 'admin', sysdate());

-- 属性值测试数据
INSERT INTO mall_attr_value (value_id, attr_id, value_name, sort, status, create_by, create_time) VALUES
(1, 1, CONVERT(UNHEX('E7BAA2') USING utf8mb4), 1, '0', 'admin', sysdate()),
(2, 1, CONVERT(UNHEX('E8939D') USING utf8mb4), 2, '0', 'admin', sysdate()),
(3, 1, CONVERT(UNHEX('E9BB91') USING utf8mb4), 3, '0', 'admin', sysdate()),
(4, 1, CONVERT(UNHEX('E799BD') USING utf8mb4), 4, '0', 'admin', sysdate()),
(5, 2, 'S', 1, '0', 'admin', sysdate()),
(6, 2, 'M', 2, '0', 'admin', sysdate()),
(7, 2, 'L', 3, '0', 'admin', sysdate()),
(8, 2, 'XL', 4, '0', 'admin', sysdate()),
(9, 3, '128G', 1, '0', 'admin', sysdate()),
(10, 3, '256G', 2, '0', 'admin', sysdate()),
(11, 3, '512G', 3, '0', 'admin', sysdate()),
(12, 4, CONVERT(UNHEX('E9BB91E889B2') USING utf8mb4), 1, '0', 'admin', sysdate()),
(13, 4, CONVERT(UNHEX('E799BDE889B2') USING utf8mb4), 2, '0', 'admin', sysdate()),
(14, 5, '500g', 1, '0', 'admin', sysdate()),
(15, 5, '1kg', 2, '0', 'admin', sysdate()),
(16, 6, CONVERT(UNHEX('E59BBDE4BAA7') USING utf8mb4), 1, '0', 'admin', sysdate()),
(17, 6, CONVERT(UNHEX('E8BF9BE58FA3') USING utf8mb4), 2, '0', 'admin', sysdate());

-- 菜单
DELETE FROM sys_role_menu WHERE menu_id IN (3004,3005) OR menu_id BETWEEN 3131 AND 3145;
DELETE FROM sys_menu WHERE menu_id IN (3004,3005) OR menu_id BETWEEN 3131 AND 3145;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3004, CONVERT(UNHEX('E59586E59381E5B19EE680A7') USING utf8mb4), 3000, 4, 'attr', 'mall/attr/index', '', '', 1, 0, 'C', '0', '0', 'mall:attr:list', 'edit', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3131, CONVERT(UNHEX('E5B19EE680A7E69FA5E8AFA2') USING utf8mb4), 3004, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attr:query',  '#', 'admin', sysdate(), ''),
(3132, CONVERT(UNHEX('E5B19EE680A7E696B0E5A29E') USING utf8mb4), 3004, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attr:add',    '#', 'admin', sysdate(), ''),
(3133, CONVERT(UNHEX('E5B19EE680A7E4BFAEE694B9') USING utf8mb4), 3004, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attr:edit',   '#', 'admin', sysdate(), ''),
(3134, CONVERT(UNHEX('E5B19EE680A7E588A0E999A4') USING utf8mb4), 3004, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attr:remove', '#', 'admin', sysdate(), ''),
(3135, CONVERT(UNHEX('E5B19EE680A7E5AFBCE587BA') USING utf8mb4), 3004, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attr:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3005, CONVERT(UNHEX('E5B19EE680A7E580BCE7AEA1E79086') USING utf8mb4), 3000, 5, 'attrValue', 'mall/attrValue/index', '', '', 1, 0, 'C', '0', '0', 'mall:attrValue:list', 'list', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3141, CONVERT(UNHEX('E5B19EE680A7E580BCE69FA5E8AFA2') USING utf8mb4), 3005, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attrValue:query',  '#', 'admin', sysdate(), ''),
(3142, CONVERT(UNHEX('E5B19EE680A7E580BCE696B0E5A29E') USING utf8mb4), 3005, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attrValue:add',    '#', 'admin', sysdate(), ''),
(3143, CONVERT(UNHEX('E5B19EE680A7E580BCE4BFAEE694B9') USING utf8mb4), 3005, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attrValue:edit',   '#', 'admin', sysdate(), ''),
(3144, CONVERT(UNHEX('E5B19EE680A7E580BCE588A0E999A4') USING utf8mb4), 3005, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attrValue:remove', '#', 'admin', sysdate(), ''),
(3145, CONVERT(UNHEX('E5B19EE680A7E580BCE5AFBCE587BA') USING utf8mb4), 3005, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:attrValue:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1,3004),(1,3131),(1,3132),(1,3133),(1,3134),(1,3135),
(1,3005),(1,3141),(1,3142),(1,3143),(1,3144),(1,3145);
