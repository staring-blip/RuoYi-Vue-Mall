-- ���� B5.2��������ϸ�̻�������֤
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB52_order_item_scope.sql

USE ry;

SELECT '=== ���� merchant_id ===' AS section;
SELECT order_id, order_no, merchant_id FROM mall_order ORDER BY order_id;

SELECT '=== merchant1 Ӧ�ɼ�������ϸ ===' AS section;
SELECT i.item_id, i.order_id, o.order_no, i.product_name
FROM mall_order_item i
JOIN mall_order o ON i.order_id = o.order_id
WHERE o.merchant_id = 1
ORDER BY i.item_id;

SELECT '=== merchant1 ��Ӧ��������ϸ ===' AS section;
SELECT i.item_id, i.order_id, o.merchant_id, i.product_name
FROM mall_order_item i
JOIN mall_order o ON i.order_id = o.order_id
WHERE IFNULL(o.merchant_id, 0) <> 1;

SELECT '=== �������� ===' AS section;
SELECT 'order_item_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'order_item_hidden_m1', COUNT(*)
FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1;
