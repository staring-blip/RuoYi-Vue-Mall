-- ----------------------------
-- Task 8.4: mall_qa (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task08_qa.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_qa;
CREATE TABLE mall_qa (
  qa_id           bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'QA ID',
  product_id      bigint(20)      NOT NULL                   COMMENT 'product id',
  member_id       bigint(20)      DEFAULT 0                  COMMENT 'member id',
  question        varchar(500)    NOT NULL                   COMMENT 'question',
  answer          varchar(1000)   DEFAULT ''                 COMMENT 'answer',
  status          char(1)         DEFAULT '0'                COMMENT '0 show 1 hide',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (qa_id),
  KEY idx_product_id (product_id),
  KEY idx_member_id (member_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='product qa';

INSERT INTO mall_qa (qa_id, product_id, member_id, question, answer, status, create_by, create_time) VALUES
(1, 1, 2001, CONVERT(UNHEX('E694AFE68C813547E7BD91E7BB9CE59097EFBC9F') USING utf8mb4), CONVERT(UNHEX('E694AFE68C81EFBC8CE585A8E7BD91E9809A3547') USING utf8mb4), '0', 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY)),
(2, 1, 2002, CONVERT(UNHEX('E794B5E6B1A0E5AEB9E9878FE5A49AE5A4A7EFBC9F') USING utf8mb4), CONVERT(UNHEX('353030306D4168E5A4A7E794B5E6B1A0') USING utf8mb4), '0', 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY)),
(3, 2, 2003, CONVERT(UNHEX('E694AFE68C81E58DABE6989FE9809AE8AF9DE59097EFBC9F') USING utf8mb4), CONVERT(UNHEX('E694AFE68C81EFBC8CE694AFE68C81E58DABE6989FE9809AE8AF9D') USING utf8mb4), '0', 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY)),
(4, 3, 2004, CONVERT(UNHEX('E883BDE58C85E982AEE59097EFBC9F') USING utf8mb4), '', '0', 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY)),
(5, 4, 2005, CONVERT(UNHEX('E69C89E78EB0E8B4A7E59097EFBC9F') USING utf8mb4), CONVERT(UNHEX('E79BAEE5898DE69C89E8B4A7EFBC8CE4B88BE58D95E5908E3438E5B08FE697B6E58685E58F91E8B4A7') USING utf8mb4), '0', 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY)),
(6, 4, 2006, CONVERT(UNHEX('E8BF90E58AA8E697B6E88090E7A9BFE59097EFBC9F') USING utf8mb4), CONVERT(UNHEX('E98082E59088E697A5E5B8B8E7A9BFE79D80E5928CE8BF90E58AA8') USING utf8mb4), '1', 'admin', sysdate());

DELETE FROM sys_role_menu WHERE menu_id = 3010 OR menu_id BETWEEN 3191 AND 3195;
DELETE FROM sys_menu WHERE menu_id = 3010 OR menu_id BETWEEN 3191 AND 3195;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3010, CONVERT(UNHEX('E59586E59381E997AEE7AD94') USING utf8mb4), 3000, 10, 'qa', 'mall/qa/index', '', '', 1, 0, 'C', '0', '0', 'mall:qa:list', 'question', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3191, CONVERT(UNHEX('E59586E59381E997AEE7AD94E69FA5E8AFA2') USING utf8mb4), 3010, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:qa:query',  '#', 'admin', sysdate(), ''),
(3192, CONVERT(UNHEX('E59586E59381E997AEE7AD94E696B0E5A29E') USING utf8mb4), 3010, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:qa:add',    '#', 'admin', sysdate(), ''),
(3193, CONVERT(UNHEX('E59586E59381E997AEE7AD94E4BFAEE694B9') USING utf8mb4), 3010, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:qa:edit',   '#', 'admin', sysdate(), ''),
(3194, CONVERT(UNHEX('E59586E59381E997AEE7AD94E588A0E999A4') USING utf8mb4), 3010, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:qa:remove', '#', 'admin', sysdate(), ''),
(3195, CONVERT(UNHEX('E59586E59381E997AEE7AD94E5AFBCE587BA') USING utf8mb4), 3010, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:qa:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3010), (1, 3191), (1, 3192), (1, 3193), (1, 3194), (1, 3195);
