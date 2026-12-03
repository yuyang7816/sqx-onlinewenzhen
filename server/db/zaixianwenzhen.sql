/*
 Navicat Premium Data Transfer

 Source Server         : 服务器
 Source Server Type    : MySQL
 Source Server Version : 50744
 Source Host           : 127.0.0.1:3306
 Source Schema         : zaixianwenzhen

 Target Server Type    : MySQL
 Target Server Version : 50744
 File Encoding         : 65001

 Date: 16/11/2026 15:36:50
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for address
-- ----------------------------
DROP TABLE IF EXISTS `address`;
CREATE TABLE `address`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '地址id',
  `consignee` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '收货人',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '详细地址',
  `mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '电话',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `is_default` int(11) NULL DEFAULT NULL COMMENT '是否默认地址',
  `provinces` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '省市区',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 136 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '地址' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of address
-- ----------------------------

-- ----------------------------
-- Table structure for administrative_division
-- ----------------------------
DROP TABLE IF EXISTS `administrative_division`;
CREATE TABLE `administrative_division`  (
  `id` bigint(20) NOT NULL COMMENT 'id',
  `code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '行政区划代码',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `level` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '等级 city：城市 province：省',
  `initials` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称首字母',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '国内行政区划' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of administrative_division
-- ----------------------------
INSERT INTO `administrative_division` VALUES (1, '110000', '北京市', 'province', 'B');
INSERT INTO `administrative_division` VALUES (2, '120000', '天津市', 'province', 'T');
INSERT INTO `administrative_division` VALUES (3, '130000', '河北省', 'province', 'H');
INSERT INTO `administrative_division` VALUES (4, '140000', '山西省', 'province', 'S');
INSERT INTO `administrative_division` VALUES (5, '150000', '内蒙古自治区', 'province', 'N');
INSERT INTO `administrative_division` VALUES (6, '210000', '辽宁省', 'province', 'L');
INSERT INTO `administrative_division` VALUES (7, '220000', '吉林省', 'province', 'J');
INSERT INTO `administrative_division` VALUES (8, '230000', '黑龙江省', 'province', 'H');
INSERT INTO `administrative_division` VALUES (9, '310000', '上海市', 'province', 'S');
INSERT INTO `administrative_division` VALUES (10, '320000', '江苏省', 'province', 'J');
INSERT INTO `administrative_division` VALUES (11, '330000', '浙江省', 'province', 'Z');
INSERT INTO `administrative_division` VALUES (12, '340000', '安徽省', 'province', 'A');
INSERT INTO `administrative_division` VALUES (13, '350000', '福建省', 'province', 'F');
INSERT INTO `administrative_division` VALUES (14, '360000', '江西省', 'province', 'J');
INSERT INTO `administrative_division` VALUES (15, '370000', '山东省', 'province', 'S');
INSERT INTO `administrative_division` VALUES (16, '410000', '河南省', 'province', 'H');
INSERT INTO `administrative_division` VALUES (17, '420000', '湖北省', 'province', 'H');
INSERT INTO `administrative_division` VALUES (18, '430000', '湖南省', 'province', 'H');
INSERT INTO `administrative_division` VALUES (19, '440000', '广东省', 'province', 'G');
INSERT INTO `administrative_division` VALUES (20, '450000', '广西壮族自治区', 'province', 'G');
INSERT INTO `administrative_division` VALUES (21, '460000', '海南省', 'province', 'H');
INSERT INTO `administrative_division` VALUES (22, '500000', '重庆市', 'province', 'C');
INSERT INTO `administrative_division` VALUES (23, '510000', '四川省', 'province', 'S');
INSERT INTO `administrative_division` VALUES (24, '520000', '贵州省', 'province', 'G');
INSERT INTO `administrative_division` VALUES (25, '530000', '云南省', 'province', 'Y');
INSERT INTO `administrative_division` VALUES (26, '540000', '西藏自治区', 'province', 'X');
INSERT INTO `administrative_division` VALUES (27, '610000', '陕西省', 'province', 'S');
INSERT INTO `administrative_division` VALUES (28, '620000', '甘肃省', 'province', 'G');
INSERT INTO `administrative_division` VALUES (29, '630000', '青海省', 'province', 'Q');
INSERT INTO `administrative_division` VALUES (30, '640000', '宁夏回族自治区', 'province', 'N');
INSERT INTO `administrative_division` VALUES (31, '650000', '新疆维吾尔自治区', 'province', 'X');
INSERT INTO `administrative_division` VALUES (32, '710000', '台湾省', 'province', 'T');
INSERT INTO `administrative_division` VALUES (33, '810000', '香港特别行政区', 'province', 'X');
INSERT INTO `administrative_division` VALUES (34, '820000', '澳门特别行政区', 'province', 'A');
INSERT INTO `administrative_division` VALUES (35, '110100', '北京市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (36, '120100', '天津市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (37, '130100', '石家庄市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (38, '130200', '唐山市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (39, '130300', '秦皇岛市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (40, '130400', '邯郸市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (41, '130500', '邢台市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (42, '130600', '保定市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (43, '130700', '张家口市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (44, '130800', '承德市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (45, '130900', '沧州市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (46, '131000', '廊坊市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (47, '131100', '衡水市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (48, '140100', '太原市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (49, '140200', '大同市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (50, '140300', '阳泉市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (51, '140400', '长治市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (52, '140500', '晋城市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (53, '140600', '朔州市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (54, '140700', '晋中市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (55, '140800', '运城市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (56, '140900', '忻州市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (57, '141000', '临汾市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (58, '141100', '吕梁市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (59, '150100', '呼和浩特市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (60, '150200', '包头市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (61, '150300', '乌海市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (62, '150400', '赤峰市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (63, '150500', '通辽市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (64, '150600', '鄂尔多斯市', 'city', 'E');
INSERT INTO `administrative_division` VALUES (65, '150700', '呼伦贝尔市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (66, '150800', '巴彦淖尔市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (67, '150900', '乌兰察布市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (68, '152200', '兴安盟', 'city', 'X');
INSERT INTO `administrative_division` VALUES (69, '152500', '锡林郭勒盟', 'city', 'X');
INSERT INTO `administrative_division` VALUES (70, '152900', '阿拉善盟', 'city', 'A');
INSERT INTO `administrative_division` VALUES (71, '210100', '沈阳市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (72, '210200', '大连市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (73, '210300', '鞍山市', 'city', 'A');
INSERT INTO `administrative_division` VALUES (74, '210400', '抚顺市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (75, '210500', '本溪市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (76, '210600', '丹东市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (77, '210700', '锦州市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (78, '210800', '营口市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (79, '210900', '阜新市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (80, '211000', '辽阳市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (81, '211100', '盘锦市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (82, '211200', '铁岭市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (83, '211300', '朝阳市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (84, '211400', '葫芦岛市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (85, '220100', '长春市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (86, '220200', '吉林市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (87, '220300', '四平市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (88, '220400', '辽源市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (89, '220500', '通化市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (90, '220600', '白山市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (91, '220700', '松原市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (92, '220800', '白城市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (93, '222400', '延边朝鲜族自治州', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (94, '230100', '哈尔滨市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (95, '230200', '齐齐哈尔市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (96, '230300', '鸡西市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (97, '230400', '鹤岗市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (98, '230500', '双鸭山市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (99, '230600', '大庆市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (100, '230700', '伊春市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (101, '230800', '佳木斯市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (102, '230900', '七台河市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (103, '231000', '牡丹江市', 'city', 'M');
INSERT INTO `administrative_division` VALUES (104, '231100', '黑河市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (105, '231200', '绥化市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (106, '232700', '大兴安岭地区', 'city', 'D');
INSERT INTO `administrative_division` VALUES (107, '310100', '上海市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (108, '320100', '南京市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (109, '320200', '无锡市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (110, '320300', '徐州市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (111, '320400', '常州市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (112, '320500', '苏州市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (113, '320600', '南通市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (114, '320700', '连云港市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (115, '320800', '淮安市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (116, '320900', '盐城市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (117, '321000', '扬州市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (118, '321100', '镇江市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (119, '321200', '泰州市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (120, '321300', '宿迁市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (121, '330100', '杭州市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (122, '330200', '宁波市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (123, '330300', '温州市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (124, '330400', '嘉兴市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (125, '330500', '湖州市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (126, '330600', '绍兴市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (127, '330700', '金华市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (128, '330800', '衢州市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (129, '330900', '舟山市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (130, '331000', '台州市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (131, '331100', '丽水市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (132, '340100', '合肥市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (133, '340200', '芜湖市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (134, '340300', '蚌埠市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (135, '340400', '淮南市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (136, '340500', '马鞍山市', 'city', 'M');
INSERT INTO `administrative_division` VALUES (137, '340600', '淮北市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (138, '340700', '铜陵市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (139, '340800', '安庆市', 'city', 'A');
INSERT INTO `administrative_division` VALUES (140, '341000', '黄山市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (141, '341100', '滁州市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (142, '341200', '阜阳市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (143, '341300', '宿州市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (144, '341500', '六安市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (145, '341600', '亳州市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (146, '341700', '池州市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (147, '341800', '宣城市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (148, '350100', '福州市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (149, '350200', '厦门市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (150, '350300', '莆田市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (151, '350400', '三明市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (152, '350500', '泉州市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (153, '350600', '漳州市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (154, '350700', '南平市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (155, '350800', '龙岩市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (156, '350900', '宁德市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (157, '360100', '南昌市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (158, '360200', '景德镇市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (159, '360300', '萍乡市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (160, '360400', '九江市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (161, '360500', '新余市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (162, '360600', '鹰潭市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (163, '360700', '赣州市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (164, '360800', '吉安市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (165, '360900', '宜春市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (166, '361000', '抚州市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (167, '361100', '上饶市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (168, '370100', '济南市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (169, '370200', '青岛市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (170, '370300', '淄博市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (171, '370400', '枣庄市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (172, '370500', '东营市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (173, '370600', '烟台市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (174, '370700', '潍坊市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (175, '370800', '济宁市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (176, '370900', '泰安市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (177, '371000', '威海市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (178, '371100', '日照市', 'city', 'R');
INSERT INTO `administrative_division` VALUES (179, '371300', '临沂市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (180, '371400', '德州市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (181, '371500', '聊城市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (182, '371600', '滨州市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (183, '371700', '菏泽市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (184, '410100', '郑州市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (185, '410200', '开封市', 'city', 'K');
INSERT INTO `administrative_division` VALUES (186, '410300', '洛阳市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (187, '410400', '平顶山市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (188, '410500', '安阳市', 'city', 'A');
INSERT INTO `administrative_division` VALUES (189, '410600', '鹤壁市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (190, '410700', '新乡市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (191, '410800', '焦作市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (192, '410900', '濮阳市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (193, '411000', '许昌市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (194, '411100', '漯河市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (195, '411200', '三门峡市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (196, '411300', '南阳市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (197, '411400', '商丘市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (198, '411500', '信阳市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (199, '411600', '周口市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (200, '411700', '驻马店市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (202, '420100', '武汉市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (203, '420200', '黄石市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (204, '420300', '十堰市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (205, '420500', '宜昌市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (206, '420600', '襄阳市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (207, '420700', '鄂州市', 'city', 'E');
INSERT INTO `administrative_division` VALUES (208, '420800', '荆门市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (209, '420900', '孝感市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (210, '421000', '荆州市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (211, '421100', '黄冈市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (212, '421200', '咸宁市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (213, '421300', '随州市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (214, '422800', '恩施土家族苗族自治州', 'city', 'E');
INSERT INTO `administrative_division` VALUES (216, '430100', '长沙市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (217, '430200', '株洲市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (218, '430300', '湘潭市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (219, '430400', '衡阳市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (220, '430500', '邵阳市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (221, '430600', '岳阳市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (222, '430700', '常德市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (223, '430800', '张家界市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (224, '430900', '益阳市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (225, '431000', '郴州市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (226, '431100', '永州市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (227, '431200', '怀化市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (228, '431300', '娄底市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (229, '433100', '湘西土家族苗族自治州', 'city', 'X');
INSERT INTO `administrative_division` VALUES (230, '440100', '广州市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (231, '440200', '韶关市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (232, '440300', '深圳市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (233, '440400', '珠海市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (234, '440500', '汕头市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (235, '440600', '佛山市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (236, '440700', '江门市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (237, '440800', '湛江市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (238, '440900', '茂名市', 'city', 'M');
INSERT INTO `administrative_division` VALUES (239, '441200', '肇庆市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (240, '441300', '惠州市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (241, '441400', '梅州市', 'city', 'M');
INSERT INTO `administrative_division` VALUES (242, '441500', '汕尾市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (243, '441600', '河源市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (244, '441700', '阳江市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (245, '441800', '清远市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (246, '441900', '东莞市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (247, '442000', '中山市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (248, '445100', '潮州市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (249, '445200', '揭阳市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (250, '445300', '云浮市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (251, '450100', '南宁市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (252, '450200', '柳州市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (253, '450300', '桂林市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (254, '450400', '梧州市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (255, '450500', '北海市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (256, '450600', '防城港市', 'city', 'F');
INSERT INTO `administrative_division` VALUES (257, '450700', '钦州市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (258, '450800', '贵港市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (259, '450900', '玉林市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (260, '451000', '百色市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (261, '451100', '贺州市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (262, '451200', '河池市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (263, '451300', '来宾市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (264, '451400', '崇左市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (265, '460100', '海口市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (266, '460200', '三亚市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (267, '460300', '三沙市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (268, '460400', '儋州市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (270, '500100', '重庆市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (271, '510100', '成都市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (272, '510300', '自贡市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (273, '510400', '攀枝花市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (274, '510500', '泸州市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (275, '510600', '德阳市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (276, '510700', '绵阳市', 'city', 'M');
INSERT INTO `administrative_division` VALUES (277, '510800', '广元市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (278, '510900', '遂宁市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (279, '511000', '内江市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (280, '511100', '乐山市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (281, '511300', '南充市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (282, '511400', '眉山市', 'city', 'M');
INSERT INTO `administrative_division` VALUES (283, '511500', '宜宾市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (284, '511600', '广安市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (285, '511700', '达州市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (286, '511800', '雅安市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (287, '511900', '巴中市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (288, '512000', '资阳市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (289, '513200', '阿坝藏族羌族自治州', 'city', 'A');
INSERT INTO `administrative_division` VALUES (290, '513300', '甘孜藏族自治州', 'city', 'G');
INSERT INTO `administrative_division` VALUES (291, '513400', '凉山彝族自治州', 'city', 'L');
INSERT INTO `administrative_division` VALUES (292, '520100', '贵阳市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (293, '520200', '六盘水市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (294, '520300', '遵义市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (295, '520400', '安顺市', 'city', 'A');
INSERT INTO `administrative_division` VALUES (296, '520500', '毕节市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (297, '520600', '铜仁市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (298, '522300', '黔西南布依族苗族自治州', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (299, '522600', '黔东南苗族侗族自治州', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (300, '522700', '黔南布依族苗族自治州', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (301, '520100', '贵阳市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (302, '520200', '六盘水市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (303, '520300', '遵义市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (304, '520400', '安顺市', 'city', 'A');
INSERT INTO `administrative_division` VALUES (305, '520500', '毕节市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (306, '520600', '铜仁市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (307, '522300', '黔西南布依族苗族自治州', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (308, '522600', '黔东南苗族侗族自治州', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (309, '522700', '黔南布依族苗族自治州', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (310, '530100', '昆明市', 'city', 'K');
INSERT INTO `administrative_division` VALUES (311, '530300', '曲靖市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (312, '530400', '玉溪市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (313, '530500', '保山市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (314, '530600', '昭通市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (315, '530700', '丽江市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (316, '530800', '普洱市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (317, '530900', '临沧市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (318, '532300', '楚雄彝族自治州', 'city', 'C');
INSERT INTO `administrative_division` VALUES (319, '532500', '红河哈尼族彝族自治州', 'city', 'H');
INSERT INTO `administrative_division` VALUES (320, '532600', '文山壮族苗族自治州', 'city', 'W');
INSERT INTO `administrative_division` VALUES (321, '532800', '西双版纳傣族自治州', 'city', 'X');
INSERT INTO `administrative_division` VALUES (322, '532900', '大理白族自治州', 'city', 'D');
INSERT INTO `administrative_division` VALUES (323, '533100', '德宏傣族景颇族自治州', 'city', 'D');
INSERT INTO `administrative_division` VALUES (324, '533300', '怒江傈僳族自治州', 'city', 'N');
INSERT INTO `administrative_division` VALUES (325, '533400', '迪庆藏族自治州', 'city', 'D');
INSERT INTO `administrative_division` VALUES (326, '540100', '拉萨市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (327, '540200', '日喀则市', 'city', 'R');
INSERT INTO `administrative_division` VALUES (328, '540300', '昌都市', 'city', 'C');
INSERT INTO `administrative_division` VALUES (329, '540400', '林芝市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (330, '540500', '山南市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (331, '540600', '那曲市', 'city', 'N');
INSERT INTO `administrative_division` VALUES (332, '542500', '阿里地区', 'city', 'A');
INSERT INTO `administrative_division` VALUES (333, '610100', '西安市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (334, '610200', '铜川市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (335, '610300', '宝鸡市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (336, '610400', '咸阳市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (337, '610500', '渭南市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (338, '610600', '延安市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (339, '610700', '汉中市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (340, '610800', '榆林市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (341, '610900', '安康市', 'city', 'A');
INSERT INTO `administrative_division` VALUES (342, '611000', '商洛市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (343, '620100', '兰州市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (344, '620200', '嘉峪关市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (345, '620300', '金昌市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (346, '620400', '白银市', 'city', 'B');
INSERT INTO `administrative_division` VALUES (347, '620500', '天水市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (348, '620600', '武威市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (349, '620700', '张掖市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (350, '620800', '平凉市', 'city', 'P');
INSERT INTO `administrative_division` VALUES (351, '620900', '酒泉市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (352, '621000', '庆阳市', 'city', 'Q');
INSERT INTO `administrative_division` VALUES (353, '621100', '定西市', 'city', 'D');
INSERT INTO `administrative_division` VALUES (354, '621200', '陇南市', 'city', 'L');
INSERT INTO `administrative_division` VALUES (355, '622900', '临夏回族自治州', 'city', 'L');
INSERT INTO `administrative_division` VALUES (356, '623000', '甘南藏族自治州', 'city', 'G');
INSERT INTO `administrative_division` VALUES (357, '630100', '西宁市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (358, '630200', '海东市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (359, '632200', '海北藏族自治州', 'city', 'H');
INSERT INTO `administrative_division` VALUES (360, '632300', '黄南藏族自治州', 'city', 'H');
INSERT INTO `administrative_division` VALUES (361, '632500', '海南藏族自治州', 'city', 'H');
INSERT INTO `administrative_division` VALUES (362, '632600', '果洛藏族自治州', 'city', 'G');
INSERT INTO `administrative_division` VALUES (363, '632700', '玉树藏族自治州', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (364, '632800', '海西蒙古族藏族自治州', 'city', 'H');
INSERT INTO `administrative_division` VALUES (365, '640100', '银川市', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (366, '640200', '石嘴山市', 'city', 'S');
INSERT INTO `administrative_division` VALUES (367, '640300', '吴忠市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (368, '640400', '固原市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (369, '640500', '中卫市', 'city', 'Z');
INSERT INTO `administrative_division` VALUES (370, '650100', '乌鲁木齐市', 'city', 'W');
INSERT INTO `administrative_division` VALUES (371, '650200', '克拉玛依市', 'city', 'K');
INSERT INTO `administrative_division` VALUES (372, '650400', '吐鲁番市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (373, '650500', '哈密市', 'city', 'H');
INSERT INTO `administrative_division` VALUES (374, '652300', '昌吉回族自治州', 'city', 'C');
INSERT INTO `administrative_division` VALUES (375, '652700', '博尔塔拉蒙古自治州', 'city', 'B');
INSERT INTO `administrative_division` VALUES (376, '652800', '巴音郭楞蒙古自治州', 'city', 'B');
INSERT INTO `administrative_division` VALUES (377, '652900', '阿克苏地区', 'city', 'A');
INSERT INTO `administrative_division` VALUES (378, '653000', '克孜勒苏柯尔克孜自治州', 'city', 'K');
INSERT INTO `administrative_division` VALUES (379, '653100', '喀什地区', 'city', 'K');
INSERT INTO `administrative_division` VALUES (380, '653200', '和田地区', 'city', 'H');
INSERT INTO `administrative_division` VALUES (381, '654000', '伊犁哈萨克自治州', 'city', 'Y');
INSERT INTO `administrative_division` VALUES (382, '654200', '塔城地区', 'city', 'T');
INSERT INTO `administrative_division` VALUES (383, '654300', '阿勒泰地区', 'city', 'A');
INSERT INTO `administrative_division` VALUES (385, '710100', '台北市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (386, '710200', '高雄市', 'city', 'G');
INSERT INTO `administrative_division` VALUES (387, '710300', '基隆市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (388, '710400', '台中市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (389, '710500', '台南市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (390, '710600', '新竹市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (391, '710700', '嘉义市', 'city', 'J');
INSERT INTO `administrative_division` VALUES (392, '710800', '新北市', 'city', 'X');
INSERT INTO `administrative_division` VALUES (393, '710900', '桃园市', 'city', 'T');
INSERT INTO `administrative_division` VALUES (407, '810100', '香港岛', 'city', 'X');
INSERT INTO `administrative_division` VALUES (408, '810200', '九龙', 'city', 'J');
INSERT INTO `administrative_division` VALUES (409, '810300', '新界', 'city', 'X');
INSERT INTO `administrative_division` VALUES (410, '820100', '澳门半岛', 'city', 'A');
INSERT INTO `administrative_division` VALUES (411, '820200', '离岛', 'city', 'L');

-- ----------------------------
-- Table structure for adverti
-- ----------------------------
DROP TABLE IF EXISTS `adverti`;
CREATE TABLE `adverti`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '广告id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `img_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片路径',
  `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '页面路由',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '广告' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of adverti
-- ----------------------------
INSERT INTO `adverti` VALUES (1, '2023-10-25 13:32:46', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/25/27c0c47503d0b557138ec79888683d19.png', '/pages/index/mian');

-- ----------------------------
-- Table structure for app
-- ----------------------------
DROP TABLE IF EXISTS `app`;
CREATE TABLE `app`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `android_wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `create_at` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `des` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `ios_version` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `ios_wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `method` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `version` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = big5 COLLATE = big5_chinese_ci COMMENT = 'app' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of app
-- ----------------------------
INSERT INTO `app` VALUES (5, 'https://www.pgyer.com/hb2v', '2020-07-20 18:35:00', '升级', NULL, '', 'false', '1.0', 'https://www.pgyer.com/hb2v');

-- ----------------------------
-- Table structure for apply
-- ----------------------------
DROP TABLE IF EXISTS `apply`;
CREATE TABLE `apply`  (
  `apply_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '申请id',
  `apply_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `apply_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电话',
  `apply_age` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '年龄',
  `apply_content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `classify` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类 1推广员 2代理商',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1待审核 2通过 3拒绝',
  `audit_content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核内容',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`apply_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 41 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '申请' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of apply
-- ----------------------------

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'bannerid',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片地址',
  `state` int(2) NULL DEFAULT NULL COMMENT '状态1正常2隐藏',
  `classify` int(2) NULL DEFAULT NULL COMMENT '分类1banner图2金刚区分类',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '跳转地址 ',
  `sort` int(4) NULL DEFAULT NULL COMMENT '顺序',
  `describes` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 39 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '首页装修' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (11, '2023-03-31 14:01:23', '诊前咨询', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/78b0d164a34804801989994ce4a80156.png', 1, 2, '联系客服', NULL, '诊前咨询');
INSERT INTO `banner` VALUES (12, '2022-12-08 20:49:43', '诊前约号', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/70a75d1249cc773a41a3d129a59801da.png', 1, 2, '/pages/index/game/orderDet?serviceId=6&serviceType=3', NULL, '诊前约号');
INSERT INTO `banner` VALUES (13, '2022-12-08 20:49:43', '代办问诊', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/d0fa2eb7631784acb9966a4a2681acff.png', 1, 2, '/pages/index/game/orderDet?serviceId=9&serviceType=4', NULL, '代办问诊');
INSERT INTO `banner` VALUES (14, '2022-12-08 20:49:43', '代办买药', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/c4297b9eafd44d8ffc09ddc2d97394ac.png', 1, 2, '/pages/index/game/orderDet?serviceId=10&serviceType=7', NULL, '代办买药');
INSERT INTO `banner` VALUES (15, '2022-12-08 20:49:43', '送取结果', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/ed624d37c91ecdb852cdb2e31b2e40f9.png', 1, 2, '/pages/index/game/orderDet?serviceId=7&serviceType=5', NULL, '送取结果');
INSERT INTO `banner` VALUES (27, '2023-03-31 14:01:23', '轮播', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/a7db3623207eddac936f85d2082e4254.png', 1, 1, '客服', NULL, '轮播');
INSERT INTO `banner` VALUES (28, '2022-08-22 15:16:08', '申领指南', 'http://tctg.xianmaxiong.com/file/uploadPath/2022/11/08/edd237c4466a413eed103cbd085b68f8.png', 1, 6, '/pages/index/game/gameList?gameId=2&name=不知道', NULL, '申领指南');
INSERT INTO `banner` VALUES (30, '2022-12-02 19:31:28', '邀请背景图', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/12d400db7baedc7e7508740942cbc03a.png', 1, 5, 'https://xichewap.xianmxkj.com', NULL, '邀请背景图');
INSERT INTO `banner` VALUES (31, '2022-12-02 20:12:36', '专业陪诊服务', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/ec8f5d518fcff52dde1fb65f64a1403b.png', 1, 7, '/pages/index/game/gameList?gameId=2&name=不知道', NULL, '专业陪诊服务');
INSERT INTO `banner` VALUES (34, '2022-12-02 20:13:37', '院内陪护', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/66ac671912e4afaef187a2088bcfc5f4.png', 1, 8, NULL, NULL, '院内陪护');
INSERT INTO `banner` VALUES (35, '2022-12-02 20:13:58', '优享陪诊', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/c9972046aff3dda2f6120851e9f3d29f.png', 1, 9, NULL, NULL, '优享陪诊');
INSERT INTO `banner` VALUES (36, '2023-05-25 17:17:49', '活动入口图片', 'https://peizhenv6.xianmaxiong.com/file/uploadPath/2023/05/25/c69ae3db161cd6eb418679da045f2f21.jpg', 1, 10, '/pages/my/invitationUser', NULL, '活动入口图片');
INSERT INTO `banner` VALUES (37, '2023-06-06 10:02:41', '轮播图', 'https://peizhenv6.xianmaxiong.com/file/uploadPath/2023/06/05/6fd25905ec66587c7f39cbe44f97c9f8.png', 1, 11, '/pages/order/order', NULL, '轮播图·······');
INSERT INTO `banner` VALUES (38, '2023-06-06 16:37:48', 'ee', 'https://peizhenv6.xianmaxiong.com/file/uploadPath/2023/06/06/8d31054bb2bdb86883ec7a443ac86853.png', 1, 11, '/pages/order/order', NULL, '师傅端轮播图');

-- ----------------------------
-- Table structure for binding_phone
-- ----------------------------
DROP TABLE IF EXISTS `binding_phone`;
CREATE TABLE `binding_phone`  (
  `binding_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '绑定id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `user_phone` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户手机号',
  `rider_user_id` int(11) NULL DEFAULT NULL COMMENT '医生id',
  `rider_phone` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医生手机号',
  `indent_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `secret_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '虚拟隐私号码',
  `unbinding_time` datetime NULL DEFAULT NULL COMMENT '到期时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `subs_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '绑定关系id',
  `indent_id` int(11) NULL DEFAULT NULL COMMENT '订单id',
  PRIMARY KEY (`binding_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '号码绑定' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of binding_phone
-- ----------------------------

-- ----------------------------
-- Table structure for car
-- ----------------------------
DROP TABLE IF EXISTS `car`;
CREATE TABLE `car`  (
  `car_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '车辆id',
  `car_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车辆型号',
  `car_classify` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车辆类型',
  `car_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车辆号码',
  `car_color` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车辆颜色',
  `car_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车主名称',
  `car_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车主电话',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `car_logo` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '车辆logo',
  PRIMARY KEY (`car_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '车辆' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of car
-- ----------------------------

-- ----------------------------
-- Table structure for cash_out
-- ----------------------------
DROP TABLE IF EXISTS `cash_out`;
CREATE TABLE `cash_out`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '申请提现id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请时间',
  `is_out` int(2) NULL DEFAULT NULL COMMENT '是否转账',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '提现金额',
  `out_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '转账时间',
  `relation_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '会员编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `zhifubao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `zhifubao_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝姓名',
  `order_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `state` int(11) NULL DEFAULT NULL COMMENT '状态 0待转账 1成功 -1退款',
  `refund` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '拒绝理由',
  `classify` int(11) NULL DEFAULT NULL COMMENT '提现方式 1支付宝 2微信小程序  3微信公众号',
  `rate` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '利息',
  `wx_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信收款码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '提现' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cash_out
-- ----------------------------

-- ----------------------------
-- Table structure for chat_content
-- ----------------------------
DROP TABLE IF EXISTS `chat_content`;
CREATE TABLE `chat_content`  (
  `chat_content_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '聊天内容id',
  `chat_conversation_id` int(11) NULL DEFAULT NULL COMMENT '聊天会话id',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `message_type` int(11) NULL DEFAULT NULL COMMENT '类型 1文字 2图片 3语音',
  `width` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片宽度',
  `height` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片高度',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发送用户id',
  `status` int(11) NULL DEFAULT NULL COMMENT '0未读 1已读',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发送时间',
  `video_status` int(2) NULL DEFAULT NULL COMMENT '视频状态',
  `voice_length` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '语言时长',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '接收用户id',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 55 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天内容' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of chat_content
-- ----------------------------

-- ----------------------------
-- Table structure for chat_conversation
-- ----------------------------
DROP TABLE IF EXISTS `chat_conversation`;
CREATE TABLE `chat_conversation`  (
  `chat_conversation_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '聊天会话id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发送用户id',
  `focused_user_id` int(11) NULL DEFAULT NULL COMMENT '接受用户id',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态 1进行中 2已结束',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `is_wx_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `is_send_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`chat_conversation_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 79 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of chat_conversation
-- ----------------------------

-- ----------------------------
-- Table structure for chats
-- ----------------------------
DROP TABLE IF EXISTS `chats`;
CREATE TABLE `chats`  (
  `chat_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `user_count` int(20) NULL DEFAULT 0 COMMENT '用户未读条数',
  `user_count2` int(20) NULL DEFAULT 0 COMMENT '好友未读条数',
  `user_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户头像',
  `user_head2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '好友头像',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(20) NULL DEFAULT NULL COMMENT '好友id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `user_name2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '好友昵称',
  `store_count` int(11) NULL DEFAULT 0 COMMENT '后台未读条数',
  `store_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '后台头像',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '总后台id(总后台传0',
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商户昵称',
  PRIMARY KEY (`chat_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of chats
-- ----------------------------

-- ----------------------------
-- Table structure for chats_content
-- ----------------------------
DROP TABLE IF EXISTS `chats_content`;
CREATE TABLE `chats_content`  (
  `chat_content_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话内容id',
  `chat_id` bigint(20) NULL DEFAULT NULL COMMENT '会话Id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '聊天内容',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `send_type` bigint(20) NULL DEFAULT NULL COMMENT '消息来源（1用户消息 2好友消息）',
  `status` int(11) NULL DEFAULT 1 COMMENT '是否已读(1未读 2已读)',
  `type` int(1) NULL DEFAULT NULL COMMENT '类型（1文字 2图片 3链接）',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(20) NULL DEFAULT NULL COMMENT '好友id',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '后台id（总后台传0）',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话内容' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of chats_content
-- ----------------------------

-- ----------------------------
-- Table structure for common_info
-- ----------------------------
DROP TABLE IF EXISTS `common_info`;
CREATE TABLE `common_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '配置文件id',
  `create_at` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `max` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `min` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '配置文件名称',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型',
  `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '值',
  `condition_from` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '分类',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 817 CHARACTER SET = big5 COLLATE = big5_chinese_ci COMMENT = '系统配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of common_info
-- ----------------------------
INSERT INTO `common_info` VALUES (1, '2022-03-28 11:25:23', NULL, '客服二维码', 1, '', 'tupian');
INSERT INTO `common_info` VALUES (2, '2020-02-21 21:17:17', NULL, '公众号二维码', 2, '', 'tupian');
INSERT INTO `common_info` VALUES (6, '2023-05-08 18:33:03', NULL, '微信公众号APPID	', 5, '', 'weixin');
INSERT INTO `common_info` VALUES (7, '2021-03-15 21:16:30', NULL, '短信签名', 6, '', 'duanxin');
INSERT INTO `common_info` VALUES (16, '2023-05-08 18:33:11', NULL, '微信公众号秘钥	', 21, '', 'weixin');
INSERT INTO `common_info` VALUES (17, '2020-02-25 20:43:59', NULL, '公众号Token', 16, '', 'weixin');
INSERT INTO `common_info` VALUES (18, '2020-02-25 20:44:15', NULL, '公众号EncodingAESKey	', 17, '', 'weixin');
INSERT INTO `common_info` VALUES (20, '2023-05-19 18:50:26', NULL, '后台管理平台域名配置	', 20, '', 'xitong');
INSERT INTO `common_info` VALUES (21, '2023-05-19 18:50:40', NULL, 'h5服务域名配置	', 19, '', 'xitong');
INSERT INTO `common_info` VALUES (22, '2022-03-28 11:22:48', NULL, '短信服务商（1 腾讯云 2 阿里云 3短信宝）', 79, '', 'duanxin');
INSERT INTO `common_info` VALUES (23, '2023-04-13 11:33:18', NULL, '后台服务名称	', 12, '', 'xitong');
INSERT INTO `common_info` VALUES (27, '2020-03-09 20:46:10', NULL, '通用APP下载地址	', 25, '', 'xitong');
INSERT INTO `common_info` VALUES (33, '2021-03-15 21:19:27', NULL, '腾讯云短信clientId	', 31, '', 'duanxin');
INSERT INTO `common_info` VALUES (34, '2020-03-28 00:47:00', NULL, '腾讯云短信clientSecret	', 32, '', 'duanxins');
INSERT INTO `common_info` VALUES (47, '2022-08-17 13:15:42', NULL, '微信小程序APPID', 45, '', 'weixin');
INSERT INTO `common_info` VALUES (48, '2022-08-17 13:15:23', NULL, '微信小程序秘钥', 46, '', 'weixin');
INSERT INTO `common_info` VALUES (51, '2020-03-29 00:21:00', NULL, '分享安卓下载地址', 49, '', 'xitong');
INSERT INTO `common_info` VALUES (52, '2020-03-29 00:21:00', NULL, '分享苹果下载地址', 50, '', 'xitong');
INSERT INTO `common_info` VALUES (69, '2020-06-04 16:34:00', NULL, 'APP消息推送PushAppKey', 60, '', 'push');
INSERT INTO `common_info` VALUES (70, '2020-06-04 16:34:00', NULL, 'APP消息推送PushAppId', 61, '', 'push');
INSERT INTO `common_info` VALUES (71, '2020-06-04 16:34:00', NULL, 'APP消息推送PushMasterSecret', 62, '', 'push');
INSERT INTO `common_info` VALUES (72, '2020-06-04 16:34:00', NULL, '企业支付宝APPID', 63, '', 'zhifubao');
INSERT INTO `common_info` VALUES (73, '2020-06-04 16:34:00', NULL, '企业支付宝公钥', 64, '', 'zhifubaos');
INSERT INTO `common_info` VALUES (74, '2020-06-04 16:34:00', NULL, '企业支付宝商户秘钥', 65, '', 'zhifubao');
INSERT INTO `common_info` VALUES (77, '2021-03-15 21:22:30', NULL, '文件上传阿里云Endpoint', 68, '', 'oss');
INSERT INTO `common_info` VALUES (78, '2021-03-15 21:22:38', NULL, '文件上传阿里云账号accessKeyId', 69, '', 'oss');
INSERT INTO `common_info` VALUES (79, '2021-03-15 21:22:46', NULL, '文件上传阿里云账号accessKeySecret', 70, '', 'oss');
INSERT INTO `common_info` VALUES (80, '2021-03-15 21:22:53', NULL, '文件上传阿里云Bucket名称', 71, '', 'oss');
INSERT INTO `common_info` VALUES (81, '2021-03-15 21:23:00', NULL, '文件上传阿里云Bucket域名', 72, '', 'oss');
INSERT INTO `common_info` VALUES (83, '2020-07-27 15:17:00', NULL, '微信APPappId', 74, '', 'weixin');
INSERT INTO `common_info` VALUES (84, '2020-07-27 15:17:00', NULL, '微信商户key', 75, '', 'weixins');
INSERT INTO `common_info` VALUES (85, '2020-07-27 15:17:00', NULL, '微信商户号mchId', 76, '', 'weixin');
INSERT INTO `common_info` VALUES (96, '2020-07-27 15:17:00', NULL, '阿里云登陆或注册模板code（开启阿里云短信必须配置）', 80, '', 'duanxin');
INSERT INTO `common_info` VALUES (97, '2020-07-27 15:17:00', NULL, '阿里云找回密码模板code（开启阿里云短信必须配置）', 81, '', 'duanxin');
INSERT INTO `common_info` VALUES (98, '2020-07-27 15:17:00', NULL, '阿里云绑定手机号模板code（开启阿里云短信必须配置）', 82, '', 'duanxin');
INSERT INTO `common_info` VALUES (99, '2020-07-27 15:17:00', NULL, '阿里云短信accessKeyId', 83, '', 'duanxin');
INSERT INTO `common_info` VALUES (100, '2020-07-27 15:17:00', NULL, '阿里云短信accessSecret', 84, '', 'duanxin');
INSERT INTO `common_info` VALUES (102, '2022-04-21 19:39:21', NULL, '转账方式 1支付宝证书  2支付宝秘钥 3手动', 98, '', 'zhifubao');
INSERT INTO `common_info` VALUES (130, '2021-12-03 17:59:08', NULL, '提现最低额度', 112, '', 'fuwufei');
INSERT INTO `common_info` VALUES (140, '2025-05-23 15:51:26', NULL, '用户端腾讯地图key', 128, '', 'weixin');
INSERT INTO `common_info` VALUES (170, '2020-11-04 10:31:40', NULL, '提现手续费', 152, '', 'fuwufei');
INSERT INTO `common_info` VALUES (171, '2021-09-06 16:19:51', NULL, '最高提现金额', 153, '', 'fuwufei');
INSERT INTO `common_info` VALUES (172, '2020-11-04 10:31:40', NULL, '比列(充值的钱比例默认1:1)', 154, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (182, '2022-03-28 11:24:34', NULL, '短信宝用户名', 164, '', 'duanxin');
INSERT INTO `common_info` VALUES (183, '2022-03-28 11:24:47', NULL, '短信宝密码', 165, '', 'duanxin');
INSERT INTO `common_info` VALUES (200, '2022-08-01 15:09:22', NULL, '帮助中心', 175, '', 'xieyi');
INSERT INTO `common_info` VALUES (201, '2021-08-14 19:10:04', NULL, '隐私政策', 176, '', 'xieyi');
INSERT INTO `common_info` VALUES (202, '2021-08-14 19:09:54', NULL, '注册协议', 177, '', 'xieyi');
INSERT INTO `common_info` VALUES (203, '2021-08-14 19:09:54', NULL, '关于我们', 187, '', 'xieyi');
INSERT INTO `common_info` VALUES (204, '2021-08-14 19:09:54', NULL, '登录是否获取手机号', 188, '', 'kaiguan');
INSERT INTO `common_info` VALUES (217, '2025-05-23 15:51:21', NULL, '师傅端微信腾讯地图key', 217, '', 'weixin');
INSERT INTO `common_info` VALUES (234, '2025-07-17 16:02:28', NULL, '上传方式 1阿里云oss  2本地', 234, '', 'oss');
INSERT INTO `common_info` VALUES (235, '2025-05-23 15:51:11', NULL, '腾讯地图key', 235, '', 'weixin');
INSERT INTO `common_info` VALUES (239, '2023-03-03 11:36:07', NULL, '师傅端微信小程序APPID', 239, '', 'weixin');
INSERT INTO `common_info` VALUES (240, '2023-03-03 11:36:16', NULL, '师傅端微信小程序秘钥', 240, '', 'weixin');
INSERT INTO `common_info` VALUES (243, '2023-05-05 11:58:21', NULL, '是否开启微信提现', 243, '', 'kaiguan');
INSERT INTO `common_info` VALUES (244, '2021-12-22 10:11:36', NULL, '微信提现方式 1自动 2手动', 244, '', 'weixin');
INSERT INTO `common_info` VALUES (245, '2023-05-05 11:58:13', NULL, '是否开启支付宝提现', 245, '', 'kaiguan');
INSERT INTO `common_info` VALUES (246, '2020-10-28 16:57:07', NULL, '微信证书地址', 201, '', 'weixin');
INSERT INTO `common_info` VALUES (252, '2025-08-01 19:58:51', NULL, '一级佣金', 207, '', 'fuwufei');
INSERT INTO `common_info` VALUES (253, '2025-08-01 22:24:29', NULL, '二级佣金', 208, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (254, '2023-06-08 11:33:21', NULL, '是否开启佣金', 209, '', 'kaiguan');
INSERT INTO `common_info` VALUES (255, '2022-12-05 08:41:27', NULL, '分享提示语', 255, '', 'xitong');
INSERT INTO `common_info` VALUES (258, '2022-05-06 12:35:13', NULL, '支付宝方式 1证书 2秘钥', 258, '', 'zhifubao');
INSERT INTO `common_info` VALUES (259, '2022-05-06 12:35:13', NULL, '支付宝证书方式 证书地址', 259, '', 'zhifubao');
INSERT INTO `common_info` VALUES (262, '2020-07-09 17:59:45', NULL, '师傅微信公众号APPID', 262, '', 'weixin');
INSERT INTO `common_info` VALUES (278, '2020-07-27 15:01:00', NULL, '师傅端微信商户key', 278, '', 'weixins');
INSERT INTO `common_info` VALUES (279, '2020-07-27 15:01:00', NULL, '师傅端微信商户号mchId', 279, '', 'weixin');
INSERT INTO `common_info` VALUES (298, '2022-06-21 16:47:57', NULL, '聊天关键词过滤', 602, '', 'xitongs');
INSERT INTO `common_info` VALUES (304, '2022-09-01 10:31:04', NULL, '企业微信链接', 274, '', 'xitong');
INSERT INTO `common_info` VALUES (305, '2022-09-01 10:30:52', NULL, '企业微信客服APPID', 275, '', 'xitong');
INSERT INTO `common_info` VALUES (306, '2023-03-29 15:18:30', NULL, '分享标题', 276, '', 'xitong');
INSERT INTO `common_info` VALUES (307, '2022-12-23 15:40:37', NULL, '分享图', 277, '', 'tupian');
INSERT INTO `common_info` VALUES (308, '2022-06-21 16:47:57', NULL, '用户订单状态通知', 308, '', 'weixin');
INSERT INTO `common_info` VALUES (310, '2022-11-26 11:26:50', NULL, '是否开启新人优惠券(1开启 0未开启)', 310, '', 'xitong');
INSERT INTO `common_info` VALUES (312, '2022-12-08 11:03:21', NULL, '师傅订单状态通知', 312, '', 'weixin');
INSERT INTO `common_info` VALUES (313, '2022-12-08 11:03:21', NULL, '陪诊服务条款同意书', 313, '', 'xieyi');
INSERT INTO `common_info` VALUES (314, '2022-12-08 11:03:21', NULL, '陪护服务条款同意书', 314, '', 'xieyi');
INSERT INTO `common_info` VALUES (320, '2022-12-15 18:44:25', NULL, 'app跳转师傅端', 320, '', 'xitong');
INSERT INTO `common_info` VALUES (321, '2022-12-15 18:12:13', NULL, 'H5跳转师傅端', 321, '', 'xitong');
INSERT INTO `common_info` VALUES (325, '2025-08-01 14:49:42', NULL, '待付款订单自动取消时间(单位:分钟)', 325, '', 'xitong');
INSERT INTO `common_info` VALUES (326, '2023-05-05 11:56:41', NULL, '可提现日期(每月几号)', 326, '', 'xitong');
INSERT INTO `common_info` VALUES (327, '2023-03-07 15:42:06', NULL, '提现限制', 327, '', 'xitong');
INSERT INTO `common_info` VALUES (328, '2023-03-30 13:11:41', NULL, '客服类型(1:电话，2:企业微信，3:客服二维码)', 328, '', 'xitong');
INSERT INTO `common_info` VALUES (329, '2023-03-29 19:22:55', NULL, '客服电话', 329, '', 'xitong');
INSERT INTO `common_info` VALUES (331, '2023-03-29 19:22:37', NULL, '客服微信号', 331, '', 'xitong');
INSERT INTO `common_info` VALUES (334, '2023-04-10 17:05:11', NULL, '代理商入驻封面图', 334, '', 'tupian');
INSERT INTO `common_info` VALUES (335, '2023-04-10 17:05:11', NULL, '推广员入驻封面图', 335, '', 'tupian');
INSERT INTO `common_info` VALUES (336, '2023-06-12 09:49:22', NULL, '是否推送新订单通知', 336, '', 'kaiguan');
INSERT INTO `common_info` VALUES (343, '2023-05-24 20:20:51', NULL, '是否允许师傅取消订单(是:允许,否:禁止)', 344, '', 'kaiguan');
INSERT INTO `common_info` VALUES (350, '2023-09-14 10:28:18', NULL, 'vip折扣比例(0.1表示10%)', 350, '', 'fuwufei');
INSERT INTO `common_info` VALUES (352, '2023-09-18 11:35:06', NULL, '阿里云隐私号码accessKeyId', 386, '', 'xitong');
INSERT INTO `common_info` VALUES (353, '2023-09-18 11:35:09', NULL, '阿里云隐私号码accessKeySecret', 387, '', 'xitong');
INSERT INTO `common_info` VALUES (354, '2023-09-18 11:35:12', NULL, '阿里云隐私号码池key', 382, '', 'xitong');
INSERT INTO `common_info` VALUES (355, '2023-09-18 11:35:14', NULL, '阿里云隐私号码通话录音是否开启', 418, '', 'kaiguan');
INSERT INTO `common_info` VALUES (356, '2023-09-18 15:47:48', NULL, '单通呼叫限制(0不限制,1:用户不能拨打给医生,2:医生不能拨打给用户)', 356, '', 'xitong');
INSERT INTO `common_info` VALUES (357, '2025-01-08 17:36:14', NULL, '预计接诊时间（分钟）', 357, '', 'xitong');
INSERT INTO `common_info` VALUES (358, '2025-08-04 15:55:34', NULL, '服务用户 (多少个)', 358, '', 'xitong');
INSERT INTO `common_info` VALUES (359, '2025-01-09 13:52:51', NULL, '用户注销协议', 359, '', 'xieyi');
INSERT INTO `common_info` VALUES (360, '2025-01-15 15:46:42', NULL, '会员开通协议', 360, '', 'xieyi');
INSERT INTO `common_info` VALUES (361, '2025-01-15 15:47:07', NULL, '知情同意书', 361, '', 'xieyi');
INSERT INTO `common_info` VALUES (362, '2025-01-15 16:55:17', NULL, '医生端域名', 22, '', 'xitong');
INSERT INTO `common_info` VALUES (363, '2025-01-20 15:01:40', NULL, '官方邀请码', 88, '', 'xitong');
INSERT INTO `common_info` VALUES (813, '2022-11-01 11:18:00', NULL, '腾讯云实时语音SecretKey', 813, '', 'xitong');
INSERT INTO `common_info` VALUES (814, '2022-11-01 11:18:00', NULL, '腾讯云实时语音SDKAppID', 814, '', 'xitong');
INSERT INTO `common_info` VALUES (815, '2025-08-01 20:20:07', NULL, '医生佣金比例', 815, '', 'fuwufei');
INSERT INTO `common_info` VALUES (816, '2025-07-31 15:55:09', NULL, '在线问诊平台互联网医院使用协议', 816, '', 'xieyi');

-- ----------------------------
-- Table structure for department
-- ----------------------------
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department`  (
  `department_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '科室id',
  `hospital_id` int(11) NULL DEFAULT NULL COMMENT '医院id',
  `department_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '科室名称',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `is_enable` int(11) NULL DEFAULT NULL COMMENT '是否启用(0否 1是)',
  `parent_id` int(11) NULL DEFAULT NULL COMMENT '上级id',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '描述',
  `familiar` tinyint(1) NULL DEFAULT NULL COMMENT '是否常见 1常见 2非常见',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '科室图标',
  PRIMARY KEY (`department_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 300 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '科室' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of department
-- ----------------------------
INSERT INTO `department` VALUES (270, 5, '骨科', 1, '2025-07-18 10:24:12', 1, 0, NULL, 2, NULL);
INSERT INTO `department` VALUES (271, 5, '心内科', 2, '2025-07-18 10:24:43', 1, 0, NULL, 2, NULL);
INSERT INTO `department` VALUES (272, 5, '骨一科', 1, '2025-07-18 10:25:04', 1, 270, NULL, 2, NULL);
INSERT INTO `department` VALUES (273, 5, '骨二科', 2, '2025-07-18 10:25:15', 1, 270, NULL, 2, NULL);
INSERT INTO `department` VALUES (274, 5, '骨三科', 3, '2025-07-18 10:25:27', 1, 270, NULL, 2, NULL);
INSERT INTO `department` VALUES (275, 5, '心内一科', 1, '2025-07-18 10:25:45', 1, 271, NULL, 2, NULL);
INSERT INTO `department` VALUES (276, 5, '心内二科', 2, '2025-07-18 10:26:02', 1, 271, NULL, 2, NULL);
INSERT INTO `department` VALUES (277, 5, '心内三科', 3, '2025-07-18 10:26:13', 1, 271, NULL, 2, NULL);
INSERT INTO `department` VALUES (278, 5, '儿科', 3, '2025-07-18 10:26:25', 1, 0, NULL, 2, NULL);
INSERT INTO `department` VALUES (279, 5, '儿一科', 1, '2025-07-18 10:38:16', 1, 278, NULL, 2, NULL);
INSERT INTO `department` VALUES (280, 3, '内科', 1, '2025-07-18 10:39:04', 1, 0, NULL, 2, NULL);
INSERT INTO `department` VALUES (281, 3, '外科', 2, '2025-07-18 10:40:04', 1, 0, NULL, 2, NULL);
INSERT INTO `department` VALUES (282, 3, '专科', 3, '2025-07-18 10:40:15', 1, 0, NULL, 2, NULL);
INSERT INTO `department` VALUES (283, 3, '心脏内科门诊', 1, '2025-07-18 10:40:50', 1, 280, NULL, 2, NULL);
INSERT INTO `department` VALUES (284, 3, '肾脏内科门诊', 2, '2025-07-18 10:41:04', 1, 280, NULL, 2, NULL);
INSERT INTO `department` VALUES (285, 3, '血液内科门诊', 3, '2025-07-18 10:41:18', 1, 280, NULL, 2, NULL);
INSERT INTO `department` VALUES (286, 3, '呼吸内科门诊', 4, '2025-07-18 10:41:31', 1, 280, NULL, 2, NULL);
INSERT INTO `department` VALUES (287, 3, '神经外科门诊', 1, '2025-07-18 10:41:51', 1, 281, NULL, 2, NULL);
INSERT INTO `department` VALUES (288, 3, '整形外科门诊', 2, '2025-07-18 10:42:03', 1, 281, NULL, 2, NULL);
INSERT INTO `department` VALUES (289, 3, '泌尿外科门诊', 3, '2025-07-18 10:42:17', 1, 281, NULL, 2, NULL);
INSERT INTO `department` VALUES (290, 3, '消化外科门诊', 4, '2025-07-18 10:42:32', 1, 281, NULL, 2, NULL);
INSERT INTO `department` VALUES (291, 3, '骨外科门诊', 5, '2025-07-18 10:42:48', 1, 281, NULL, 2, NULL);
INSERT INTO `department` VALUES (292, 0, '神经科', 7, '2025-07-29 15:30:58', 1, 0, '神经病啊', 1, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/29/c79c8cfaa7c0796b0d53f6676dbf5e57.png');
INSERT INTO `department` VALUES (295, 0, '罕见病门诊', 1, '2025-07-30 11:13:08', 1, 0, '罕见病门诊，其他请勿挂', 1, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/30/73ab2de6dee9e734da2764c17bff99a7.png');
INSERT INTO `department` VALUES (296, 0, '呼吸内科', 2, '2025-07-30 11:14:08', 1, 295, '罕见病之内科门诊二级分类描述', 1, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/30/f1f055bbfcd35e8fa0a52b3f0a6f57d8.png');
INSERT INTO `department` VALUES (297, 0, '肾脏内科', 3, '2025-07-30 11:14:47', 1, 295, '罕见病之肾脏内科', 1, NULL);
INSERT INTO `department` VALUES (298, 0, '内分泌科', 4, '2025-07-30 11:15:27', 1, 295, '罕见病之内分泌科', 1, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/30/57bf677e061a7a09732340869356d962.jpg');
INSERT INTO `department` VALUES (299, 0, '妇产科', 5, '2025-07-30 11:16:05', 1, 295, '罕见病之妇产科', 1, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/30/9987c7109fb4e2e6fdfe1278f034cfea.png');

-- ----------------------------
-- Table structure for diagnose_question
-- ----------------------------
DROP TABLE IF EXISTS `diagnose_question`;
CREATE TABLE `diagnose_question`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `question` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '问题',
  `sample` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '示例',
  `sort` int(2) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '快速问诊问题表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of diagnose_question
-- ----------------------------
INSERT INTO `diagnose_question` VALUES (1, '为了给您推荐合适的医生，请您尽可能详细描述您的症状/疾病和持续时间', '您可以这样问：小朋友8岁，发烧44℃，已持续两年，请问医生该怎么处理？', 1, '2025-01-08 11:11:15', NULL);
INSERT INTO `diagnose_question` VALUES (2, '为了给您推荐合适的医生，请问您想为哪位患者咨询?', '您可以这样回答：赵微微 女 18岁', 2, '2025-01-08 11:11:43', NULL);
INSERT INTO `diagnose_question` VALUES (3, '根据您的描述，已为您匹配到最合适的医生', NULL, 3, '2025-01-08 14:19:35', NULL);

-- ----------------------------
-- Table structure for diagnose_record
-- ----------------------------
DROP TABLE IF EXISTS `diagnose_record`;
CREATE TABLE `diagnose_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `symptom` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '症状',
  `patient_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '患者信息',
  `recommended_department` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '推荐科室',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 32 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户快速问诊记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of diagnose_record
-- ----------------------------

-- ----------------------------
-- Table structure for doctor_money
-- ----------------------------
DROP TABLE IF EXISTS `doctor_money`;
CREATE TABLE `doctor_money`  (
  `service_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '服务id',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '价格',
  `minute` int(11) NULL DEFAULT NULL COMMENT '时长(分钟)|次数',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '医生id',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `service_type` int(11) NULL DEFAULT NULL COMMENT '服务类型',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '服务名称',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '服务说明',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '服务图标',
  PRIMARY KEY (`service_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医生价格' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of doctor_money
-- ----------------------------

-- ----------------------------
-- Table structure for doctor_time
-- ----------------------------
DROP TABLE IF EXISTS `doctor_time`;
CREATE TABLE `doctor_time`  (
  `time_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '时间id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '医生userId',
  `option_time` time NULL DEFAULT NULL COMMENT '选项时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `sort` int(1) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`time_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医生预约时间' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of doctor_time
-- ----------------------------

-- ----------------------------
-- Table structure for follow
-- ----------------------------
DROP TABLE IF EXISTS `follow`;
CREATE TABLE `follow`  (
  `follow_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '关注id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '关注人id',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '被关注人id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`follow_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '关注' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of follow
-- ----------------------------

-- ----------------------------
-- Table structure for goods_type
-- ----------------------------
DROP TABLE IF EXISTS `goods_type`;
CREATE TABLE `goods_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '商品类型id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '类型名称',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片',
  `parent_id` bigint(20) NULL DEFAULT NULL COMMENT '上级类型id',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 75 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商品类型' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of goods_type
-- ----------------------------
INSERT INTO `goods_type` VALUES (62, '2024-05-07 16:19:07', '面芽', 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20240507/855a2960afa44f008d6e66ccdd0a7b14.png', 0, 1);
INSERT INTO `goods_type` VALUES (63, '2024-05-07 16:19:26', '面芽', 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20240507/580e728aed234f1a92137b85734469eb.png', 62, 1);
INSERT INTO `goods_type` VALUES (64, '2024-07-31 16:36:29', '家居清洁', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/985b81a8a3475b03fd4f229ed8187320.jpg', 0, 1);
INSERT INTO `goods_type` VALUES (66, '2024-07-31 16:39:09', '清洁洗剂', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/7eec302ef3438562b7946614d3bcd355.jpg', 64, 1);
INSERT INTO `goods_type` VALUES (68, '2024-07-31 16:54:37', '抹布拖把', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/8e958dc77a92da94e3e82669c703c1fe.jpg', 64, 2);
INSERT INTO `goods_type` VALUES (71, '2024-08-28 10:25:05', '零食', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/ce7b035127ca0945e1ed85393530c1a8.png', NULL, 1);
INSERT INTO `goods_type` VALUES (72, '2024-08-28 10:25:31', '零食', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/b6fcdbbb82db28c8c4119e71046ce12b.png', NULL, 1);
INSERT INTO `goods_type` VALUES (73, '2025-07-21 09:55:12', '药品', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/29/031dfca4d753414ddfbbe09304916b10.png', 0, 3);
INSERT INTO `goods_type` VALUES (74, '2025-07-21 09:55:28', '非处方药品', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/29/3c1780d4e346f0be42bd418991ca29f8.png', 73, 1);

-- ----------------------------
-- Table structure for help_classify
-- ----------------------------
DROP TABLE IF EXISTS `help_classify`;
CREATE TABLE `help_classify`  (
  `help_classify_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帮助中心分类',
  `help_classify_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `parent_id` int(11) NULL DEFAULT NULL COMMENT '上级id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `types` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`help_classify_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '帮助中心分类' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of help_classify
-- ----------------------------
INSERT INTO `help_classify` VALUES (7, '登录问题', 0, NULL, '2022-07-06', 1);
INSERT INTO `help_classify` VALUES (8, '商家端入驻申请流程', 0, NULL, '2022-07-06', 2);
INSERT INTO `help_classify` VALUES (9, '商家端怎么发起服务？', 0, NULL, '2022-07-06', 2);
INSERT INTO `help_classify` VALUES (10, '支付问题', 1, NULL, '2023-04-17 16:11:55', 1);

-- ----------------------------
-- Table structure for help_word
-- ----------------------------
DROP TABLE IF EXISTS `help_word`;
CREATE TABLE `help_word`  (
  `help_word_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帮助文档id',
  `help_word_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '帮助标题',
  `help_word_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '帮助文档内容',
  `help_classify_id` int(11) NULL DEFAULT NULL COMMENT '帮助分类id',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`help_word_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '帮助文档' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of help_word
-- ----------------------------
INSERT INTO `help_word` VALUES (1, '为什么提示不支持打开非业务域名', '因为所以科学道理', 2, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (2, '文件类课间如何保存', '不知道', 2, 2, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (3, '已报名的活动可以取消吗', '可以，需要扣除百分之20', 3, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (7, '报名活动呀呀呀呀', '<p>报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀</p>', 6, 0, '2022-07-05');
INSERT INTO `help_word` VALUES (8, '怎么登录呢？', '<p>微信授权即可登录<img src=\"https://jiazheng.xianmxkj.com/file/uploadPath/2022/07/06/0e9d093abb26f9bc85be36e3a206bff5.png\"></p>', 7, 0, '2023-05-12 09:43:58');
INSERT INTO `help_word` VALUES (9, '商户怎么入驻呢？', '<p>登录首页 点击：我要入驻</p>', 8, 0, '2022-07-06');
INSERT INTO `help_word` VALUES (10, '支付延迟', '<p>如果支付发生延迟，请稍后再重试</p>', 10, 1, '2023-04-17 16:12:54');

-- ----------------------------
-- Table structure for hospital
-- ----------------------------
DROP TABLE IF EXISTS `hospital`;
CREATE TABLE `hospital`  (
  `hospital_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '医院id',
  `hospital_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医院名称',
  `hospital_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '医院图片',
  `hospital_level` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医院等级(1:三甲)',
  `hospital_type` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医院类型 (1:综合医院)',
  `hospital_nature` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医院性质',
  `hospital_lng` decimal(10, 6) NULL DEFAULT NULL COMMENT '医院经度',
  `hospital_lat` decimal(10, 6) NULL DEFAULT NULL COMMENT '医院纬度',
  `hospital_details` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '医院简介',
  `province` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区',
  `address_details` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详细地址',
  `is_enable` int(1) NULL DEFAULT NULL COMMENT '是否启用 (0:否 1:是)',
  `icon` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '医院logo',
  `city_initial` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市首字母',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `good_rate` double(10, 2) NULL DEFAULT 1.00 COMMENT '好评率',
  PRIMARY KEY (`hospital_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医院表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hospital
-- ----------------------------
INSERT INTO `hospital` VALUES (3, '西京医院', 'https://peizhen.xianmaxiong.com/file/uploadPath/2023/03/07/4e067896f920bc552eeb25847a828d4e.png', '三甲医院', '综合医院', '公立', 108.987677, 34.272145, '西京医院坐落在美丽的古都西安，为第四军医大学第一附属医院，前身是1939年延安抗战岁月里诞生的中央医院，1954年与原第五军医大学附属医院合并。2017年转隶空军。医院始终秉承践行宗旨、救死扶伤的“使命文化”，勇于争先、不断超越的“创新文化”，精益求精、追求卓越的“精品文化”，公平竞争、和谐发展的“阳光文化”，锐意进取、创新发展，先后获全国百佳医院、全国百姓放心示范医院、全国拥政爱民模范单位、全国抗震救灾英雄集体、全军医院建设先进单位、全军为部队服务先进医院、总后\n先进师旅团单位和总后先进党委等殊荣。在国内权威部门发布的全国医院综合排名中，医院综合实力跻身全国五强，院名被国家工商总局认定为中国驰名商标。\n\n', '陕西省', '西安市', '灞桥区', '西京医院', 1, 'https://peizhen.xianmaxiong.com/file/uploadPath/2023/03/07/71b5d906edfa10a54a18cbfb43085ddc.png', 'X', 1, '2023-09-11 16:34:43', 0.00);
INSERT INTO `hospital` VALUES (4, '交大一附院', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/d15e38d8aac0b1cd9f0f9f6092727933.png', '三甲医院', '综合医院', '公立', 108.936829, 34.219009, '交大位于西安高新技术产业开发区团结南路16号，成立于2002年6月9日，是一所集医疗、教学、科研、预防、保健、康复为一体的股份制综合医院，2009年8月通过陕西省卫生厅三级甲等综合医院评审，2017年6月顺利通过三甲复审。2021年12月，与妙佑医疗国际（Mayo Clinic）签署合作协议，成为中国第二家妙佑医疗联盟成员医院。', '陕西省', '西安市', '新城区', '交大一附院', 1, 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/08/5fa80dd7a2996cbbeed002ad7c2aee7a.png', 'X', 2, '2023-09-11 16:34:43', 1.00);
INSERT INTO `hospital` VALUES (5, '唐都医院', 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/02/1903b84a42e0cbabcf2d7470271f6795.png', '三甲医院', '综合医院', '公立', 109.063021, 34.283533, '空军军医大学第二附属医院(第四军医大学唐都医院)创建于1939年，前身为延安中央医院，1951年定点西安市灞桥区，1955年归建第四军医大学，1958年正式命名为第四军医大学第二附属医院，1985年对外称“唐都医院”。2017年转隶空军后，称空军军医大学第二附属医院，是一所集医疗、教学、科研、预防、保健、康复为一体的现代化综合型三级甲等医院。', '陕西省', '西安市', '灞桥区', '新医路口唐都医院', 1, 'https://peizhen.xianmaxiong.com/file/uploadPath/2022/12/08/f65fd4a07eecc8fb247400f9668914ed.png', 'X', 3, '2023-09-11 16:34:43', 0.82);

-- ----------------------------
-- Table structure for hospital_department
-- ----------------------------
DROP TABLE IF EXISTS `hospital_department`;
CREATE TABLE `hospital_department`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hospital_id` bigint(20) NOT NULL COMMENT '医院id',
  `department_id` bigint(20) NOT NULL COMMENT '科室id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 78 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '医院科室关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hospital_department
-- ----------------------------
INSERT INTO `hospital_department` VALUES (42, 3, 270);
INSERT INTO `hospital_department` VALUES (43, 3, 272);
INSERT INTO `hospital_department` VALUES (44, 3, 273);
INSERT INTO `hospital_department` VALUES (45, 3, 274);
INSERT INTO `hospital_department` VALUES (46, 3, 280);
INSERT INTO `hospital_department` VALUES (47, 3, 283);
INSERT INTO `hospital_department` VALUES (48, 3, 284);
INSERT INTO `hospital_department` VALUES (49, 3, 285);
INSERT INTO `hospital_department` VALUES (50, 3, 286);
INSERT INTO `hospital_department` VALUES (51, 3, 281);
INSERT INTO `hospital_department` VALUES (52, 3, 287);
INSERT INTO `hospital_department` VALUES (53, 3, 288);
INSERT INTO `hospital_department` VALUES (54, 3, 289);
INSERT INTO `hospital_department` VALUES (55, 3, 290);
INSERT INTO `hospital_department` VALUES (56, 3, 291);
INSERT INTO `hospital_department` VALUES (57, 3, 278);
INSERT INTO `hospital_department` VALUES (58, 3, 279);
INSERT INTO `hospital_department` VALUES (59, 3, -666666);
INSERT INTO `hospital_department` VALUES (61, 5, 280);
INSERT INTO `hospital_department` VALUES (62, 5, 283);
INSERT INTO `hospital_department` VALUES (63, 5, 284);
INSERT INTO `hospital_department` VALUES (64, 5, 285);
INSERT INTO `hospital_department` VALUES (65, 5, 286);
INSERT INTO `hospital_department` VALUES (66, 5, 295);
INSERT INTO `hospital_department` VALUES (67, 5, 296);
INSERT INTO `hospital_department` VALUES (68, 5, 297);
INSERT INTO `hospital_department` VALUES (69, 5, 298);
INSERT INTO `hospital_department` VALUES (70, 5, 299);
INSERT INTO `hospital_department` VALUES (71, 5, 281);
INSERT INTO `hospital_department` VALUES (72, 5, 287);
INSERT INTO `hospital_department` VALUES (73, 5, 288);
INSERT INTO `hospital_department` VALUES (74, 5, 289);
INSERT INTO `hospital_department` VALUES (75, 5, 290);
INSERT INTO `hospital_department` VALUES (76, 5, 291);
INSERT INTO `hospital_department` VALUES (77, 5, -666666);

-- ----------------------------
-- Table structure for indent
-- ----------------------------
DROP TABLE IF EXISTS `indent`;
CREATE TABLE `indent`  (
  `indent_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '订单id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `rider_user_id` int(11) NULL DEFAULT NULL COMMENT '医生id',
  `rider_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '医生收入',
  `user_scale_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '上级抽佣金额',
  `user_scale_user_id` int(11) NULL DEFAULT NULL COMMENT '上级id',
  `user_two_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '上上级抽佣金额',
  `user_two_user_id` int(11) NULL DEFAULT NULL COMMENT '上上级id',
  `hospital_id` int(11) NULL DEFAULT NULL COMMENT '医院id',
  `department_id` int(11) NULL DEFAULT NULL COMMENT '科室id',
  `indent_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `indent_type` int(1) NULL DEFAULT NULL COMMENT '订单类型 1图文 2电话 3语音 4视频',
  `real_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `sex` int(1) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(11) NULL DEFAULT NULL COMMENT '年龄',
  `describe_remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '病情描述',
  `describe_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '历史报告图片',
  `hope_date_time` datetime NULL DEFAULT NULL COMMENT '预约时间',
  `coupon_id` int(11) NULL DEFAULT NULL COMMENT '优惠券id',
  `coupon_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '优惠券金额',
  `service_id` int(11) NULL DEFAULT NULL COMMENT '服务id',
  `base_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '订单基础价格',
  `discount_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '折扣金额',
  `indent_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '最终支付金额',
  `platform_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '平台收入',
  `is_pay` int(1) NULL DEFAULT 0 COMMENT '是否已支付0否 1是',
  `pay_way` int(1) NULL DEFAULT NULL COMMENT '支付方式 0余额 1微信 2支付宝',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '支付时间',
  `indent_status` int(1) NULL DEFAULT NULL COMMENT '订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消',
  `effective_time` int(11) NULL DEFAULT NULL COMMENT '有效时间(单位:小时)',
  `connect_count` int(11) UNSIGNED NULL DEFAULT NULL COMMENT '总沟通次数',
  `residue_count` int(11) UNSIGNED NULL DEFAULT NULL COMMENT '剩余沟通次数',
  `is_vip` int(1) NULL DEFAULT NULL COMMENT '是否是会员订单0否 1是',
  `open_vip` int(1) NULL DEFAULT NULL COMMENT '本单是否开会员 1是 2否',
  `sufferer_info_id` int(11) NULL DEFAULT NULL COMMENT '患者id',
  `vip_id` int(11) NULL DEFAULT NULL COMMENT '会员id 开通会员的时候传',
  PRIMARY KEY (`indent_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 89 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of indent
-- ----------------------------

-- ----------------------------
-- Table structure for message_info
-- ----------------------------
DROP TABLE IF EXISTS `message_info`;
CREATE TABLE `message_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息id',
  `content` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `create_at` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `image` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片',
  `is_see` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否查看',
  `send_state` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发送状态',
  `send_time` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '发送时间',
  `state` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类 2意见反馈 3举报',
  `title` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `type` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类型',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'platform',
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `audit_content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核内容',
  `status` int(11) NULL DEFAULT NULL COMMENT '审核状态 1不做处理 2封号 3下架内容',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '被举报用户',
  `platform_id` int(11) NULL DEFAULT NULL COMMENT '来源id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 57 CHARACTER SET = big5 COLLATE = big5_chinese_ci COMMENT = '消息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of message_info
-- ----------------------------

-- ----------------------------
-- Table structure for msg
-- ----------------------------
DROP TABLE IF EXISTS `msg`;
CREATE TABLE `msg`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '短信验证码',
  `phone` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '电话',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `index_name`(`code`, `phone`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = big5 COLLATE = big5_chinese_ci COMMENT = '验证码' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of msg
-- ----------------------------

-- ----------------------------
-- Table structure for patient_info
-- ----------------------------
DROP TABLE IF EXISTS `patient_info`;
CREATE TABLE `patient_info`  (
  `patient_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '信息id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `sex` int(1) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(11) NULL DEFAULT NULL COMMENT '年龄',
  `describe_remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '病情描述',
  `describe_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '历史报告图片',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`patient_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '病情档案' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of patient_info
-- ----------------------------

-- ----------------------------
-- Table structure for pay_classify
-- ----------------------------
DROP TABLE IF EXISTS `pay_classify`;
CREATE TABLE `pay_classify`  (
  `pay_classify_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '充值分类id',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '售价',
  `coupon_id` bigint(10) NULL DEFAULT NULL COMMENT '优惠券id',
  `give_num` bigint(10) NULL DEFAULT NULL COMMENT '数量',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时间',
  PRIMARY KEY (`pay_classify_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '充值分类' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pay_classify
-- ----------------------------
INSERT INTO `pay_classify` VALUES (2, 0.01, 6, 1, 2, '2022-11-25 18:54:10');
INSERT INTO `pay_classify` VALUES (4, 1000.00, 14, 1, 4, '2022-11-25 18:54:10');
INSERT INTO `pay_classify` VALUES (5, 3000.00, 6, 4, 5, '2022-11-25 18:54:10');
INSERT INTO `pay_classify` VALUES (18, 100.00, 6, 6, 7, '2022-11-25 18:55:00');

-- ----------------------------
-- Table structure for pay_details
-- ----------------------------
DROP TABLE IF EXISTS `pay_details`;
CREATE TABLE `pay_details`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '充值id',
  `classify` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT ' 1app 2微信小程序 3公众号支付 4支付宝APP支付 5支付宝H5支付',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `trade_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝支付单号',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '充值金额',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `state` int(4) NULL DEFAULT NULL COMMENT '0待支付 1支付成功 2失败',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `pay_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付时间',
  `type` int(4) NULL DEFAULT NULL COMMENT '支付类型 1.余额 2订单支付 3购买vip 4缴纳保证金',
  `remark` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '描述',
  `parent_id` int(11) NULL DEFAULT NULL COMMENT '关联id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 115 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '支付详情' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pay_details
-- ----------------------------

-- ----------------------------
-- Table structure for platform_department
-- ----------------------------
DROP TABLE IF EXISTS `platform_department`;
CREATE TABLE `platform_department`  (
  `department_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '科室id',
  `department_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '科室名称',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '描述',
  `familiar` tinyint(1) NULL DEFAULT NULL COMMENT '是否常见 1常见 2非常见',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '科室图标',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`department_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '平台科室' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of platform_department
-- ----------------------------
INSERT INTO `platform_department` VALUES (1, '神经内科', 1, '神经内科', 1, 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/02/13/8a4490fc662df13213d79e1134e5e996.jpg', '2025-07-22 13:38:56');
INSERT INTO `platform_department` VALUES (2, '骨科', 2, '骨科', 1, 'https://44a13m8485.goho.co/file/uploadPath/2025/07/17/3c6facdc6e05d34b0bd7c35fca99878e.png', '2025-07-22 13:38:58');
INSERT INTO `platform_department` VALUES (3, '肾内科', 3, '肾内科', 1, 'https://44a13m8485.goho.co/file/uploadPath/2025/07/17/18b18a80786c1580b0440e1bec240ef7.png', '2025-07-22 13:39:00');

-- ----------------------------
-- Table structure for prescription
-- ----------------------------
DROP TABLE IF EXISTS `prescription`;
CREATE TABLE `prescription`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `prescription_no` bigint(20) NOT NULL COMMENT '处方编号',
  `indent_id` int(11) NULL DEFAULT NULL COMMENT '订单id',
  `diagnosis` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '临床诊断',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '处方备注',
  `prescription_pdf` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '处方pdf',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 30 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '处方' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of prescription
-- ----------------------------

-- ----------------------------
-- Table structure for prescription_medicine
-- ----------------------------
DROP TABLE IF EXISTS `prescription_medicine`;
CREATE TABLE `prescription_medicine`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `prescription_id` bigint(20) NOT NULL COMMENT '处方id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '药品名称',
  `specification` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '药品规格',
  `medicine_usage` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '使用方法',
  `num` int(11) NULL DEFAULT NULL COMMENT '数量',
  `goods_info` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '商品信息（json）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '处方药品' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of prescription_medicine
-- ----------------------------
INSERT INTO `prescription_medicine` VALUES (20, 12, '洁厕剂不包邮超低价家庭必备', NULL, '一次一包，一日三次，温水冲服', NULL, '{\"goodsId\":4,\"number\":3,\"price\":4.0,\"skuId\":13}');
INSERT INTO `prescription_medicine` VALUES (21, 12, '多规格洗漱盆耐摔抗造', NULL, '一次一粒(1g)，一日两次，饭后服用', NULL, '{\"goodsId\":5,\"number\":3,\"price\":20.0,\"skuId\":30}');
INSERT INTO `prescription_medicine` VALUES (22, 13, '三精口服液', NULL, '一天两次，饭后喝', NULL, '{\"number\":1,\"price\":0.0}');
INSERT INTO `prescription_medicine` VALUES (23, 14, '氨酚黄那敏颗粒', NULL, '一天三次 ，饭后给药', NULL, '{\"goodsId\":10,\"number\":2,\"price\":45.0,\"skuId\":60}');
INSERT INTO `prescription_medicine` VALUES (24, 15, '面芽', NULL, '999', NULL, '{\"goodsId\":1,\"number\":1,\"price\":0.01,\"skuId\":7}');
INSERT INTO `prescription_medicine` VALUES (25, 16, '氨酚黄那敏颗粒', NULL, '一天三次', NULL, '{\"goodsId\":10,\"number\":1,\"price\":10.0,\"skuId\":59}');
INSERT INTO `prescription_medicine` VALUES (26, 16, '家居用清洁剂单规格单瓶包邮', NULL, '一天两顿', NULL, '{\"goodsId\":3,\"number\":2,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (27, 16, '维生素C', NULL, '随餐服用', NULL, '{\"number\":1,\"price\":0.0}');
INSERT INTO `prescription_medicine` VALUES (28, 17, '家居用清洁剂单规格单瓶包邮', NULL, '一日两顿', NULL, '{\"goodsId\":3,\"number\":2,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (29, 17, '氨酚黄那敏颗粒', NULL, '一日三次', NULL, '{\"goodsId\":10,\"number\":1,\"price\":45.0,\"skuId\":60}');
INSERT INTO `prescription_medicine` VALUES (30, 17, '维生素C', NULL, '一日巴顿', NULL, '{\"number\":1,\"price\":0.0}');
INSERT INTO `prescription_medicine` VALUES (31, 18, '维生素C', NULL, '一天很多次', NULL, '{\"number\":1,\"price\":0.0}');
INSERT INTO `prescription_medicine` VALUES (32, 18, '家居用清洁剂单规格单瓶包邮', NULL, '一天一次', NULL, '{\"goodsId\":3,\"number\":2,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (33, 19, '氨酚黄那敏颗粒', NULL, '222', NULL, '{\"goodsId\":10,\"number\":1,\"price\":10.0,\"skuId\":59}');
INSERT INTO `prescription_medicine` VALUES (34, 20, '家居用清洁剂单规格单瓶包邮', NULL, '额鹅鹅鹅', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (35, 21, '家居用清洁剂单规格单瓶包邮', NULL, '呜呜呜呜', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (36, 23, '家居用清洁剂单规格单瓶包邮', NULL, '2', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (37, 22, '家居用清洁剂单规格单瓶包邮', NULL, '2', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (38, 22, '洁厕剂不包邮超低价家庭必备', NULL, '3', NULL, '{\"goodsId\":4,\"number\":2,\"price\":4.0,\"skuId\":13}');
INSERT INTO `prescription_medicine` VALUES (39, 23, '洁厕剂不包邮超低价家庭必备', NULL, '3', NULL, '{\"goodsId\":4,\"number\":2,\"price\":4.0,\"skuId\":13}');
INSERT INTO `prescription_medicine` VALUES (40, 24, '家居用清洁剂单规格单瓶包邮', NULL, '是', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (41, 25, '家居用清洁剂单规格单瓶包邮', NULL, '软', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (42, 26, '我问问w', NULL, '问我', NULL, '{\"number\":1,\"price\":0.0}');
INSERT INTO `prescription_medicine` VALUES (43, 27, '氨酚黄那敏颗粒', NULL, '一天三顿', NULL, '{\"goodsId\":10,\"number\":1,\"price\":45.0,\"skuId\":64}');
INSERT INTO `prescription_medicine` VALUES (44, 27, '阿莫西林', NULL, '一天两顿，饭后服用', NULL, '{\"number\":1,\"price\":0.0}');
INSERT INTO `prescription_medicine` VALUES (45, 28, '家居用清洁剂单规格单瓶包邮', NULL, '532143215', NULL, '{\"goodsId\":3,\"number\":1,\"price\":8.0,\"skuId\":11}');
INSERT INTO `prescription_medicine` VALUES (46, 29, '洁厕剂不包邮超低价家庭必备', NULL, '1', NULL, '{\"goodsId\":4,\"number\":1,\"price\":4.0,\"skuId\":13}');

-- ----------------------------
-- Table structure for room_audit
-- ----------------------------
DROP TABLE IF EXISTS `room_audit`;
CREATE TABLE `room_audit`  (
  `room_audit_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '房间审核id',
  `room_id` int(11) NULL DEFAULT NULL,
  `room_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '房间id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `room_user_id` int(11) NULL DEFAULT NULL COMMENT '房主id',
  `url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '音频地址',
  `url_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '音频时间',
  `suggestion` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Block：建议屏蔽，Review ：建议人工复审，Pass：建议通过',
  `labels` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Porn：色情，Abuse：谩骂，Ad：广告，Custom：自定义违规；以及其他令人反感、不安全或不适宜的内容类型。',
  `audio_text` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '音频内容',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1待处理 2已处理 3已忽略',
  `audit_type` int(11) NULL DEFAULT NULL COMMENT '处罚分类 1封禁直播间 2封号 3警告',
  `audit_content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '处罚内容',
  `audit_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核时间',
  PRIMARY KEY (`room_audit_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '房间审核' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of room_audit
-- ----------------------------

-- ----------------------------
-- Table structure for search
-- ----------------------------
DROP TABLE IF EXISTS `search`;
CREATE TABLE `search`  (
  `search_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '搜索id',
  `search_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '搜索名称',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`search_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 135 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '搜索' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of search
-- ----------------------------

-- ----------------------------
-- Table structure for self_activity
-- ----------------------------
DROP TABLE IF EXISTS `self_activity`;
CREATE TABLE `self_activity`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_at` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '创建时间',
  `image_url` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '图片地址',
  `state` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '状态',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '链接',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 42 CHARACTER SET = big5 COLLATE = big5_chinese_ci COMMENT = '活动' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_activity
-- ----------------------------
INSERT INTO `self_activity` VALUES (9, '2025-02-06 11:17:00', 'https://sac.xianmxkj.com/img/20210814/e789217b2cb44cd8858d55a070f28eea.png', '1', '/my/pages/zysc/my/myList', '我的订单');
INSERT INTO `self_activity` VALUES (12, '2025-02-06 14:18:31', 'https://sac.xianmxkj.com/img/20210814/cfef5253d29a4d7d8ed10d1f5fccea5d.png', '1', '/my/pages/zysc/categray/category', '商品分类');
INSERT INTO `self_activity` VALUES (21, '2024-07-31 14:34:04', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/27/0893c2e69b1a3b518872ee778ab3dda0.png', '3', '/shop/index/tuiguang?cid=10', '精选好物');
INSERT INTO `self_activity` VALUES (22, '2024-07-31 14:33:59', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/27/4892716dbfb1990626a44989bd75835d.png', '4', '/shop/miandan/miandan', '热卖榜单');
INSERT INTO `self_activity` VALUES (23, '2024-07-31 14:33:54', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/27/8086a55a101816b49ffd85490f233513.png', '4', '/shop/index/tuiguang?cid=4', '热卖榜单');
INSERT INTO `self_activity` VALUES (24, '2024-08-28 10:56:10', 'https://sac.xianmxkj.com/img/20210814/984deaa5e1e444918f977226f00f6504.png', '4', '/shop/index/list?title=每日上新&type=1', '每日上新');
INSERT INTO `self_activity` VALUES (25, '2024-07-31 14:33:42', 'http://api.shengqianxiong.com.cn/img/20201030/7c711e4c74ac47ddac3045e0edf87760.png', '5', '/shop/index/food?title=爆款美食&type=9', '爆款美食');
INSERT INTO `self_activity` VALUES (41, '2025-02-08 11:37:02', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/27/9b67f38bd2a817722ed2087163ff7d4c.png', '1', '/my/pages/zysc/my/myaddress', '地址管理');

-- ----------------------------
-- Table structure for self_banner
-- ----------------------------
DROP TABLE IF EXISTS `self_banner`;
CREATE TABLE `self_banner`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `img_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片地址',
  `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '跳转链接',
  `sort` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'banner' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_banner
-- ----------------------------
INSERT INTO `self_banner` VALUES (1, '2020-08-15 10:58:44', 'https://pic3.zhimg.com/ac2929dd435e78ae8efe25252008dcdd_xs.jpg?source=1940ef5c', 'www.jd.com', '1');
INSERT INTO `self_banner` VALUES (4, '2020-08-15 11:00:26', 'https://pic4.zhimg.com/v2-095892c2f4425ff90f53b946b577847b_540x450.jpeg', 'www.taobao.com', '2');

-- ----------------------------
-- Table structure for self_cart
-- ----------------------------
DROP TABLE IF EXISTS `self_cart`;
CREATE TABLE `self_cart`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `number` int(11) NULL DEFAULT NULL COMMENT '个数',
  `sku_id` bigint(20) NULL DEFAULT NULL COMMENT '商品skuid',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `merchant_id` bigint(20) NULL DEFAULT NULL COMMENT '商户id',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '店铺id',
  `store_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '店铺名称',
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '购物车' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_cart
-- ----------------------------
INSERT INTO `self_cart` VALUES (7, 1, 1, 1, 1797, NULL, NULL, NULL, NULL);
INSERT INTO `self_cart` VALUES (8, 1, 1, 3, 2210, NULL, NULL, NULL, NULL);
INSERT INTO `self_cart` VALUES (9, 1, 1, 7, 2516, NULL, NULL, NULL, NULL);
INSERT INTO `self_cart` VALUES (10, 1, 1, 7, 3158, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for self_coupon
-- ----------------------------
DROP TABLE IF EXISTS `self_coupon`;
CREATE TABLE `self_coupon`  (
  `coupon_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '优惠券id',
  `coupon_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `goods_ids` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品ids(多个)',
  `goods_images` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品图片(多个)',
  `less_money` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券面值',
  `min_money` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券最低消费',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态（1开启 2关闭）',
  `type` int(11) NULL DEFAULT NULL COMMENT '充值金额',
  `valid_day` int(11) NULL DEFAULT NULL COMMENT '优惠券有效期限(天)',
  PRIMARY KEY (`coupon_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '优惠券规则' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_coupon
-- ----------------------------
INSERT INTO `self_coupon` VALUES (1, '王者阻力活动优惠劵', '2021-01-19 13:06:50', '', '', '5', '0', 0, 2, 1, 30);

-- ----------------------------
-- Table structure for self_coupon_issue
-- ----------------------------
DROP TABLE IF EXISTS `self_coupon_issue`;
CREATE TABLE `self_coupon_issue`  (
  `coupon_issue_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '优惠券发布id',
  `coupon_id` bigint(20) NULL DEFAULT NULL COMMENT '优惠券id',
  `coupon_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `end_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '领券结束时间',
  `goods_ids` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品ids(多个)',
  `is_limit` int(11) NULL DEFAULT NULL COMMENT '是否限量（1限量 2不限量）',
  `issue_number` int(11) NULL DEFAULT NULL COMMENT '发布数量',
  `remain_number` int(11) NULL DEFAULT NULL COMMENT '剩余数量',
  `start_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '领取开启时间',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态（1开启 2关闭）',
  `type` int(11) NULL DEFAULT NULL COMMENT '优惠券类型（1通用券 2商品券）',
  PRIMARY KEY (`coupon_issue_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '优惠券发布' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_coupon_issue
-- ----------------------------
INSERT INTO `self_coupon_issue` VALUES (3, 2, '注册大礼包', '2021-01-20 10:08:29', '2121-01-21 00:00:00', NULL, 1, 999999, 999894, '2021-01-21 00:00:00', 2, 1);

-- ----------------------------
-- Table structure for self_coupon_user
-- ----------------------------
DROP TABLE IF EXISTS `self_coupon_user`;
CREATE TABLE `self_coupon_user`  (
  `coupon_user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '优惠券用户id',
  `coupon_id` bigint(20) NULL DEFAULT NULL COMMENT '优惠券id',
  `coupon_issue_id` bigint(20) NULL DEFAULT NULL COMMENT '优惠券发布id',
  `coupon_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '领取时间',
  `failure_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失效时间',
  `goods_ids` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品id',
  `less_money` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券面值',
  `min_money` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券最低消费',
  `nick_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态（1未使用 2已使用 3已过期）',
  `type` int(11) NULL DEFAULT NULL COMMENT '优惠券类型（1通用券 2商品券）',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`coupon_user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '优惠券领取记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_coupon_user
-- ----------------------------

-- ----------------------------
-- Table structure for self_goods
-- ----------------------------
DROP TABLE IF EXISTS `self_goods`;
CREATE TABLE `self_goods`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '商品id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `descrition` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '商品描述',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '商品图片',
  `merchants` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商户号',
  `price` double NULL DEFAULT NULL COMMENT '价格',
  `sales` int(11) NULL DEFAULT NULL COMMENT '商品销量',
  `status` int(11) NULL DEFAULT 0 COMMENT '商品状态(默认1正常 2下架)',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品类型id',
  `member_price` double NULL DEFAULT NULL COMMENT '会员价格',
  `original_price` double NULL DEFAULT NULL COMMENT '商品原价',
  `commission_price` double NULL DEFAULT NULL COMMENT '商品佣金',
  `home_goods` int(11) NULL DEFAULT NULL COMMENT '首页商品(0默认 1是首页商品)',
  `is_select` int(11) NULL DEFAULT NULL COMMENT '精选好物(0默认 1精选好物)',
  `buy_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '必买理由',
  `cover_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品封面图片',
  `is_express` int(11) NULL DEFAULT NULL COMMENT '是否需要发货(1普通商品需要发货 2虚拟商品无需发货)',
  `is_recommend` int(11) NULL DEFAULT NULL COMMENT '每日推荐(0默认 1推荐商品)',
  `postage_price` double NULL DEFAULT NULL COMMENT '邮费',
  `type_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品类型id',
  `is_postage` int(11) NULL DEFAULT NULL,
  `is_ji_fen_goods` int(11) NULL DEFAULT NULL,
  `brand_id` int(11) NULL DEFAULT NULL,
  `circle_show` int(2) NULL DEFAULT 0 COMMENT '圈子是否上架 0否 1是',
  `group_plan_id` int(11) NULL DEFAULT NULL COMMENT '圈子id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商品' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods
-- ----------------------------
INSERT INTO `self_goods` VALUES (1, '2024-05-07 16:20:31', '<p><img src=\"https://shegnqx.oss-cn-beijing.aliyuncs.com/20240507/7189cf3d1ff64465ae12c994beb46fbe.png\"></p>', 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20240507/d7f5d4f47a0448f6831560ec939fe448.png', '', 0.01, 1008, 1, '面芽', NULL, 0.01, 1, 0.8, 1, 1, '面芽', 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20240507/fc6e94636a6842b3bbcda662e3028875.png', 1, 1, 0, '63', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for self_goods_attr
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_attr`;
CREATE TABLE `self_goods_attr`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `attr_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '属性名称',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `rule_id` bigint(20) NULL DEFAULT NULL COMMENT '规格模板id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商品规格' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_attr
-- ----------------------------
INSERT INTO `self_goods_attr` VALUES (1, '清洁剂', 5, 1);
INSERT INTO `self_goods_attr` VALUES (2, '零食', 6, 2);
INSERT INTO `self_goods_attr` VALUES (3, '清洁剂', 9, 1);
INSERT INTO `self_goods_attr` VALUES (6, '药品', 10, 3);
INSERT INTO `self_goods_attr` VALUES (7, '清洁剂', 7, 1);

-- ----------------------------
-- Table structure for self_goods_attr_value
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_attr_value`;
CREATE TABLE `self_goods_attr_value`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '属性值组合:{尺寸: \"7寸\", 颜色: \"红底\"}',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片',
  `member_price` double NULL DEFAULT NULL COMMENT '会员价格',
  `original_price` double NULL DEFAULT NULL COMMENT '原价',
  `price` double NULL DEFAULT NULL COMMENT '价格',
  `sales` int(11) NULL DEFAULT NULL,
  `stock` int(11) NULL DEFAULT NULL,
  `attr_id` bigint(20) NULL DEFAULT NULL,
  `value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商品规格值' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_attr_value
-- ----------------------------
INSERT INTO `self_goods_attr_value` VALUES (9, '是,否', 5, NULL, NULL, NULL, NULL, NULL, NULL, 1, '套装');
INSERT INTO `self_goods_attr_value` VALUES (10, '是,否', 5, NULL, NULL, NULL, NULL, NULL, NULL, 1, '礼盒');
INSERT INTO `self_goods_attr_value` VALUES (13, '大,小', 6, NULL, NULL, NULL, NULL, NULL, NULL, 2, '包装');
INSERT INTO `self_goods_attr_value` VALUES (14, '是,否', 6, NULL, NULL, NULL, NULL, NULL, NULL, 2, '包邮');
INSERT INTO `self_goods_attr_value` VALUES (15, '是,否', 9, NULL, NULL, NULL, NULL, NULL, NULL, 3, '套装');
INSERT INTO `self_goods_attr_value` VALUES (16, '是,否', 9, NULL, NULL, NULL, NULL, NULL, NULL, 3, '礼盒');
INSERT INTO `self_goods_attr_value` VALUES (21, '是,否', 7, NULL, NULL, NULL, NULL, NULL, NULL, 7, '套装');
INSERT INTO `self_goods_attr_value` VALUES (22, '是,否', 7, NULL, NULL, NULL, NULL, NULL, NULL, 7, '礼盒');
INSERT INTO `self_goods_attr_value` VALUES (23, '1盒,5盒', 10, NULL, NULL, NULL, NULL, NULL, NULL, 6, '数量');

-- ----------------------------
-- Table structure for self_goods_brand
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_brand`;
CREATE TABLE `self_goods_brand`  (
  `brand_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '品牌Id',
  `brand_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品牌名称',
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `names` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  PRIMARY KEY (`brand_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '品牌' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_brand
-- ----------------------------
INSERT INTO `self_goods_brand` VALUES (1, '马来西亚', '2020-10-28 10:05:10', 'INTI');
INSERT INTO `self_goods_brand` VALUES (2, '泰国', '2020-10-28 10:18:25', '西那瓦');
INSERT INTO `self_goods_brand` VALUES (3, '英国', '2020-10-28 10:19:21', '伯明翰');
INSERT INTO `self_goods_brand` VALUES (5, '腾讯', '2020-11-10 16:07:18', '腾讯视频');

-- ----------------------------
-- Table structure for self_goods_comment
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_comment`;
CREATE TABLE `self_goods_comment`  (
  `comment_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '评价id',
  `content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '内容',
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `img` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '图片',
  `sku` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'sku',
  `user_header` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户头像',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名称',
  `order_id` bigint(20) NULL DEFAULT NULL COMMENT '订单id',
  `sku_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'skuid',
  `reply` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '回复',
  `score` int(11) NULL DEFAULT NULL COMMENT '分数',
  `score_type` int(11) NULL DEFAULT NULL COMMENT '分数类型',
  PRIMARY KEY (`comment_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '评价' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_comment
-- ----------------------------

-- ----------------------------
-- Table structure for self_goods_rule
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_rule`;
CREATE TABLE `self_goods_rule`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `rule_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '规格名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商品规格' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_rule
-- ----------------------------
INSERT INTO `self_goods_rule` VALUES (1, '2024-07-31 16:40:30', '清洁剂');
INSERT INTO `self_goods_rule` VALUES (2, '2024-08-28 10:27:38', '零食');
INSERT INTO `self_goods_rule` VALUES (3, '2025-07-21 09:56:02', '药品');

-- ----------------------------
-- Table structure for self_goods_rule_value
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_rule_value`;
CREATE TABLE `self_goods_rule_value`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '规格属性值',
  `rule_id` bigint(20) NULL DEFAULT NULL COMMENT '规格id',
  `value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '规格属性名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商品规格值' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_rule_value
-- ----------------------------
INSERT INTO `self_goods_rule_value` VALUES (3, '是,否', 1, '套装');
INSERT INTO `self_goods_rule_value` VALUES (4, '是,否', 1, '礼盒');
INSERT INTO `self_goods_rule_value` VALUES (5, '大,小', 2, '包装');
INSERT INTO `self_goods_rule_value` VALUES (6, '是,否', 2, '包邮');
INSERT INTO `self_goods_rule_value` VALUES (7, '1盒,5盒', 3, '数量');

-- ----------------------------
-- Table structure for self_goods_sku
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_sku`;
CREATE TABLE `self_goods_sku`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `sku_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'sku图片',
  `sku_original_price` double NULL DEFAULT NULL COMMENT 'sku原价',
  `sku_price` double NULL DEFAULT NULL COMMENT 'sku商品售价',
  `member_price` double NULL DEFAULT NULL COMMENT '会员价格',
  `detail_json` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'sku信息，json封装',
  `sales` int(11) NULL DEFAULT NULL COMMENT '销量',
  `stock` int(11) NULL DEFAULT NULL COMMENT '库存',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 66 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'sku' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_sku
-- ----------------------------
INSERT INTO `self_goods_sku` VALUES (8, 2, 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20240628/4396d8c3ddc944f1aadd310d692b3087.jpg', 10, 11, NULL, NULL, 0, 99999);
INSERT INTO `self_goods_sku` VALUES (11, 3, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/97e37e40351eed223bd3d3a9eebd8c4f.jpg', 10, 8, NULL, NULL, 0, 99993);
INSERT INTO `self_goods_sku` VALUES (13, 4, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/6e08b0772075007a5ba52d5c0cdeb326.jpg', 5, 4, NULL, NULL, 0, 99999);
INSERT INTO `self_goods_sku` VALUES (30, 5, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/f167c8cb6910a096b7e1dc0691efdcf2.jpg', 25, 20, NULL, '是,是', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (31, 5, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/f167c8cb6910a096b7e1dc0691efdcf2.jpg', 20, 15, NULL, '是,否', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (32, 5, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/f167c8cb6910a096b7e1dc0691efdcf2.jpg', 25, 20, NULL, '否,是', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (33, 5, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/31/f167c8cb6910a096b7e1dc0691efdcf2.jpg', 20, 15, NULL, '否,否', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (38, 6, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/d265af8a612e49f8e6c97387966bb0cc.png', 100, 10, NULL, '大,是', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (39, 6, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/d265af8a612e49f8e6c97387966bb0cc.png', 100, 10, NULL, '大,否', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (40, 6, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/d265af8a612e49f8e6c97387966bb0cc.png', 100, 10, NULL, '小,是', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (41, 6, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/d265af8a612e49f8e6c97387966bb0cc.png', 100, 10, NULL, '小,否', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (46, 8, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/09/25/28b65f31f13be5177575a314cd6f8c4c.png', 8, 5, NULL, NULL, 0, 99998);
INSERT INTO `self_goods_sku` VALUES (47, 9, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/09/25/8a1e68f5713e3a5b0ad8a0b8ea921daf.png', 20, 10, NULL, '是,是', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (48, 9, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/09/25/8a1e68f5713e3a5b0ad8a0b8ea921daf.png', 20, 10, NULL, '是,否', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (49, 9, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/09/25/8a1e68f5713e3a5b0ad8a0b8ea921daf.png', 20, 10, NULL, '否,是', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (50, 9, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/09/25/8a1e68f5713e3a5b0ad8a0b8ea921daf.png', 20, 10, NULL, '否,否', 0, 99999);
INSERT INTO `self_goods_sku` VALUES (61, 7, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/9601dd6f77567c7493e7c5f6c4a8fab1.jpg', 200, 20, NULL, '是,是', 0, 999);
INSERT INTO `self_goods_sku` VALUES (62, 7, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/08/28/9601dd6f77567c7493e7c5f6c4a8fab1.jpg', 200, 20, NULL, '是,否', 0, 999);
INSERT INTO `self_goods_sku` VALUES (63, 10, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/21/41b579fd47505cfb746f484a09f8f712.png', 30, 10, NULL, '1盒', 0, 99996);
INSERT INTO `self_goods_sku` VALUES (64, 10, 'https://zxwz.xianmxkj.com/file/uploadPath/2025/07/21/41b579fd47505cfb746f484a09f8f712.png', 30, 45, NULL, '5盒', 0, 99997);
INSERT INTO `self_goods_sku` VALUES (65, 1, 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20240507/fc6e94636a6842b3bbcda662e3028875.png', 1, 0.01, NULL, NULL, 0, 999);

-- ----------------------------
-- Table structure for self_goods_virtual
-- ----------------------------
DROP TABLE IF EXISTS `self_goods_virtual`;
CREATE TABLE `self_goods_virtual`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '卡密内容',
  `cover_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品封面图片',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '链接',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态（1正常 2关闭 3已使用）',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '卡密' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_goods_virtual
-- ----------------------------

-- ----------------------------
-- Table structure for self_merchant_apply
-- ----------------------------
DROP TABLE IF EXISTS `self_merchant_apply`;
CREATE TABLE `self_merchant_apply`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `audit_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '生效日期',
  `audit_years` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '生效年限',
  `company_address_city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '公司注册地址市',
  `company_address_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '公司注册详细地址',
  `company_address_district` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '公司注册地址区',
  `company_address_province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '公司注册地址省',
  `company_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业执照编号',
  `company_license_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业执照照片',
  `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商户名称',
  `company_term` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业期限',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `id_card_img1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '证件照片正面',
  `id_card_img2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '证件照片国徽面',
  `id_card_img3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手持证件照片',
  `id_card_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '身份证号码',
  `id_card_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '证件类型(1中国大陆居民身份证 2中国香港居民来往内地通行证 3中国澳门居民来往内地通行证 4中国台湾居民来往内地通行证 5其他国家或地区居民护照)',
  `id_card_valid_time_end` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '身份证有效期起始时间',
  `id_card_valid_time_start` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '身份证有效期截止时间',
  `legal` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺负责人',
  `legal_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '负责人电话',
  `server_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '客服电话',
  `status` int(11) NULL DEFAULT NULL COMMENT '审核状态（1待处理 2通过 3拒绝）',
  `store_address_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺地址详细',
  `store_address_province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺地址省市',
  `store_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '负责人姓名',
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺名称',
  `store_type` int(11) NULL DEFAULT NULL COMMENT '店铺类型（1个人 2个体工商户 3企业 4其他组织）',
  `refund_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '拒绝原因',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商户申请' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_merchant_apply
-- ----------------------------

-- ----------------------------
-- Table structure for self_order_relation
-- ----------------------------
DROP TABLE IF EXISTS `self_order_relation`;
CREATE TABLE `self_order_relation`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `commission_price` double NULL DEFAULT NULL COMMENT '订单佣金',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `order_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '订单id',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '分销明细',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '电话',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1未到账 2已到账',
  `finish_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '收货时间',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `goods_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品图片',
  `goods_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品标题',
  `lower_user_id` bigint(20) NULL DEFAULT NULL COMMENT '下级用户id',
  `lower_user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '下级用户名称',
  `money_from` int(11) NULL DEFAULT NULL COMMENT '佣金来源（1直属 2自己 3非直属）',
  `pay_money` double NULL DEFAULT NULL COMMENT '支付金额',
  `commission_money` double NULL DEFAULT NULL COMMENT '订单佣金',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户姓名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '订单分销' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_order_relation
-- ----------------------------

-- ----------------------------
-- Table structure for self_order_remind
-- ----------------------------
DROP TABLE IF EXISTS `self_order_remind`;
CREATE TABLE `self_order_remind`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `orders_id` bigint(20) NULL DEFAULT NULL COMMENT '订单id',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态1提醒 2收到',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '订单提醒' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_order_remind
-- ----------------------------
INSERT INTO `self_order_remind` VALUES (1, '2024-05-07 16:21:17', 1, 2);

-- ----------------------------
-- Table structure for self_order_sale
-- ----------------------------
DROP TABLE IF EXISTS `self_order_sale`;
CREATE TABLE `self_order_sale`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '未使用',
  `refused` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `apply` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `orders_id` bigint(20) NULL DEFAULT NULL,
  `status` int(11) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '未使用' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_order_sale
-- ----------------------------

-- ----------------------------
-- Table structure for self_orders
-- ----------------------------
DROP TABLE IF EXISTS `self_orders`;
CREATE TABLE `self_orders`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `consignee` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '收货人',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `descrition` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '订单备注',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '详细地址',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品图片',
  `mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '电话',
  `number` int(11) NULL DEFAULT NULL COMMENT '商品个数',
  `order_num` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '订单号',
  `pay_money` double NULL DEFAULT NULL COMMENT '支付金额',
  `price` double NULL DEFAULT NULL COMMENT '价格',
  `status` int(11) NULL DEFAULT NULL COMMENT '订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '类型',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `finish_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '完成时间',
  `pay_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '支付时间',
  `pay_way` int(11) NULL DEFAULT NULL COMMENT '支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）',
  `user_coupons_id` bigint(20) NULL DEFAULT NULL COMMENT '用户优惠券id',
  `commission_price` double NULL DEFAULT NULL COMMENT '订单佣金',
  `relation_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '会员邀请码id',
  `provinces` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '省市区',
  `express_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '快递名称',
  `express_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '快递单号',
  `refund` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '退款理由',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `is_express` int(11) NULL DEFAULT NULL COMMENT '是否需要发货(1需要发货 2无需发货)',
  `is_refund` int(11) NULL DEFAULT NULL COMMENT '是否可以退款（2不可退款）',
  `refused_refund` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '拒绝退款理由',
  `coupon_money` double NULL DEFAULT NULL COMMENT '优惠券金额',
  `detail_json` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商品sku信息',
  `express_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '发货时间',
  `group_id` bigint(20) NULL DEFAULT NULL COMMENT '拼团商品Id',
  `group_pink_id` bigint(20) NULL DEFAULT NULL COMMENT '加入拼团团体id',
  `merchant_id` bigint(20) NULL DEFAULT NULL COMMENT '商户id',
  `order_type` int(11) NULL DEFAULT NULL COMMENT '订单类型（1普通订单 2拼团 3秒杀）',
  `pay_num` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '支付单号',
  `postage_price` double NULL DEFAULT NULL COMMENT '邮费',
  `sec_kill_id` bigint(20) NULL DEFAULT NULL COMMENT '秒杀商品id',
  `sku_id` bigint(20) NULL DEFAULT NULL COMMENT '商品skuId',
  `virtual_id` bigint(20) NULL DEFAULT NULL COMMENT '虚拟商品id',
  `member_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价格',
  `is_cart` int(11) NULL DEFAULT NULL,
  `old_status` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 149 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '订单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_orders
-- ----------------------------

-- ----------------------------
-- Table structure for self_prize
-- ----------------------------
DROP TABLE IF EXISTS `self_prize`;
CREATE TABLE `self_prize`  (
  `prize_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '奖品id',
  `add_ji_fen` int(11) NULL DEFAULT NULL COMMENT '中奖积分',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '奖品展示名称',
  `prize_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '奖品图片',
  `prize_rule_id` bigint(20) NULL DEFAULT NULL,
  `type` int(11) NULL DEFAULT NULL COMMENT '类型',
  `weight` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`prize_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '奖品' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_prize
-- ----------------------------
INSERT INTO `self_prize` VALUES (1, 0, '2020-11-25 16:59:43', '谢谢惠顾', 'https://api.shengqianxiong.com.cn/img/20201125/83eca1a126ab43ddb98d50317ba98550.png', 1, 1, 100);
INSERT INTO `self_prize` VALUES (2, 10, '2020-11-25 16:59:54', '10积分', 'https://api.shengqianxiong.com.cn/img/20201125/90f5eb02d4af4083a80e8dae51bdfd78.png', 1, 1, 30);
INSERT INTO `self_prize` VALUES (3, 50, '2020-11-25 17:00:04', '50积分', 'https://api.shengqianxiong.com.cn/img/20201125/b7c494a13a06457192a2b63f9e7bcb3f.png', 1, 1, 50);
INSERT INTO `self_prize` VALUES (4, 5, '2021-03-22 14:27:33', 'tyrt', '', 5, 1, 1);
INSERT INTO `self_prize` VALUES (6, 1, '2021-06-25 16:51:49', 'tytr', 'https://h5.xuexiaedu.com/img/20210625/5ed65002c33f417eb7bfa5876723dd48.png', 7, 1, 5);

-- ----------------------------
-- Table structure for self_prize_rule
-- ----------------------------
DROP TABLE IF EXISTS `self_prize_rule`;
CREATE TABLE `self_prize_rule`  (
  `prize_rule_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '奖池id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '活动规则',
  `ji_fen` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '消耗积分',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '抽奖名称',
  `number` int(11) NULL DEFAULT NULL COMMENT '每日抽取次数',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态（1开启 2关闭）',
  PRIMARY KEY (`prize_rule_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '奖池' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_prize_rule
-- ----------------------------
INSERT INTO `self_prize_rule` VALUES (1, '2020-11-23 13:55:18', '每人每天限制抽取3次', '10', '积分抽奖', 3, 1);

-- ----------------------------
-- Table structure for self_prize_user
-- ----------------------------
DROP TABLE IF EXISTS `self_prize_user`;
CREATE TABLE `self_prize_user`  (
  `prize_user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '抽奖记录id',
  `add_ji_fen` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '增加的积分',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `less_ji_fen` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '减少的积分',
  `nick_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '昵称',
  `prize_id` bigint(20) NULL DEFAULT NULL COMMENT '奖品id',
  `prize_rule_id` bigint(20) NULL DEFAULT NULL COMMENT '奖池id',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`prize_user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '抽奖记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_prize_user
-- ----------------------------

-- ----------------------------
-- Table structure for self_tenant_apply
-- ----------------------------
DROP TABLE IF EXISTS `self_tenant_apply`;
CREATE TABLE `self_tenant_apply`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '未使用',
  `company_address_city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_address_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_address_district` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_address_province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_license_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `company_term` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `legal` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `legal_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `server_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `store_address_detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `store_address_province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `store_type` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_tenant_apply
-- ----------------------------

-- ----------------------------
-- Table structure for self_user_collect
-- ----------------------------
DROP TABLE IF EXISTS `self_user_collect`;
CREATE TABLE `self_user_collect`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cover_img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `goods_id` bigint(20) NULL DEFAULT NULL,
  `price` double NULL DEFAULT NULL,
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '收藏' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of self_user_collect
-- ----------------------------

-- ----------------------------
-- Table structure for service_type
-- ----------------------------
DROP TABLE IF EXISTS `service_type`;
CREATE TABLE `service_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `remark` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  `img` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图标',
  `default_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '默认金额',
  `default_minute` int(8) NULL DEFAULT NULL COMMENT '默认次数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '医生服务类型' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of service_type
-- ----------------------------
INSERT INTO `service_type` VALUES (1, '图文咨询', '图文咨询', 'https://tse4-mm.cn.bing.net/th/id/OIP-C.BrwsCIL_aMy7KwnadbP9gAHaHa?rs=1&pid=ImgDetMain', 100.00, 24);
INSERT INTO `service_type` VALUES (2, '电话咨询', '电话咨询', 'https://tse4-mm.cn.bing.net/th/id/OIP-C.BrwsCIL_aMy7KwnadbP9gAHaHa?rs=1&pid=ImgDetMain', 120.00, 1);
INSERT INTO `service_type` VALUES (3, '语音咨询', '语音咨询', 'https://tse4-mm.cn.bing.net/th/id/OIP-C.BrwsCIL_aMy7KwnadbP9gAHaHa?rs=1&pid=ImgDetMain', 140.00, 1);
INSERT INTO `service_type` VALUES (4, '视频咨询', '视频咨询', 'https://tse4-mm.cn.bing.net/th/id/OIP-C.BrwsCIL_aMy7KwnadbP9gAHaHa?rs=1&pid=ImgDetMain', 160.00, 1);

-- ----------------------------
-- Table structure for sufferer_info
-- ----------------------------
DROP TABLE IF EXISTS `sufferer_info`;
CREATE TABLE `sufferer_info`  (
  `info_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '患者id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `id_number` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '证件号',
  `sex` int(1) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(11) NULL DEFAULT NULL COMMENT '年龄',
  `weight` double(10, 2) NULL DEFAULT NULL COMMENT '体重',
  `blood_type` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '血型',
  `allergy_history` int(1) NULL DEFAULT NULL COMMENT '过敏史 0无 1有',
  `liver_function` int(1) NULL DEFAULT NULL COMMENT '肝功能 0异常 1正常',
  `renal_function` int(1) NULL DEFAULT NULL COMMENT '肾功能 0异常 1正常',
  `is_smoke` int(1) NULL DEFAULT NULL COMMENT '吸烟史 0无 1有',
  `is_drink` int(1) NULL DEFAULT NULL COMMENT '饮酒史 0无 1有',
  `is_pregnant` int(1) NULL DEFAULT NULL COMMENT '孕育史 0无 1怀孕中 2哺育中',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`info_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '患者信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sufferer_info
-- ----------------------------

-- ----------------------------
-- Table structure for sys_captcha
-- ----------------------------
DROP TABLE IF EXISTS `sys_captcha`;
CREATE TABLE `sys_captcha`  (
  `uuid` char(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'uuid',
  `code` varchar(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '验证码',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`uuid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统验证码' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_captcha
-- ----------------------------
INSERT INTO `sys_captcha` VALUES ('00399496-0048-458a-8fa8-beb2bf8634b9', '6dbc7', '2026-06-26 18:21:09');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `param_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'key',
  `param_value` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'value',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态   0：隐藏   1：显示',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `param_key`(`param_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统配置信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'CLOUD_STORAGE_CONFIG_KEY', '{\"aliyunAccessKeyId\":\"\",\"aliyunAccessKeySecret\":\"\",\"aliyunBucketName\":\"\",\"aliyunDomain\":\"\",\"aliyunEndPoint\":\"\",\"aliyunPrefix\":\"\",\"qcloudBucketName\":\"\",\"qcloudDomain\":\"\",\"qcloudPrefix\":\"\",\"qcloudSecretId\":\"\",\"qcloudSecretKey\":\"\",\"qiniuAccessKey\":\"NrgMfABZxWLo5B-YYSjoE8-AZ1EISdi1Z3ubLOeZ\",\"qiniuBucketName\":\"ios-app\",\"qiniuDomain\":\"http://7xqbwh.dl1.z0.glb.clouddn.com\",\"qiniuPrefix\":\"upload\",\"qiniuSecretKey\":\"uIwJHevMRWU0VLxFvgy0tAcOdGqasdtVlJkdy6vV\",\"type\":1}', 0, '云存储配置信息');

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典名称',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典类型',
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典码',
  `value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典值',
  `order_num` int(11) NULL DEFAULT 0 COMMENT '排序',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `parent_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 208 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '数据字典表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------
INSERT INTO `sys_dict` VALUES (138, '就诊人关系', '就诊人关系', NULL, NULL, 8, '就诊人关系', 0);
INSERT INTO `sys_dict` VALUES (139, '', NULL, '父母', '父母', 0, NULL, 138);
INSERT INTO `sys_dict` VALUES (140, NULL, NULL, '子女', '子女', 0, NULL, 138);
INSERT INTO `sys_dict` VALUES (141, NULL, NULL, '兄弟姐妹', '兄弟姐妹', 0, NULL, 138);
INSERT INTO `sys_dict` VALUES (142, NULL, NULL, '本人', '本人', 0, NULL, 138);
INSERT INTO `sys_dict` VALUES (143, NULL, NULL, '夫妻', '夫妻', 0, NULL, 138);
INSERT INTO `sys_dict` VALUES (144, NULL, NULL, '其他', '其他', 0, NULL, 138);
INSERT INTO `sys_dict` VALUES (145, '医院类型', '医院类型', NULL, NULL, 10, '医院类型', 0);
INSERT INTO `sys_dict` VALUES (146, '医院等级', '医院等级', NULL, NULL, 9, '医院等级', 0);
INSERT INTO `sys_dict` VALUES (147, NULL, NULL, '一甲医院', '一甲医院', 1, NULL, 146);
INSERT INTO `sys_dict` VALUES (148, NULL, NULL, '二甲医院', '二甲医院', 2, NULL, 146);
INSERT INTO `sys_dict` VALUES (149, NULL, NULL, '三甲医院', '三甲医院', 3, NULL, 146);
INSERT INTO `sys_dict` VALUES (150, NULL, NULL, '综合医院', '综合医院', 0, NULL, 145);
INSERT INTO `sys_dict` VALUES (151, NULL, NULL, '专科医院', '专科医院', 0, NULL, 145);
INSERT INTO `sys_dict` VALUES (153, NULL, NULL, '不限', '不限', 0, '不限', 152);
INSERT INTO `sys_dict` VALUES (154, NULL, NULL, '2-5年', '2-5年', 0, '2-5年', 152);
INSERT INTO `sys_dict` VALUES (155, NULL, NULL, '5-10年', '5-10年', 0, '5-10年', 152);
INSERT INTO `sys_dict` VALUES (156, NULL, NULL, '10年以上', '10年以上', 0, '10年以上', 152);
INSERT INTO `sys_dict` VALUES (158, NULL, NULL, '不限', '不限', 0, '不限', 157);
INSERT INTO `sys_dict` VALUES (159, NULL, NULL, '20-29岁', '20-29岁', 0, '20-29岁', 157);
INSERT INTO `sys_dict` VALUES (160, NULL, NULL, '30-39岁', '30-39岁', 0, '30-39岁', 157);
INSERT INTO `sys_dict` VALUES (161, NULL, NULL, '40-49岁', '40-49岁', 0, '40-49岁', 157);
INSERT INTO `sys_dict` VALUES (162, NULL, NULL, '50-59岁', '50-59岁', 0, '50-59岁', 157);
INSERT INTO `sys_dict` VALUES (164, NULL, NULL, '不能自理', '不能自理', 0, '不能自理', 163);
INSERT INTO `sys_dict` VALUES (165, NULL, NULL, '半自理', '半自理', 0, '半自理', 163);
INSERT INTO `sys_dict` VALUES (166, NULL, NULL, '自理', '自理', 0, '自理', 163);
INSERT INTO `sys_dict` VALUES (167, '病症', '病症', NULL, NULL, 5, '病症', 0);
INSERT INTO `sys_dict` VALUES (168, NULL, NULL, '糖尿病', '糖尿病', 0, '糖尿病', 167);
INSERT INTO `sys_dict` VALUES (169, NULL, NULL, '慢阻肺', '慢阻肺', 0, '慢阻肺', 167);
INSERT INTO `sys_dict` VALUES (170, NULL, NULL, '冠心病', '冠心病', 0, '冠心病', 167);
INSERT INTO `sys_dict` VALUES (171, NULL, NULL, '高血压', '高血压', 0, '高血压', 167);
INSERT INTO `sys_dict` VALUES (172, NULL, NULL, '高血脂', '高血脂', 0, '高血脂', 167);
INSERT INTO `sys_dict` VALUES (173, NULL, NULL, '癌症', '癌症', 0, '癌症', 167);
INSERT INTO `sys_dict` VALUES (174, NULL, NULL, '帕金森', '帕金森', 0, '帕金森', 167);
INSERT INTO `sys_dict` VALUES (175, NULL, NULL, '记忆力紊乱', '记忆力紊乱', 0, '记忆力紊乱', 167);
INSERT INTO `sys_dict` VALUES (176, NULL, NULL, '其他', '其他', 0, '其他', 167);
INSERT INTO `sys_dict` VALUES (178, NULL, NULL, '胃管', '胃管', 0, '胃管', 177);
INSERT INTO `sys_dict` VALUES (179, NULL, NULL, '引流管', '引流管', 0, '引流管', 177);
INSERT INTO `sys_dict` VALUES (180, NULL, NULL, '尿管', '尿管', 0, '尿管', 177);
INSERT INTO `sys_dict` VALUES (181, NULL, NULL, '吸痰', '吸痰', 0, '吸痰', 177);
INSERT INTO `sys_dict` VALUES (182, NULL, NULL, '人工肛门', '人工肛门', 0, '人工肛门', 177);
INSERT INTO `sys_dict` VALUES (183, NULL, NULL, '骨折术后', '骨折术后', 0, '骨折术后', 177);
INSERT INTO `sys_dict` VALUES (184, NULL, NULL, '其它', '其它', 0, '其它', 177);
INSERT INTO `sys_dict` VALUES (186, NULL, NULL, 'CT结果', 'CT结果', 1, NULL, 185);
INSERT INTO `sys_dict` VALUES (187, NULL, NULL, '检测报告', '检测报告', 2, NULL, 185);
INSERT INTO `sys_dict` VALUES (188, NULL, NULL, '验血报告', '验血报告', 3, NULL, 185);
INSERT INTO `sys_dict` VALUES (189, NULL, NULL, '其他', '其他', 4, NULL, 185);
INSERT INTO `sys_dict` VALUES (191, NULL, NULL, '老人专享', '老人专享', 1, NULL, 190);
INSERT INTO `sys_dict` VALUES (192, NULL, NULL, '儿童专享', '儿童专享', 2, NULL, 190);
INSERT INTO `sys_dict` VALUES (193, NULL, NULL, '孕妇专享', '孕妇专享', 3, NULL, 190);
INSERT INTO `sys_dict` VALUES (194, '药物类型', '药物类型', NULL, NULL, 12, '药物类型', 0);
INSERT INTO `sys_dict` VALUES (195, NULL, NULL, '处方药', '处方药', 1, NULL, 194);
INSERT INTO `sys_dict` VALUES (196, NULL, NULL, '非处方药', '非处方药', 2, NULL, 194);
INSERT INTO `sys_dict` VALUES (197, '职称', '职称', NULL, NULL, 0, '职称', 0);
INSERT INTO `sys_dict` VALUES (198, NULL, NULL, '医师', '医师', 0, '医师', 197);
INSERT INTO `sys_dict` VALUES (199, NULL, NULL, '主治医师', '主治医师', 1, '主治医师', 197);
INSERT INTO `sys_dict` VALUES (200, NULL, NULL, '副主任医师', '副主任医师', 2, '副主任医师', 197);
INSERT INTO `sys_dict` VALUES (201, NULL, NULL, '主任医师', '主任医师', 3, '主任医师', 197);
INSERT INTO `sys_dict` VALUES (202, '评价标签', '评价标签', NULL, NULL, 7, '评价标签', 0);
INSERT INTO `sys_dict` VALUES (203, NULL, NULL, '解答透彻', '解答透彻', 0, '解答透彻', 202);
INSERT INTO `sys_dict` VALUES (204, NULL, NULL, '回复很快', '回复很快', 0, '回复很快', 202);
INSERT INTO `sys_dict` VALUES (205, NULL, NULL, '讲解专业', '讲解专业', 0, '讲解专业', 202);
INSERT INTO `sys_dict` VALUES (206, NULL, NULL, '热情有耐心', '热情有耐心', 0, '热情有耐心', 202);
INSERT INTO `sys_dict` VALUES (207, NULL, NULL, '给的建议很到位', '给的建议很到位', 0, '给的建议很到位', 202);

-- ----------------------------
-- Table structure for sys_evaluate
-- ----------------------------
DROP TABLE IF EXISTS `sys_evaluate`;
CREATE TABLE `sys_evaluate`  (
  `evaluate_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id(评分人)',
  `rider_user_id` int(11) NULL DEFAULT NULL COMMENT '接单人id(被评分人)',
  `indent_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `evaluate_message` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '评价内容',
  `satisfaction_flag` int(1) NULL DEFAULT NULL COMMENT '评级 1:非常差 2:差 3:一般 4:满意 5:非常满意',
  `create_time` datetime NULL DEFAULT NULL COMMENT '评价时间',
  `evaluate_img` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '评价图片',
  `is_delete` int(1) NULL DEFAULT 0 COMMENT '是否已删除0否 -1是',
  `hospital_id` int(11) NULL DEFAULT NULL COMMENT '医院id',
  `evaluate_tags` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '评价标签，逗号分隔',
  PRIMARY KEY (`evaluate_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_evaluate
-- ----------------------------

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `operation` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方法',
  `params` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求参数',
  `time` bigint(20) NOT NULL COMMENT '执行时长(毫秒)',
  `ip` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `create_date` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 78 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统日志' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES (1, 'nyy', '删除科室', 'com.sqx.modules.department.controller.AdminDepartmentController.deleteDepartment()', '[191]', 10, '192.168.0.109', '2024-12-25 20:46:52');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) NULL DEFAULT NULL COMMENT '父菜单ID，一级菜单为0',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单URL',
  `perms` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：user:list,user:create)',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型   0：目录   1：菜单   2：按钮',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `order_num` int(11) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 222 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单管理' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (2, 102, '管理员列表', 'sys/user', NULL, 1, 'admin', 10);
INSERT INTO `sys_menu` VALUES (3, 102, '角色管理', 'sys/role', NULL, 1, 'role', 11);
INSERT INTO `sys_menu` VALUES (4, 102, '菜单管理', 'sys/menu', NULL, 1, 'menu', 12);
INSERT INTO `sys_menu` VALUES (15, 2, '查看', NULL, 'sys:user:list,sys:user:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (16, 2, '新增', NULL, 'sys:user:save,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (17, 2, '修改', NULL, 'sys:user:update,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (18, 2, '删除', NULL, 'sys:user:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (19, 3, '查看', NULL, 'sys:role:list,sys:role:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (20, 3, '新增', NULL, 'sys:role:save,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (21, 3, '修改', NULL, 'sys:role:update,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (22, 3, '删除', NULL, 'sys:role:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (23, 4, '查看', NULL, 'sys:menu:list,sys:menu:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (24, 4, '新增', NULL, 'sys:menu:save,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (25, 4, '修改', NULL, 'sys:menu:update,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (26, 4, '删除', NULL, 'sys:menu:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (32, 0, '用户中心', 'userList', '', 1, 'yonghul', 1);
INSERT INTO `sys_menu` VALUES (33, 0, '数据中心', 'home', '', 1, 'shuju', 0);
INSERT INTO `sys_menu` VALUES (34, 0, '财务中心', 'financeList', '', 1, 'caiwu', 1);
INSERT INTO `sys_menu` VALUES (35, 34, '查看', '', 'financeList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (36, 34, '转账', '', 'financeList:transfer', 2, '', 0);
INSERT INTO `sys_menu` VALUES (37, 34, '退款', '', 'financeList:refund', 2, '', 0);
INSERT INTO `sys_menu` VALUES (39, 34, '修改', '', 'financeList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (40, 34, '删除', '', 'financeList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (41, 0, '消息中心', 'message', '', 1, 'xiaoxi', 1);
INSERT INTO `sys_menu` VALUES (42, 41, '查看', '', 'message:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (43, 41, '消息推送', '', 'message:push', 2, '', 0);
INSERT INTO `sys_menu` VALUES (50, 0, '首页装修', 'bannerList', '', 1, 'shangpin', 2);
INSERT INTO `sys_menu` VALUES (51, 50, '查看', '', 'bannerList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (52, 50, '添加', '', 'bannerList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (53, 50, '修改', '', 'bannerList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (54, 50, '删除', '', 'bannerList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (57, 0, '系统配置', 'allocationList', '', 1, 'menu', 19);
INSERT INTO `sys_menu` VALUES (58, 57, '查看', '', 'allocationList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (59, 57, '修改', '', 'allocationList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (60, 32, '查看', '', 'userList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (61, 32, '删除', '', 'userList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (62, 0, '订单中心', 'orderCenter', '', 1, 'log', 4);
INSERT INTO `sys_menu` VALUES (63, 62, '查看', '', '', 2, '', 0);
INSERT INTO `sys_menu` VALUES (64, 62, '删除', '', 'orderCenter:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (69, 41, '添加', '', 'message:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (70, 41, '修改', '', 'message:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (71, 41, '删除', '', 'message:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (72, 0, '服务类型配置', 'locality', '', 1, 'order', 6);
INSERT INTO `sys_menu` VALUES (73, 72, '添加', '', 'locality:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (74, 72, '查看', '', 'locality:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (75, 72, '修改', '', 'locality:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (76, 72, '删除', '', 'locality:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (77, 0, '医生管理', 'autonym', '', 1, 'shangpin', 7);
INSERT INTO `sys_menu` VALUES (78, 77, '列表', '', 'autonym:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (80, 116, '会员配置', 'memberDetails', '', 1, 'fenleilist', 1);
INSERT INTO `sys_menu` VALUES (81, 80, '查看', '', 'memberDetails:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (82, 80, '添加', '', 'memberDetails:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (83, 80, '修改', '', 'memberDetails:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (84, 80, '删除', '', 'memberDetails:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (85, 116, '会员特权', 'vipPrivilege', '', 1, 'geren', 2);
INSERT INTO `sys_menu` VALUES (86, 85, '列表', '', 'vipPrivilege:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (87, 85, '添加', '', 'vipPrivilege:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (88, 85, '修改', '', 'vipPrivilege:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (89, 85, '删除', '', 'vipPrivilege:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (90, 32, '修改余额', '', 'userList:updatejf', 2, '', 0);
INSERT INTO `sys_menu` VALUES (91, 32, '修改用户状态', '', 'userList:updateStatus', 2, '', 0);
INSERT INTO `sys_menu` VALUES (92, 77, '通过', '', 'autonym:tongguo', 2, '', 0);
INSERT INTO `sys_menu` VALUES (93, 77, '拒绝', '', 'autonym:jujue', 2, '', 0);
INSERT INTO `sys_menu` VALUES (94, 102, '升级配置', 'app', '', 1, 'sql', 9);
INSERT INTO `sys_menu` VALUES (95, 94, '查看', '', 'app:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (96, 94, '添加', '', 'app:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (97, 94, '修改', '', 'app:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (98, 94, '删除', '', 'app:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (102, 0, '系统管理', '', '', 0, 'menu', 20);
INSERT INTO `sys_menu` VALUES (103, 0, '医院管理', 'universalMission', '', 1, 'renwu', 5);
INSERT INTO `sys_menu` VALUES (104, 103, '查看', '', 'universalMission:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (105, 103, '添加', '', 'universalMission:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (106, 103, '修改', '', 'universalMission:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (107, 103, '删除', '', 'universalMission:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (108, 62, '退款', '', 'orderCenter:tuikuan', 2, '', 0);
INSERT INTO `sys_menu` VALUES (109, 62, '完成', '', 'orderCenter:wancheng', 2, '', 0);
INSERT INTO `sys_menu` VALUES (110, 32, '修改佣金', '', 'userList:updatebl', 2, '', 0);
INSERT INTO `sys_menu` VALUES (111, 0, '帮助中心', 'materialsList', '', 1, 'ordercenter', 7);
INSERT INTO `sys_menu` VALUES (112, 111, '查看', '', 'materialsList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (113, 111, '添加', '', 'materialsList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (114, 111, '修改', '', 'materialsList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (115, 111, '删除', '', 'materialsList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (116, 0, '会员配置', '', '', 0, 'yonghu', 8);
INSERT INTO `sys_menu` VALUES (118, 0, '患者管理', 'carBrandList', '', 1, 'peizhilb', 6);
INSERT INTO `sys_menu` VALUES (119, 118, '查看', '', 'carBrandList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (120, 118, '添加', '', 'carBrandList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (121, 118, '修改', '', 'carBrandList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (122, 118, '删除', '', 'carBrandList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (123, 0, '职务招商', 'recruitList', '', 1, 'mudedi', 6);
INSERT INTO `sys_menu` VALUES (124, 123, '查看', '', 'recruitList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (125, 32, '修改保证金', '', 'userList:updatebzj', 2, '', 0);
INSERT INTO `sys_menu` VALUES (126, 0, '推广代理', 'agent', '', 1, 'xinxi', 6);
INSERT INTO `sys_menu` VALUES (127, 126, '查看', '', 'agent:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (128, 126, '添加', '', 'agent:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (129, 126, '修改', '', 'agent:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (130, 126, '删除', '', 'agent:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (131, 102, '数据字典', 'sys/dict', NULL, 1, 'peizhi', 0);
INSERT INTO `sys_menu` VALUES (132, 131, '查看', NULL, 'sys:dict:list,sys:dict:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (133, 131, '添加', NULL, 'sys:dict:save', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (134, 131, '修改', NULL, 'sys:dict:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (135, 131, '删除', NULL, 'sys:dict:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (136, 0, '排行榜管理', 'top', NULL, 1, 'tubiao', 6);
INSERT INTO `sys_menu` VALUES (137, 136, '查看', NULL, 'top:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (140, 0, '优惠券管理', NULL, NULL, 0, 'peizhi', 8);
INSERT INTO `sys_menu` VALUES (141, 140, '优惠券', 'couponYhq', NULL, 1, 'peizhi', 0);
INSERT INTO `sys_menu` VALUES (142, 141, '查看', NULL, 'couponYhq:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (143, 141, '查看', NULL, 'couponYhq:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (144, 141, '添加', NULL, 'couponYhq:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (145, 141, '修改', NULL, 'couponYhq:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (146, 141, '删除', NULL, 'couponYhq:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (147, 141, '赠送', NULL, 'couponYhq:zengsong', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (153, 140, '优惠券领取记录', 'couponuser', NULL, 1, 'renwu', 0);
INSERT INTO `sys_menu` VALUES (154, 153, '查看', NULL, 'couponuser:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (155, 62, '取消接单', NULL, 'orderCenter:nojorder', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (156, 62, '取消订单', NULL, 'orderCenter:noorder', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (157, 140, '充值分类', 'IntegralGoods', NULL, 1, 'shuju', 3);
INSERT INTO `sys_menu` VALUES (158, 157, '查看', NULL, 'IntegralGoods:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (159, 157, '添加', NULL, 'IntegralGoods:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (160, 157, '修改', NULL, 'IntegralGoods:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (161, 157, '删除', NULL, 'IntegralGoods:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (162, 0, '医院地图', 'shifuScheduling', NULL, 1, 'dangdifill', 5);
INSERT INTO `sys_menu` VALUES (163, 162, '查看', NULL, 'shifuScheduling:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (164, 32, '修改信息', NULL, 'userList:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (165, 62, '修改', NULL, 'orderCenter:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (166, 0, '评价中心', 'comment', NULL, 1, 'xiaoxi', 10);
INSERT INTO `sys_menu` VALUES (167, 166, '查看', NULL, 'comment:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (168, 166, '审核', NULL, 'comment:check', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (169, 166, '删除', NULL, 'comment:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (170, 0, '师傅位置记录', 'masterPosition', NULL, 1, 'dangdifill', 11);
INSERT INTO `sys_menu` VALUES (171, 170, '查看', NULL, 'masterPosition:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (172, 77, '修改', NULL, 'autonym:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (173, 140, '分佣比例', 'creditScore', NULL, 1, 'sql', 0);
INSERT INTO `sys_menu` VALUES (174, 173, '查看', NULL, 'creditScore:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (175, 173, '添加', NULL, 'creditScore:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (176, 173, '修改', NULL, 'creditScore:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (177, 173, '删除', NULL, 'creditScore:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (178, 0, '咨询记录', 'chatRecord', NULL, 1, 'log', 9);
INSERT INTO `sys_menu` VALUES (179, 178, '查看', NULL, 'chatRecord:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (180, 32, '查看用户详情', NULL, 'userList:details', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (181, 0, '病情档案管理', 'MedicalRecords', NULL, 1, 'renwu', 6);
INSERT INTO `sys_menu` VALUES (182, 181, '查看', NULL, 'MedicalRecords:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (183, 181, '添加', NULL, 'MedicalRecords:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (184, 181, '修改', NULL, 'MedicalRecords:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (185, 181, '删除', NULL, 'MedicalRecords:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (186, 0, '自营商城', NULL, NULL, 0, 'tianjia', 7);
INSERT INTO `sys_menu` VALUES (187, 186, '商品管理', 'shopAdmin', NULL, 1, 'fenleilist', 0);
INSERT INTO `sys_menu` VALUES (188, 187, '查看', NULL, 'shopAdmin:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (189, 187, '添加', NULL, 'shopAdmin:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (190, 187, '修改', NULL, 'shopAdmin:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (191, 187, '删除', NULL, 'shopAdmin:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (192, 187, '评论回复', NULL, 'discuss:huifu', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (193, 187, '评论删除', NULL, 'discuss:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (194, 186, '商品分类', 'classifyAdmin', NULL, 1, 'peizhilb', 0);
INSERT INTO `sys_menu` VALUES (195, 194, '查看', NULL, 'classifyAdmin:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (196, 194, '添加', NULL, 'classifyAdmin:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (197, 194, '修改', NULL, 'classifyAdmin:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (198, 194, '删除', NULL, 'classifyAdmin:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (199, 186, '商品规格', 'specification', NULL, 1, 'peizhi', 0);
INSERT INTO `sys_menu` VALUES (200, 199, '查看', NULL, 'specification:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (201, 199, '添加', NULL, 'specification:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (202, 199, '修改', NULL, 'specification:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (203, 199, '删除', NULL, 'specification:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (204, 186, '商城首页装修', 'shopConfig', NULL, 1, 'sql', 0);
INSERT INTO `sys_menu` VALUES (205, 204, '查看', NULL, 'shopConfig:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (206, 204, '添加', NULL, 'shopConfig:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (207, 204, '修改', NULL, 'shopConfig:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (208, 204, '删除', NULL, 'shopConfig:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (209, 186, '自营订单', 'orderAdmin', NULL, 1, 'order', 0);
INSERT INTO `sys_menu` VALUES (210, 209, '查看', NULL, 'orderAdmin:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (211, 209, '退款', NULL, 'orderAdmin:refund', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (212, 209, '发货', NULL, 'orderAdmin:deliver', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (213, 186, '待处理订单', 'disposeOrder', NULL, 1, 'ordercenter', 0);
INSERT INTO `sys_menu` VALUES (214, 213, '查看', NULL, 'disposeOrder:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (215, 178, '删除', NULL, 'chatRecord:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (216, 0, '科室配置', 'Department', NULL, 1, 'peizhi', 5);
INSERT INTO `sys_menu` VALUES (217, 216, '查看', NULL, 'Department:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (218, 216, '添加', NULL, 'Department:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (219, 216, '修改', NULL, 'Department:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (220, 216, '删除', NULL, 'Department:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (221, 77, '删除', NULL, 'autonym:delete', 2, NULL, 0);

-- ----------------------------
-- Table structure for sys_oss
-- ----------------------------
DROP TABLE IF EXISTS `sys_oss`;
CREATE TABLE `sys_oss`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'URL地址',
  `create_date` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '文件上传' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oss
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user_id` bigint(20) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'super', 2, '2021-06-04 17:38:28');
INSERT INTO `sys_role` VALUES (4, '普通用户', '普通用户', 2, '2021-09-10 15:33:47');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NULL DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8037 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色与菜单对应关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (5433, 4, 33);
INSERT INTO `sys_role_menu` VALUES (5434, 4, 60);
INSERT INTO `sys_role_menu` VALUES (5435, 4, 90);
INSERT INTO `sys_role_menu` VALUES (5436, 4, 91);
INSERT INTO `sys_role_menu` VALUES (5437, 4, 110);
INSERT INTO `sys_role_menu` VALUES (5438, 4, 125);
INSERT INTO `sys_role_menu` VALUES (5439, 4, 164);
INSERT INTO `sys_role_menu` VALUES (5440, 4, 35);
INSERT INTO `sys_role_menu` VALUES (5441, 4, 36);
INSERT INTO `sys_role_menu` VALUES (5442, 4, 37);
INSERT INTO `sys_role_menu` VALUES (5443, 4, 42);
INSERT INTO `sys_role_menu` VALUES (5444, 4, 43);
INSERT INTO `sys_role_menu` VALUES (5445, 4, 51);
INSERT INTO `sys_role_menu` VALUES (5446, 4, 62);
INSERT INTO `sys_role_menu` VALUES (5447, 4, 63);
INSERT INTO `sys_role_menu` VALUES (5448, 4, 64);
INSERT INTO `sys_role_menu` VALUES (5449, 4, 108);
INSERT INTO `sys_role_menu` VALUES (5450, 4, 109);
INSERT INTO `sys_role_menu` VALUES (5451, 4, 155);
INSERT INTO `sys_role_menu` VALUES (5452, 4, 156);
INSERT INTO `sys_role_menu` VALUES (5453, 4, 165);
INSERT INTO `sys_role_menu` VALUES (5454, 4, 104);
INSERT INTO `sys_role_menu` VALUES (5455, 4, 105);
INSERT INTO `sys_role_menu` VALUES (5456, 4, 106);
INSERT INTO `sys_role_menu` VALUES (5457, 4, 162);
INSERT INTO `sys_role_menu` VALUES (5458, 4, 163);
INSERT INTO `sys_role_menu` VALUES (5459, 4, 73);
INSERT INTO `sys_role_menu` VALUES (5460, 4, 74);
INSERT INTO `sys_role_menu` VALUES (5461, 4, 75);
INSERT INTO `sys_role_menu` VALUES (5462, 4, 119);
INSERT INTO `sys_role_menu` VALUES (5463, 4, 120);
INSERT INTO `sys_role_menu` VALUES (5464, 4, 121);
INSERT INTO `sys_role_menu` VALUES (5465, 4, 123);
INSERT INTO `sys_role_menu` VALUES (5466, 4, 124);
INSERT INTO `sys_role_menu` VALUES (5467, 4, 127);
INSERT INTO `sys_role_menu` VALUES (5468, 4, 128);
INSERT INTO `sys_role_menu` VALUES (5469, 4, 129);
INSERT INTO `sys_role_menu` VALUES (5470, 4, 136);
INSERT INTO `sys_role_menu` VALUES (5471, 4, 137);
INSERT INTO `sys_role_menu` VALUES (5472, 4, 77);
INSERT INTO `sys_role_menu` VALUES (5473, 4, 78);
INSERT INTO `sys_role_menu` VALUES (5474, 4, 92);
INSERT INTO `sys_role_menu` VALUES (5475, 4, 93);
INSERT INTO `sys_role_menu` VALUES (5476, 4, 172);
INSERT INTO `sys_role_menu` VALUES (5477, 4, 112);
INSERT INTO `sys_role_menu` VALUES (5478, 4, 113);
INSERT INTO `sys_role_menu` VALUES (5479, 4, 114);
INSERT INTO `sys_role_menu` VALUES (5480, 4, 141);
INSERT INTO `sys_role_menu` VALUES (5481, 4, 142);
INSERT INTO `sys_role_menu` VALUES (5482, 4, 143);
INSERT INTO `sys_role_menu` VALUES (5483, 4, 144);
INSERT INTO `sys_role_menu` VALUES (5484, 4, 145);
INSERT INTO `sys_role_menu` VALUES (5485, 4, 146);
INSERT INTO `sys_role_menu` VALUES (5486, 4, 147);
INSERT INTO `sys_role_menu` VALUES (5487, 4, 153);
INSERT INTO `sys_role_menu` VALUES (5488, 4, 154);
INSERT INTO `sys_role_menu` VALUES (5489, 4, 158);
INSERT INTO `sys_role_menu` VALUES (5490, 4, 167);
INSERT INTO `sys_role_menu` VALUES (5491, 4, 170);
INSERT INTO `sys_role_menu` VALUES (5492, 4, 171);
INSERT INTO `sys_role_menu` VALUES (5493, 4, 58);
INSERT INTO `sys_role_menu` VALUES (5494, 4, 132);
INSERT INTO `sys_role_menu` VALUES (5495, 4, 95);
INSERT INTO `sys_role_menu` VALUES (5496, 4, 15);
INSERT INTO `sys_role_menu` VALUES (5497, 4, 19);
INSERT INTO `sys_role_menu` VALUES (5498, 4, 23);
INSERT INTO `sys_role_menu` VALUES (5499, 4, -666666);
INSERT INTO `sys_role_menu` VALUES (5500, 4, 32);
INSERT INTO `sys_role_menu` VALUES (5501, 4, 34);
INSERT INTO `sys_role_menu` VALUES (5502, 4, 41);
INSERT INTO `sys_role_menu` VALUES (5503, 4, 50);
INSERT INTO `sys_role_menu` VALUES (5504, 4, 103);
INSERT INTO `sys_role_menu` VALUES (5505, 4, 72);
INSERT INTO `sys_role_menu` VALUES (5506, 4, 118);
INSERT INTO `sys_role_menu` VALUES (5507, 4, 126);
INSERT INTO `sys_role_menu` VALUES (5508, 4, 111);
INSERT INTO `sys_role_menu` VALUES (5509, 4, 140);
INSERT INTO `sys_role_menu` VALUES (5510, 4, 157);
INSERT INTO `sys_role_menu` VALUES (5511, 4, 166);
INSERT INTO `sys_role_menu` VALUES (5512, 4, 57);
INSERT INTO `sys_role_menu` VALUES (5513, 4, 102);
INSERT INTO `sys_role_menu` VALUES (5514, 4, 131);
INSERT INTO `sys_role_menu` VALUES (5515, 4, 94);
INSERT INTO `sys_role_menu` VALUES (5516, 4, 2);
INSERT INTO `sys_role_menu` VALUES (5517, 4, 3);
INSERT INTO `sys_role_menu` VALUES (5518, 4, 4);
INSERT INTO `sys_role_menu` VALUES (7856, 1, 33);
INSERT INTO `sys_role_menu` VALUES (7857, 1, 32);
INSERT INTO `sys_role_menu` VALUES (7858, 1, 60);
INSERT INTO `sys_role_menu` VALUES (7859, 1, 61);
INSERT INTO `sys_role_menu` VALUES (7860, 1, 90);
INSERT INTO `sys_role_menu` VALUES (7861, 1, 91);
INSERT INTO `sys_role_menu` VALUES (7862, 1, 110);
INSERT INTO `sys_role_menu` VALUES (7863, 1, 125);
INSERT INTO `sys_role_menu` VALUES (7864, 1, 164);
INSERT INTO `sys_role_menu` VALUES (7865, 1, 180);
INSERT INTO `sys_role_menu` VALUES (7866, 1, 34);
INSERT INTO `sys_role_menu` VALUES (7867, 1, 35);
INSERT INTO `sys_role_menu` VALUES (7868, 1, 36);
INSERT INTO `sys_role_menu` VALUES (7869, 1, 37);
INSERT INTO `sys_role_menu` VALUES (7870, 1, 39);
INSERT INTO `sys_role_menu` VALUES (7871, 1, 40);
INSERT INTO `sys_role_menu` VALUES (7872, 1, 41);
INSERT INTO `sys_role_menu` VALUES (7873, 1, 42);
INSERT INTO `sys_role_menu` VALUES (7874, 1, 43);
INSERT INTO `sys_role_menu` VALUES (7875, 1, 69);
INSERT INTO `sys_role_menu` VALUES (7876, 1, 70);
INSERT INTO `sys_role_menu` VALUES (7877, 1, 71);
INSERT INTO `sys_role_menu` VALUES (7878, 1, 50);
INSERT INTO `sys_role_menu` VALUES (7879, 1, 51);
INSERT INTO `sys_role_menu` VALUES (7880, 1, 52);
INSERT INTO `sys_role_menu` VALUES (7881, 1, 53);
INSERT INTO `sys_role_menu` VALUES (7882, 1, 54);
INSERT INTO `sys_role_menu` VALUES (7883, 1, 62);
INSERT INTO `sys_role_menu` VALUES (7884, 1, 63);
INSERT INTO `sys_role_menu` VALUES (7885, 1, 64);
INSERT INTO `sys_role_menu` VALUES (7886, 1, 108);
INSERT INTO `sys_role_menu` VALUES (7887, 1, 109);
INSERT INTO `sys_role_menu` VALUES (7888, 1, 155);
INSERT INTO `sys_role_menu` VALUES (7889, 1, 156);
INSERT INTO `sys_role_menu` VALUES (7890, 1, 165);
INSERT INTO `sys_role_menu` VALUES (7891, 1, 103);
INSERT INTO `sys_role_menu` VALUES (7892, 1, 104);
INSERT INTO `sys_role_menu` VALUES (7893, 1, 105);
INSERT INTO `sys_role_menu` VALUES (7894, 1, 106);
INSERT INTO `sys_role_menu` VALUES (7895, 1, 107);
INSERT INTO `sys_role_menu` VALUES (7896, 1, 162);
INSERT INTO `sys_role_menu` VALUES (7897, 1, 163);
INSERT INTO `sys_role_menu` VALUES (7898, 1, 216);
INSERT INTO `sys_role_menu` VALUES (7899, 1, 217);
INSERT INTO `sys_role_menu` VALUES (7900, 1, 218);
INSERT INTO `sys_role_menu` VALUES (7901, 1, 219);
INSERT INTO `sys_role_menu` VALUES (7902, 1, 220);
INSERT INTO `sys_role_menu` VALUES (7903, 1, 72);
INSERT INTO `sys_role_menu` VALUES (7904, 1, 73);
INSERT INTO `sys_role_menu` VALUES (7905, 1, 74);
INSERT INTO `sys_role_menu` VALUES (7906, 1, 75);
INSERT INTO `sys_role_menu` VALUES (7907, 1, 76);
INSERT INTO `sys_role_menu` VALUES (7908, 1, 118);
INSERT INTO `sys_role_menu` VALUES (7909, 1, 119);
INSERT INTO `sys_role_menu` VALUES (7910, 1, 120);
INSERT INTO `sys_role_menu` VALUES (7911, 1, 121);
INSERT INTO `sys_role_menu` VALUES (7912, 1, 122);
INSERT INTO `sys_role_menu` VALUES (7913, 1, 123);
INSERT INTO `sys_role_menu` VALUES (7914, 1, 124);
INSERT INTO `sys_role_menu` VALUES (7915, 1, 126);
INSERT INTO `sys_role_menu` VALUES (7916, 1, 127);
INSERT INTO `sys_role_menu` VALUES (7917, 1, 128);
INSERT INTO `sys_role_menu` VALUES (7918, 1, 129);
INSERT INTO `sys_role_menu` VALUES (7919, 1, 130);
INSERT INTO `sys_role_menu` VALUES (7920, 1, 136);
INSERT INTO `sys_role_menu` VALUES (7921, 1, 137);
INSERT INTO `sys_role_menu` VALUES (7922, 1, 181);
INSERT INTO `sys_role_menu` VALUES (7923, 1, 182);
INSERT INTO `sys_role_menu` VALUES (7924, 1, 183);
INSERT INTO `sys_role_menu` VALUES (7925, 1, 184);
INSERT INTO `sys_role_menu` VALUES (7926, 1, 185);
INSERT INTO `sys_role_menu` VALUES (7927, 1, 77);
INSERT INTO `sys_role_menu` VALUES (7928, 1, 78);
INSERT INTO `sys_role_menu` VALUES (7929, 1, 92);
INSERT INTO `sys_role_menu` VALUES (7930, 1, 93);
INSERT INTO `sys_role_menu` VALUES (7931, 1, 172);
INSERT INTO `sys_role_menu` VALUES (7932, 1, 221);
INSERT INTO `sys_role_menu` VALUES (7933, 1, 111);
INSERT INTO `sys_role_menu` VALUES (7934, 1, 112);
INSERT INTO `sys_role_menu` VALUES (7935, 1, 113);
INSERT INTO `sys_role_menu` VALUES (7936, 1, 114);
INSERT INTO `sys_role_menu` VALUES (7937, 1, 115);
INSERT INTO `sys_role_menu` VALUES (7938, 1, 186);
INSERT INTO `sys_role_menu` VALUES (7939, 1, 187);
INSERT INTO `sys_role_menu` VALUES (7940, 1, 188);
INSERT INTO `sys_role_menu` VALUES (7941, 1, 189);
INSERT INTO `sys_role_menu` VALUES (7942, 1, 190);
INSERT INTO `sys_role_menu` VALUES (7943, 1, 191);
INSERT INTO `sys_role_menu` VALUES (7944, 1, 192);
INSERT INTO `sys_role_menu` VALUES (7945, 1, 193);
INSERT INTO `sys_role_menu` VALUES (7946, 1, 194);
INSERT INTO `sys_role_menu` VALUES (7947, 1, 195);
INSERT INTO `sys_role_menu` VALUES (7948, 1, 196);
INSERT INTO `sys_role_menu` VALUES (7949, 1, 197);
INSERT INTO `sys_role_menu` VALUES (7950, 1, 198);
INSERT INTO `sys_role_menu` VALUES (7951, 1, 199);
INSERT INTO `sys_role_menu` VALUES (7952, 1, 200);
INSERT INTO `sys_role_menu` VALUES (7953, 1, 201);
INSERT INTO `sys_role_menu` VALUES (7954, 1, 202);
INSERT INTO `sys_role_menu` VALUES (7955, 1, 203);
INSERT INTO `sys_role_menu` VALUES (7956, 1, 204);
INSERT INTO `sys_role_menu` VALUES (7957, 1, 205);
INSERT INTO `sys_role_menu` VALUES (7958, 1, 206);
INSERT INTO `sys_role_menu` VALUES (7959, 1, 207);
INSERT INTO `sys_role_menu` VALUES (7960, 1, 208);
INSERT INTO `sys_role_menu` VALUES (7961, 1, 209);
INSERT INTO `sys_role_menu` VALUES (7962, 1, 210);
INSERT INTO `sys_role_menu` VALUES (7963, 1, 211);
INSERT INTO `sys_role_menu` VALUES (7964, 1, 212);
INSERT INTO `sys_role_menu` VALUES (7965, 1, 213);
INSERT INTO `sys_role_menu` VALUES (7966, 1, 214);
INSERT INTO `sys_role_menu` VALUES (7967, 1, 116);
INSERT INTO `sys_role_menu` VALUES (7968, 1, 80);
INSERT INTO `sys_role_menu` VALUES (7969, 1, 81);
INSERT INTO `sys_role_menu` VALUES (7970, 1, 82);
INSERT INTO `sys_role_menu` VALUES (7971, 1, 83);
INSERT INTO `sys_role_menu` VALUES (7972, 1, 84);
INSERT INTO `sys_role_menu` VALUES (7973, 1, 85);
INSERT INTO `sys_role_menu` VALUES (7974, 1, 86);
INSERT INTO `sys_role_menu` VALUES (7975, 1, 87);
INSERT INTO `sys_role_menu` VALUES (7976, 1, 88);
INSERT INTO `sys_role_menu` VALUES (7977, 1, 89);
INSERT INTO `sys_role_menu` VALUES (7978, 1, 140);
INSERT INTO `sys_role_menu` VALUES (7979, 1, 141);
INSERT INTO `sys_role_menu` VALUES (7980, 1, 142);
INSERT INTO `sys_role_menu` VALUES (7981, 1, 143);
INSERT INTO `sys_role_menu` VALUES (7982, 1, 144);
INSERT INTO `sys_role_menu` VALUES (7983, 1, 145);
INSERT INTO `sys_role_menu` VALUES (7984, 1, 146);
INSERT INTO `sys_role_menu` VALUES (7985, 1, 147);
INSERT INTO `sys_role_menu` VALUES (7986, 1, 153);
INSERT INTO `sys_role_menu` VALUES (7987, 1, 154);
INSERT INTO `sys_role_menu` VALUES (7988, 1, 173);
INSERT INTO `sys_role_menu` VALUES (7989, 1, 174);
INSERT INTO `sys_role_menu` VALUES (7990, 1, 175);
INSERT INTO `sys_role_menu` VALUES (7991, 1, 176);
INSERT INTO `sys_role_menu` VALUES (7992, 1, 177);
INSERT INTO `sys_role_menu` VALUES (7993, 1, 157);
INSERT INTO `sys_role_menu` VALUES (7994, 1, 158);
INSERT INTO `sys_role_menu` VALUES (7995, 1, 159);
INSERT INTO `sys_role_menu` VALUES (7996, 1, 160);
INSERT INTO `sys_role_menu` VALUES (7997, 1, 161);
INSERT INTO `sys_role_menu` VALUES (7998, 1, 178);
INSERT INTO `sys_role_menu` VALUES (7999, 1, 179);
INSERT INTO `sys_role_menu` VALUES (8000, 1, 215);
INSERT INTO `sys_role_menu` VALUES (8001, 1, 166);
INSERT INTO `sys_role_menu` VALUES (8002, 1, 167);
INSERT INTO `sys_role_menu` VALUES (8003, 1, 168);
INSERT INTO `sys_role_menu` VALUES (8004, 1, 169);
INSERT INTO `sys_role_menu` VALUES (8005, 1, 170);
INSERT INTO `sys_role_menu` VALUES (8006, 1, 171);
INSERT INTO `sys_role_menu` VALUES (8007, 1, 57);
INSERT INTO `sys_role_menu` VALUES (8008, 1, 58);
INSERT INTO `sys_role_menu` VALUES (8009, 1, 59);
INSERT INTO `sys_role_menu` VALUES (8010, 1, 102);
INSERT INTO `sys_role_menu` VALUES (8011, 1, 131);
INSERT INTO `sys_role_menu` VALUES (8012, 1, 132);
INSERT INTO `sys_role_menu` VALUES (8013, 1, 133);
INSERT INTO `sys_role_menu` VALUES (8014, 1, 134);
INSERT INTO `sys_role_menu` VALUES (8015, 1, 135);
INSERT INTO `sys_role_menu` VALUES (8016, 1, 94);
INSERT INTO `sys_role_menu` VALUES (8017, 1, 95);
INSERT INTO `sys_role_menu` VALUES (8018, 1, 96);
INSERT INTO `sys_role_menu` VALUES (8019, 1, 97);
INSERT INTO `sys_role_menu` VALUES (8020, 1, 98);
INSERT INTO `sys_role_menu` VALUES (8021, 1, 2);
INSERT INTO `sys_role_menu` VALUES (8022, 1, 15);
INSERT INTO `sys_role_menu` VALUES (8023, 1, 16);
INSERT INTO `sys_role_menu` VALUES (8024, 1, 17);
INSERT INTO `sys_role_menu` VALUES (8025, 1, 18);
INSERT INTO `sys_role_menu` VALUES (8026, 1, 3);
INSERT INTO `sys_role_menu` VALUES (8027, 1, 19);
INSERT INTO `sys_role_menu` VALUES (8028, 1, 20);
INSERT INTO `sys_role_menu` VALUES (8029, 1, 21);
INSERT INTO `sys_role_menu` VALUES (8030, 1, 22);
INSERT INTO `sys_role_menu` VALUES (8031, 1, 4);
INSERT INTO `sys_role_menu` VALUES (8032, 1, 23);
INSERT INTO `sys_role_menu` VALUES (8033, 1, 24);
INSERT INTO `sys_role_menu` VALUES (8034, 1, 25);
INSERT INTO `sys_role_menu` VALUES (8035, 1, 26);
INSERT INTO `sys_role_menu` VALUES (8036, 1, -666666);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '盐',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint(4) NULL DEFAULT NULL COMMENT '状态  0：禁用   1：正常',
  `create_user_id` bigint(20) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '484613ca721ca5e1945ae50fb75e400ec09d85f5cbd1c56505ebd2771f74aa8d', 'YKJpTRPDurwTYVsIhd0P', 'root@163.com', '13612345678', 1, 1, '2016-11-11 11:11:11');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `role_id` bigint(20) NULL DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与角色对应关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (2, 4, 1);
INSERT INTO `sys_user_role` VALUES (3, 5, 1);
INSERT INTO `sys_user_role` VALUES (4, 6, 1);
INSERT INTO `sys_user_role` VALUES (5, 7, 1);
INSERT INTO `sys_user_role` VALUES (7, 9, 1);
INSERT INTO `sys_user_role` VALUES (8, 8, 1);
INSERT INTO `sys_user_role` VALUES (10, 11, 1);
INSERT INTO `sys_user_role` VALUES (16, 2, 1);
INSERT INTO `sys_user_role` VALUES (17, 13, 1);
INSERT INTO `sys_user_role` VALUES (22, 14, 1);
INSERT INTO `sys_user_role` VALUES (30, 1, 1);
INSERT INTO `sys_user_role` VALUES (31, 15, 1);
INSERT INTO `sys_user_role` VALUES (34, 16, 1);
INSERT INTO `sys_user_role` VALUES (35, 12, 4);
INSERT INTO `sys_user_role` VALUES (37, 18, 4);
INSERT INTO `sys_user_role` VALUES (38, 17, 1);
INSERT INTO `sys_user_role` VALUES (39, 10, 1);

-- ----------------------------
-- Table structure for sys_user_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_token`;
CREATE TABLE `sys_user_token`  (
  `user_id` bigint(20) NOT NULL,
  `token` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'token',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `token`(`token`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户Token' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_token
-- ----------------------------
INSERT INTO `sys_user_token` VALUES (2, '3fd5cf95b884d05be1864606e8ae939e', '2026-10-19 21:34:18', '2026-10-19 09:34:18');
INSERT INTO `sys_user_token` VALUES (10, '0e9f30c08373eab72d844936bd5f9472', '2025-11-08 01:22:12', '2025-11-07 13:22:12');
INSERT INTO `sys_user_token` VALUES (17, '092fc10ea59e6a0642f566668af6bc99', '2025-08-02 03:21:14', '2025-08-01 15:21:14');

-- ----------------------------
-- Table structure for tb_coupon
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon`;
CREATE TABLE `tb_coupon`  (
  `coupon_id` int(11) NOT NULL AUTO_INCREMENT,
  `coupon_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券图片',
  `valid_days` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '有效期天数',
  `min_money` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券抵扣金额',
  `delete_flag` int(1) NULL DEFAULT NULL COMMENT '是否删除 0未删除 1已删除',
  `is_enable` int(1) NULL DEFAULT NULL COMMENT '是否启用 0未启用 1已启用',
  `coupon_type` int(1) NULL DEFAULT NULL COMMENT '1新手赠送  3免费领取',
  `max_receive` int(11) NULL DEFAULT NULL COMMENT '最多领取或购买数量(0为不限制数量)',
  `coupon_num` int(11) NULL DEFAULT NULL COMMENT '优惠券数量(0为不限制数量)',
  PRIMARY KEY (`coupon_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '优惠券' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of tb_coupon
-- ----------------------------
INSERT INTO `tb_coupon` VALUES (1, '新人注册送优惠券', 'https://img1.baidu.com/it/u=3009731526,373851691&amp;fm=253&amp;fmt=auto&amp;app=138&amp;f=JPEG?w=800&amp;h=500', '7', '10.01', 10.00, 0, 1, 1, 1, 1);
INSERT INTO `tb_coupon` VALUES (6, '活动优惠券一', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/11/23/d72cf5127bb5663d188d45af1eb052af.png', '1', '8', 5.00, 0, 1, 3, 2, 1);
INSERT INTO `tb_coupon` VALUES (8, '测试优惠券', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/12/06/065a5b9dd00329fd7a3355f017a0717e.png', '1', '11', 10.00, 0, 1, 3, 2, 1);
INSERT INTO `tb_coupon` VALUES (9, '活动优惠券二', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/11/23/d72cf5127bb5663d188d45af1eb052af.png', '0', '0', 10.00, 0, 1, 3, 2, 1);
INSERT INTO `tb_coupon` VALUES (10, '活动优惠券三', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/11/23/d72cf5127bb5663d188d45af1eb052af.png', '0', '0', 10.00, 0, 1, 3, 0, 1);
INSERT INTO `tb_coupon` VALUES (11, '活动优惠券四', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/11/23/d72cf5127bb5663d188d45af1eb052af.png', '0', '0', 10.00, 0, 1, 3, 0, 1);
INSERT INTO `tb_coupon` VALUES (12, '活动优惠券五', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/11/23/d72cf5127bb5663d188d45af1eb052af.png', '0', '0', 10.00, 0, 1, 3, 0, 1);
INSERT INTO `tb_coupon` VALUES (13, '普通用户邀请赠送优惠券', 'https://peizhen.xianmaxiong.com/file/uploadPath/2023/04/18/f1adc5c74232ac0b4bf12f66a505918a.jpg', '7', '5.01', 5.00, 0, 1, 3, 1, 1);
INSERT INTO `tb_coupon` VALUES (14, '测试充值配置', 'https://peizhenv6.xianmaxiong.com/file/uploadPath/2023/05/29/ebf470857f6ded6c5700231aa653ce95.jpg', '1', '10', 5.00, 0, 1, 3, 1, 1);
INSERT INTO `tb_coupon` VALUES (15, '测试', 'https://zxwz.xianmxkj.com/file/uploadPath/2025/11/24/63392a699bd9783f1c795547e5304137.png', '0', '121', 120.00, 0, 1, 3, 0, 10);

-- ----------------------------
-- Table structure for tb_coupon_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon_user`;
CREATE TABLE `tb_coupon_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `coupon_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券图片',
  `create_time` datetime NULL DEFAULT NULL COMMENT '优惠券领取时间',
  `employ_time` datetime NULL DEFAULT NULL COMMENT '优惠券使用时间',
  `expiration_time` datetime NULL DEFAULT NULL COMMENT '优惠券过期时间',
  `min_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `status` int(11) NULL DEFAULT NULL COMMENT '优惠券状态 0正常  1已使用  2已失效',
  `valid_days` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '有效天数',
  `coupon_id` int(11) NULL DEFAULT NULL COMMENT '绑定的优惠券id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户优惠券' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of tb_coupon_user
-- ----------------------------
INSERT INTO `tb_coupon_user` VALUES (1, 116055, '活动优惠券一', 'https://kuaidi.xianmaxiong.com/file/uploadPath/2022/11/23/d72cf5127bb5663d188d45af1eb052af.png', '2023-09-15 11:41:07', '2025-07-22 14:07:26', '2025-09-16 11:41:07', 20.00, 16.00, 2, '180', 6);
INSERT INTO `tb_coupon_user` VALUES (2, 116056, '新人注册送优惠券', 'https://img1.baidu.com/it/u=3009731526,373851691&amp;fm=253&amp;fmt=auto&amp;app=138&amp;f=JPEG?w=800&amp;h=500', '2025-07-31 15:03:29', NULL, '2025-08-07 15:03:29', 10.01, 10.00, 2, '7', 1);
INSERT INTO `tb_coupon_user` VALUES (3, 116056, '测试', 'https://zxwz.xianmxkj.com/file/uploadPath/2025/11/24/63392a699bd9783f1c795547e5304137.png', '2025-11-24 11:55:26', NULL, NULL, 121.00, 120.00, 0, '0', 15);

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `user_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像',
  `sex` int(11) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(4) NULL DEFAULT NULL COMMENT '年龄',
  `open_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信小程序openId',
  `wx_open_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信AppOpenId',
  `account_open_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公众号openId',
  `shop_open_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅小程序openId',
  `shop_wx_open_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅微信AppOpenId',
  `shop_account_open_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅公众号openId',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '加密盐',
  `safety_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '保证金缴纳金额',
  `is_safety_money` int(1) NULL DEFAULT 0 COMMENT '是否已缴纳保证金0 否 1是',
  `balance` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '收益',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `apple_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '苹果id',
  `sys_phone` int(11) NULL DEFAULT NULL COMMENT '手机类型 1安卓 2ios',
  `status` int(11) NULL DEFAULT 1 COMMENT '状态 1正常 2禁用',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源',
  `invitation_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请码',
  `inviter_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请人邀请码',
  `clientid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'app消息推送',
  `zhi_fu_bao_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝名称',
  `zhi_fu_bao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `is_authentication` int(11) NULL DEFAULT 0 COMMENT '是否认证0否 1是',
  `wx_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信二维码',
  `rate` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '佣金',
  `zhi_rate` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '直属佣金',
  `fei_rate` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '非直属佣金',
  `user_type` int(1) NULL DEFAULT NULL COMMENT '用户类型 1用户 2医生',
  `final_score` double(10, 1) NULL DEFAULT 5.0 COMMENT '评分',
  `is_new_people` int(11) NULL DEFAULT 1 COMMENT '是否是新人 1是 0否',
  `shop_state` int(1) NULL DEFAULT 0 COMMENT '接单状态:0下线 1上线',
  `is_vip` int(1) NULL DEFAULT 0 COMMENT '是否是会员 0否 1是',
  `vip_expire_time` datetime NULL DEFAULT NULL COMMENT '到期时间',
  `is_promotion` int(11) NULL DEFAULT 0 COMMENT '是否推广员',
  `is_agent` int(11) NULL DEFAULT 0 COMMENT '是否代理',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 116073 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of tb_user
-- ----------------------------

-- ----------------------------
-- Table structure for user_certification
-- ----------------------------
DROP TABLE IF EXISTS `user_certification`;
CREATE TABLE `user_certification`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户实名认证id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `real_avatar` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '真实头像',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '认证姓名',
  `id_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '证件号码',
  `sex` int(1) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职称',
  `certificate_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '医师执业证书编号',
  `department_id` int(11) NULL DEFAULT NULL COMMENT '所属科室id',
  `hospital_id` int(11) NULL DEFAULT NULL COMMENT '医院id',
  `self_introduction` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '自我介绍',
  `id_card_front` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '身份证正面图片',
  `id_card_back` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '身份证背面图片',
  `certificate_image` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '执业证书图片',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `examine_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `examine_remarks` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '审核备注',
  `status` int(1) NULL DEFAULT NULL COMMENT '状态 0待审核 1审核通过 2审核未通过',
  `city` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '实名认证' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_certification
-- ----------------------------

-- ----------------------------
-- Table structure for user_money
-- ----------------------------
DROP TABLE IF EXISTS `user_money`;
CREATE TABLE `user_money`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '钱包id',
  `money` decimal(10, 2) UNSIGNED NULL DEFAULT 0.00 COMMENT '钱包金额',
  `user_id` bigint(11) NULL DEFAULT NULL COMMENT '用户id',
  `safety_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '保证金',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `safety_money_way` int(11) NULL DEFAULT NULL COMMENT '支付方式 1微信 2支付宝',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户钱包' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_money
-- ----------------------------

-- ----------------------------
-- Table structure for user_money_details
-- ----------------------------
DROP TABLE IF EXISTS `user_money_details`;
CREATE TABLE `user_money_details`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '钱包详情id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '邀请用户id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `classify` int(11) NULL DEFAULT NULL COMMENT '1.余额 2订单 3订单分成 4购买vip',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型（1增加 2.减少）',
  `state` int(11) NULL DEFAULT 1 COMMENT '状态 1待支付 2已到账 3取消',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `relation_id` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '关联id',
  `user_type` int(1) NULL DEFAULT NULL COMMENT '接收类型 1用户 2医生',
  `user_level` int(1) NULL DEFAULT NULL COMMENT '下级等级 1一级 2二级',
  `language_type` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言',
  `language_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 130 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '钱包详情' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_money_details
-- ----------------------------

-- ----------------------------
-- Table structure for vip_details
-- ----------------------------
DROP TABLE IF EXISTS `vip_details`;
CREATE TABLE `vip_details`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `vip_month_count` int(2) NULL DEFAULT NULL COMMENT '月数',
  `old_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员原价',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价格',
  `vip_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '会员名称',
  `is_enable` int(1) NULL DEFAULT 0 COMMENT '是否启用(1启用 0未启用)',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'vip配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of vip_details
-- ----------------------------
INSERT INTO `vip_details` VALUES (2, 1, 100.00, 0.10, '普通月卡', 1, 1, '2023-07-18 10:03:40');
INSERT INTO `vip_details` VALUES (3, 3, 300.00, 30.00, '普通季卡', 1, 2, '2023-07-14 11:15:27');
INSERT INTO `vip_details` VALUES (4, 6, 600.00, 60.00, '半年卡', 1, 3, '2023-07-14 11:15:41');
INSERT INTO `vip_details` VALUES (8, 12, NULL, 60.00, '年卡', 1, 3, NULL);

-- ----------------------------
-- Table structure for vip_privilege
-- ----------------------------
DROP TABLE IF EXISTS `vip_privilege`;
CREATE TABLE `vip_privilege`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '名称',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  `icon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图标',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `type` tinyint(1) NULL DEFAULT NULL COMMENT '1 用户特权 2医生特权',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '会员特权' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of vip_privilege
-- ----------------------------
INSERT INTO `vip_privilege` VALUES (1, '三甲医生问诊', '每月免费1次', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/1be2af0b150f89abefaab5463b33bf16.png', '2025-01-22 14:18:55', NULL, 1);
INSERT INTO `vip_privilege` VALUES (2, '图文咨询折扣', '8.8折 优惠不限次', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/4053b44d818d48743c59627d413639b6.png', '2025-01-22 14:32:53', NULL, 1);
INSERT INTO `vip_privilege` VALUES (3, '电话咨询折扣', '8.8折 优惠不限次', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/8ca4dec4255c6ff6ebad06e9bf99abfd.png', '2025-01-22 14:33:20', NULL, 1);
INSERT INTO `vip_privilege` VALUES (4, '在线问诊优惠券', '每月不定期发放', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/8a3edde999e7684c0afb7ef8dd7dc46e.png', '2025-01-22 14:33:47', NULL, 1);
INSERT INTO `vip_privilege` VALUES (5, '专属健康顾问', '免费预约，不限次数', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/64fbf443993c7a62a4857f8ffd9442d7.png', '2025-01-22 14:34:12', NULL, 1);
INSERT INTO `vip_privilege` VALUES (10, '优先置顶', '每月免费10天', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/2465d4c304a963e3beeae8d113dd698a.png', '2025-01-22 15:24:38', NULL, 2);
INSERT INTO `vip_privilege` VALUES (11, '图文优先推荐', '每月推10次', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/769ca853c7285f808db0ec5bafb8cc5c.png', '2025-01-22 15:24:58', NULL, 2);
INSERT INTO `vip_privilege` VALUES (12, '电话优先推荐', '每月推荐8次', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/44fef6d5a7c614eec7e50fd1d133a66c.png', '2025-01-22 15:25:18', NULL, 2);
INSERT INTO `vip_privilege` VALUES (13, '科普文章查阅', '来源同行专家', 'https://peizhen.xianmaxiong.com/file/uploadPath/2025/01/22/b0dfea024e31c212cdfc082f983d2833.png', '2025-01-22 15:25:47', NULL, 2);

SET FOREIGN_KEY_CHECKS = 1;
