-- ============================================================
-- Task A3: fix log submenus (500-501)
-- ============================================================
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD --default-character-set=utf8mb4 ry < sql/fix_taskA3_log_menu.sql"

USE ry;

UPDATE sys_menu SET
  path = 'operlog',
  component = 'monitor/operlog/index',
  perms = 'monitor:operlog:list',
  icon = 'form'
WHERE menu_id = 500;

UPDATE sys_menu SET
  path = 'logininfor',
  component = 'monitor/logininfor/index',
  perms = 'monitor:logininfor:list',
  icon = 'logininfor'
WHERE menu_id = 501;
