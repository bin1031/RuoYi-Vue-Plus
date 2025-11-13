/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80023
 Source Host           : localhost:3306
 Source Schema         : h5

 Target Server Type    : MySQL
 Target Server Version : 80023
 File Encoding         : 65001

 Date: 12/11/2025 15:00:00
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for h5_group
-- ----------------------------
DROP TABLE IF EXISTS `h5_group`;
CREATE TABLE `h5_group`
(
    `id`          bigint PRIMARY KEY                                            NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name`        varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '分组名称',
    `parent_id`   bigint                                                        NOT NULL DEFAULT 0 COMMENT '父级分组ID，0表示一级分组',
    `type`        int                                                           NOT NULL COMMENT '分组类型：1-物料 2-用途 3-行业',
    `sort`        int                                                           NOT NULL DEFAULT 0 COMMENT '排序',
    `status`      int                                                           NOT NULL DEFAULT 1 COMMENT '状态：0-禁用 1-启用',
    `create_time` bigint                                                        NOT NULL COMMENT '创建时间戳',
    `update_time` bigint                                                        NULL     DEFAULT NULL COMMENT '更新时间戳',
    INDEX `idx_parent_id` (`parent_id`) USING BTREE,
    INDEX `idx_type` (`type`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = 'H5分组表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- 插入默认分组数据
-- ----------------------------
INSERT INTO `h5_group`
VALUES (1, '物料', 0, 1, 1, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());
INSERT INTO `h5_group`
VALUES (2, '用途', 0, 2, 2, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());
INSERT INTO `h5_group`
VALUES (3, '行业', 0, 3, 3, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());

-- ----------------------------
-- 插入二级分组数据 - 物料
-- ----------------------------
INSERT INTO `h5_group`
VALUES (4, '长页', 1, 1, 1, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());
INSERT INTO `h5_group`
VALUES (5, '翻页', 1, 1, 2, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());

-- ----------------------------
-- 插入二级分组数据 - 用途
-- ----------------------------
INSERT INTO `h5_group`
VALUES (6, '通用', 2, 2, 1, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());
INSERT INTO `h5_group`
VALUES (7, '祝福问候', 2, 2, 2, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());

-- ----------------------------
-- 插入二级分组数据 - 行业
-- ----------------------------
INSERT INTO `h5_group`
VALUES (8, '金融', 3, 3, 1, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());
INSERT INTO `h5_group`
VALUES (9, '医疗', 3, 3, 2, 1, UNIX_TIMESTAMP(), UNIX_TIMESTAMP());

SET FOREIGN_KEY_CHECKS = 1;
