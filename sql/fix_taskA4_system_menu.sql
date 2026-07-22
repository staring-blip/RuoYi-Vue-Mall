-- ============================================================
-- Task A4: fix system management menus (100-107)
-- Remove duplicate "system/" in path and component
-- ============================================================
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD --default-character-set=utf8mb4 ry < sql/fix_taskA4_system_menu.sql"

USE ry;

UPDATE sys_menu SET path = 'user', component = 'system/user/index', perms = 'system:user:list', icon = 'user' WHERE menu_id = 100;
UPDATE sys_menu SET path = 'role', component = 'system/role/index', perms = 'system:role:list', icon = 'peoples' WHERE menu_id = 101;
UPDATE sys_menu SET path = 'menu', component = 'system/menu/index', perms = 'system:menu:list', icon = 'tree-table' WHERE menu_id = 102;
UPDATE sys_menu SET path = 'dept', component = 'system/dept/index', perms = 'system:dept:list', icon = 'tree' WHERE menu_id = 103;
UPDATE sys_menu SET path = 'post', component = 'system/post/index', perms = 'system:post:list', icon = 'post' WHERE menu_id = 104;
UPDATE sys_menu SET path = 'dict', component = 'system/dict/index', perms = 'system:dict:list', icon = 'dict' WHERE menu_id = 105;
UPDATE sys_menu SET path = 'config', component = 'system/config/index', perms = 'system:config:list', icon = 'edit' WHERE menu_id = 106;
UPDATE sys_menu SET path = 'notice', component = 'system/notice/index', perms = 'system:notice:list', icon = 'message' WHERE menu_id = 107;
