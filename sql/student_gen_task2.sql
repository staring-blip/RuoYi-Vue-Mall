-- 任务二：代码生成器 - 导入 t_student 并配置 Vue2 模板
-- 执行前请确保已执行 sql/student.sql 创建 t_student 表

-- 1. 兼容旧库：补全 gen_table.tpl_web_type 字段（若已存在则跳过）
SET @col_exists = (
  SELECT COUNT(*) FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'gen_table' AND COLUMN_NAME = 'tpl_web_type'
);
SET @sql = IF(@col_exists = 0,
  'ALTER TABLE gen_table ADD COLUMN tpl_web_type varchar(30) DEFAULT '''' COMMENT ''前端模板类型'' AFTER tpl_category',
  'SELECT ''tpl_web_type already exists'' AS msg');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 2. 清理旧的 t_student 生成配置（若存在）
DELETE c FROM gen_table_column c
INNER JOIN gen_table t ON c.table_id = t.table_id
WHERE t.table_name = 't_student';
DELETE FROM gen_table WHERE table_name = 't_student';

-- 3. 插入生成配置（对应图片：Vue2 / system / student / 学生信息 / 系统管理）
INSERT INTO gen_table (
  table_name, table_comment, class_name, tpl_category, tpl_web_type,
  package_name, module_name, business_name, function_name, function_author,
  form_col_num, gen_type, gen_path, options, create_by, create_time, remark
) VALUES (
  't_student', '学生信息表', 'Student', 'crud', 'element-ui',
  'com.ruoyi.system', 'system', 'student', '学生信息', 'ruoyi',
  1, '0', '/', '{"genView":"0","parentMenuId":1}', 'admin', sysdate(), '作业-学生信息单表CRUD'
);

SET @table_id = LAST_INSERT_ID();

-- 4. 插入字段配置
INSERT INTO gen_table_column (
  table_id, column_name, column_comment, column_type, java_type, java_field,
  is_pk, is_increment, is_required, is_insert, is_edit, is_list, is_query,
  query_type, html_type, dict_type, sort, create_by, create_time
) VALUES
(@table_id, 'student_id',     '学生ID',   'bigint(20)',     'Long',   'studentId',     '1', '1', '0', '0', '0', '0', '0', 'EQ',  'input',       '',              1,  'admin', sysdate()),
(@table_id, 'student_no',     '学号',     'varchar(30)',    'String', 'studentNo',     '0', '0', '1', '1', '1', '1', '1', 'LIKE','input',       '',              2,  'admin', sysdate()),
(@table_id, 'student_name',   '姓名',     'varchar(30)',    'String', 'studentName',   '0', '0', '1', '1', '1', '1', '1', 'LIKE','input',       '',              3,  'admin', sysdate()),
(@table_id, 'major',          '专业',     'varchar(50)',    'String', 'major',         '0', '0', '0', '1', '1', '1', '0', 'EQ',  'input',       '',              4,  'admin', sysdate()),
(@table_id, 'sex',            '性别',     'char(1)',        'String', 'sex',           '0', '0', '0', '1', '1', '1', '0', 'EQ',  'select',      'sys_user_sex',  5,  'admin', sysdate()),
(@table_id, 'id_card',        '身份证号', 'varchar(18)',    'String', 'idCard',        '0', '0', '0', '1', '1', '1', '0', 'EQ',  'input',       '',              6,  'admin', sysdate()),
(@table_id, 'avatar',         '头像',     'varchar(255)',   'String', 'avatar',        '0', '0', '0', '1', '1', '1', '0', 'EQ',  'imageUpload', '',              7,  'admin', sysdate()),
(@table_id, 'introduction',   '个人介绍', 'varchar(500)',   'String', 'introduction',  '0', '0', '0', '1', '1', '1', '0', 'EQ',  'textarea',    '',              8,  'admin', sysdate()),
(@table_id, 'create_by',      '创建者',   'varchar(64)',    'String', 'createBy',      '0', '0', '0', '0', '0', '0', '0', 'EQ',  'input',       '',              9,  'admin', sysdate()),
(@table_id, 'create_time',    '创建时间', 'datetime',       'Date',   'createTime',    '0', '0', '0', '0', '0', '0', '0', 'EQ',  'datetime',    '',              10, 'admin', sysdate()),
(@table_id, 'update_by',      '更新者',   'varchar(64)',    'String', 'updateBy',      '0', '0', '0', '0', '0', '0', '0', 'EQ',  'input',       '',              11, 'admin', sysdate()),
(@table_id, 'update_time',    '更新时间', 'datetime',       'Date',   'updateTime',    '0', '0', '0', '0', '0', '0', '0', 'EQ',  'datetime',    '',              12, 'admin', sysdate());
