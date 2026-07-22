-- ���� B6.2�����㵥�̻�������֤
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB62_settlement_scope.sql

USE ry;

SELECT '=== ���㵥 merchant �ֲ� ===' AS section;
SELECT settlement_id, merchant_id, period, settle_amount, status
FROM mall_settlement
ORDER BY settlement_id;

SELECT '=== merchant1 Ӧ�ɼ����㵥 ===' AS section;
SELECT settlement_id, merchant_id, period, settle_amount
FROM mall_settlement
WHERE merchant_id = 1;

SELECT '=== merchant1 ��Ӧ�����Ľ��㵥 ===' AS section;
SELECT settlement_id, merchant_id, period, settle_amount
FROM mall_settlement
WHERE IFNULL(merchant_id, 0) <> 1;

SELECT '=== �������� ===' AS section;
SELECT 'settlement_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_settlement WHERE merchant_id = 1
UNION ALL
SELECT 'settlement_hidden_m1', COUNT(*)
FROM mall_settlement WHERE IFNULL(merchant_id, 0) <> 1;
