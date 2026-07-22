-- 任务 B6.3：发票商户隔离验证
-- 执行：mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB63_invoice_scope.sql

USE ry;

SELECT '=== 发票与订单 merchant 对照 ===' AS section;
SELECT i.invoice_id, i.order_id, o.merchant_id, i.title, i.amount, i.status
FROM mall_invoice i
JOIN mall_order o ON i.order_id = o.order_id
ORDER BY i.invoice_id;

SELECT '=== merchant1 应可见发票 ===' AS section;
SELECT i.invoice_id, i.order_id, o.order_no, i.title, i.amount
FROM mall_invoice i
JOIN mall_order o ON i.order_id = o.order_id
WHERE o.merchant_id = 1;

SELECT '=== merchant1 不应看到的发票 ===' AS section;
SELECT i.invoice_id, i.order_id, o.merchant_id, i.title
FROM mall_invoice i
JOIN mall_order o ON i.order_id = o.order_id
WHERE IFNULL(o.merchant_id, 0) <> 1;

SELECT '=== 数量对照 ===' AS section;
SELECT 'invoice_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'invoice_hidden_m1', COUNT(*)
FROM mall_invoice i JOIN mall_order o ON i.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1;
