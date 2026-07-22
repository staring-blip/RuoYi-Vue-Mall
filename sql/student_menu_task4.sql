-- �����ģ��˵� SQL������ RuoYi-Vue ����� sys_menu �ṹ��
-- ִ��ǰ��ȷ����ִ�� sql/student.sql ���� t_student ��

-- 1. Ϊ�ɿⲹȫ RuoYi-Vue �����ֶ�
SET @db = DATABASE();

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='path');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN path varchar(200) DEFAULT '''' COMMENT ''·�ɵ�ַ'' AFTER order_num', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='component');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN component varchar(255) DEFAULT NULL COMMENT ''���·��'' AFTER path', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='query');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN query varchar(255) DEFAULT NULL COMMENT ''·�ɲ���'' AFTER component', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='route_name');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN route_name varchar(50) DEFAULT '''' COMMENT ''·������'' AFTER query', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='is_frame');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN is_frame int(1) DEFAULT 1 COMMENT ''�Ƿ�����'' AFTER route_name', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='is_cache');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN is_cache int(1) DEFAULT 0 COMMENT ''�Ƿ񻺴�'' AFTER is_frame', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

SET @c = (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=@db AND TABLE_NAME='sys_menu' AND COLUMN_NAME='status');
SET @sql = IF(@c=0, 'ALTER TABLE sys_menu ADD COLUMN status char(1) DEFAULT ''0'' COMMENT ''�˵�״̬'' AFTER visible', 'SELECT 1');
PREPARE s FROM @sql; EXECUTE s; DEALLOCATE PREPARE s;

-- 2. ���� url �ֶ�Ǩ�Ƶ� path���� path Ϊ��ʱ��
UPDATE sys_menu SET path = TRIM(LEADING '/' FROM url)
WHERE (path IS NULL OR path = '' OR path = '#') AND url IS NOT NULL AND url != '' AND url != '#';

UPDATE sys_menu SET path = 'system' WHERE menu_id = 1 AND (path IS NULL OR path = '' OR path = '#');
UPDATE sys_menu SET component = CONCAT('system/', path, '/index')
WHERE menu_id IN (100,101,102,103,104,105,106,107) AND (component IS NULL OR component = '');

-- 3. �����ɵ�ѧ���˵��������ڣ�
DELETE FROM sys_role_menu WHERE menu_id IN (118, 2001, 2002, 2003, 2004, 2005);
DELETE FROM sys_menu WHERE menu_id IN (118, 2001, 2002, 2003, 2004, 2005);

-- 4. ����ѧ����Ϣ�˵����ϼ���ϵͳ���� menu_id=1��
INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (118, 'ѧ����Ϣ', 1, 10, 'student', 'system/student/index', '', '', 1, 0, 'C', '0', '0', 'system:student:list', 'user', 'admin', sysdate(), 'ѧ����Ϣ�˵�');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(2001, 'ѧ����Ϣ��ѯ', 118, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:query',  '#', 'admin', sysdate(), ''),
(2002, 'ѧ����Ϣ����', 118, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:add',    '#', 'admin', sysdate(), ''),
(2003, 'ѧ����Ϣ�޸�', 118, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:edit',   '#', 'admin', sysdate(), ''),
(2004, 'ѧ����Ϣɾ��', 118, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:remove', '#', 'admin', sysdate(), ''),
(2005, 'ѧ����Ϣ����', 118, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:student:export', '#', 'admin', sysdate(), '');

-- 5. ��ɫ��Ȩ��admin=1, common=2��
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 118), (1, 2001), (1, 2002), (1, 2003), (1, 2004), (1, 2005),
(2, 118), (2, 2001), (2, 2002), (2, 2003), (2, 2004), (2, 2005);
