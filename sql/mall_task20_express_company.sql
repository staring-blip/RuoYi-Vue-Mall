-- ----------------------------
-- Task 20.1: mall_express_company (table + test data + menu)
-- DB: ry
-- Run: cmd /c "mysql -h 127.0.0.1 -P 3307 -u root -pPASSWORD ry < sql/mall_task20_express_company.sql"
-- ----------------------------

USE ry;

DROP TABLE IF EXISTS mall_express_company;
CREATE TABLE mall_express_company (
  company_id      bigint(20)      NOT NULL AUTO_INCREMENT    COMMENT 'company id',
  company_name    varchar(50)     NOT NULL                   COMMENT 'company name',
  company_code    varchar(20)     NOT NULL                   COMMENT 'company code e.g. SF YTO',
  sort            int(4)          DEFAULT 0                  COMMENT 'sort order',
  status          char(1)         DEFAULT '0'                COMMENT '0 normal 1 disabled',
  create_by       varchar(64)     DEFAULT ''                 COMMENT 'create by',
  create_time     datetime                                   COMMENT 'create time',
  update_by       varchar(64)     DEFAULT ''                 COMMENT 'update by',
  update_time     datetime                                   COMMENT 'update time',
  remark          varchar(500)    DEFAULT NULL               COMMENT 'remark',
  PRIMARY KEY (company_id),
  UNIQUE KEY uk_company_code (company_code)
) ENGINE=InnoDB AUTO_INCREMENT=10 COMMENT='express company';

INSERT INTO mall_express_company (company_id, company_name, company_code, sort, status, create_by, create_time, remark) VALUES
(1, CONVERT(UNHEX('E9A1BAE4B8B0E9809FE8BF90') USING utf8mb4), 'SF',  1, '0', 'admin', sysdate(), ''),
(2, CONVERT(UNHEX('E59C86E9809AE9809FE98092') USING utf8mb4), 'YTO', 2, '0', 'admin', sysdate(), ''),
(3, CONVERT(UNHEX('E4B8ADE9809AE5BFABE98092') USING utf8mb4), 'ZTO', 3, '0', 'admin', sysdate(), ''),
(4, CONVERT(UNHEX('E99FB5E8BEBEE9809FE98092') USING utf8mb4), 'YD',  4, '0', 'admin', sysdate(), ''),
(5, CONVERT(UNHEX('E794B3E9809AE5BFABE98092') USING utf8mb4), 'STO', 5, '0', 'admin', sysdate(), ''),
(6, CONVERT(UNHEX('E4BAACE4B89CE789A9E6B581') USING utf8mb4), 'JD',  6, '0', 'admin', sysdate(), ''),
(7, CONVERT(UNHEX('E4B8ADE59BBDE982AEE694BF') USING utf8mb4), 'EMS', 7, '0', 'admin', sysdate(), ''),
(8, CONVERT(UNHEX('E5BEB7E982A6E5BFABE98092') USING utf8mb4), 'DBL', 8, '1', 'admin', sysdate(), CONVERT(UNHEX('E69A82E5819CE4BDBFE794A8') USING utf8mb4));

DELETE FROM sys_role_menu WHERE menu_id = 3021 OR menu_id BETWEEN 3301 AND 3305;
DELETE FROM sys_menu WHERE menu_id = 3021 OR menu_id BETWEEN 3301 AND 3305;

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES (3021, CONVERT(UNHEX('E5BFABE98092E585ACE58FB8') USING utf8mb4), 3000, 21, 'expressCompany', 'mall/expressCompany/index', '', '', 1, 0, 'C', '0', '0', 'mall:expressCompany:list', 'guide', 'admin', sysdate(), '');

INSERT INTO sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark) VALUES
(3301, CONVERT(UNHEX('E5BFABE98092E585ACE58FB8E69FA5E8AFA2') USING utf8mb4), 3021, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:expressCompany:query',  '#', 'admin', sysdate(), ''),
(3302, CONVERT(UNHEX('E5BFABE98092E585ACE58FB8E696B0E5A29E') USING utf8mb4), 3021, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:expressCompany:add',    '#', 'admin', sysdate(), ''),
(3303, CONVERT(UNHEX('E5BFABE98092E585ACE58FB8E4BFAEE694B9') USING utf8mb4), 3021, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:expressCompany:edit',   '#', 'admin', sysdate(), ''),
(3304, CONVERT(UNHEX('E5BFABE98092E585ACE58FB8E588A0E999A4') USING utf8mb4), 3021, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:expressCompany:remove', '#', 'admin', sysdate(), ''),
(3305, CONVERT(UNHEX('E5BFABE98092E585ACE58FB8E5AFBCE587BA') USING utf8mb4), 3021, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'mall:expressCompany:export', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(1, 3021), (1, 3301), (1, 3302), (1, 3303), (1, 3304), (1, 3305);
