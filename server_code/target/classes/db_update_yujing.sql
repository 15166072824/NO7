-- =============================================
-- 药品库存智能预警功能数据库更新脚本
-- =============================================

-- 1. 在药品信息表中添加最低库存阈值字段
ALTER TABLE `yaopinxinxi` ADD COLUMN `zuidikucun` int(11) NULL DEFAULT 10 COMMENT '最低库存阈值' AFTER `kucun`;

-- 2. 创建药品预警记录表
DROP TABLE IF EXISTS `yaopinyujing`;
CREATE TABLE `yaopinyujing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yaopinid` bigint(20) NULL DEFAULT NULL COMMENT '药品ID',
  `yaopinmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '药品名称',
  `dangqiankucun` int(11) NULL DEFAULT NULL COMMENT '当前库存',
  `zuidikucun` int(11) NULL DEFAULT NULL COMMENT '最低库存阈值',
  `yujingleixing` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '预警类型(库存不足/库存过低)',
  `yujingzhuangtai` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '未处理' COMMENT '预警状态(未处理/已处理)',
  `yujingtime` datetime(0) NULL DEFAULT NULL COMMENT '预警时间',
  `chulitime` datetime(0) NULL DEFAULT NULL COMMENT '处理时间',
  `chulibeizhu` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处理备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '药品预警记录' ROW_FORMAT = Dynamic;

-- 3. 创建采购建议清单表
DROP TABLE IF EXISTS `caigoujianyi`;
CREATE TABLE `caigoujianyi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yaopinid` bigint(20) NULL DEFAULT NULL COMMENT '药品ID',
  `yaopinmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '药品名称',
  `guige` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格',
  `dangqiankucun` int(11) NULL DEFAULT NULL COMMENT '当前库存',
  `zuidikucun` int(11) NULL DEFAULT NULL COMMENT '最低库存阈值',
  `jianyicaigouliang` int(11) NULL DEFAULT NULL COMMENT '建议采购量',
  `danjia` double NULL DEFAULT NULL COMMENT '单价',
  `yujijine` double NULL DEFAULT NULL COMMENT '预计金额',
  `jianyitime` datetime(0) NULL DEFAULT NULL COMMENT '建议时间',
  `jianyizhuangtai` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待采购' COMMENT '建议状态(待采购/已采购/已忽略)',
  `caigoutime` datetime(0) NULL DEFAULT NULL COMMENT '采购时间',
  `beizhu` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '采购建议清单' ROW_FORMAT = Dynamic;

-- 4. 更新现有药品数据的最低库存阈值默认值
UPDATE `yaopinxinxi` SET `zuidikucun` = 10 WHERE `zuidikucun` IS NULL;

-- 5. 添加菜单权限（药品预警和采购建议）
-- 注意：以下SQL需要根据实际菜单JSON结构进行调整
-- 药品预警菜单项
INSERT INTO `menu` (`id`, `addtime`, `menujson`) VALUES 
(2, NOW(), '[{"backMenu":[{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-send","buttons":["新增","查看","修改","删除"],"classname":"users","menu":"管理员","menuJump":"列表","tableName":"users"},{"allButtons":["新增","查看","修改","删除","私信"],"appFrontIcon":"cuIcon-pic","buttons":["新增","查看","修改","删除"],"classname":"yonghu","menu":"用户","menuJump":"列表","tableName":"yonghu"},{"allButtons":["新增","查看","修改","删除","私信","预约"],"appFrontIcon":"cuIcon-addressbook","buttons":["新增","查看","修改","删除"],"classname":"yisheng","menu":"医生","menuJump":"列表","tableName":"yisheng"}],"fontClass":"icon-user7","menu":"用户管理","unicode":"&#xef9d;"},{"child":[{"allButtons":["新增","查看","修改","删除","药品库存统计","首页总数","首页统计","入库","出库"],"appFrontIcon":"cuIcon-qrcode","buttons":["新增","查看","修改","删除","药品库存统计","首页总数","首页统计","入库","出库"],"classname":"yaopinxinxi","menu":"药品信息","menuJump":"列表","tableName":"yaopinxinxi"}],"fontClass":"icon-common47","menu":"药品信息管理","unicode":"&#xef63;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-circle","buttons":["查看","修改","删除"],"classname":"rukujilu","menu":"入库记录","menuJump":"列表","tableName":"rukujilu"}],"fontClass":"icon-common44","menu":"入库记录管理","unicode":"&#xef28;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-attentionfavor","buttons":["查看","修改","删除"],"classname":"chukujilu","menu":"出库记录","menuJump":"列表","tableName":"chukujilu"}],"fontClass":"icon-common1","menu":"出库记录管理","unicode":"&#xeda3;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-news","buttons":["新增","查看","修改","删除"],"classname":"yaopinyujing","menu":"药品预警","menuJump":"列表","tableName":"yaopinyujing"}],"fontClass":"icon-common2","menu":"药品预警管理","unicode":"&#xeda4;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-cart","buttons":["新增","查看","修改","删除"],"classname":"caigoujianyi","menu":"采购建议","menuJump":"列表","tableName":"caigoujianyi"}],"fontClass":"icon-common3","menu":"采购建议管理","unicode":"&#xeda5;"},{"child":[{"allButtons":["新增","查看","修改","删除","审核","医生预约统计","首页总数","首页统计","通知"],"appFrontIcon":"cuIcon-flashlightopen","buttons":["查看","修改","删除","医生预约统计","首页总数","首页统计"],"classname":"yishengyuyue","menu":"医生预约","menuJump":"列表","tableName":"yishengyuyue"}],"fontClass":"icon-common38","menu":"医生预约管理","unicode":"&#xeeb2;"},{"child":[{"allButtons":["新增","查看","修改","删除","签到"],"appFrontIcon":"cuIcon-pic","buttons":["查看","修改","删除"],"classname":"jiuzhentongzhi","menu":"就诊通知","menuJump":"列表","tableName":"jiuzhentongzhi"}],"fontClass":"icon-common39","menu":"就诊通知管理","unicode":"&#xeeba;"},{"child":[{"allButtons":["新增","查看","修改","删除","诊断"],"appFrontIcon":"cuIcon-present","buttons":["查看","修改","删除"],"classname":"jiuzhenqiandao","menu":"就诊签到","menuJump":"列表","tableName":"jiuzhenqiandao"}],"fontClass":"icon-common36","menu":"就诊签到管理","unicode":"&#xee9f;"},{"child":[{"allButtons":["新增","查看","修改","删除","开方"],"appFrontIcon":"cuIcon-vip","buttons":["查看","修改","删除"],"classname":"zhenduanbingli","menu":"诊断病历","menuJump":"列表","tableName":"zhenduanbingli"}],"fontClass":"icon-common45","menu":"诊断病历管理","unicode":"&#xef3b;"},{"child":[{"allButtons":["新增","查看","修改","删除","支付","缴费统计","首页总数","首页统计"],"appFrontIcon":"cuIcon-phone","buttons":["查看","修改","删除","缴费统计","首页总数","首页统计"],"classname":"chufangxinxi","menu":"处方信息","menuJump":"列表","tableName":"chufangxinxi"}],"fontClass":"icon-common20","menu":"处方信息管理","unicode":"&#xee02;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-cardboard","buttons":["新增","查看","修改","删除"],"classname":"paibanxinxi","menu":"排班信息","menuJump":"列表","tableName":"paibanxinxi"}],"fontClass":"icon-common7","menu":"排班信息管理","unicode":"&#xedb4;"},{"child":[{"allButtons":["新增","查看","修改","删除","回复"],"appFrontIcon":"cuIcon-keyboard","buttons":["查看","修改","删除","回复"],"classname":"messages","menu":"反馈建议","menuJump":"列表","tableName":"messages"}],"fontClass":"icon-common33","menu":"反馈建议管理","unicode":"&#xee6a;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-copy","buttons":["查看","修改"],"classname":"config","menu":"轮播图","menuJump":"列表","tableName":"config"},{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-goodsnew","buttons":["新增","查看","修改","删除"],"classname":"news","menu":"健康知识","menuJump":"列表","tableName":"news"},{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-rank","buttons":["查看","修改","删除"],"classname":"syslog","menu":"操作日志","menuJump":"列表","tableName":"syslog"},{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-present","buttons":["新增","查看","修改","删除"],"classname":"friendshipLink","menu":"友情链接","menuJump":"列表","tableName":"friendship_link"}],"fontClass":"icon-common41","menu":"系统管理","unicode":"&#xeede;"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-vipcard","buttons":["查看","私信","预约"],"classname":"yisheng","menu":"医生","menuJump":"列表","tableName":"yisheng"}],"menu":"医生"},{"child":[{"appFrontIcon":"cuIcon-camera","buttons":["查看","新增"],"classname":"messages","menu":"反馈建议","menuJump":"列表","tableName":"messages"}],"menu":"反馈建议"},{"child":[{"appFrontIcon":"cuIcon-brand","buttons":["查看"],"classname":"news","menu":"健康知识","menuJump":"列表","tableName":"news"}],"menu":"公告资讯"}],"hasBackLogin":"是","hasBackRegister":"否","hasFrontLogin":"否","hasFrontRegister":"否","pathName":"users","roleName":"管理员","tableName":"users"}]');
