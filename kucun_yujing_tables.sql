-- 药品库存预警功能相关表结构

-- 1. 药品库存预警阈值表
DROP TABLE IF EXISTS `yaopin_kucun_yujing_yuzhi`;
CREATE TABLE `yaopin_kucun_yujing_yuzhi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yaopin_id` bigint(20) NOT NULL COMMENT '药品ID，关联yaopinxinxi表',
  `yaopinmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '药品名称',
  `zuidi_kucun` int(11) NOT NULL DEFAULT 0 COMMENT '最低库存阈值',
  `zuigao_kucun` int(11) NULL DEFAULT 0 COMMENT '最高库存阈值(可选)',
  `beizhu` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `update_time` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_yaopin_id`(`yaopin_id`) USING BTREE,
  INDEX `idx_yaopinmingcheng`(`yaopinmingcheng`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '药品库存预警阈值表' ROW_FORMAT = Dynamic;

-- 2. 库存预警记录表
DROP TABLE IF EXISTS `kucun_yujing_jilu`;
CREATE TABLE `kucun_yujing_jilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yaopin_id` bigint(20) NOT NULL COMMENT '药品ID，关联yaopinxinxi表',
  `yaopinmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '药品名称',
  `dangqian_kucun` int(11) NOT NULL COMMENT '当前库存数量',
  `yujing_shijian` datetime(0) NOT NULL COMMENT '预警时间',
  `yujing_leixing` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '预警类型(低库存/过期预警)',
  `yujing_zhuangtai` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '未处理' COMMENT '预警状态(未处理/已处理)',
  `chuli_shijian` datetime(0) NULL DEFAULT NULL COMMENT '处理时间',
  `chuli_ren` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处理人',
  `chuli_beizhu` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处理备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_yaopin_id`(`yaopin_id`) USING BTREE,
  INDEX `idx_yujing_shijian`(`yujing_shijian`) USING BTREE,
  INDEX `idx_yujing_zhuangtai`(`yujing_zhuangtai`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '库存预警记录表' ROW_FORMAT = Dynamic;

-- 3. 采购建议清单表
DROP TABLE IF EXISTS `caigou_jianyi_qingdan`;
CREATE TABLE `caigou_jianyi_qingdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qingdan_bianhao` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '清单编号',
  `yaopin_id` bigint(20) NOT NULL COMMENT '药品ID，关联yaopinxinxi表',
  `yaopinmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '药品名称',
  `guige` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格',
  `danjia` double NULL DEFAULT NULL COMMENT '单价',
  `dangqian_kucun` int(11) NOT NULL COMMENT '当前库存',
  `zuidi_kucun` int(11) NOT NULL COMMENT '最低库存阈值',
  `jianyi_caigou_shuliang` int(11) NOT NULL COMMENT '建议采购数量',
  `yujisu_jine` double NULL DEFAULT NULL COMMENT '预计金额',
  `qingdan_zhuangtai` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '待处理' COMMENT '清单状态(待处理/已采购/已取消)',
  `caigou_shijian` datetime(0) NULL DEFAULT NULL COMMENT '采购时间',
  `caigou_ren` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '采购人',
  `beizhu` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_qingdan_bianhao`(`qingdan_bianhao`) USING BTREE,
  INDEX `idx_yaopin_id`(`yaopin_id`) USING BTREE,
  INDEX `idx_qingdan_zhuangtai`(`qingdan_zhuangtai`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '采购建议清单表' ROW_FORMAT = Dynamic;

-- 4. 修改药品信息表，添加预警相关字段
ALTER TABLE `yaopinxinxi` ADD COLUMN `zuidi_kucun_yuzhi` int(11) NULL DEFAULT 0 COMMENT '最低库存阈值' AFTER `beizhu`;
ALTER TABLE `yaopinxinxi` ADD COLUMN `yujing_zhuangtai` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '正常' COMMENT '预警状态(正常/低库存/即将过期)' AFTER `zuidi_kucun_yuzhi`;
ALTER TABLE `yaopinxinxi` ADD COLUMN `yujing_shijian` datetime(0) NULL DEFAULT NULL COMMENT '最后预警时间' AFTER `yujing_zhuangtai`;

-- 5. 插入一些示例数据
INSERT INTO `yaopin_kucun_yujing_yuzhi` (`yaopin_id`, `yaopinmingcheng`, `zuidi_kucun`, `zuigao_kucun`, `beizhu`) VALUES
(1, '药品名称1', 5, 100, '常用药品，保持充足库存'),
(2, '药品名称2', 10, 200, '季节性药品，需求量较大'),
(3, '药品名称3', 3, 50, '特殊药品，按需采购'),
(4, '药品名称4', 8, 150, '常备药品'),
(5, '药品名称5', 15, 300, '高频使用药品');

-- 更新药品信息表中的最低库存阈值
UPDATE `yaopinxinxi` SET `zuidi_kucun_yuzhi` = 5 WHERE `id` = 1;
UPDATE `yaopinxinxi` SET `zuidi_kucun_yuzhi` = 10 WHERE `id` = 2;
UPDATE `yaopinxinxi` SET `zuidi_kucun_yuzhi` = 3 WHERE `id` = 3;
UPDATE `yaopinxinxi` SET `zuidi_kucun_yuzhi` = 8 WHERE `id` = 4;
UPDATE `yaopinxinxi` SET `zuidi_kucun_yuzhi` = 15 WHERE `id` = 5;