-- ���� B5.2������� merchant_id�������̻���������
-- ִ�У�cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/fix_taskB52_order_merchant_data.sql"

USE ry;

UPDATE mall_order SET merchant_id = 1 WHERE order_id IN (1, 2);
UPDATE mall_order SET merchant_id = 2 WHERE order_id IN (3, 4);
