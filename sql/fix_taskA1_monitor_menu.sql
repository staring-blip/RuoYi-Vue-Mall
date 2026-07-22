-- ============================================================
-- Task A1: fix system monitor menus (109-113)
-- RuoYi-Vue requires component path for each menu page
-- ============================================================
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD --default-character-set=utf8mb4 ry < sql/fix_taskA1_monitor_menu.sql"

USE ry;

UPDATE sys_menu SET
  path = 'online',
  component = 'monitor/online/index',
  perms = 'monitor:online:list',
  icon = 'online'
WHERE menu_id = 109;

UPDATE sys_menu SET
  path = 'job',
  component = 'monitor/job/index',
  perms = 'monitor:job:list',
  icon = 'job'
WHERE menu_id = 110;

UPDATE sys_menu SET
  path = 'druid',
  component = 'monitor/druid/index',
  perms = 'monitor:druid:list',
  icon = 'druid'
WHERE menu_id = 111;

UPDATE sys_menu SET
  path = 'server',
  component = 'monitor/server/index',
  perms = 'monitor:server:list',
  icon = 'server'
WHERE menu_id = 112;

UPDATE sys_menu SET
  path = 'cache',
  component = 'monitor/cache/index',
  perms = 'monitor:cache:list',
  icon = 'redis'
WHERE menu_id = 113;
