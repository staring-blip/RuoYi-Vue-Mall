-- ���� B1��sys_user ���� merchant_id���������̻������˺�
-- ִ�У�cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/mall_task30_user_merchant_id.sql"

USE ry;

-- �����ֶΣ��ݵȣ��Ѵ�����������
SET @col_exists = (
  SELECT COUNT(*) FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'sys_user' AND column_name = 'merchant_id'
);
SET @ddl = IF(@col_exists = 0,
  'ALTER TABLE sys_user ADD COLUMN merchant_id bigint DEFAULT NULL COMMENT ''�̻�ID'' AFTER dept_id, ADD KEY idx_merchant_id (merchant_id)',
  'SELECT ''merchant_id already exists'' AS info'
);
PREPARE stmt FROM @ddl;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- ƽ̨����Ա���̻�����
UPDATE sys_user SET merchant_id = NULL WHERE user_name IN ('admin', 'ry');

-- �����̻������˺�
UPDATE sys_user SET merchant_id = 1 WHERE user_name = 'merchant1';
UPDATE sys_user SET merchant_id = 2 WHERE user_name = 'merchant2';
UPDATE sys_user SET merchant_id = 3 WHERE user_name = 'merchant3';
