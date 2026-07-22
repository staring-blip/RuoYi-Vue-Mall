-- ���� B6.4����Ʒ����̻�������֤
-- ִ�У�mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/verify_taskB64_product_audit_scope.sql

USE ry;

SELECT '=== ��Ʒ��� merchant �ֲ� ===' AS section;
SELECT a.audit_id, a.product_id, p.product_name, a.merchant_id, a.audit_status
FROM mall_product_audit a
LEFT JOIN mall_product p ON a.product_id = p.product_id
ORDER BY a.audit_id;

SELECT '=== merchant1 Ӧ�ɼ���˼�¼ ===' AS section;
SELECT a.audit_id, a.product_id, p.product_name, a.audit_status
FROM mall_product_audit a
LEFT JOIN mall_product p ON a.product_id = p.product_id
WHERE a.merchant_id = 1;

SELECT '=== merchant1 ��Ӧ��������˼�¼ ===' AS section;
SELECT a.audit_id, a.product_id, a.merchant_id, p.product_name
FROM mall_product_audit a
LEFT JOIN mall_product p ON a.product_id = p.product_id
WHERE IFNULL(a.merchant_id, 0) <> 1;

SELECT '=== �������� ===' AS section;
SELECT 'product_audit_visible_m1' AS metric, COUNT(*) AS expected_count
FROM mall_product_audit WHERE merchant_id = 1
UNION ALL
SELECT 'product_audit_hidden_m1', COUNT(*)
FROM mall_product_audit WHERE IFNULL(merchant_id, 0) <> 1;
