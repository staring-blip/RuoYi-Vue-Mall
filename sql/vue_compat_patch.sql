-- RuoYi-Vue compatibility patch for monolithic ry database

SET @db = DATABASE();

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_user' AND COLUMN_NAME='nick_name');
SET @sql = IF(@c=0, 'ALTER TABLE sys_user ADD COLUMN nick_name varchar(30) DEFAULT '''' COMMENT ''nick name'' AFTER user_name', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

UPDATE sys_user SET nick_name = IF(nick_name IS NULL OR nick_name='', user_name, nick_name) WHERE login_name IS NOT NULL AND login_name != '';
UPDATE sys_user SET user_name = login_name WHERE login_name IS NOT NULL AND login_name != '';

ALTER TABLE sys_user MODIFY COLUMN password varchar(100) DEFAULT '' COMMENT 'password';
UPDATE sys_user SET password = '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', salt = NULL WHERE user_name = 'admin';
