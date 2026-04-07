-- ----------------------------
-- 第三方平台授权表
-- ----------------------------
create table sys_saas_social
(
    id                 bigint                   not null comment '主键'
        primary key,
    user_id            bigint                   not null comment '用户ID',
    tenant_id          varchar(20)              null comment '租户id',
    auth_id            varchar(255)             not null comment '平台+平台唯一id',
    source             varchar(255)             not null comment '用户来源',
    open_id            varchar(255)             null comment '平台编号唯一id',
    user_name          varchar(30)              not null comment '登录账号',
    nick_name          varchar(30)  default ''  null comment '用户昵称',
    email              varchar(255) default ''  null comment '用户邮箱',
    avatar             varchar(500) default ''  null comment '头像地址',
    access_token       varchar(255)             not null comment '用户的授权令牌',
    expire_in          int                      null comment '用户的授权令牌的有效期，部分平台可能没有',
    refresh_token      varchar(255)             null comment '刷新令牌，部分平台可能没有',
    access_code        varchar(255)             null comment '平台的授权信息，部分平台可能没有',
    union_id           varchar(255)             null comment '用户的 unionid',
    scope              varchar(255)             null comment '授予的权限，部分平台可能没有',
    token_type         varchar(255)             null comment '个别平台的授权信息，部分平台可能没有',
    id_token           varchar(2000)            null comment 'id token，部分平台可能没有',
    mac_algorithm      varchar(255)             null comment '小米平台用户的附带属性，部分平台可能没有',
    mac_key            varchar(255)             null comment '小米平台用户的附带属性，部分平台可能没有',
    code               varchar(255)             null comment '用户的授权code，部分平台可能没有',
    oauth_token        varchar(255)             null comment 'Twitter平台用户的附带属性，部分平台可能没有',
    oauth_token_secret varchar(255)             null comment 'Twitter平台用户的附带属性，部分平台可能没有',
    create_dept        bigint                   null comment '创建部门',
    create_by          bigint                   null comment '创建者',
    create_time        datetime                 null comment '创建时间',
    update_by          bigint                   null comment '更新者',
    update_time        datetime                 null comment '更新时间',
    del_flag           char         default '0' null comment '删除标志（0代表存在 2代表删除）'
)
    comment '社会化关系表';



-- ----------------------------
-- 租户表
-- ----------------------------
create table sys_saas_tenant
(
    id                bigint(20) not null comment 'id',
    td                bigint     not null comment '租户编号',
    contact_user_name varchar(20) comment '联系人',
    contact_phone     varchar(20) comment '联系电话',
    company_name      varchar(50) comment '企业名称',
    license_number    varchar(30) comment '统一社会信用代码',
    address           varchar(200) comment '地址',
    intro             varchar(200) comment '企业简介',
    domain            varchar(200) comment '域名',
    remark            varchar(200) comment '备注',
    package_id        bigint(20) comment '租户套餐编号',
    expire_time       datetime comment '过期时间',
    account_count     int     default -1 comment '用户数量（-1不限制）',
    status            char(1) default '0' comment '租户状态（0正常 1停用）',
    del_flag          char(1) default '0' comment '删除标志（0代表存在 2代表删除）',
    create_dept       bigint(20) comment '创建部门',
    create_by         bigint(20) comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         bigint(20) comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb comment = '租户表';

-- ----------------------------
-- 1、部门表
-- ----------------------------
create table sys_saas_dept
(
    dept_id       bigint                        not null comment '部门id'
        primary key,
    tenant_id     varchar(20)  default '000000' null comment '租户编号',
    parent_id     bigint       default 0        null comment '父部门id',
    ancestors     varchar(500) default ''       null comment '祖级列表',
    dept_name     varchar(30)  default ''       null comment '部门名称',
    dept_category varchar(100)                  null comment '部门类别编码',
    order_num     int(4)       default 0        null comment '显示顺序',
    leader        bigint                        null comment '负责人',
    phone         varchar(11)                   null comment '联系电话',
    email         varchar(50)                   null comment '邮箱',
    status        char         default '0'      null comment '部门状态（0正常 1停用）',
    del_flag      char         default '0'      null comment '删除标志（0代表存在 2代表删除）',
    create_dept   bigint                        null comment '创建部门',
    create_by     bigint                        null comment '创建者',
    create_time   datetime                      null comment '创建时间',
    update_by     bigint                        null comment '更新者',
    update_time   datetime                      null comment '更新时间'
)
    comment '部门表';

INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (100, '000000', 0, '0', 'XXX科技', null, 0, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (101, '000000', 100, '0,100', '深圳总公司', null, 1, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (102, '000000', 100, '0,100', '长沙分公司', null, 2, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (103, '000000', 101, '0,100,101', '研发部门', null, 1, 1, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (104, '000000', 101, '0,100,101', '市场部门', null, 2, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (105, '000000', 101, '0,100,101', '测试部门', null, 3, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (106, '000000', 101, '0,100,101', '财务部门', null, 4, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (107, '000000', 101, '0,100,101', '运维部门', null, 5, null, '15888888888', 'xxx@qq.com', '0', '2', 103, 1, '2024-10-11 15:36:57', 1, '2024-10-16 22:01:55');
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (108, '000000', 102, '0,100,102', '市场部门', null, 1, null, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-10-11 15:36:57', null, null);
INSERT INTO `ry-vue`.sys_saas_dept (dept_id, tenant_id, parent_id, ancestors, dept_name, dept_category, order_num, leader, phone, email, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (109, '000000', 102, '0,100,102', '财务部门', null, 2, null, '15888888888', 'xxx@qq.com', '0', '2', 103, 1, '2024-10-11 15:36:57', 1, '2024-10-16 22:02:00');

-- ----------------------------
-- 2、用户信息表
-- ----------------------------
create table sys_saas_user
(
    user_id     bigint                               not null comment '用户ID'
        primary key,
    tenant_id   varchar(20)  default '000000'        null comment '租户编号',
    dept_id     bigint                               null comment '部门ID',
    user_name   varchar(30)                          not null comment '用户账号',
    nick_name   varchar(30)                          not null comment '用户昵称',
    user_type   varchar(16)  default 'sys_saas_user' null comment '用户类型（sys_saas_user系统用户）',
    email       varchar(50)  default ''              null comment '用户邮箱',
    phonenumber varchar(11)  default ''              null comment '手机号码',
    sex         char         default '0'             null comment '用户性别（0男 1女 2未知）',
    avatar      bigint                               null comment '头像地址',
    password    varchar(100) default ''              null comment '密码',
    status      char         default '0'             null comment '帐号状态（0正常 1停用）',
    del_flag    char         default '0'             null comment '删除标志（0代表存在 2代表删除）',
    login_ip    varchar(128) default ''              null comment '最后登录IP',
    login_date  datetime                             null comment '最后登录时间',
    create_dept bigint                               null comment '创建部门',
    create_by   bigint                               null comment '创建者',
    create_time datetime                             null comment '创建时间',
    update_by   bigint                               null comment '更新者',
    update_time datetime                             null comment '更新时间',
    remark      varchar(500)                         null comment '备注'
)
    comment '用户信息表';

INSERT INTO `ry-vue`.sys_saas_user (user_id, tenant_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1, '000000', 103, 'admin', '疯狂的狮子Li', 'sys_saas_user', 'crazyLionLi@163.com', '15888888888', '1', null, '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-10-11 15:36:57', 103, 1, '2024-10-11 15:36:57', null, null, '管理员');
INSERT INTO `ry-vue`.sys_saas_user (user_id, tenant_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (3, '000000', 108, 'test', '本部门及以下 密码666666', 'sys_saas_user', '', '', '0', null, '$2a$10$b8yUzN0C71sbz.PhNOCgJe.Tu1yWC3RNrTyjSQ8p1W0.aaUXUJ.Ne', '0', '2', '127.0.0.1', '2024-10-11 15:36:57', 103, 1, '2024-10-11 15:36:57', 1, '2024-10-16 22:21:09', null);
INSERT INTO `ry-vue`.sys_saas_user (user_id, tenant_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (4, '000000', 102, 'test1', '仅本人 密码666666', 'sys_saas_user', '', '', '0', null, '$2a$10$b8yUzN0C71sbz.PhNOCgJe.Tu1yWC3RNrTyjSQ8p1W0.aaUXUJ.Ne', '0', '2', '127.0.0.1', '2024-10-11 15:36:57', 103, 1, '2024-10-11 15:36:57', 1, '2024-10-16 22:20:56', null);
INSERT INTO `ry-vue`.sys_saas_user (user_id, tenant_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, login_ip, login_date, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1865786535347699713, '000000', null, 'test1', 'test1', 'sys_saas_user', '', '', '0', null, '$2a$10$hIbrfIRePgG0ag3K6ERqheX5rc2hFymIDDJThsS3HRcJNf6vgcG6K', '0', '0', '172.22.0.1', '2025-01-14 22:38:06', null, null, '2024-12-08 23:52:29', 1865786535347699713, '2025-01-14 22:38:06', '');

-- ----------------------------
-- 3、岗位信息表
-- ----------------------------
create table sys_saas_post
(
    post_id       bigint                       not null comment '岗位ID'
        primary key,
    tenant_id     varchar(20) default '000000' null comment '租户编号',
    dept_id       bigint                       not null comment '部门id',
    post_code     varchar(64)                  not null comment '岗位编码',
    post_category varchar(100)                 null comment '岗位类别编码',
    post_name     varchar(50)                  not null comment '岗位名称',
    post_sort     int(4)                       not null comment '显示顺序',
    status        char                         not null comment '状态（0正常 1停用）',
    create_dept   bigint                       null comment '创建部门',
    create_by     bigint                       null comment '创建者',
    create_time   datetime                     null comment '创建时间',
    update_by     bigint                       null comment '更新者',
    update_time   datetime                     null comment '更新时间',
    remark        varchar(500)                 null comment '备注'
)
    comment '岗位信息表';

INSERT INTO `ry-vue`.sys_saas_post (post_id, tenant_id, dept_id, post_code, post_category, post_name, post_sort, status, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1, '000000', 103, 'ceo', null, '董事长', 1, '0', 103, 1, '2024-10-11 15:36:57', null, null, '');
INSERT INTO `ry-vue`.sys_saas_post (post_id, tenant_id, dept_id, post_code, post_category, post_name, post_sort, status, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (2, '000000', 100, 'se', null, '项目经理', 2, '0', 103, 1, '2024-10-11 15:36:57', null, null, '');
INSERT INTO `ry-vue`.sys_saas_post (post_id, tenant_id, dept_id, post_code, post_category, post_name, post_sort, status, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (3, '000000', 100, 'hr', null, '人力资源', 3, '0', 103, 1, '2024-10-11 15:36:57', null, null, '');
INSERT INTO `ry-vue`.sys_saas_post (post_id, tenant_id, dept_id, post_code, post_category, post_name, post_sort, status, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (4, '000000', 100, 'user', null, '普通员工', 4, '0', 103, 1, '2024-10-11 15:36:57', null, null, '');


-- ----------------------------
-- 4、角色信息表
-- ----------------------------
create table sys_saas_role
(
    role_id             bigint                       not null comment '角色ID'
        primary key,
    tenant_id           varchar(20) default '000000' null comment '租户编号',
    role_name           varchar(30)                  not null comment '角色名称',
    role_key            varchar(100)                 not null comment '角色权限字符串',
    role_sort           int(4)                       not null comment '显示顺序',
    data_scope          char        default '1'      null comment '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
    menu_check_strictly tinyint(1)  default 1        null comment '菜单树选择项是否关联显示',
    dept_check_strictly tinyint(1)  default 1        null comment '部门树选择项是否关联显示',
    status              char                         not null comment '角色状态（0正常 1停用）',
    del_flag            char        default '0'      null comment '删除标志（0代表存在 2代表删除）',
    create_dept         bigint                       null comment '创建部门',
    create_by           bigint                       null comment '创建者',
    create_time         datetime                     null comment '创建时间',
    update_by           bigint                       null comment '更新者',
    update_time         datetime                     null comment '更新时间',
    remark              varchar(500)                 null comment '备注'
)
    comment '角色信息表';

INSERT INTO `ry-vue`.sys_saas_role (role_id, tenant_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1, '000000', '超级管理员', 'superadmin', 1, '1', 1, 1, '0', '0', 103, 1, '2024-10-11 15:36:57', null, null, '超级管理员');
INSERT INTO `ry-vue`.sys_saas_role (role_id, tenant_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (3, '000000', '本部门及以下', 'test1', 3, '4', 1, 1, '0', '0', 103, 1, '2024-10-11 15:36:57', null, null, '');
INSERT INTO `ry-vue`.sys_saas_role (role_id, tenant_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (4, '000000', '仅本人', 'test2', 4, '5', 1, 1, '0', '0', 103, 1, '2024-10-11 15:36:57', null, null, '');

-- ----------------------------
-- 5、菜单权限表
-- ----------------------------
-- ----------------------------
-- 5、菜单权限表
-- ----------------------------
create table sys_saas_menu
(
    application_id bigint                   not null comment '应用id',
    menu_id        bigint                   not null comment '菜单ID',
    menu_name      varchar(50)              not null comment '菜单名称',
    parent_id      bigint       default 0   null comment '父菜单ID',
    order_num      int(4)       default 0   null comment '显示顺序',
    path           varchar(200) default ''  null comment '路由地址',
    component      varchar(255)             null comment '组件路径',
    query_param    varchar(255)             null comment '路由参数',
    is_frame       int(1)       default 1   null comment '是否为外链（0是 1否）',
    is_cache       int(1)       default 0   null comment '是否缓存（0缓存 1不缓存）',
    menu_type      char         default ''  null comment '菜单类型（M目录 C菜单 F按钮）',
    visible        char         default '0' null comment '显示状态（0显示 1隐藏）',
    status         char         default '0' null comment '菜单状态（0正常 1停用）',
    perms          varchar(100)             null comment '权限标识',
    icon           varchar(100) default '#' null comment '菜单图标',
    create_dept    bigint                   null comment '创建部门',
    create_by      bigint                   null comment '创建者',
    create_time    datetime                 null comment '创建时间',
    update_by      bigint                   null comment '更新者',
    update_time    datetime                 null comment '更新时间',
    remark         varchar(500) default ''  null comment '备注',
    primary key (application_id, menu_id)
)
    comment '菜单权限表';

INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1, '系统管理', 1837790678245658626, 1, 'system', null, '', 1, 0, 'M', '0', '0', '', 'system', 103, 1, '2024-10-13 14:18:30', null, null, '系统管理目录');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 2, '系统监控', 1837790678245658626, 3, 'monitor', null, '', 1, 0, 'M', '0', '0', '', 'monitor', 103, 1, '2024-10-13 14:18:30', null, null, '系统监控目录');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 3, '系统工具', 1837790678245658626, 4, 'tool', null, '', 1, 0, 'M', '0', '0', '', 'tool', 103, 1, '2024-10-13 14:18:30', null, null, '系统工具目录');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 4, 'PLUS官网', 1837790678245658626, 5, 'https://gitee.com/dromara/RuoYi-Vue-Plus', null, '', 0, 0, 'M', '0', '0', '', 'guide', 103, 1, '2024-10-13 14:18:30', null, null, 'RuoYi-Vue-Plus官网地址');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 5, '测试菜单', 1837790678245658626, 5, 'demo', null, '', 1, 0, 'M', '0', '0', '', 'star', 103, 1, '2024-10-13 14:18:30', null, null, '测试菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 6, '租户管理', 1837790678245658626, 2, 'tenant', null, '', 1, 0, 'M', '0', '0', '', 'chart', 103, 1, '2024-10-13 14:18:30', null, null, '租户管理目录');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 103, 1, '2024-10-13 14:18:30', null, null, '用户管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 103, 1, '2024-10-13 14:18:30', null, null, '角色管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 103, 1, '2024-10-13 14:18:30', null, null, '菜单管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 103, 1, '2024-10-13 14:18:30', null, null, '部门管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 103, 1, '2024-10-13 14:18:31', null, null, '岗位管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 103, 1, '2024-10-13 14:18:31', null, null, '字典管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 103, 1, '2024-10-13 14:18:31', null, null, '参数设置菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 103, 1, '2024-10-13 14:18:31', null, null, '通知公告菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 103, 1, '2024-10-13 14:18:31', null, null, '日志管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 103, 1, '2024-10-13 14:18:31', null, null, '在线用户菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 103, 1, '2024-10-13 14:18:31', null, null, '缓存监控菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 115, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 103, 1, '2024-10-13 14:18:31', null, null, '代码生成菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 117, 'Admin监控', 2, 5, 'Admin', 'monitor/admin/index', '', 1, 0, 'C', '0', '0', 'monitor:admin:list', 'dashboard', 103, 1, '2024-10-13 14:18:31', null, null, 'Admin监控菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 118, '文件管理', 1, 10, 'oss', 'system/oss/index', '', 1, 0, 'C', '0', '0', 'system:oss:list', 'upload', 103, 1, '2024-10-13 14:18:31', null, null, '文件管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 120, '任务调度中心', 2, 6, 'snailjob', 'monitor/snailjob/index', '', 1, 0, 'C', '0', '0', 'monitor:snailjob:list', 'job', 103, 1, '2024-10-13 14:18:31', null, null, 'SnailJob控制台菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 121, '租户管理', 6, 1, 'tenant', 'system/tenant/index', '', 1, 0, 'C', '0', '0', 'system:tenant:list', 'list', 103, 1, '2024-10-13 14:18:31', null, null, '租户管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 122, '租户套餐管理', 6, 2, 'tenantPackage', 'system/tenantPackage/index', '', 1, 0, 'C', '0', '0', 'system:tenantPackage:list', 'form', 103, 1, '2024-10-13 14:18:31', null, null, '租户套餐管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 123, '客户端管理', 1, 11, 'client', 'system/client/index', '', 1, 0, 'C', '0', '0', 'system:client:list', 'international', 103, 1, '2024-10-13 14:18:31', null, null, '客户端管理菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 103, 1, '2024-10-13 14:18:31', null, null, '操作日志菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 103, 1, '2024-10-13 14:18:31', null, null, '登录日志菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1001, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1002, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1003, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1004, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1005, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1006, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1007, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1008, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1009, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1010, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1011, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1012, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1013, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1014, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1015, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1016, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1017, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1018, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1019, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1020, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1021, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1022, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1023, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1024, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1025, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1026, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1027, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1028, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1029, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1030, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1031, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1032, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1033, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1034, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1035, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1036, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1037, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1038, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1039, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1040, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1041, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1042, '日志导出', 500, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1043, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1044, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1045, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1050, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1055, '生成查询', 115, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1056, '生成修改', 115, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1057, '生成删除', 115, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1058, '导入代码', 115, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1059, '预览代码', 115, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1060, '生成代码', 115, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1061, '客户端管理查询', 123, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1062, '客户端管理新增', 123, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1063, '客户端管理修改', 123, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1064, '客户端管理删除', 123, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1065, '客户端管理导出', 123, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1500, '测试单表', 5, 1, 'demo', 'demo/demo/index', '', 1, 0, 'C', '0', '0', 'demo:demo:list', '#', 103, 1, '2024-10-13 14:18:31', null, null, '测试单表菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1501, '测试单表查询', 1500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'demo:demo:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1502, '测试单表新增', 1500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'demo:demo:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1503, '测试单表修改', 1500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'demo:demo:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1504, '测试单表删除', 1500, 4, '#', '', '', 1, 0, 'F', '0', '0', 'demo:demo:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1505, '测试单表导出', 1500, 5, '#', '', '', 1, 0, 'F', '0', '0', 'demo:demo:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1506, '测试树表', 5, 1, 'tree', 'demo/tree/index', '', 1, 0, 'C', '0', '0', 'demo:tree:list', '#', 103, 1, '2024-10-13 14:18:31', null, null, '测试树表菜单');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1507, '测试树表查询', 1506, 1, '#', '', '', 1, 0, 'F', '0', '0', 'demo:tree:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1508, '测试树表新增', 1506, 2, '#', '', '', 1, 0, 'F', '0', '0', 'demo:tree:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1509, '测试树表修改', 1506, 3, '#', '', '', 1, 0, 'F', '0', '0', 'demo:tree:edit', '#', 103, 1, '2024-10-13 14:18:32', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1510, '测试树表删除', 1506, 4, '#', '', '', 1, 0, 'F', '0', '0', 'demo:tree:remove', '#', 103, 1, '2024-10-13 14:18:32', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1511, '测试树表导出', 1506, 5, '#', '', '', 1, 0, 'F', '0', '0', 'demo:tree:export', '#', 103, 1, '2024-10-13 14:18:32', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1600, '文件查询', 118, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1601, '文件上传', 118, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:upload', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1602, '文件下载', 118, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:download', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1603, '文件删除', 118, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:oss:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1606, '租户查询', 121, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1607, '租户新增', 121, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1608, '租户修改', 121, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1609, '租户删除', 121, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1610, '租户导出', 121, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1611, '租户套餐查询', 122, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:query', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1612, '租户套餐新增', 122, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1613, '租户套餐修改', 122, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1614, '租户套餐删除', 122, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1615, '租户套餐导出', 122, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenantPackage:export', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1620, '配置列表', 118, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:ossConfig:list', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1621, '配置添加', 118, 6, '#', '', '', 1, 0, 'F', '0', '0', 'system:ossConfig:add', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1622, '配置编辑', 118, 6, '#', '', '', 1, 0, 'F', '0', '0', 'system:ossConfig:edit', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');
INSERT INTO `ry-vue`.sys_saas_menu (application_id, menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1837790678245658626, 1623, '配置删除', 118, 6, '#', '', '', 1, 0, 'F', '0', '0', 'system:ossConfig:remove', '#', 103, 1, '2024-10-13 14:18:31', null, null, '');

#
# -- lizhw后加的
# insert into sys_menu
# values (1837445872877223939, '多应用菜单管理', '6', '3', 'menu', 'system2/menu/index', '', 1, 0, 'C', '0', '0', 'system2:menu:list', 'tree-table', 103, 1, sysdate(), null, null, '多应用菜单管理菜单');
# -- 多应用菜单管理
# insert into sys_menu
# values (1837445872877223940, '多应用菜单查询', '6', '1', '', '', '', 1, 0, 'F', '0', '0', 'system2:menu:query', '#', 103, 1, sysdate(), null, null, '');
# insert into sys_menu
# values (1837445872877223941, '多应用菜单新增', '6', '2', '', '', '', 1, 0, 'F', '0', '0', 'system2:menu:add', '#', 103, 1, sysdate(), null, null, '');
# insert into sys_menu
# values (1837445872877223942, '多应用菜单修改', '6', '3', '', '', '', 1, 0, 'F', '0', '0', 'system2:menu:edit', '#', 103, 1, sysdate(), null, null, '');
# insert into sys_menu
# values (1837445872877223943, '多应用菜单删除', '6', '4', '', '', '', 1, 0, 'F', '0', '0', 'system2:menu:remove', '#', 103, 1, sysdate(), null, null, '');


-- ----------------------------
-- 6、用户和角色关联表  用户N-1角色
-- ----------------------------
create table sys_saas_user_role
(
    user_id bigint not null comment '用户ID',
    role_id bigint not null comment '角色ID',
    primary key (user_id, role_id)
)
    comment '用户和角色关联表';

INSERT INTO `ry-vue`.sys_saas_user_role (user_id, role_id) VALUES (1, 1);
INSERT INTO `ry-vue`.sys_saas_user_role (user_id, role_id) VALUES (1865786535347699713, 3);

-- ----------------------------
-- 7、角色和菜单关联表  角色1-N菜单
-- ----------------------------
create table sys_saas_role_menu
(
    role_id bigint not null comment '角色ID',
    menu_id bigint not null comment '菜单ID',
    primary key (role_id, menu_id)
)
    comment '角色和菜单关联表';

INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 5);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 100);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 101);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 102);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 103);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 104);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 105);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 106);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 107);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 108);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 500);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 501);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1001);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1002);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1003);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1004);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1005);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1006);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1007);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1008);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1009);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1010);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1011);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1012);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1013);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1014);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1015);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1016);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1017);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1018);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1019);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1020);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1021);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1022);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1023);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1024);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1025);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1026);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1027);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1028);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1029);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1030);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1031);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1032);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1033);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1034);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1035);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1036);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1037);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1038);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1039);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1040);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1041);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1042);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1043);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1044);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1045);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1500);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1501);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1502);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1503);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1504);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1505);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1506);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1507);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1508);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1509);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1510);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (3, 1511);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 5);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1500);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1501);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1502);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1503);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1504);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1505);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1506);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1507);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1508);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1509);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1510);
INSERT INTO `ry-vue`.sys_saas_role_menu (role_id, menu_id) VALUES (4, 1511);


-- ----------------------------
-- 8、角色和部门关联表  角色1-N部门
-- ----------------------------
create table sys_saas_role_dept
(
    role_id bigint not null comment '角色ID',
    dept_id bigint not null comment '部门ID',
    primary key (role_id, dept_id)
)
    comment '角色和部门关联表';

-- ----------------------------
-- 9、用户与岗位关联表  用户1-N岗位
-- ----------------------------
create table sys_saas_user_post
(
    user_id bigint not null comment '用户ID',
    post_id bigint not null comment '岗位ID',
    primary key (user_id, post_id)
)
    comment '用户与岗位关联表';

INSERT INTO `ry-vue`.sys_saas_user_post (user_id, post_id) VALUES (1, 1);

-- ----------------------------
-- 10、操作日志记录
-- ----------------------------
create table sys_saas_oper_log
(
    oper_id        bigint                         not null comment '日志主键'
        primary key,
    tenant_id      varchar(20)   default '000000' null comment '租户编号',
    title          varchar(50)   default ''       null comment '模块标题',
    business_type  int(2)        default 0        null comment '业务类型（0其它 1新增 2修改 3删除）',
    method         varchar(100)  default ''       null comment '方法名称',
    request_method varchar(10)   default ''       null comment '请求方式',
    operator_type  int(1)        default 0        null comment '操作类别（0其它 1后台用户 2手机端用户）',
    oper_name      varchar(50)   default ''       null comment '操作人员',
    dept_name      varchar(50)   default ''       null comment '部门名称',
    oper_url       varchar(255)  default ''       null comment '请求URL',
    oper_ip        varchar(128)  default ''       null comment '主机地址',
    oper_location  varchar(255)  default ''       null comment '操作地点',
    oper_param     varchar(2000) default ''       null comment '请求参数',
    json_result    varchar(2000) default ''       null comment '返回参数',
    status         int(1)        default 0        null comment '操作状态（0正常 1异常）',
    error_msg      varchar(2000) default ''       null comment '错误消息',
    oper_time      datetime                       null comment '操作时间',
    cost_time      bigint        default 0        null comment '消耗时间'
)
    comment '操作日志记录';

create index idx_sys2_oper_log_bt
    on sys_saas_oper_log (business_type);

create index idx_sys2_oper_log_ot
    on sys_saas_oper_log (oper_time);

create index idx_sys2_oper_log_s
    on sys_saas_oper_log (status);



-- ----------------------------
-- 11、字典类型表
-- ----------------------------
create table sys_saas_dict_type
(
    dict_id     bigint                        not null comment '字典主键'
        primary key,
    tenant_id   varchar(20)  default '000000' null comment '租户编号',
    dict_name   varchar(100) default ''       null comment '字典名称',
    dict_type   varchar(100) default ''       null comment '字典类型',
    create_dept bigint                        null comment '创建部门',
    create_by   bigint                        null comment '创建者',
    create_time datetime                      null comment '创建时间',
    update_by   bigint                        null comment '更新者',
    update_time datetime                      null comment '更新时间',
    remark      varchar(500)                  null comment '备注',
    constraint tenant_id
        unique (tenant_id, dict_type)
)
    comment '字典类型表';

INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1, '000000', '用户性别', 'sys2_user_sex', 103, 1, '2024-10-11 15:37:00', null, null, '用户性别列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (2, '000000', '菜单状态', 'sys2_show_hide', 103, 1, '2024-10-11 15:37:00', null, null, '菜单状态列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (3, '000000', '系统开关', 'sys2_normal_disable', 103, 1, '2024-10-11 15:37:00', null, null, '系统开关列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (6, '000000', '系统是否', 'sys2_yes_no', 103, 1, '2024-10-11 15:37:00', null, null, '系统是否列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (7, '000000', '通知类型', 'sys2_notice_type', 103, 1, '2024-10-11 15:37:00', null, null, '通知类型列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (8, '000000', '通知状态', 'sys2_notice_status', 103, 1, '2024-10-11 15:37:00', null, null, '通知状态列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (9, '000000', '操作类型', 'sys2_oper_type', 103, 1, '2024-10-11 15:37:00', null, null, '操作类型列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (10, '000000', '系统状态', 'sys2_common_status', 103, 1, '2024-10-11 15:37:00', null, null, '登录状态列表');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (11, '000000', '授权类型', 'sys2_grant_type', 103, 1, '2024-10-11 15:37:00', null, null, '认证授权类型');
INSERT INTO `ry-vue`.sys_saas_dict_type (dict_id, tenant_id, dict_name, dict_type, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (12, '000000', '设备类型', 'sys2_device_type', 103, 1, '2024-10-11 15:37:00', null, null, '客户端设备类型');


-- ----------------------------
-- 12、字典数据表
-- ----------------------------
create table sys_saas_dict_data
(
    dict_code   bigint                        not null comment '字典编码'
        primary key,
    tenant_id   varchar(20)  default '000000' null comment '租户编号',
    dict_sort   int(4)       default 0        null comment '字典排序',
    dict_label  varchar(100) default ''       null comment '字典标签',
    dict_value  varchar(100) default ''       null comment '字典键值',
    dict_type   varchar(100) default ''       null comment '字典类型',
    css_class   varchar(100)                  null comment '样式属性（其他样式扩展）',
    list_class  varchar(100)                  null comment '表格回显样式',
    is_default  char         default 'N'      null comment '是否默认（Y是 N否）',
    create_dept bigint                        null comment '创建部门',
    create_by   bigint                        null comment '创建者',
    create_time datetime                      null comment '创建时间',
    update_by   bigint                        null comment '更新者',
    update_time datetime                      null comment '更新时间',
    remark      varchar(500)                  null comment '备注'
)
    comment '字典数据表';

INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1, '000000', 1, '男', '0', 'sys2_user_sex', '', '', 'Y', 103, 1, '2024-10-11 15:37:00', null, null, '性别男');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (2, '000000', 2, '女', '1', 'sys2_user_sex', '', '', 'N', 103, 1, '2024-10-11 15:37:00', null, null, '性别女');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (3, '000000', 3, '未知', '2', 'sys2_user_sex', '', '', 'N', 103, 1, '2024-10-11 15:37:00', null, null, '性别未知');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (4, '000000', 1, '显示', '0', 'sys2_show_hide', '', 'primary', 'Y', 103, 1, '2024-10-11 15:37:00', null, null, '显示菜单');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (5, '000000', 2, '隐藏', '1', 'sys2_show_hide', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:00', null, null, '隐藏菜单');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (6, '000000', 1, '正常', '0', 'sys2_normal_disable', '', 'primary', 'Y', 103, 1, '2024-10-11 15:37:00', null, null, '正常状态');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (7, '000000', 2, '停用', '1', 'sys2_normal_disable', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:00', null, null, '停用状态');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (12, '000000', 1, '是', 'Y', 'sys2_yes_no', '', 'primary', 'Y', 103, 1, '2024-10-11 15:37:00', null, null, '系统默认是');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (13, '000000', 2, '否', 'N', 'sys2_yes_no', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:00', null, null, '系统默认否');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (14, '000000', 1, '通知', '1', 'sys2_notice_type', '', 'warning', 'Y', 103, 1, '2024-10-11 15:37:00', null, null, '通知');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (15, '000000', 2, '公告', '2', 'sys2_notice_type', '', 'success', 'N', 103, 1, '2024-10-11 15:37:00', null, null, '公告');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (16, '000000', 1, '正常', '0', 'sys2_notice_status', '', 'primary', 'Y', 103, 1, '2024-10-11 15:37:01', null, null, '正常状态');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (17, '000000', 2, '关闭', '1', 'sys2_notice_status', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '关闭状态');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (18, '000000', 1, '新增', '1', 'sys2_oper_type', '', 'info', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '新增操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (19, '000000', 2, '修改', '2', 'sys2_oper_type', '', 'info', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '修改操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (20, '000000', 3, '删除', '3', 'sys2_oper_type', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '删除操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (21, '000000', 4, '授权', '4', 'sys2_oper_type', '', 'primary', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '授权操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (22, '000000', 5, '导出', '5', 'sys2_oper_type', '', 'warning', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '导出操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (23, '000000', 6, '导入', '6', 'sys2_oper_type', '', 'warning', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '导入操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (24, '000000', 7, '强退', '7', 'sys2_oper_type', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '强退操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (25, '000000', 8, '生成代码', '8', 'sys2_oper_type', '', 'warning', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '生成操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (26, '000000', 9, '清空数据', '9', 'sys2_oper_type', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '清空操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (27, '000000', 1, '成功', '0', 'sys2_common_status', '', 'primary', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '正常状态');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (28, '000000', 2, '失败', '1', 'sys2_common_status', '', 'danger', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '停用状态');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (29, '000000', 99, '其他', '0', 'sys2_oper_type', '', 'info', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '其他操作');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (30, '000000', 0, '密码认证', 'password', 'sys2_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '密码认证');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (31, '000000', 0, '短信认证', 'sms', 'sys2_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '短信认证');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (32, '000000', 0, '邮件认证', 'email', 'sys2_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '邮件认证');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (33, '000000', 0, '小程序认证', 'xcx', 'sys2_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '小程序认证');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (34, '000000', 0, '三方登录认证', 'social', 'sys2_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '三方登录认证');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (35, '000000', 0, 'PC', 'pc', 'sys2_device_type', '', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, 'PC');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (36, '000000', 0, '安卓', 'android', 'sys2_device_type', '', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '安卓');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (37, '000000', 0, 'iOS', 'ios', 'sys2_device_type', '', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, 'iOS');
INSERT INTO `ry-vue`.sys_saas_dict_data (dict_code, tenant_id, dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (38, '000000', 0, '小程序', 'xcx', 'sys2_device_type', '', 'default', 'N', 103, 1, '2024-10-11 15:37:01', null, null, '小程序');

-- ----------------------------
-- 14、系统访问记录
-- ----------------------------
create table sys_saas_logininfor
(
    info_id        bigint                        not null comment '访问ID'
        primary key,
    tenant_id      varchar(20)  default '000000' null comment '租户编号',
    user_name      varchar(50)  default ''       null comment '用户账号',
    client_key     varchar(32)  default ''       null comment '客户端',
    device_type    varchar(32)  default ''       null comment '设备类型',
    ipaddr         varchar(128) default ''       null comment '登录IP地址',
    login_location varchar(255) default ''       null comment '登录地点',
    browser        varchar(50)  default ''       null comment '浏览器类型',
    os             varchar(50)  default ''       null comment '操作系统',
    status         char         default '0'      null comment '登录状态（0成功 1失败）',
    msg            varchar(255) default ''       null comment '提示消息',
    login_time     datetime                      null comment '访问时间'
)
    comment '系统访问记录';

create index idx_sys2_logininfor_lt
    on sys_saas_logininfor (login_time);

create index idx_sys2_logininfor_s
    on sys_saas_logininfor (status);



-- ----------------------------
-- 17、通知公告表
-- ----------------------------
create table sys_saas_notice
(
    notice_id      bigint                       not null comment '公告ID'
        primary key,
    tenant_id      varchar(20) default '000000' null comment '租户编号',
    notice_title   varchar(50)                  not null comment '公告标题',
    notice_type    char                         not null comment '公告类型（1通知 2公告）',
    notice_content longblob                     null comment '公告内容',
    status         char        default '0'      null comment '公告状态（0正常 1关闭）',
    create_dept    bigint                       null comment '创建部门',
    create_by      bigint                       null comment '创建者',
    create_time    datetime                     null comment '创建时间',
    update_by      bigint                       null comment '更新者',
    update_time    datetime                     null comment '更新时间',
    remark         varchar(255)                 null comment '备注'
)
    comment '通知公告表';

INSERT INTO `ry-vue`.sys_saas_notice (notice_id, tenant_id, notice_title, notice_type, notice_content, status, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (1, '000000', '温馨提醒：2018-07-01 新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 103, 1, '2024-10-11 15:37:01', null, null, '管理员');
INSERT INTO `ry-vue`.sys_saas_notice (notice_id, tenant_id, notice_title, notice_type, notice_content, status, create_dept, create_by, create_time, update_by, update_time, remark) VALUES (2, '000000', '维护通知：2018-07-01 系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 103, 1, '2024-10-11 15:37:01', null, null, '管理员');

-- ----------------------------
-- OSS对象存储表
-- ----------------------------
create table sys_saas_oss
(
    oss_id        bigint(20)   not null comment '对象存储主键',
    td            bigint       not null comment '租户编号',
    file_name     varchar(255) not null default '' comment '文件名',
    original_name varchar(255) not null default '' comment '原名',
    file_suffix   varchar(10)  not null default '' comment '文件后缀名',
    url           varchar(500) not null comment 'URL地址',
    create_dept   bigint(20)            default null comment '创建部门',
    create_time   datetime              default null comment '创建时间',
    create_by     bigint(20)            default null comment '上传人',
    update_time   datetime              default null comment '更新时间',
    update_by     bigint(20)            default null comment '更新人',
    service       varchar(20)  not null default 'minio' comment '服务商',
    primary key (oss_id)
) engine = innodb comment ='OSS对象存储表';

-- ----------------------------
-- 系统授权表
-- ----------------------------
create table sys_saas_client
(
    id             bigint            not null comment 'id'
        primary key,
    client_id      varchar(64)       null comment '客户端id',
    client_key     varchar(32)       null comment '客户端key',
    client_secret  varchar(255)      null comment '客户端秘钥',
    grant_type     varchar(255)      null comment '授权类型',
    device_type    varchar(32)       null comment '设备类型',
    active_timeout int  default 1800 null comment 'token 最低活跃频率（单位：秒），如果 token 超过此时间没有访问系统就会被冻结，默认-1 代表不限制，永不冻结',
    timeout        int  default 1800 null comment 'token 有效期（单位：秒），默认30天，-1代表永不过期 ',
    status         char default '0'  null comment '状态（0正常 1停用）',
    del_flag       char default '0'  null comment '删除标志（0代表存在 2代表删除）',
    create_dept    bigint            null comment '创建部门',
    create_by      bigint            null comment '创建者',
    create_time    datetime          null comment '创建时间',
    update_by      bigint            null comment '更新者',
    update_time    datetime          null comment '更新时间'
)
    comment '系统授权表';

INSERT INTO `ry-vue`.sys_saas_client (id, client_id, client_key, client_secret, grant_type, device_type, active_timeout, timeout, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (1, 'e5cd7e4891bf95d1d19206ce24a7b32e', 'pc', 'pc123', 'password,social', 'pc', -1, 1800, '0', '0', 103, 1, '2024-10-11 15:37:28', 1, '2024-10-11 15:37:28');
INSERT INTO `ry-vue`.sys_saas_client (id, client_id, client_key, client_secret, grant_type, device_type, active_timeout, timeout, status, del_flag, create_dept, create_by, create_time, update_by, update_time) VALUES (2, '428a8310cd442757ae699df5d894f051', 'app', 'app123', 'password,sms,social', 'android', -1, 1800, '0', '0', 103, 1, '2024-10-11 15:37:28', 1, '2024-10-11 15:37:28');
