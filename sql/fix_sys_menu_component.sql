-- ============================================================
-- Fix RuoYi-Vue menu component paths (monolithic DB migration)
-- Affects: ϵͳ��� + ϵͳ���� + ��־���� sub-menus
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/fix_sys_menu_component.sql"
-- After run: re-login admin to refresh routes
-- ============================================================

USE ry;

-- ϵͳ���
UPDATE sys_menu SET path = 'online',     component = 'monitor/online/index',     is_frame = 1 WHERE menu_id = 109;
UPDATE sys_menu SET path = 'job',        component = 'monitor/job/index',        is_frame = 1 WHERE menu_id = 110;
UPDATE sys_menu SET path = 'druid',      component = 'monitor/druid/index',      is_frame = 1 WHERE menu_id = 111;
UPDATE sys_menu SET path = 'server',     component = 'monitor/server/index',     is_frame = 1 WHERE menu_id = 112;
UPDATE sys_menu SET path = 'cache',      component = 'monitor/cache/index',      is_frame = 1 WHERE menu_id = 113;

-- ϵͳ����
UPDATE sys_menu SET path = 'build',      component = 'tool/build/index',         is_frame = 1 WHERE menu_id = 114;
UPDATE sys_menu SET path = 'gen',        component = 'tool/gen/index',           is_frame = 1 WHERE menu_id = 115;
UPDATE sys_menu SET path = 'swagger',    component = 'tool/swagger/index',       is_frame = 1 WHERE menu_id = 116;

-- ��־����
UPDATE sys_menu SET path = 'operlog',    component = 'monitor/operlog/index',    is_frame = 1 WHERE menu_id = 500;
UPDATE sys_menu SET path = 'logininfor', component = 'monitor/logininfor/index', is_frame = 1 WHERE menu_id = 501;

-- ������������
UPDATE sys_menu SET is_frame = 0 WHERE menu_id = 4;
