-- ���� B4.6����Ʒ��·�̻�������֤�ű�
-- ��;������ merchant1(merchant_id=1) Ӧ������������
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB46_product_scope.sql

USE ry;

SELECT '=== �����˺� ===' AS section;
SELECT user_name, merchant_id FROM sys_user WHERE user_name IN ('admin', 'merchant1', 'merchant2');

SELECT '=== ��Ʒ�ֲ���ȫƽ̨��===' AS section;
SELECT product_id, product_name, merchant_id FROM mall_product WHERE del_flag = '0' ORDER BY product_id;

SELECT '=== merchant1 Ӧ�ɼ���Ʒ��merchant_id=1��===' AS section;
SELECT product_id, product_name FROM mall_product WHERE del_flag = '0' AND merchant_id = 1;

SELECT '=== merchant1 ��Ӧ��������Ʒ ===' AS section;
SELECT product_id, product_name, merchant_id FROM mall_product
WHERE del_flag = '0' AND (merchant_id IS NULL OR merchant_id <> 1);

SELECT '=== �������գ�merchant1 Ԥ�ڣ�===' AS section;
SELECT 'product_visible' AS metric, COUNT(*) AS expected_count
FROM mall_product WHERE del_flag = '0' AND merchant_id = 1
UNION ALL
SELECT 'product_hidden', COUNT(*)
FROM mall_product WHERE del_flag = '0' AND IFNULL(merchant_id, 0) <> 1
UNION ALL
SELECT 'sku_visible', COUNT(*)
FROM mall_product_sku s JOIN mall_product p ON s.product_id = p.product_id
WHERE p.del_flag = '0' AND p.merchant_id = 1
UNION ALL
SELECT 'stocklog_visible', COUNT(*)
FROM mall_stock_log l JOIN mall_product p ON l.product_id = p.product_id
WHERE p.merchant_id = 1;
