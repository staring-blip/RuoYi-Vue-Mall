-- ���� B5.5��������·�̻�����������֤������/��ϸ/�ۺ�/֧����ˮ��
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB55_order_chain_scope.sql

USE ry;

SELECT '=== 1. ���� merchant �ֲ� ===' AS section;
SELECT merchant_id, COUNT(*) AS order_count
FROM mall_order
GROUP BY merchant_id
ORDER BY merchant_id;

SELECT '=== 2. merchant1 �ı��ɼ��������� ===' AS section;
SELECT 'order' AS module, COUNT(*) AS visible_count
FROM mall_order WHERE merchant_id = 1
UNION ALL
SELECT 'order_item', COUNT(*)
FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'after_sale', COUNT(*)
FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'pay_log', COUNT(*)
FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE o.merchant_id = 1;

SELECT '=== 3. merchant2 �ı��ɼ��������� ===' AS section;
SELECT 'order' AS module, COUNT(*) AS visible_count
FROM mall_order WHERE merchant_id = 2
UNION ALL
SELECT 'order_item', COUNT(*)
FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 2
UNION ALL
SELECT 'after_sale', COUNT(*)
FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE o.merchant_id = 2
UNION ALL
SELECT 'pay_log', COUNT(*)
FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE o.merchant_id = 2;

SELECT '=== 4. �ӱ��붩�� merchant һ���ԣ�ӦΪ 0 ���쳣�� ===' AS section;
SELECT 'order_item_mismatch' AS check_name, COUNT(*) AS bad_rows
FROM mall_order_item i
JOIN mall_order o ON i.order_id = o.order_id
WHERE IFNULL(o.merchant_id, -1) NOT IN (0, 1, 2)
UNION ALL
SELECT 'after_sale_orphan', COUNT(*)
FROM mall_after_sale a
LEFT JOIN mall_order o ON a.order_id = o.order_id
WHERE o.order_id IS NULL
UNION ALL
SELECT 'pay_log_orphan', COUNT(*)
FROM mall_pay_log l
LEFT JOIN mall_order o ON l.order_id = o.order_id
WHERE o.order_id IS NULL;

SELECT '=== 5. merchant1 ��� ID ���գ����� API ��飩 ===' AS section;
SELECT 'order' AS entity, GROUP_CONCAT(order_id ORDER BY order_id) AS ids
FROM mall_order WHERE merchant_id = 1
UNION ALL
SELECT 'order_item', GROUP_CONCAT(i.item_id ORDER BY i.item_id)
FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'after_sale', GROUP_CONCAT(a.after_sale_id ORDER BY a.after_sale_id)
FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'pay_log', GROUP_CONCAT(l.log_id ORDER BY l.log_id)
FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE o.merchant_id = 1;

SELECT '=== 6. merchant1 ԽȨ ID��API Ӧ 403�� ===' AS section;
SELECT 'order' AS entity, GROUP_CONCAT(order_id ORDER BY order_id) AS forbidden_ids
FROM mall_order WHERE IFNULL(merchant_id, 0) <> 1
UNION ALL
SELECT 'order_item', GROUP_CONCAT(i.item_id ORDER BY i.item_id)
FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1
UNION ALL
SELECT 'after_sale', GROUP_CONCAT(a.after_sale_id ORDER BY a.after_sale_id)
FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1
UNION ALL
SELECT 'pay_log', GROUP_CONCAT(l.log_id ORDER BY l.log_id)
FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1;

SELECT '=== 7. ������������ ===' AS section;
SELECT check_name, expected_count, actual_count,
       CASE WHEN expected_count = actual_count THEN 'PASS' ELSE 'FAIL' END AS result
FROM (
    SELECT 'm1_order' AS check_name, 2 AS expected_count,
           (SELECT COUNT(*) FROM mall_order WHERE merchant_id = 1) AS actual_count
    UNION ALL
    SELECT 'm1_order_item', 2,
           (SELECT COUNT(*) FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1)
    UNION ALL
    SELECT 'm1_after_sale', 2,
           (SELECT COUNT(*) FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE o.merchant_id = 1)
    UNION ALL
    SELECT 'm1_pay_log', 3,
           (SELECT COUNT(*) FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE o.merchant_id = 1)
    UNION ALL
    SELECT 'm2_order', 2,
           (SELECT COUNT(*) FROM mall_order WHERE merchant_id = 2)
    UNION ALL
    SELECT 'm2_order_item', 2,
           (SELECT COUNT(*) FROM mall_order_item i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 2)
    UNION ALL
    SELECT 'm2_after_sale', 2,
           (SELECT COUNT(*) FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE o.merchant_id = 2)
    UNION ALL
    SELECT 'm2_pay_log', 3,
           (SELECT COUNT(*) FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE o.merchant_id = 2)
) t;
