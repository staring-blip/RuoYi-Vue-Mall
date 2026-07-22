-- ���� B6.1�������̻�������֤
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB61_shop_scope.sql

USE ry;

SELECT '=== ���� merchant �ֲ� ===' AS section;
SELECT shop_id, merchant_id, shop_name, status
FROM mall_shop
ORDER BY shop_id;

SELECT '=== merchant1 Ӧ�ɼ����� ===' AS section;
SELECT shop_id, merchant_id, shop_name
FROM mall_shop
WHERE merchant_id = 1;

SELECT '=== merchant1 ��Ӧ�����ĵ��� ===' AS section;
SELECT shop_id, merchant_id, shop_name
FROM mall_shop
WHERE IFNULL(merchant_id, 0) <> 1;

SELECT '=== �������� ===' AS section;
SELECT 'shop_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_shop WHERE merchant_id = 1
UNION ALL
SELECT 'shop_hidden_m1', COUNT(*)
FROM mall_shop WHERE IFNULL(merchant_id, 0) <> 1;
