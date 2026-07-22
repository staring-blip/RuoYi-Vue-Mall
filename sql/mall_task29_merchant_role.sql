-- 任务 A2+A3+A4：商户角色 + 菜单绑定 + 测试账号
-- 依据：docs/商户菜单权限设计.md
-- 执行：cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p ry --default-character-set=utf8mb4 < sql/mall_task29_merchant_role.sql"
-- 执行后请重新登录（或清 Redis）以刷新菜单缓存

USE ry;

-- A2：商户管理员角色
DELETE FROM sys_role_menu WHERE role_id = 3;
DELETE FROM sys_user_role WHERE role_id = 3;
DELETE FROM sys_user WHERE user_name IN ('merchant1', 'merchant2', 'merchant3');
DELETE FROM sys_role WHERE role_id = 3;

INSERT INTO sys_role (role_id, role_name, role_key, role_sort, data_scope, status, del_flag, create_by, create_time, remark)
VALUES (3, CONVERT(UNHEX('E59586E688B7E7AEA1E79086') USING utf8mb4), 'merchant', 3, '2', '0', '0', 'admin', sysdate(), CONVERT(UNHEX('E59586E688B7E5908EE58FB0E8A792E889B2') USING utf8mb4));

-- A3：商户可见菜单（目录 + 页面 + 按钮）
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
-- 商城目录
(3, 3000),
-- 商品/SKU/库存/评价/问答
(3, 3006), (3, 3151), (3, 3152), (3, 3153), (3, 3154), (3, 3155),
(3, 3007), (3, 3161), (3, 3162), (3, 3163), (3, 3164), (3, 3165),
(3, 3008), (3, 3171), (3, 3172), (3, 3173), (3, 3174), (3, 3175),
(3, 3009), (3, 3181), (3, 3182), (3, 3183), (3, 3184), (3, 3185),
(3, 3010), (3, 3191), (3, 3192), (3, 3193), (3, 3194), (3, 3195),
-- 订单/明细/售后
(3, 3011), (3, 3201), (3, 3202), (3, 3203), (3, 3204), (3, 3205), (3, 3206), (3, 3207),
(3, 3012), (3, 3211), (3, 3212), (3, 3213), (3, 3214), (3, 3215),
(3, 3013), (3, 3221), (3, 3222), (3, 3223), (3, 3224), (3, 3225),
-- 支付/结算/发票
(3, 3024), (3, 3331), (3, 3332), (3, 3333), (3, 3334), (3, 3335),
(3, 3025), (3, 3341), (3, 3342), (3, 3343), (3, 3344), (3, 3345),
(3, 3026), (3, 3351), (3, 3352), (3, 3353), (3, 3354), (3, 3355),
-- 店铺
(3, 3028), (3, 3371), (3, 3372), (3, 3373), (3, 3374), (3, 3375),
-- 商品审核（仅查询+提交，不含平台审核按钮 3383-3385）
(3, 3029), (3, 3381), (3, 3382),
-- 客服留言
(3, 3030), (3, 3391), (3, 3392), (3, 3393), (3, 3394), (3, 3395);

-- A4：商户测试账号（密码 admin123，与 admin 相同 BCrypt）
INSERT INTO sys_user (user_id, dept_id, login_name, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, pwd_update_date, create_by, create_time, remark) VALUES
(100, 105, 'merchant1', 'merchant1', CONVERT(UNHEX('E58D8EE4B89CE695B0E7A081E5BA97') USING utf8mb4), '00', 'merchant1@test.com', '13800001001', '0', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '', NULL, sysdate(), 'admin', sysdate(), CONVERT(UNHEX('E5AEA1E6A0B8E9809AE8BF87E794B5E595866881') USING utf8mb4)),
(101, 105, 'merchant2', 'merchant2', CONVERT(UNHEX('E69F90E69F90E69C8DE9A5B0') USING utf8mb4), '00', 'merchant2@test.com', '13800002002', '0', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '', NULL, sysdate(), 'admin', sysdate(), CONVERT(UNHEX('E5BE85E5AEA1E6A0B8E794B5E595866882') USING utf8mb4)),
(102, 105, 'merchant3', 'merchant3', CONVERT(UNHEX('E58C97E696B9E9A39FE59381') USING utf8mb4), '00', 'merchant3@test.com', '13800003003', '0', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '', NULL, sysdate(), 'admin', sysdate(), CONVERT(UNHEX('E5B7B2E68B92E7BB9DE794B5E595866883') USING utf8mb4));

INSERT INTO sys_user_role (user_id, role_id) VALUES
(100, 3),
(101, 3),
(102, 3);
