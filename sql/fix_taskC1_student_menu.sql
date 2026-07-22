-- 任务 C1：修复学生管理菜单中文乱码（menu_id 118、2001-2005）
-- 执行后请重新登录以刷新 Redis 菜单缓存
-- 执行：mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/fix_taskC1_student_menu.sql

UPDATE sys_menu SET menu_name = '学生信息', remark = '学生信息菜单' WHERE menu_id = 118;
UPDATE sys_menu SET menu_name = '学生信息查询' WHERE menu_id = 2001;
UPDATE sys_menu SET menu_name = '学生信息新增' WHERE menu_id = 2002;
UPDATE sys_menu SET menu_name = '学生信息修改' WHERE menu_id = 2003;
UPDATE sys_menu SET menu_name = '学生信息删除' WHERE menu_id = 2004;
UPDATE sys_menu SET menu_name = '学生信息导出' WHERE menu_id = 2005;
