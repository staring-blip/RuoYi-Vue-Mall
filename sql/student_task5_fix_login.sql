-- �����壺�޸�������¼���ݣ������ password �� BCrypt��
UPDATE sys_user
SET password = '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2'
WHERE user_id = 1;

-- ���ݵ�¼��־���ֶΣ�Vue ��ʹ�� user_name��
SET @db = DATABASE();
SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_logininfor' AND COLUMN_NAME='user_name');
SET @sql = IF(@c=0, 'ALTER TABLE sys_logininfor ADD COLUMN user_name varchar(50) DEFAULT '''' COMMENT ''�û��˺�'' AFTER info_id', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;
UPDATE sys_logininfor SET user_name = login_name WHERE (user_name IS NULL OR user_name = '') AND login_name IS NOT NULL;
