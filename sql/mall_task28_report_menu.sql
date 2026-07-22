-- ============================================================
-- Task 28.4.1: mall report menu
-- ============================================================
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task28_report_menu.sql"

DELETE FROM sys_role_menu WHERE menu_id = 3032;
DELETE FROM sys_menu WHERE menu_id = 3032;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3032, CONVERT(UNHEX('E7BB9FE8AEA1E68AA5E8A1A8') USING utf8mb4), 3000, 32, 'report', 'mall/report/index', '', '', 1, 0, 'C', '0', '0', 'mall:report:view', 'chart', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 3032);
