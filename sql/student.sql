-- ----------------------------
-- 学生信息表
-- ----------------------------
DROP TABLE IF EXISTS t_student;
CREATE TABLE t_student (
  student_id      bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '学生ID',
  student_no      varchar(30)     NOT NULL                   COMMENT '学号',
  student_name    varchar(30)     NOT NULL                   COMMENT '姓名',
  major           varchar(50)     DEFAULT ''                 COMMENT '专业',
  sex             char(1)         DEFAULT '0'                COMMENT '性别（0男 1女 2未知）',
  id_card         varchar(18)     DEFAULT ''                 COMMENT '身份证号',
  avatar          varchar(255)    DEFAULT ''                 COMMENT '头像',
  introduction    varchar(500)    DEFAULT ''                 COMMENT '个人介绍',
  create_by       varchar(64)     DEFAULT ''                 COMMENT '创建者',
  create_time     datetime                                   COMMENT '创建时间',
  update_by       varchar(64)     DEFAULT ''                 COMMENT '更新者',
  update_time     datetime                                   COMMENT '更新时间',
  PRIMARY KEY (student_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT='学生信息表';

-- ----------------------------
-- 初始化-学生信息表数据
-- ----------------------------
INSERT INTO t_student VALUES (1, '2024001', '张三', '计算机科学与技术', '0', '110101199001011234', '', '热爱编程，喜欢篮球', 'admin', sysdate(), '', NULL);
INSERT INTO t_student VALUES (2, '2024002', '李四', '软件工程', '1', '110101199002021234', '', '性格活泼，擅长沟通', 'admin', sysdate(), '', NULL);

-- ----------------------------
-- 菜单 SQL
-- ----------------------------
INSERT INTO sys_menu VALUES('118', '学生信息', '1', '10', 'student', 'system/student/index', '', '', 1, 0, 'C', '0', '0', 'system:student:list', 'user', 'admin', sysdate(), '', NULL, '学生信息菜单');

INSERT INTO sys_menu VALUES('2001', '学生信息查询', '118', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:query',  '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES('2002', '学生信息新增', '118', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:add',    '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES('2003', '学生信息修改', '118', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:edit',   '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES('2004', '学生信息删除', '118', '4', '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO sys_menu VALUES('2005', '学生信息导出', '118', '5', '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:export', '#', 'admin', sysdate(), '', NULL, '');

-- 管理员角色授权
INSERT INTO sys_role_menu VALUES ('1', '118');
INSERT INTO sys_role_menu VALUES ('1', '2001');
INSERT INTO sys_role_menu VALUES ('1', '2002');
INSERT INTO sys_role_menu VALUES ('1', '2003');
INSERT INTO sys_role_menu VALUES ('1', '2004');
INSERT INTO sys_role_menu VALUES ('1', '2005');
-- 普通角色授权
INSERT INTO sys_role_menu VALUES ('2', '118');
INSERT INTO sys_role_menu VALUES ('2', '2001');
INSERT INTO sys_role_menu VALUES ('2', '2002');
INSERT INTO sys_role_menu VALUES ('2', '2003');
INSERT INTO sys_role_menu VALUES ('2', '2004');
INSERT INTO sys_role_menu VALUES ('2', '2005');
