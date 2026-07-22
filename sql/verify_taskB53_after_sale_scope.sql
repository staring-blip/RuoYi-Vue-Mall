-- 任务 B5.3：售后管理商户隔离验证
-- 执行：mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB53_after_sale_scope.sql

USE ry;

SELECT '=== 售后与订单 merchant 对照 ===' AS section;
SELECT a.after_sale_id, a.order_id, o.merchant_id, i.product_name, a.status
FROM mall_after_sale a
JOIN mall_order o ON a.order_id = o.order_id
LEFT JOIN mall_order_item i ON a.order_item_id = i.item_id
ORDER BY a.after_sale_id;

SELECT '=== merchant1 应可见售后 ===' AS section;
SELECT a.after_sale_id, a.order_id, o.order_no, i.product_name
FROM mall_after_sale a
JOIN mall_order o ON a.order_id = o.order_id
LEFT JOIN mall_order_item i ON a.order_item_id = i.item_id
WHERE o.merchant_id = 1;

SELECT '=== merchant1 不应看到的售后 ===' AS section;
SELECT a.after_sale_id, a.order_id, o.merchant_id, i.product_name
FROM mall_after_sale a
JOIN mall_order o ON a.order_id = o.order_id
LEFT JOIN mall_order_item i ON a.order_item_id = i.item_id
WHERE IFNULL(o.merchant_id, 0) <> 1;

SELECT '=== 数量对照 ===' AS section;
SELECT 'after_sale_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'after_sale_hidden_m1', COUNT(*)
FROM mall_after_sale a JOIN mall_order o ON a.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1;
