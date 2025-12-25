/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306_3
 Source Server Type    : MySQL
 Source Server Version : 80027 (8.0.27)
 Source Host           : localhost:3306
 Source Schema         : cl10057588

 Target Server Type    : MySQL
 Target Server Version : 80027 (8.0.27)
 File Encoding         : 65001

 Date: 23/05/2025 10:20:32
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE DATABASE IF NOT EXISTS `cl10057588` DEFAULT CHARACTER SET utf8;
USE cl10057588;

-- ----------------------------
-- Table structure for config
-- ----------------------------
DROP TABLE IF EXISTS `config`;
CREATE TABLE `config`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '配置文件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of config
-- ----------------------------
INSERT INTO `config` VALUES (1, 'swiper1', 'file/swiperPicture1.jpg');
INSERT INTO `config` VALUES (2, 'swiper2', 'file/swiperPicture2.jpg');
INSERT INTO `config` VALUES (3, 'swiper3', 'file/swiperPicture3.jpg');

-- ----------------------------
-- Table structure for dianliangxinxi
-- ----------------------------
DROP TABLE IF EXISTS `dianliangxinxi`;
CREATE TABLE `dianliangxinxi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `dianwangbianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '电网编号',
  `dianwangmingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电网名称',
  `fengmian` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '封面',
  `shurugonglv` int NULL DEFAULT NULL COMMENT '输入功率',
  `shuchugonglv` int NULL DEFAULT NULL COMMENT '输出功率',
  `dianliangjiage` double NULL DEFAULT NULL COMMENT '多少元/度',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `dianwangbianhao`(`dianwangbianhao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 107 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '电量信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dianliangxinxi
-- ----------------------------
INSERT INTO `dianliangxinxi` VALUES (101, '2024-01-30 14:27:09', '1111111111', '电网名称1', 'file/dianliangxinxiFengmian1.jpg,file/dianliangxinxiFengmian2.jpg,file/dianliangxinxiFengmian3.jpg', 1, 1, 1);
INSERT INTO `dianliangxinxi` VALUES (102, '2024-01-30 14:27:09', '2222222222', '电网名称2', 'file/dianliangxinxiFengmian2.jpg,file/dianliangxinxiFengmian3.jpg,file/dianliangxinxiFengmian4.jpg', 2, 2, 2);
INSERT INTO `dianliangxinxi` VALUES (103, '2024-01-30 14:27:09', '3333333333', '电网名称3', 'file/dianliangxinxiFengmian3.jpg,file/dianliangxinxiFengmian4.jpg,file/dianliangxinxiFengmian5.jpg', 3, 3, 3);
INSERT INTO `dianliangxinxi` VALUES (104, '2024-01-30 14:27:09', '4444444444', '电网名称4', 'file/dianliangxinxiFengmian4.jpg,file/dianliangxinxiFengmian5.jpg,file/dianliangxinxiFengmian6.jpg', 4, 4, 4);
INSERT INTO `dianliangxinxi` VALUES (105, '2024-01-30 14:27:09', '5555555555', '电网名称5', 'file/dianliangxinxiFengmian5.jpg,file/dianliangxinxiFengmian6.jpg,file/dianliangxinxiFengmian7.jpg', 5, 5, 5);
INSERT INTO `dianliangxinxi` VALUES (106, '2024-01-30 14:27:09', '6666666666', '电网名称6', 'file/dianliangxinxiFengmian6.jpg,file/dianliangxinxiFengmian7.jpg,file/dianliangxinxiFengmian8.jpg', 6, 6, 6);

-- ----------------------------
-- Table structure for guzhangweixiu
-- ----------------------------
DROP TABLE IF EXISTS `guzhangweixiu`;
CREATE TABLE `guzhangweixiu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `shebeiweizhi` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备位置',
  `dianya` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电压',
  `dianliu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电流',
  `gonglv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '功率',
  `pinlv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '频率',
  `jienengjianpai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节能减排',
  `dianlixiaohao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力消耗',
  `caijileixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '采集类型',
  `yunxingzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '运行状态',
  `wendu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '温度',
  `shidu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '湿度',
  `zhenduanjieguo` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '诊断结果',
  `yujingwenti` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '预警问题',
  `renyuanzhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '人员账号',
  `renyuanxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '人员姓名',
  `weixiushijian` datetime NULL DEFAULT NULL COMMENT '维修时间',
  `weixiuneirong` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '维修内容',
  `weixiujieguo` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '维修结果',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 97 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '故障维修' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of guzhangweixiu
-- ----------------------------
INSERT INTO `guzhangweixiu` VALUES (91, '2024-01-30 14:27:09', '设备名称1', '设备位置1', '电压1', '电流1', '功率1', '频率1', '节能减排1', '电力消耗1', '采集类型1', '运行状态1', '温度1', '湿度1', '诊断结果1', '预警问题1', '人员账号1', '人员姓名1', '2024-01-30 14:27:09', '维修内容1', '已解决');
INSERT INTO `guzhangweixiu` VALUES (92, '2024-01-30 14:27:09', '设备名称2', '设备位置2', '电压2', '电流2', '功率2', '频率2', '节能减排2', '电力消耗2', '采集类型2', '运行状态2', '温度2', '湿度2', '诊断结果2', '预警问题2', '人员账号2', '人员姓名2', '2024-01-30 14:27:09', '维修内容2', '已解决');
INSERT INTO `guzhangweixiu` VALUES (93, '2024-01-30 14:27:09', '设备名称3', '设备位置3', '电压3', '电流3', '功率3', '频率3', '节能减排3', '电力消耗3', '采集类型3', '运行状态3', '温度3', '湿度3', '诊断结果3', '预警问题3', '人员账号3', '人员姓名3', '2024-01-30 14:27:09', '维修内容3', '已解决');
INSERT INTO `guzhangweixiu` VALUES (94, '2024-01-30 14:27:09', '设备名称4', '设备位置4', '电压4', '电流4', '功率4', '频率4', '节能减排4', '电力消耗4', '采集类型4', '运行状态4', '温度4', '湿度4', '诊断结果4', '预警问题4', '人员账号4', '人员姓名4', '2024-01-30 14:27:09', '维修内容4', '已解决');
INSERT INTO `guzhangweixiu` VALUES (95, '2024-01-30 14:27:09', '设备名称5', '设备位置5', '电压5', '电流5', '功率5', '频率5', '节能减排5', '电力消耗5', '采集类型5', '运行状态5', '温度5', '湿度5', '诊断结果5', '预警问题5', '人员账号5', '人员姓名5', '2024-01-30 14:27:09', '维修内容5', '已解决');
INSERT INTO `guzhangweixiu` VALUES (96, '2024-01-30 14:27:09', '设备名称6', '设备位置6', '电压6', '电流6', '功率6', '频率6', '节能减排6', '电力消耗6', '采集类型6', '运行状态6', '温度6', '湿度6', '诊断结果6', '预警问题6', '人员账号6', '人员姓名6', '2024-01-30 14:27:09', '维修内容6', '已解决');

-- ----------------------------
-- Table structure for guzhangyujing
-- ----------------------------
DROP TABLE IF EXISTS `guzhangyujing`;
CREATE TABLE `guzhangyujing`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `shebeiweizhi` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备位置',
  `dianya` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电压',
  `dianliu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电流',
  `gonglv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '功率',
  `pinlv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '频率',
  `jienengjianpai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节能减排',
  `dianlixiaohao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力消耗',
  `caijileixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '采集类型',
  `wendu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '温度',
  `shidu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '湿度',
  `zhenduanjieguo` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '诊断结果',
  `yujingwenti` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '预警问题',
  `renyuanzhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '人员账号',
  `renyuanxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '人员姓名',
  `yujingshijian` datetime NULL DEFAULT NULL COMMENT '预警时间',
  `yunxingzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '运行状态',
  `luxianzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路线状态',
  `dianlifuhe` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力负荷',
  `biandianzhanzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变电站状态',
  `fadianjiyunxing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发电机运行',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 87 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '故障预警' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of guzhangyujing
-- ----------------------------
INSERT INTO `guzhangyujing` VALUES (81, '2024-01-30 14:27:09', '设备名称1', '设备位置1', '电压1', '电流1', '功率1', '频率1', '节能减排1', '电力消耗1', '采集类型1', '温度1', '湿度1', '诊断结果1', '预警问题1', '人员账号1', '人员姓名1', '2024-01-30 14:27:09', '运行状态1', '路线状态1', '电力负荷1', '变电站状态1', '发电机运行1');
INSERT INTO `guzhangyujing` VALUES (82, '2024-01-30 14:27:09', '设备名称2', '设备位置2', '电压2', '电流2', '功率2', '频率2', '节能减排2', '电力消耗2', '采集类型2', '温度2', '湿度2', '诊断结果2', '预警问题2', '人员账号2', '人员姓名2', '2024-01-30 14:27:09', '运行状态2', '路线状态2', '电力负荷2', '变电站状态2', '发电机运行2');
INSERT INTO `guzhangyujing` VALUES (83, '2024-01-30 14:27:09', '设备名称3', '设备位置3', '电压3', '电流3', '功率3', '频率3', '节能减排3', '电力消耗3', '采集类型3', '温度3', '湿度3', '诊断结果3', '预警问题3', '人员账号3', '人员姓名3', '2024-01-30 14:27:09', '运行状态3', '路线状态3', '电力负荷3', '变电站状态3', '发电机运行3');
INSERT INTO `guzhangyujing` VALUES (84, '2024-01-30 14:27:09', '设备名称4', '设备位置4', '电压4', '电流4', '功率4', '频率4', '节能减排4', '电力消耗4', '采集类型4', '温度4', '湿度4', '诊断结果4', '预警问题4', '人员账号4', '人员姓名4', '2024-01-30 14:27:09', '运行状态4', '路线状态4', '电力负荷4', '变电站状态4', '发电机运行4');
INSERT INTO `guzhangyujing` VALUES (85, '2024-01-30 14:27:09', '设备名称5', '设备位置5', '电压5', '电流5', '功率5', '频率5', '节能减排5', '电力消耗5', '采集类型5', '温度5', '湿度5', '诊断结果5', '预警问题5', '人员账号5', '人员姓名5', '2024-01-30 14:27:09', '运行状态5', '路线状态5', '电力负荷5', '变电站状态5', '发电机运行5');
INSERT INTO `guzhangyujing` VALUES (86, '2024-01-30 14:27:09', '设备名称6', '设备位置6', '电压6', '电流6', '功率6', '频率6', '节能减排6', '电力消耗6', '采集类型6', '温度6', '湿度6', '诊断结果6', '预警问题6', '人员账号6', '人员姓名6', '2024-01-30 14:27:09', '运行状态6', '路线状态6', '电力负荷6', '变电站状态6', '发电机运行6');

-- ----------------------------
-- Table structure for guzhangzhenduan
-- ----------------------------
DROP TABLE IF EXISTS `guzhangzhenduan`;
CREATE TABLE `guzhangzhenduan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `shebeiweizhi` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备位置',
  `dianya` double NULL DEFAULT NULL COMMENT '电压',
  `dianliu` double NULL DEFAULT NULL COMMENT '电流',
  `gonglv` double NULL DEFAULT NULL COMMENT '功率',
  `pinlv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '频率',
  `jienengjianpai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节能减排',
  `dianlixiaohao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力消耗',
  `caijileixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '采集类型',
  `yunxingzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '运行状态',
  `wendu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '温度',
  `shidu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '湿度',
  `zhenduanjieguo` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '诊断结果',
  `luxianzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路线状态',
  `dianlifuhe` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力负荷',
  `biandianzhanzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变电站状态',
  `fadianjiyunxing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发电机运行',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1747963180495 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '故障诊断' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of guzhangzhenduan
-- ----------------------------
INSERT INTO `guzhangzhenduan` VALUES (71, '2024-01-30 14:27:09', '设备名称1', '设备位置1', 1, 1, 1, '频率1', '节能减排1', '电力消耗1', '采集类型1', '正常', '温度1', '湿度1', '诊断结果1', '正常', '正常', '正常', '正常');
INSERT INTO `guzhangzhenduan` VALUES (72, '2024-01-30 14:27:09', '设备名称2', '设备位置2', 2, 2, 2, '频率2', '节能减排2', '电力消耗2', '采集类型2', '正常', '温度2', '湿度2', '诊断结果2', '正常', '正常', '正常', '正常');
INSERT INTO `guzhangzhenduan` VALUES (73, '2024-01-30 14:27:09', '设备名称3', '设备位置3', 3, 3, 3, '频率3', '节能减排3', '电力消耗3', '采集类型3', '正常', '温度3', '湿度3', '诊断结果3', '正常', '正常', '正常', '正常');
INSERT INTO `guzhangzhenduan` VALUES (74, '2024-01-30 14:27:09', '设备名称4', '设备位置4', 4, 4, 4, '频率4', '节能减排4', '电力消耗4', '采集类型4', '正常', '温度4', '湿度4', '诊断结果4', '正常', '正常', '正常', '正常');
INSERT INTO `guzhangzhenduan` VALUES (75, '2024-01-30 14:27:09', '设备名称5', '设备位置5', 5, 5, 5, '频率5', '节能减排5', '电力消耗5', '采集类型5', '正常', '温度5', '湿度5', '诊断结果5', '正常', '正常', '正常', '正常');
INSERT INTO `guzhangzhenduan` VALUES (76, '2024-01-30 14:27:09', '设备名称6', '设备位置6', 6, 6, 6, '频率6', '节能减排6', '电力消耗6', '采集类型6', '正常', '温度6', '湿度6', '诊断结果6', '正常', '正常', '正常', '正常');
INSERT INTO `guzhangzhenduan` VALUES (1747963180494, '2025-05-23 09:19:39', '123', '', NULL, NULL, NULL, '', '', '', '', '', '', '', '', '', '', '', '');

-- ----------------------------
-- Table structure for menu
-- ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '菜单',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '菜单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of menu
-- ----------------------------
INSERT INTO `menu` VALUES (1, '2024-01-30 14:27:09', '[\r\n    {\r\n        \"backMenu\": [\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-addressbook\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"诊断\"\r\n                        ],\r\n                        \"menu\": \"数据监测\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujujiance\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-send\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"电压统计\",\r\n                            \"电流统计\",\r\n                            \"功率统计\",\r\n                            \"预警\"\r\n                        ],\r\n                        \"menu\": \"故障诊断\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangzhenduan\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-pay\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"维修\"\r\n                        ],\r\n                        \"menu\": \"故障预警\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangyujing\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-link\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"数据采集\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujucaiji\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-goods\",\r\n                        \"buttons\": [\r\n                            \"删除\",\r\n                            \"查看\",\r\n                            \"修改\"\r\n                        ],\r\n                        \"menu\": \"故障维修\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangweixiu\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common14\",\r\n                \"menu\": \"数据采集管理\",\r\n                \"unicode\": \"&#xedfb;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-album\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"用户\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yonghu\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user4\",\r\n                \"menu\": \"用户管理\",\r\n                \"unicode\": \"&#xef9a;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-vip\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"电量信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"dianliangxinxi\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-brand\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"审核\",\r\n                            \"用户购电分析统计\"\r\n                        ],\r\n                        \"menu\": \"用电购买\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiangoumai\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common24\",\r\n                \"menu\": \"电量信息管理\",\r\n                \"unicode\": \"&#xee07;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-discover\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"运维人员\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yunweirenyuan\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user2\",\r\n                \"menu\": \"运维人员管理\",\r\n                \"unicode\": \"&#xef98;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-list\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"轮播图\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"config\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-cardboard\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"公告信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"news\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common49\",\r\n                \"menu\": \"管理员管理\",\r\n                \"unicode\": \"&#xef79;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-discover\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"分区用电统计\",\r\n                            \"工地用电统计\",\r\n                            \"设备用电统计\",\r\n                            \"高峰用电统计\",\r\n                            \"用电总量统计\",\r\n                            \"首页总数\",\r\n                            \"首页统计\"\r\n                        ],\r\n                        \"menu\": \"用电统计\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiantongji\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common25\",\r\n                \"menu\": \"用电统计管理\",\r\n                \"unicode\": \"&#xee09;\"\r\n            }\r\n        ],\r\n        \"frontMenu\": [\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-qrcode\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"诊断\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"数据监测\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujujiance\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-present\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"电压统计\",\r\n                            \"电流统计\",\r\n                            \"功率统计\",\r\n                            \"预警\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障诊断\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangzhenduan\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-attentionfavor\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障预警\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangyujing\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-keyboard\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"数据采集\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujucaiji\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-qrcode\",\r\n                        \"buttons\": [\r\n                            \"删除\",\r\n                            \"查看\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障维修\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangweixiu\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common14\",\r\n                \"menu\": \"数据采集管理\",\r\n                \"unicode\": \"&#xedfb;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-goodsnew\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-user4\",\r\n                        \"menu\": \"用户\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yonghu\",\r\n                        \"unicode\": \"&#xef9a;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user4\",\r\n                \"menu\": \"用户管理\",\r\n                \"unicode\": \"&#xef9a;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-circle\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common24\",\r\n                        \"menu\": \"电量信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"dianliangxinxi\",\r\n                        \"unicode\": \"&#xee07;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-full\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"审核\",\r\n                            \"用户购电分析统计\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common24\",\r\n                        \"menu\": \"用电购买\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiangoumai\",\r\n                        \"unicode\": \"&#xee07;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common24\",\r\n                \"menu\": \"电量信息管理\",\r\n                \"unicode\": \"&#xee07;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-pic\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-user2\",\r\n                        \"menu\": \"运维人员\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yunweirenyuan\",\r\n                        \"unicode\": \"&#xef98;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user2\",\r\n                \"menu\": \"运维人员管理\",\r\n                \"unicode\": \"&#xef98;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-rank\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common49\",\r\n                        \"menu\": \"轮播图\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"config\",\r\n                        \"unicode\": \"&#xef79;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-flashlightopen\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common49\",\r\n                        \"menu\": \"公告信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"news\",\r\n                        \"unicode\": \"&#xef79;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common49\",\r\n                \"menu\": \"管理员管理\",\r\n                \"unicode\": \"&#xef79;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-wenzi\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"分区用电统计\",\r\n                            \"工地用电统计\",\r\n                            \"设备用电统计\",\r\n                            \"高峰用电统计\",\r\n                            \"用电总量统计\",\r\n                            \"首页总数\",\r\n                            \"首页统计\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common25\",\r\n                        \"menu\": \"用电统计\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiantongji\",\r\n                        \"unicode\": \"&#xee09;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common25\",\r\n                \"menu\": \"用电统计管理\",\r\n                \"unicode\": \"&#xee09;\"\r\n            }\r\n        ],\r\n        \"hasBackLogin\": \"是\",\r\n        \"hasBackRegister\": \"否\",\r\n        \"hasFrontLogin\": \"否\",\r\n        \"hasFrontRegister\": \"否\",\r\n        \"roleName\": \"管理员\",\r\n        \"tableName\": \"users\"\r\n    },\r\n    {\r\n        \"backMenu\": [\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-brand\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"支付\",\r\n                            \"购买\"\r\n                        ],\r\n                        \"menu\": \"用电购买\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiangoumai\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common24\",\r\n                \"menu\": \"电量信息管理\",\r\n                \"unicode\": \"&#xee07;\"\r\n            }\r\n        ],\r\n        \"frontMenu\": [\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-qrcode\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"诊断\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"数据监测\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujujiance\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-present\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"电压统计\",\r\n                            \"电流统计\",\r\n                            \"功率统计\",\r\n                            \"预警\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障诊断\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangzhenduan\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-attentionfavor\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障预警\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangyujing\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-keyboard\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"数据采集\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujucaiji\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-qrcode\",\r\n                        \"buttons\": [\r\n                            \"删除\",\r\n                            \"查看\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障维修\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangweixiu\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common14\",\r\n                \"menu\": \"数据采集管理\",\r\n                \"unicode\": \"&#xedfb;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-goodsnew\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-user4\",\r\n                        \"menu\": \"用户\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yonghu\",\r\n                        \"unicode\": \"&#xef9a;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user4\",\r\n                \"menu\": \"用户管理\",\r\n                \"unicode\": \"&#xef9a;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-circle\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"购买\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common24\",\r\n                        \"menu\": \"电量信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"dianliangxinxi\",\r\n                        \"unicode\": \"&#xee07;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-full\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"审核\",\r\n                            \"用户购电分析统计\",\r\n                            \"购买\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common24\",\r\n                        \"menu\": \"用电购买\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiangoumai\",\r\n                        \"unicode\": \"&#xee07;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common24\",\r\n                \"menu\": \"电量信息管理\",\r\n                \"unicode\": \"&#xee07;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-pic\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"购买\"\r\n                        ],\r\n                        \"fontClass\": \"icon-user2\",\r\n                        \"menu\": \"运维人员\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yunweirenyuan\",\r\n                        \"unicode\": \"&#xef98;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user2\",\r\n                \"menu\": \"运维人员管理\",\r\n                \"unicode\": \"&#xef98;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-rank\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common49\",\r\n                        \"menu\": \"轮播图\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"config\",\r\n                        \"unicode\": \"&#xef79;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-flashlightopen\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common49\",\r\n                        \"menu\": \"公告信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"news\",\r\n                        \"unicode\": \"&#xef79;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common49\",\r\n                \"menu\": \"管理员管理\",\r\n                \"unicode\": \"&#xef79;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-wenzi\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"分区用电统计\",\r\n                            \"工地用电统计\",\r\n                            \"设备用电统计\",\r\n                            \"高峰用电统计\",\r\n                            \"用电总量统计\",\r\n                            \"首页总数\",\r\n                            \"首页统计\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common25\",\r\n                        \"menu\": \"用电统计\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiantongji\",\r\n                        \"unicode\": \"&#xee09;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common25\",\r\n                \"menu\": \"用电统计管理\",\r\n                \"unicode\": \"&#xee09;\"\r\n            }\r\n        ],\r\n        \"hasBackLogin\": \"否\",\r\n        \"hasBackRegister\": \"否\",\r\n        \"hasFrontLogin\": \"是\",\r\n        \"hasFrontRegister\": \"是\",\r\n        \"roleName\": \"用户\",\r\n        \"tableName\": \"yonghu\"\r\n    },\r\n    {\r\n        \"backMenu\": [\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-pay\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"维修\"\r\n                        ],\r\n                        \"menu\": \"故障预警\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangyujing\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-goods\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"menu\": \"故障维修\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangweixiu\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common14\",\r\n                \"menu\": \"数据采集管理\",\r\n                \"unicode\": \"&#xedfb;\"\r\n            }\r\n        ],\r\n        \"frontMenu\": [\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-qrcode\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"诊断\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"数据监测\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujujiance\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-present\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"电压统计\",\r\n                            \"电流统计\",\r\n                            \"功率统计\",\r\n                            \"预警\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障诊断\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangzhenduan\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-attentionfavor\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障预警\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangyujing\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-keyboard\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"数据采集\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"shujucaiji\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-qrcode\",\r\n                        \"buttons\": [\r\n                            \"删除\",\r\n                            \"查看\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common14\",\r\n                        \"menu\": \"故障维修\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"guzhangweixiu\",\r\n                        \"unicode\": \"&#xedfb;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common14\",\r\n                \"menu\": \"数据采集管理\",\r\n                \"unicode\": \"&#xedfb;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-goodsnew\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-user4\",\r\n                        \"menu\": \"用户\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yonghu\",\r\n                        \"unicode\": \"&#xef9a;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user4\",\r\n                \"menu\": \"用户管理\",\r\n                \"unicode\": \"&#xef9a;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-circle\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common24\",\r\n                        \"menu\": \"电量信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"dianliangxinxi\",\r\n                        \"unicode\": \"&#xee07;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-full\",\r\n                        \"buttons\": [\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"审核\",\r\n                            \"用户购电分析统计\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common24\",\r\n                        \"menu\": \"用电购买\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiangoumai\",\r\n                        \"unicode\": \"&#xee07;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common24\",\r\n                \"menu\": \"电量信息管理\",\r\n                \"unicode\": \"&#xee07;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-pic\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-user2\",\r\n                        \"menu\": \"运维人员\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yunweirenyuan\",\r\n                        \"unicode\": \"&#xef98;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-user2\",\r\n                \"menu\": \"运维人员管理\",\r\n                \"unicode\": \"&#xef98;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-rank\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common49\",\r\n                        \"menu\": \"轮播图\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"config\",\r\n                        \"unicode\": \"&#xef79;\"\r\n                    },\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-flashlightopen\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common49\",\r\n                        \"menu\": \"公告信息\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"news\",\r\n                        \"unicode\": \"&#xef79;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common49\",\r\n                \"menu\": \"管理员管理\",\r\n                \"unicode\": \"&#xef79;\"\r\n            },\r\n            {\r\n                \"child\": [\r\n                    {\r\n                        \"appFrontIcon\": \"cuIcon-wenzi\",\r\n                        \"buttons\": [\r\n                            \"新增\",\r\n                            \"查看\",\r\n                            \"修改\",\r\n                            \"删除\",\r\n                            \"分区用电统计\",\r\n                            \"工地用电统计\",\r\n                            \"设备用电统计\",\r\n                            \"高峰用电统计\",\r\n                            \"用电总量统计\",\r\n                            \"首页总数\",\r\n                            \"首页统计\"\r\n                        ],\r\n                        \"fontClass\": \"icon-common25\",\r\n                        \"menu\": \"用电统计\",\r\n                        \"menuJump\": \"列表\",\r\n                        \"tableName\": \"yongdiantongji\",\r\n                        \"unicode\": \"&#xee09;\"\r\n                    }\r\n                ],\r\n                \"fontClass\": \"icon-common25\",\r\n                \"menu\": \"用电统计管理\",\r\n                \"unicode\": \"&#xee09;\"\r\n            }\r\n        ],\r\n        \"hasBackLogin\": \"是\",\r\n        \"hasBackRegister\": \"是\",\r\n        \"hasFrontLogin\": \"否\",\r\n        \"hasFrontRegister\": \"否\",\r\n        \"roleName\": \"运维人员\",\r\n        \"tableName\": \"yunweirenyuan\"\r\n    }\r\n]');

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '标题',
  `introduction` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '简介',
  `picture` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '图片',
  `content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 127 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '公告信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (121, '2024-01-30 14:27:09', '青花瓷', '素胚勾勒出青花笔锋浓转淡，瓶身描绘的牡丹一如你初妆，冉冉檀香透过窗心事我了然，宣上走笔至此搁一半，釉色渲染仕女图韵味被私藏，而你嫣然的一笑如含苞待放，你的美缕飘散，去到我去不了的地方，天青色等烟雨 而我在等你，炊烟袅袅升起', 'file/newsPicture1.jpg', '素胚勾勒出青花笔锋浓转淡，瓶身描绘的牡丹一如你初妆，冉冉檀香透过窗心事我了然，宣上走笔至此搁一半，釉色渲染仕女图韵味被私藏，而你嫣然的一笑如含苞待放，你的美缕飘散，去到我去不了的地方，天青色等烟雨 而我在等你，炊烟袅袅升起， 隔江千万里，在瓶底书前朝的飘逸，就当我为遇见你伏笔，天青色等烟雨， 而我在等你，月色被打捞起， 晕开了局，如传世的青花瓷自顾自美丽，你眼带笑意，色白花青的锦鲤跃然于碗底，临摹宋体落款时却惦记着你，你隐藏在窑烧里千年的秘密，极细腻犹如绣花针落地，帘外芭蕉惹骤雨门环惹铜绿，而我路过那江南小镇惹了你，在泼墨山水画里，你从墨色深处被隐去，天青色等烟雨 ，而我在等你，炊烟袅袅升起 ，隔江千万里，在瓶底书汉隶仿前朝的飘逸，就当我为遇见你伏笔，天色等烟雨 ，而我在等你，月色被打捞起， 晕开了结局，如传世的青花瓷自顾自美丽，你眼带笑意，天青色等烟雨 ，而我在等你，炊烟袅袅升起 ，隔江千万里，在瓶底书汉隶仿前朝的飘逸，就当我为遇见你伏笔，天青色等烟雨， 而我在等你，月色被打捞起 ，晕开了结局，如传世的青花瓷自顾自美丽，你眼带笑意。');
INSERT INTO `news` VALUES (122, '2024-01-30 14:27:09', '理想三旬', '雨后有车驶来，驶过暮色苍白，旧铁皮往南开，恋人已不在，收听浓烟下的，诗歌电台，不动情的咳嗽，至少看起来，归途也还可爱，琴弦少了姿态，再不见那夜里，听歌的小孩，时光匆匆独白，将颠沛磨成卡带，已枯倦的情怀，踏碎成年代，就老去吧，孤独别醒来，你渴望的离开，只是无处停摆，就歌唱吧，眼睛眯起来，而热泪的崩坏，只是没抵达的存在', 'file/newsPicture2.jpg', '雨后有车驶来，驶过暮色苍白，旧铁皮往南开，恋人已不在，收听浓烟下的，诗歌电台，不动情的咳嗽，至少看起来，归途也还可爱，琴弦少了姿态，再不见那夜里，听歌的小孩，时光匆匆独白，将颠沛磨成卡带，已枯倦的情怀，踏碎成年代，就老去吧，孤独别醒来，你渴望的离开，只是无处停摆，就歌唱吧，眼睛眯起来，而热泪的崩坏，只是没抵达的存在，青春又醉倒在，籍籍无名的怀，靠嬉笑来虚度，聚散得慷慨，辗转却去不到，对的站台，如果漂泊是成长，必经的路牌，你迷醒岁月中，那贫瘠的未来，像遗憾季节里，未结果的爱，弄脏了每一页诗，吻最疼痛的告白，而风声吹到这，已不需要释怀，就老去吧，孤独别醒来，渴望的离开只是无处停摆就歌唱吧，眼睛眯起来而热泪的崩坏，只是没抵达的存在，就甜蜜地忍耐，繁星润湿窗台，光影跳动着像在，困倦里说爱，再无谓的感慨，以为明白，梦倒塌的地方，今已爬满青苔。');
INSERT INTO `news` VALUES (123, '2024-01-30 14:27:09', '七里香', '窗外的麻雀在电线杆上多嘴，你说这一句很有夏天的感觉，手中的铅笔在纸上来来回回，我用几行字形容你是我的谁，秋刀鱼的滋味猫跟你都想了解，初恋的香味就这样被我们寻回，那温暖的阳光像刚摘的鲜艳草莓，你说你舍不得吃掉这一种感觉，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠', 'file/newsPicture3.jpg', '窗外的麻雀在电线杆上多嘴，你说这一句很有夏天的感觉，手中的铅笔在纸上来来回回，我用几行字形容你是我的谁，秋刀鱼的滋味猫跟你都想了解，初恋的香味就这样被我们寻回，那温暖的阳光像刚摘的鲜艳草莓，你说你舍不得吃掉这一种感觉，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，雨下整夜我的爱溢出就像雨水，窗台蝴蝶像诗里纷飞的美丽章节，我接着写，把永远爱你写进诗的结尾，你是我唯一想要的了解，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，那饱满的稻穗幸福了这个季节，而你的脸颊像田里熟透的番茄，你突然对我说七里香的名字很美，我此刻却只想亲吻你倔强的嘴，雨下整夜我的爱溢出就像雨水，院子落叶跟我的思念厚厚一叠，几句是非也无法将我的热情冷却，你出现在我诗的每一页，整夜我的爱溢出就像雨水，窗台蝴蝶像诗里纷飞的美丽章节，我接着写，把永远爱你写进诗的结尾，是我唯一想要的了解。');
INSERT INTO `news` VALUES (124, '2024-01-30 14:27:09', '江南', '风到这里就是粘，粘住过客的思念，雨到了这里缠成线，缠着我们流连人世间，你在身边就是缘，缘分写在三生石上面，爱有万分之一甜，宁愿我就葬在这一点，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸', 'file/newsPicture4.jpg', '风到这里就是粘，粘住过客的思念，雨到了这里缠成线，缠着我们流连人世间，你在身边就是缘，缘分写在三生石上面，爱有万分之一甜，宁愿我就葬在这一点，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸，不懂爱恨情愁煎熬的我们，都以为相爱就像风云的善变，相信爱一天抵过永远，在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛痛有多浓，当梦被埋在江南烟雨中，心碎了才懂，圈圈圆圆圈圈，天天年年天天的我，深深看你的脸，生气的温柔，埋怨的温柔的脸，不懂爱恨情愁煎熬的我们，都以为相爱就像风云的善变，相信爱一天 抵过永远，在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛 痛有多浓，当梦被埋在江南烟雨中，心碎了才懂，相信爱一天抵过永远。在这一刹那冻结了时间，不懂怎么表现温柔的我们，还以为殉情只是古老的传言，离愁能有多痛 痛有多浓，当梦被埋在江南烟雨中，心碎了才懂。');
INSERT INTO `news` VALUES (125, '2024-01-30 14:27:09', '那些你很冒险的梦', '当两颗心开始震动，当你瞳孔学会闪躲，当爱慢慢被遮住只剩下黑，距离像影子被拉拖，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心多执着就加倍心痛，那些你很冒险的梦， 我陪你去疯，折纸飞机碰到雨天终究会坠落', 'file/newsPicture5.jpg', '当两颗心开始震动，当你瞳孔学会闪躲，当爱慢慢被遮住只剩下黑，距离像影子被拉拖，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心多执着就加倍心痛，那些你很冒险的梦， 我陪你去疯，折纸飞机碰到雨天终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，当爱的故事剩听说，我找不到你单纯的面孔，当生命每分每秒都为你转动，心有多执着就加倍心痛，那些你很冒险的梦 我陪你去疯，折纸飞机 碰到雨天 终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，我不想放手 你松开的左手，你爱的放纵 我白不回天空，我输了 累了，但你再也 不回头，那些你很冒险的梦 我陪你去疯，折纸飞机 碰到雨天 终究会坠落，太残忍的话我直说 因为爱很重，你却不想懂 只往反方向走，你真的不懂 我的爱已降落。');
INSERT INTO `news` VALUES (126, '2024-01-30 14:27:09', '孤勇者', '都，是勇敢的，你额头的伤口 你的 不同 你犯的错，都 不必隐藏，你破旧的玩偶 你的 面具 你的自我，他们说 要带着光 驯服每一头怪兽，他们说 要缝好你的伤，没有人爱小丑 为何孤独 不可 光荣，人只有不完美 值得歌颂，谁说污泥满身的不算英雄，爱你孤身走暗巷，爱你不跪的模样，爱你对峙过绝望', 'file/newsPicture6.jpg', '都，是勇敢的，你额头的伤口 你的 不同 你犯的错，都 不必隐藏，你破旧的玩偶 你的 面具 你的自我，他们说 要带着光 驯服每一头怪兽，他们说 要缝好你的伤，没有人爱小丑 为何孤独 不可 光荣，人只有不完美 值得歌颂，谁说污泥满身的不算英雄，爱你孤身走暗巷，爱你不跪的模样，爱你对峙过绝望，不肯哭一场，爱你破烂的衣裳，却敢堵命运的枪，爱你和我那么像，缺口都一样，去吗 配吗 这褴褛的披风，战吗 战啊 以最卑微的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄，他们说 要戒了你的狂，就像擦掉了污垢，他们说 要顺台阶而上，而代价是低头，那就让我 不可 乘风，你一样骄傲着 那种孤勇，谁说对弈平凡的不算英雄，爱你孤身走暗巷 爱你不跪的模样，爱你对峙过绝望 不肯哭一场，爱你破烂的衣裳 却敢堵命运的枪，爱你和我那么像 缺口都一样，去吗 配吗 这褴褛的披风，战吗 战啊 以最卑微的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄，你的斑驳 与众不同 与众不同，你的沉默 震耳欲聋 震耳欲聋，You Are The Hero，爱你孤身走暗巷 爱你不跪的模样，爱你对峙过绝望 不肯哭一场，爱你来自于蛮荒 一生不借谁的光，你将造你的城邦 在废墟之上，去吗 去啊 以最卑微的梦，战吗 战啊 以最孤高的梦，致那黑夜中的呜咽与怒吼，谁说站在光里的才算英雄。');

-- ----------------------------
-- Table structure for shujucaiji
-- ----------------------------
DROP TABLE IF EXISTS `shujucaiji`;
CREATE TABLE `shujucaiji`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `tupian` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '图片',
  `shebeiweizhi` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备位置',
  `dianya` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电压',
  `dianliu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电流',
  `gonglv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '功率',
  `pinlv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '频率',
  `jienengjianpai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节能减排',
  `dianlixiaohao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力消耗',
  `caijileixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '采集类型',
  `yunxingzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '运行状态',
  `wendu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '温度',
  `shidu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '湿度',
  `caijishijian` datetime NULL DEFAULT NULL COMMENT '采集时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 57 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '数据采集' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shujucaiji
-- ----------------------------
INSERT INTO `shujucaiji` VALUES (51, '2024-01-30 14:27:09', '设备名称1', 'file/shujucaijiTupian1.jpg,file/shujucaijiTupian2.jpg,file/shujucaijiTupian3.jpg', '设备位置1', '电压1', '电流1', '功率1', '频率1', '节能减排1', '电力消耗1', '智能采集', '运行状态1', '温度1', '湿度1', '2024-01-30 14:27:09');
INSERT INTO `shujucaiji` VALUES (52, '2024-01-30 14:27:09', '设备名称2', 'file/shujucaijiTupian2.jpg,file/shujucaijiTupian3.jpg,file/shujucaijiTupian4.jpg', '设备位置2', '电压2', '电流2', '功率2', '频率2', '节能减排2', '电力消耗2', '智能采集', '运行状态2', '温度2', '湿度2', '2024-01-30 14:27:09');
INSERT INTO `shujucaiji` VALUES (53, '2024-01-30 14:27:09', '设备名称3', 'file/shujucaijiTupian3.jpg,file/shujucaijiTupian4.jpg,file/shujucaijiTupian5.jpg', '设备位置3', '电压3', '电流3', '功率3', '频率3', '节能减排3', '电力消耗3', '智能采集', '运行状态3', '温度3', '湿度3', '2024-01-30 14:27:09');
INSERT INTO `shujucaiji` VALUES (54, '2024-01-30 14:27:09', '设备名称4', 'file/shujucaijiTupian4.jpg,file/shujucaijiTupian5.jpg,file/shujucaijiTupian6.jpg', '设备位置4', '电压4', '电流4', '功率4', '频率4', '节能减排4', '电力消耗4', '智能采集', '运行状态4', '温度4', '湿度4', '2024-01-30 14:27:09');
INSERT INTO `shujucaiji` VALUES (55, '2024-01-30 14:27:09', '设备名称5', 'file/shujucaijiTupian5.jpg,file/shujucaijiTupian6.jpg,file/shujucaijiTupian7.jpg', '设备位置5', '电压5', '电流5', '功率5', '频率5', '节能减排5', '电力消耗5', '智能采集', '运行状态5', '温度5', '湿度5', '2024-01-30 14:27:09');
INSERT INTO `shujucaiji` VALUES (56, '2024-01-30 14:27:09', '设备名称6', 'file/shujucaijiTupian6.jpg,file/shujucaijiTupian7.jpg,file/shujucaijiTupian8.jpg', '设备位置6', '电压6', '电流6', '功率6', '频率6', '节能减排6', '电力消耗6', '智能采集', '运行状态6', '温度6', '湿度6', '2024-01-30 14:27:09');

-- ----------------------------
-- Table structure for shujujiance
-- ----------------------------
DROP TABLE IF EXISTS `shujujiance`;
CREATE TABLE `shujujiance`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `tupian` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '图片',
  `shebeiweizhi` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备位置',
  `dianya` double NULL DEFAULT NULL COMMENT '电压',
  `dianliu` double NULL DEFAULT NULL COMMENT '电流',
  `gonglv` double NULL DEFAULT NULL COMMENT '功率',
  `pinlv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '频率',
  `jienengjianpai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节能减排',
  `dianlixiaohao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电力消耗',
  `caijileixing` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '采集类型',
  `wendu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '温度',
  `shidu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '湿度',
  `jiankongshijian` datetime NULL DEFAULT NULL COMMENT '监控时间',
  `zhenduanzhuangtai` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '诊断状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1747963163354 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '数据监测' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shujujiance
-- ----------------------------
INSERT INTO `shujujiance` VALUES (61, '2024-01-30 14:27:09', '设备名称1', 'file/shujujianceTupian1.jpg,file/shujujianceTupian2.jpg,file/shujujianceTupian3.jpg', '设备位置1', 1, 1, 1, '频率1', '节能减排1', '电力消耗1', '智能采集', '温度1', '湿度1', '2024-01-30 14:27:09', '已诊断');
INSERT INTO `shujujiance` VALUES (62, '2024-01-30 14:27:09', '设备名称2', 'file/shujujianceTupian2.jpg,file/shujujianceTupian3.jpg,file/shujujianceTupian4.jpg', '设备位置2', 2, 2, 2, '频率2', '节能减排2', '电力消耗2', '智能采集', '温度2', '湿度2', '2024-01-30 14:27:09', '已诊断');
INSERT INTO `shujujiance` VALUES (63, '2024-01-30 14:27:09', '设备名称3', 'file/shujujianceTupian3.jpg,file/shujujianceTupian4.jpg,file/shujujianceTupian5.jpg', '设备位置3', 3, 3, 3, '频率3', '节能减排3', '电力消耗3', '智能采集', '温度3', '湿度3', '2024-01-30 14:27:09', '已诊断');
INSERT INTO `shujujiance` VALUES (64, '2024-01-30 14:27:09', '设备名称4', 'file/shujujianceTupian4.jpg,file/shujujianceTupian5.jpg,file/shujujianceTupian6.jpg', '设备位置4', 4, 4, 4, '频率4', '节能减排4', '电力消耗4', '智能采集', '温度4', '湿度4', '2024-01-30 14:27:09', '已诊断');
INSERT INTO `shujujiance` VALUES (65, '2024-01-30 14:27:09', '设备名称5', 'file/shujujianceTupian5.jpg,file/shujujianceTupian6.jpg,file/shujujianceTupian7.jpg', '设备位置5', 5, 5, 5, '频率5', '节能减排5', '电力消耗5', '智能采集', '温度5', '湿度5', '2024-01-30 14:27:09', '已诊断');
INSERT INTO `shujujiance` VALUES (66, '2024-01-30 14:27:09', '设备名称6', 'file/shujujianceTupian6.jpg,file/shujujianceTupian7.jpg,file/shujujianceTupian8.jpg', '设备位置6', 6, 6, 6, '频率6', '节能减排6', '电力消耗6', '智能采集', '温度6', '湿度6', '2024-01-30 14:27:09', '已诊断');
INSERT INTO `shujujiance` VALUES (1747963163353, '2025-05-23 09:19:23', '123', 'file/1747963161021.png', '', NULL, NULL, NULL, '', '', '', '', '', '', '2025-05-23 09:19:16', '已诊断');

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint NOT NULL COMMENT '用户id',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `tablename` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色',
  `token` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'token表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of token
-- ----------------------------
INSERT INTO `token` VALUES (1, 1, 'admin', 'users', '管理员', 'fll5xpx9rp30cgm99k69hm4zkdjkuuc9', '2024-01-30 14:32:20', '2025-05-23 10:23:55');
INSERT INTO `token` VALUES (2, 31, '用户账号1', 'yonghu', '用户', 'i1wmi1sp2g60fcax76mmvwrx4km3q3oh', '2025-05-18 23:24:45', '2025-05-23 10:38:17');
INSERT INTO `token` VALUES (3, 33, '用户账号3', 'yonghu', '用户', '28yf7cpcr7ouj9st2qb0aq2t7qleiq6b', '2025-05-21 09:32:47', '2025-05-23 10:55:51');
INSERT INTO `token` VALUES (4, 41, '人员账号1', 'yunweirenyuan', '运维人员', '8xhnkl6s6r45c0m11rol20lvkfouqwlx', '2025-05-21 09:45:45', '2025-05-23 11:05:16');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `role` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, '2024-01-30 14:27:09', 'admin', 'admin', '管理员');

-- ----------------------------
-- Table structure for yongdiangoumai
-- ----------------------------
DROP TABLE IF EXISTS `yongdiangoumai`;
CREATE TABLE `yongdiangoumai`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `dianwangbianhao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '电网编号',
  `dianwangmingcheng` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电网名称',
  `shurugonglv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '输入功率',
  `shuchugonglv` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '输出功率',
  `dianliangjiage` double NULL DEFAULT NULL COMMENT '多少元/度',
  `dianliangshuliang` int NULL DEFAULT NULL COMMENT '电量数量',
  `zongjia` double NULL DEFAULT NULL COMMENT '总价',
  `goumaishijian` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '购买时间',
  `yonghuzhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户姓名',
  `sfsh` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '回复内容',
  `ispay` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否支付',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1747965584689 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用电购买' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yongdiangoumai
-- ----------------------------
INSERT INTO `yongdiangoumai` VALUES (112, '2024-01-30 14:27:09', '2222222222', '电网名称2', '输入功率2', '输出功率2', 2, 2, 2, '购买时间2', '用户账号2', '用户姓名2', '是', '', '未支付');
INSERT INTO `yongdiangoumai` VALUES (113, '2024-01-30 14:27:09', '3333333333', '电网名称3', '输入功率3', '输出功率3', 3, 3, 3, '购买时间3', '用户账号3', '用户姓名3', '是', '', '未支付');
INSERT INTO `yongdiangoumai` VALUES (114, '2024-01-30 14:27:09', '4444444444', '电网名称4', '输入功率4', '输出功率4', 4, 4, 4, '购买时间4', '用户账号4', '用户姓名4', '是', '', '未支付');
INSERT INTO `yongdiangoumai` VALUES (115, '2024-01-30 14:27:09', '5555555555', '电网名称5', '输入功率5', '输出功率5', 5, 5, 5, '购买时间5', '用户账号5', '用户姓名5', '是', '', '未支付');
INSERT INTO `yongdiangoumai` VALUES (116, '2024-01-30 14:27:09', '6666666666', '电网名称6', '输入功率6', '输出功率6', 6, 6, 6, '购买时间6', '用户账号6', '用户姓名6', '是', '', '未支付');
INSERT INTO `yongdiangoumai` VALUES (1747964851346, '2025-05-23 09:47:30', '1111111111', '电网名称1', '1', '1', 1, 15, 15, NULL, '用户账号1', '用户姓名1', '否', '123', '已支付');
INSERT INTO `yongdiangoumai` VALUES (1747965584688, '2025-05-23 09:59:43', '1111111111', '电网名称1', '1', '1', 1, 50, 50, NULL, '用户账号1', '用户姓名1', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for yongdiantongji
-- ----------------------------
DROP TABLE IF EXISTS `yongdiantongji`;
CREATE TABLE `yongdiantongji`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `riqi` datetime NULL DEFAULT NULL COMMENT '日期',
  `fenquyongdianliang` double NULL DEFAULT NULL COMMENT '分区用电量',
  `gongdiyongdianliang` double NULL DEFAULT NULL COMMENT '工地用电量',
  `shebeiyongdianliang` double NULL DEFAULT NULL COMMENT '设备用电量',
  `gaofengyongdianliang` double NULL DEFAULT NULL COMMENT '高峰用电量',
  `yongdianzongliang` double NULL DEFAULT NULL COMMENT '用电总量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1747791832854 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用电统计' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yongdiantongji
-- ----------------------------
INSERT INTO `yongdiantongji` VALUES (131, '2024-01-30 14:27:09', '2024-01-30 14:27:09', 1, 1, 1, 1, 1);
INSERT INTO `yongdiantongji` VALUES (132, '2024-01-30 14:27:09', '2024-01-25 14:27:09', 2, 2, 2, 2, 2);
INSERT INTO `yongdiantongji` VALUES (133, '2024-01-30 14:27:09', '2024-01-30 14:27:09', 3, 3, 3, 3, 3);
INSERT INTO `yongdiantongji` VALUES (134, '2024-01-30 14:27:09', '2024-01-30 14:27:09', 4, 4, 4, 4, 4);
INSERT INTO `yongdiantongji` VALUES (135, '2024-01-30 14:27:09', '2024-01-26 14:27:09', 5, 5, 5, 5, 5);
INSERT INTO `yongdiantongji` VALUES (136, '2024-01-30 14:27:09', '2024-01-30 14:27:09', 6, 6, 6, 6, 6);

-- ----------------------------
-- Table structure for yonghu
-- ----------------------------
DROP TABLE IF EXISTS `yonghu`;
CREATE TABLE `yonghu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户账号',
  `yonghumima` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户密码',
  `yonghuxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户姓名',
  `touxiang` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '头像',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `yonghuzhanghao`(`yonghuzhanghao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yonghu
-- ----------------------------
INSERT INTO `yonghu` VALUES (31, '2024-01-30 14:27:09', '用户账号1', '123456', '用户姓名1', 'file/yonghuTouxiang1.jpg', '男', '19819881111');
INSERT INTO `yonghu` VALUES (32, '2024-01-30 14:27:09', '用户账号2', '123456', '用户姓名2', 'file/yonghuTouxiang2.jpg', '男', '19819881112');
INSERT INTO `yonghu` VALUES (33, '2024-01-30 14:27:09', '用户账号3', '123456', '用户姓名3', 'file/yonghuTouxiang3.jpg', '男', '19819881113');
INSERT INTO `yonghu` VALUES (34, '2024-01-30 14:27:09', '用户账号4', '123456', '用户姓名4', 'file/yonghuTouxiang4.jpg', '男', '19819881114');
INSERT INTO `yonghu` VALUES (35, '2024-01-30 14:27:09', '用户账号5', '123456', '用户姓名5', 'file/yonghuTouxiang5.jpg', '男', '19819881115');
INSERT INTO `yonghu` VALUES (36, '2024-01-30 14:27:09', '用户账号6', '123456', '用户姓名6', 'file/yonghuTouxiang6.jpg', '男', '19819881116');

-- ----------------------------
-- Table structure for yunweirenyuan
-- ----------------------------
DROP TABLE IF EXISTS `yunweirenyuan`;
CREATE TABLE `yunweirenyuan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `renyuanzhanghao` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '人员账号',
  `mima` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `renyuanxingming` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '人员姓名',
  `touxiang` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '头像',
  `xingbie` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `renyuanzhanghao`(`renyuanzhanghao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '运维人员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yunweirenyuan
-- ----------------------------
INSERT INTO `yunweirenyuan` VALUES (41, '2024-01-30 14:27:09', '人员账号1', '123456', '人员姓名1', 'file/yunweirenyuanTouxiang1.jpg', '男', '19819881111');
INSERT INTO `yunweirenyuan` VALUES (42, '2024-01-30 14:27:09', '人员账号2', '123456', '人员姓名2', 'file/yunweirenyuanTouxiang2.jpg', '男', '19819881112');
INSERT INTO `yunweirenyuan` VALUES (43, '2024-01-30 14:27:09', '人员账号3', '123456', '人员姓名3', 'file/yunweirenyuanTouxiang3.jpg', '男', '19819881113');
INSERT INTO `yunweirenyuan` VALUES (44, '2024-01-30 14:27:09', '人员账号4', '123456', '人员姓名4', 'file/yunweirenyuanTouxiang4.jpg', '男', '19819881114');
INSERT INTO `yunweirenyuan` VALUES (45, '2024-01-30 14:27:09', '人员账号5', '123456', '人员姓名5', 'file/yunweirenyuanTouxiang5.jpg', '男', '19819881115');
INSERT INTO `yunweirenyuan` VALUES (46, '2024-01-30 14:27:09', '人员账号6', '123456', '人员姓名6', 'file/yunweirenyuanTouxiang6.jpg', '男', '19819881116');

SET FOREIGN_KEY_CHECKS = 1;
