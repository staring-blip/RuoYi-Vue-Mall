-- ���� B5.4��֧����ˮ�̻�������֤
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB54_pay_log_scope.sql

USE ry;

SELECT '=== ֧����ˮ�붩�� merchant ���� ===' AS section;
SELECT l.log_id, l.order_id, o.merchant_id, l.pay_no, l.pay_status
FROM mall_pay_log l
JOIN mall_order o ON l.order_id = o.order_id
ORDER BY l.log_id;

SELECT '=== merchant1 Ӧ�ɼ�֧����ˮ ===' AS section;
SELECT l.log_id, l.order_id, o.order_no, l.pay_no, l.amount
FROM mall_pay_log l
JOIN mall_order o ON l.order_id = o.order_id
WHERE o.merchant_id = 1;

SELECT '=== merchant1 ��Ӧ������֧����ˮ ===' AS section;
SELECT l.log_id, l.order_id, o.merchant_id, l.pay_no
FROM mall_pay_log l
JOIN mall_order o ON l.order_id = o.order_id
WHERE IFNULL(o.merchant_id, 0) <> 1;

SELECT '=== �������� ===' AS section;
SELECT 'pay_log_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE o.merchant_id = 1
UNION ALL
SELECT 'pay_log_hidden_m1', COUNT(*)
FROM mall_pay_log l JOIN mall_order o ON l.order_id = o.order_id WHERE IFNULL(o.merchant_id, 0) <> 1;
