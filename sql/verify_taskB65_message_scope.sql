-- ���� B6.5���ͷ������̻�������֤
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB65_message_scope.sql

USE ry;

SELECT '=== ��������Ʒ merchant ���� ===' AS section;
SELECT msg.message_id, msg.product_id, p.merchant_id, msg.title, msg.status
FROM mall_message msg
LEFT JOIN mall_product p ON msg.product_id = p.product_id
ORDER BY msg.message_id;

SELECT '=== merchant1 Ӧ�ɼ����� ===' AS section;
SELECT msg.message_id, msg.product_id, p.product_name, msg.title
FROM mall_message msg
LEFT JOIN mall_product p ON msg.product_id = p.product_id
WHERE p.merchant_id = 1;

SELECT '=== merchant1 ��Ӧ���������� ===' AS section;
SELECT msg.message_id, msg.product_id, IFNULL(p.merchant_id, -1) AS merchant_id, msg.title
FROM mall_message msg
LEFT JOIN mall_product p ON msg.product_id = p.product_id
WHERE IFNULL(p.merchant_id, -1) <> 1;

SELECT '=== �������� ===' AS section;
SELECT 'message_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_message msg JOIN mall_product p ON msg.product_id = p.product_id WHERE p.merchant_id = 1
UNION ALL
SELECT 'message_hidden_m1', COUNT(*)
FROM mall_message msg
LEFT JOIN mall_product p ON msg.product_id = p.product_id
WHERE IFNULL(p.merchant_id, -1) <> 1;
