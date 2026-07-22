-- ���� B6.6������/������·�̻�����������֤
-- ���ǣ����̡����㵥����Ʊ����Ʒ��ˡ��ͷ�����
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB66_shop_finance_scope.sql

USE ry;

SELECT '=== 1. merchant1 ��ģ��ɼ��������� ===' AS section;
SELECT 'shop' AS module, COUNT(*) AS visible_count FROM mall_shop WHERE merchant_id = 1
UNION ALL
SELECT 'settlement', COUNT(*) FROM mall_settlement WHERE merchant_id = 1
UNION ALL
SELECT 'invoice', COUNT(*)
FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'product_audit', COUNT(*) FROM mall_product_audit WHERE merchant_id = 1
UNION ALL
SELECT 'message', COUNT(*)
FROM mall_message msg JOIN mall_product p ON msg.product_id = p.product_id WHERE p.merchant_id = 1;

SELECT '=== 2. merchant2 ��ģ��ɼ��������� ===' AS section;
SELECT 'shop' AS module, COUNT(*) AS visible_count FROM mall_shop WHERE merchant_id = 2
UNION ALL
SELECT 'settlement', COUNT(*) FROM mall_settlement WHERE merchant_id = 2
UNION ALL
SELECT 'invoice', COUNT(*)
FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 2
UNION ALL
SELECT 'product_audit', COUNT(*) FROM mall_product_audit WHERE merchant_id = 2
UNION ALL
SELECT 'message', COUNT(*)
FROM mall_message msg JOIN mall_product p ON msg.product_id = p.product_id WHERE p.merchant_id = 2;

SELECT '=== 3. merchant1 ��ģ�� ID ���գ����� API ��飩 ===' AS section;
SELECT 'shop' AS entity, GROUP_CONCAT(shop_id ORDER BY shop_id) AS ids FROM mall_shop WHERE merchant_id = 1
UNION ALL
SELECT 'settlement', GROUP_CONCAT(settlement_id ORDER BY settlement_id) FROM mall_settlement WHERE merchant_id = 1
UNION ALL
SELECT 'invoice', GROUP_CONCAT(i.invoice_id ORDER BY i.invoice_id)
FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'product_audit', GROUP_CONCAT(audit_id ORDER BY audit_id) FROM mall_product_audit WHERE merchant_id = 1
UNION ALL
SELECT 'message', GROUP_CONCAT(msg.message_id ORDER BY msg.message_id)
FROM mall_message msg JOIN mall_product p ON msg.product_id = p.product_id WHERE p.merchant_id = 1;

SELECT '=== 4. merchant1 ԽȨ ID��API Ӧ 403�� ===' AS section;
SELECT 'shop' AS entity, GROUP_CONCAT(shop_id ORDER BY shop_id) AS forbidden_ids
FROM mall_shop WHERE IFNULL(merchant_id, 0) <> 1
UNION ALL
SELECT 'settlement', GROUP_CONCAT(settlement_id ORDER BY settlement_id)
FROM mall_settlement WHERE IFNULL(merchant_id, 0) <> 1
UNION ALL
SELECT 'invoice', GROUP_CONCAT(i.invoice_id ORDER BY i.invoice_id)
FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1
UNION ALL
SELECT 'product_audit', GROUP_CONCAT(audit_id ORDER BY audit_id)
FROM mall_product_audit WHERE IFNULL(merchant_id, 0) <> 1
UNION ALL
SELECT 'message', GROUP_CONCAT(msg.message_id ORDER BY msg.message_id)
FROM mall_message msg
LEFT JOIN mall_product p ON msg.product_id = p.product_id
WHERE IFNULL(p.merchant_id, -1) <> 1;

SELECT '=== 5. �ӱ�����һ���ԣ��쳣ӦΪ 0�� ===' AS section;
SELECT 'invoice_orphan' AS check_name, COUNT(*) AS bad_rows
FROM mall_invoice i LEFT JOIN mall_order o ON i.order_id = o.order_id WHERE o.order_id IS NULL
UNION ALL
SELECT 'message_no_product_merchant', COUNT(*)
FROM mall_message msg
LEFT JOIN mall_product p ON msg.product_id = p.product_id
WHERE msg.product_id IS NOT NULL AND p.product_id IS NULL;

SELECT '=== 6. ������������ ===' AS section;
SELECT check_name, expected_count, actual_count,
       CASE WHEN expected_count = actual_count THEN 'PASS' ELSE 'FAIL' END AS result
FROM (
    SELECT 'm1_shop' AS check_name, 1 AS expected_count,
           (SELECT COUNT(*) FROM mall_shop WHERE merchant_id = 1) AS actual_count
    UNION ALL
    SELECT 'm1_settlement', 2,
           (SELECT COUNT(*) FROM mall_settlement WHERE merchant_id = 1)
    UNION ALL
    SELECT 'm1_invoice', 2,
           (SELECT COUNT(*) FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1)
    UNION ALL
    SELECT 'm1_product_audit', 3,
           (SELECT COUNT(*) FROM mall_product_audit WHERE merchant_id = 1)
    UNION ALL
    SELECT 'm1_message', 2,
           (SELECT COUNT(*) FROM mall_message msg JOIN mall_product p ON msg.product_id = p.product_id WHERE p.merchant_id = 1)
    UNION ALL
    SELECT 'm2_shop', 1,
           (SELECT COUNT(*) FROM mall_shop WHERE merchant_id = 2)
    UNION ALL
    SELECT 'm2_settlement', 1,
           (SELECT COUNT(*) FROM mall_settlement WHERE merchant_id = 2)
    UNION ALL
    SELECT 'm2_invoice', 3,
           (SELECT COUNT(*) FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 2)
    UNION ALL
    SELECT 'm2_product_audit', 1,
           (SELECT COUNT(*) FROM mall_product_audit WHERE merchant_id = 2)
    UNION ALL
    SELECT 'm2_message', 1,
           (SELECT COUNT(*) FROM mall_message msg JOIN mall_product p ON msg.product_id = p.product_id WHERE p.merchant_id = 2)
) t;
