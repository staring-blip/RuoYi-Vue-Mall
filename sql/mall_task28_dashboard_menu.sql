-- ============================================================
-- Task 28.3: mall dashboard menu
-- ============================================================
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task28_dashboard_menu.sql"

DELETE FROM sys_role_menu WHERE menu_id = 3031;
DELETE FROM sys_menu WHERE menu_id = 3031;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3031, CONVERT(UNHEX('E695B0E68DAEE5A4A7E5B18F') USING utf8mb4), 3000, 31, 'dashboard', 'mall/dashboard/index', '', '', 1, 0, 'C', '0', '0', 'mall:dashboard:view', 'dashboard', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 3031);
