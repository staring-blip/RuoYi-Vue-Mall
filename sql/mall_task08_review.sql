-- ----------------------------
-- ????8.3????????? mall_review?????? + ???????? + ?????
-- ?????ry
-- ??��?cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -p???? ry < sql/mall_task08_review.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_review;
CREATE TABLE mall_review (
  review_id       bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT '????ID',
  product_id      bigint(20)      NOT NULL                   COMMENT '???ID',
  member_id       bigint(20)      DEFAULT 0                  COMMENT '???ID',
  order_id        bigint(20)      DEFAULT 0                  COMMENT '????ID',
  star            tinyint(1)      NOT NULL DEFAULT 5         COMMENT '????(1-5)',
  content         varchar(1000)   DEFAULT ''                 COMMENT '????????',
  pics            varchar(2000)   DEFAULT ''                 COMMENT '??????(??????)',
  reply_content   varchar(1000)   DEFAULT ''                 COMMENT '?????',
  status          char(1)         DEFAULT '0'                COMMENT '????0??? 1?????',
  create_by       varchar(64)     DEFAULT ''                 COMMENT '??????',
  create_time     datetime                                   COMMENT '???????',
  update_by       varchar(64)     DEFAULT ''                 COMMENT '??????',
  update_time     datetime                                   COMMENT '???????',
  remark          varchar(500)    DEFAULT NULL               COMMENT '???',
  PRIMARY KEY (review_id),
  KEY idx_product_id (product_id),
  KEY idx_member_id (member_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='????????';

INSERT INTO mall_review (review_id, product_id, member_id, order_id, star, content, pics, reply_content, status, create_by, create_time) VALUES
(1, 1, 1001, 0, 5, CONVERT(UNHEX('E5A5BDE8AF84EFBC8CE6898BE69CBAE5BE88E6B581E79585') USING utf8mb4), '', CONVERT(UNHEX('E59586E5AEB6E6849FE8B0A2E694AFE68C81') USING utf8mb4), '0', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY)),
(2, 1, 1002, 0, 4, CONVERT(UNHEX('E68B8DE785A7E69588E69E9CE5BE88E6A392') USING utf8mb4), '', '', '0', 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY)),
(3, 2, 1003, 0, 5, CONVERT(UNHEX('E58D8EE4B8BAE6898BE69CBAE7A8B3E5AE9A') USING utf8mb4), '', CONVERT(UNHEX('E6849FE8B0A2E694AFE68C81') USING utf8mb4), '0', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY)),
(4, 3, 1004, 0, 3, CONVERT(UNHEX('E4B880E888ACE888AC') USING utf8mb4), '', '', '1', 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY)),
(5, 4, 1005, 0, 5, CONVERT(UNHEX('E7A9BFE79D80E88892E98082') USING utf8mb4), '', '', '0', 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY)),
(6, 4, 1006, 0, 4, CONVERT(UNHEX('E789A9E6B581E5BE88E5BFAB') USING utf8mb4), '', '', '0', 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3009 OR menu_id BETWEEN 3181 AND 3185;
DELETE FROM sys_menu WHERE menu_id = 3009 OR menu_id BETWEEN 3181 AND 3185;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3009, CONVERT(UNHEX('E59586E59381E8AF84E4BBB7') USING utf8mb4), 3000, 9, 'review', 'mall/review/index', '', '', 1, 0, 'C', '0', '0', 'mall:review:list', 'message', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3181, CONVERT(UNHEX('E59586E59381E8AF84E4BBB7E69FA5E8AFA2') USING utf8mb4), 3009, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:review:query',  '#', 'admin', sysdate(), ''),
(3182, CONVERT(UNHEX('E59586E59381E8AF84E4BBB7E696B0E5A29E') USING utf8mb4), 3009, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:review:add',    '#', 'admin', sysdate(), ''),
(3183, CONVERT(UNHEX('E59586E59381E8AF84E4BBB7E4BFAEE694B9') USING utf8mb4), 3009, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:review:edit',   '#', 'admin', sysdate(), ''),
(3184, CONVERT(UNHEX('E59586E59381E8AF84E4BBB7E588A0E999A4') USING utf8mb4), 3009, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:review:remove', '#', 'admin', sysdate(), ''),
(3185, CONVERT(UNHEX('E59586E59381E8AF84E4BBB7E5AFBCE587BA') USING utf8mb4), 3009, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:review:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3009), (1, 3181), (1, 3182), (1, 3183), (1, 3184), (1, 3185);
