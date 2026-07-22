-- Task B4: align demo product merchant_id for isolation testing
-- merchant1 -> merchant_id=1, merchant2 -> merchant_id=2
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/mall_task31_product_merchant_data.sql"

USE ry;

UPDATE mall_product SET merchant_id = 1, shop_id = 1 WHERE product_id IN (1, 2);
UPDATE mall_product SET merchant_id = 2, shop_id = 2 WHERE product_id = 3;
UPDATE mall_product SET merchant_id = 1, shop_id = 1 WHERE product_id = 4;
