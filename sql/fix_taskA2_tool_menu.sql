-- ============================================================
-- Task A2: fix system tool menus (114-116)
-- ============================================================
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD --default-character-set=utf8mb4 ry < sql/fix_taskA2_tool_menu.sql"

USE ry;

UPDATE sys_menu SET
  path = 'build',
  component = 'tool/build/index',
  perms = 'tool:build:list',
  icon = 'build'
WHERE menu_id = 114;

UPDATE sys_menu SET
  path = 'gen',
  component = 'tool/gen/index',
  perms = 'tool:gen:list',
  icon = 'code'
WHERE menu_id = 115;

UPDATE sys_menu SET
  path = 'swagger',
  component = 'tool/swagger/index',
  perms = 'tool:swagger:list',
  icon = 'swagger'
WHERE menu_id = 116;
