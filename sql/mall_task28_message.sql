-- ----------------------------
-- Task 28.1: mall_message (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task28_message.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_message;
CREATE TABLE mall_message (
  message_id      bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'message id',
  member_id       bigint(20)      NOT NULL                   COMMENT 'member id',
  msg_type        char(1)         NOT NULL                   COMMENT '1 complaint 2 inquiry',
  title           varchar(100)    NOT NULL                   COMMENT 'message title',
  content         varchar(1000)   NOT NULL                   COMMENT 'message content',
  reply_content   varchar(1000)   DEFAULT ''                 COMMENT 'reply content',
  status          char(1)         DEFAULT '0'                COMMENT '0 pending 1 replied',
  product_id      bigint(20)      DEFAULT NULL               COMMENT 'related product id optional',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (message_id),
  KEY idx_member_id (member_id),
  KEY idx_msg_type (msg_type),
  KEY idx_status (status),
  KEY idx_product_id (product_id)
) ENGINE=InnoDB AUTO_INCREMENT=100 COMMENT='customer service message';

INSERT INTO mall_message (message_id, member_id, msg_type, title, content, reply_content, status, product_id, create_by, create_time, remark) VALUES
(1, 1002, '1', CONVERT(UNHEX('E789A9E6B581E5A4AAE685A2') USING utf8mb4), CONVERT(UNHEX('E68891E79A84E8AEA2E58D95E4B880E79BB4E69CAAE58F91E8B4A7') USING utf8mb4), '', '0', 2, 'admin', DATE_SUB(sysdate(), INTERVAL 5 DAY), CONVERT(UNHEX('E5BE85E59B9EE5A48D') USING utf8mb4)),
(2, 1003, '2', CONVERT(UNHEX('E592A8E8AFA2E98080E8B4A7E6B581E7A88B') USING utf8mb4), CONVERT(UNHEX('E8AFB7E997AEE5A682E4BD95E794B3E8AFB7E98080E8B4A7') USING utf8mb4), CONVERT(UNHEX('E58FAFE59CA8E8AEA2E58D95E8AFA6E68385E794B3E8AFB737E5A4A9E697A0E79086E794B1E98080E8B4A7') USING utf8mb4), '1', 3, 'admin', DATE_SUB(sysdate(), INTERVAL 4 DAY), ''),
(3, 1004, '1', CONVERT(UNHEX('E59586E59381E8B4A8E9878FE69C89E997AEE9A298') USING utf8mb4), CONVERT(UNHEX('E694B6E588B0E79A84E880B3E69CBAE69C89E69D82E99FB3') USING utf8mb4), '', '0', 4, 'admin', DATE_SUB(sysdate(), INTERVAL 3 DAY), CONVERT(UNHEX('E5BE85E59B9EE5A48D') USING utf8mb4)),
(4, 1001, '2', CONVERT(UNHEX('E4BC98E683A0E588B8E4BDBFE794A8E8A784E58899') USING utf8mb4), CONVERT(UNHEX('E6BBA1313939E5878F3130E5A682E4BD95E4BDBFE794A8') USING utf8mb4), CONVERT(UNHEX('E6BBA1313939E5878F3130E99C80E8AEA2E58D95E6BBA13939E58583E4BDBFE794A8') USING utf8mb4), '1', NULL, 'admin', DATE_SUB(sysdate(), INTERVAL 2 DAY), ''),
(5, 1002, '1', CONVERT(UNHEX('E58C85E8A385E7A0B4E68D9F') USING utf8mb4), CONVERT(UNHEX('E5A496E7AEB1E69C89E6988EE698BEE68CA4E58E8B') USING utf8mb4), CONVERT(UNHEX('E5B7B2E4B8BAE682A8E582ACE4BF83E5BFABE98092E585ACE58FB8') USING utf8mb4), '1', 2, 'admin', DATE_SUB(sysdate(), INTERVAL 1 DAY), '');

DELETE FROM sys_role_menu WHERE menu_id = 3030 OR menu_id BETWEEN 3391 AND 3395;
DELETE FROM sys_menu WHERE menu_id = 3030 OR menu_id BETWEEN 3391 AND 3395;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3030, CONVERT(UNHEX('E5AEA2E69C8DE79599E8A880') USING utf8mb4), 3000, 30, 'message', 'mall/message/index', '', '', 1, 0, 'C', '0', '0', 'mall:message:list', 'message', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3391, CONVERT(UNHEX('E5AEA2E69C8DE79599E8A880E69FA5E8AFA2') USING utf8mb4), 3030, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:message:query',  '#', 'admin', sysdate(), ''),
(3392, CONVERT(UNHEX('E5AEA2E69C8DE79599E8A880E696B0E5A29E') USING utf8mb4), 3030, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:message:add',    '#', 'admin', sysdate(), ''),
(3393, CONVERT(UNHEX('E5AEA2E69C8DE79599E8A880E4BFAEE694B9') USING utf8mb4), 3030, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:message:edit',   '#', 'admin', sysdate(), ''),
(3394, CONVERT(UNHEX('E5AEA2E69C8DE79599E8A880E588A0E999A4') USING utf8mb4), 3030, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:message:remove', '#', 'admin', sysdate(), ''),
(3395, CONVERT(UNHEX('E5AEA2E69C8DE79599E8A880E5AFBCE587BA') USING utf8mb4), 3030, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:message:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3030), (1, 3391), (1, 3392), (1, 3393), (1, 3394), (1, 3395);
