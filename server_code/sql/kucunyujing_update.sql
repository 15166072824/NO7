-- 药品库存智能预警功能数据库更新脚本
-- 执行此脚本添加库存预警相关表和字段

-- 1. 添加药品信息表的最低库存阈值字段和预警状态字段
ALTER TABLE `yaopinxinxi`
ADD COLUMN IF NOT EXISTS `zuikucunshuliang` int(11) DEFAULT NULL COMMENT '最低库存阈值',
ADD COLUMN IF NOT EXISTS `shifouyujing` int(11) DEFAULT '0' COMMENT '是否预警（0：否，1：是）';

-- 2. 创建库存预警记录表
DROP TABLE IF EXISTS `kucunyujing`;
CREATE TABLE `kucunyujing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yaopinid` bigint(20) DEFAULT NULL COMMENT '药品id',
  `yaopinmingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '药品名称',
  `dangqiankucun` int(11) DEFAULT NULL COMMENT '当前库存',
  `zuikucunshuliang` int(11) DEFAULT NULL COMMENT '最低库存阈值',
  `yujingleixing` int(11) DEFAULT NULL COMMENT '预警类型（1：库存不足，2：库存积压）',
  `yujingzhuangtai` int(11) DEFAULT '0' COMMENT '预警状态（0：未处理，1：已处理）',
  `yujingshijian` datetime DEFAULT NULL COMMENT '预警时间',
  `chulishijian` datetime DEFAULT NULL COMMENT '处理时间',
  `chulibeizhu` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '处理备注',
  PRIMARY KEY (`id`),
  KEY `idx_yaopinid` (`yaopinid`),
  KEY `idx_yujingzhuangtai` (`yujingzhuangtai`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='库存预警记录';

-- 3. 更新菜单表，添加库存预警管理菜单
-- 注意：根据实际情况调整菜单ID
INSERT INTO `menu` (`addtime`, `menujson`) VALUES
(NOW(), '[{"backMenu":[{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-send","buttons":["新增","查看","修改","删除"],"classname":"users","menu":"管理员","menuJump":"列表","tableName":"users"},{"allButtons":["新增","查看","修改","删除","私信"],"appFrontIcon":"cuIcon-pic","buttons":["新增","查看","修改","删除"],"classname":"yonghu","menu":"用户","menuJump":"列表","tableName":"yonghu"},{"allButtons":["新增","查看","修改","删除","私信","预约"],"appFrontIcon":"cuIcon-addressbook","buttons":["新增","查看","修改","删除"],"classname":"yisheng","menu":"医生","menuJump":"列表","tableName":"yisheng"}],"fontClass":"icon-user7","menu":"用户管理","unicode":"&#xef9d;"},{"child":[{"allButtons":["新增","查看","修改","删除","药品库存统计","首页总数","首页统计","入库","出库","检查库存预警","采购建议","同步库存"],"appFrontIcon":"cuIcon-qrcode","buttons":["新增","查看","修改","删除","药品库存统计","首页总数","首页统计","入库","出库","检查库存预警","采购建议","同步库存"],"classname":"yaopinxinxi","menu":"药品信息","menuJump":"列表","tableName":"yaopinxinxi"}],"fontClass":"icon-common47","menu":"药品信息管理","unicode":"&#xef63;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-circle","buttons":["查看","修改","删除"],"classname":"rukujilu","menu":"入库记录","menuJump":"列表","tableName":"rukujilu"}],"fontClass":"icon-common44","menu":"入库记录管理","unicode":"&#xef28;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-attentionfavor","buttons":["查看","修改","删除"],"classname":"chukujilu","menu":"出库记录","menuJump":"列表","tableName":"chukujilu"}],"fontClass":"icon-common1","menu":"出库记录管理","unicode":"&#xeda3;"},{"child":[{"allButtons":["查看","修改","删除","处理"],"appFrontIcon":"cuIcon-warn","buttons":["查看","修改","删除","处理"],"classname":"kucunyujing","menu":"库存预警","menuJump":"列表","tableName":"kucunyujing"}],"fontClass":"icon-common25","menu":"库存预警管理","unicode":"&#xee28;"},{"child":[{"allButtons":["新增","查看","修改","删除","审核","医生预约统计","首页总数","首页统计","通知"],"appFrontIcon":"cuIcon-flashlightopen","buttons":["查看","修改","删除","医生预约统计","首页总数","首页统计"],"classname":"yishengyuyue","menu":"医生预约","menuJump":"列表","tableName":"yishengyuyue"}],"fontClass":"icon-common38","menu":"医生预约管理","unicode":"&#xeeb2;"},{"child":[{"allButtons":["新增","查看","修改","删除","签到"],"appFrontIcon":"cuIcon-pic","buttons":["查看","修改","删除"],"classname":"jiuzhentongzhi","menu":"就诊通知","menuJump":"列表","tableName":"jiuzhentongzhi"}],"fontClass":"icon-common39","menu":"就诊通知管理","unicode":"&#xeeba;"},{"child":[{"allButtons":["新增","查看","修改","删除","诊断"],"appFrontIcon":"cuIcon-present","buttons":["查看","修改","删除"],"classname":"jiuzhenqiandao","menu":"就诊签到","menuJump":"列表","tableName":"jiuzhenqiandao"}],"fontClass":"icon-common36","menu":"就诊签到管理","unicode":"&#xee9f;"},{"child":[{"allButtons":["新增","查看","修改","删除","开方"],"appFrontIcon":"cuIcon-vip","buttons":["查看","修改","删除"],"classname":"zhenduanbingli","menu":"诊断病历","menuJump":"列表","tableName":"zhenduanbingli"}],"fontClass":"icon-common45","menu":"诊断病历管理","unicode":"&#xef3b;"},{"child":[{"allButtons":["新增","查看","修改","删除","支付","缴费统计","首页总数","首页统计"],"appFrontIcon":"cuIcon-phone","buttons":["查看","修改","删除","缴费统计","首页总数","首页统计"],"classname":"chufangxinxi","menu":"处方信息","menuJump":"列表","tableName":"chufangxinxi"}],"fontClass":"icon-common20","menu":"处方信息管理","unicode":"&#xee02;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-cardboard","buttons":["新增","查看","修改","删除"],"classname":"paibanxinxi","menu":"排班信息","menuJump":"列表","tableName":"paibanxinxi"}],"fontClass":"icon-common7","menu":"排班信息管理","unicode":"&#xedb4;"},{"child":[{"allButtons":["新增","查看","修改","删除","回复"],"appFrontIcon":"cuIcon-keyboard","buttons":["查看","修改","删除","回复"],"classname":"messages","menu":"反馈建议","menuJump":"列表","tableName":"messages"}],"fontClass":"icon-common33","menu":"反馈建议管理","unicode":"&#xee6a;"},{"child":[{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-copy","buttons":["查看","修改"],"classname":"config","menu":"轮播图","menuJump":"列表","tableName":"config"},{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-goodsnew","buttons":["新增","查看","修改","删除"],"classname":"news","menu":"健康知识","menuJump":"列表","tableName":"news"},{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-rank","buttons":["查看","修改","删除"],"classname":"syslog","menu":"操作日志","menuJump":"列表","tableName":"syslog"},{"allButtons":["新增","查看","修改","删除"],"appFrontIcon":"cuIcon-present","buttons":["新增","查看","修改","删除"],"classname":"friendshipLink","menu":"友情链接","menuJump":"列表","tableName":"friendship_link"}],"fontClass":"icon-common41","menu":"系统管理","unicode":"&#xeede;"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-vipcard","buttons":["查看","私信","预约"],"classname":"yisheng","menu":"医生","menuJump":"列表","tableName":"yisheng"}],"menu":"医生"},{"child":[{"appFrontIcon":"cuIcon-camera","buttons":["查看","新增"],"classname":"messages","menu":"反馈建议","menuJump":"列表","tableName":"messages"}],"menu":"反馈建议"},{"child":[{"appFrontIcon":"cuIcon-brand","buttons":["查看"],"classname":"news","menu":"健康知识","menuJump":"列表","tableName":"news"}],"menu":"公告资讯"}],"hasBackLogin":"是","hasBackRegister":"否","hasFrontLogin":"否","hasFrontRegister":"否","pathName":"users","roleName":"管理员","tableName":"users"}]')
ON DUPLICATE KEY UPDATE `menujson` = VALUES(`menujson`);

-- 4. 添加一些测试数据（可选）
-- 更新部分药品的最低库存阈值
UPDATE `yaopinxinxi` SET `zuikucunshuliang` = 5 WHERE `id` IN (1, 2, 3);
UPDATE `yaopinxinxi` SET `zuikucunshuliang` = 10 WHERE `id` IN (4, 5, 6);
UPDATE `yaopinxinxi` SET `zuikucunshuliang` = 15 WHERE `id` IN (7, 8, 9, 10);

-- 5. 创建触发器（可选）- 当库存更新时自动检查预警
-- 注意：MySQL 5.7+ 支持此语法
DELIMITER //

CREATE TRIGGER IF NOT EXISTS `trg_check_kucun_warning`
AFTER UPDATE ON `yaopinxinxi`
FOR EACH ROW
BEGIN
    -- 如果库存低于阈值且未预警，则插入预警记录
    IF NEW.kucun < NEW.zuikucunshuliang AND NEW.shifouyujing = 0 THEN
        SET NEW.shifouyujing = 1;
    -- 如果库存恢复到阈值以上，则清除预警状态
    ELSEIF NEW.kucun >= NEW.zuikucunshuliang AND NEW.shifouyujing = 1 THEN
        SET NEW.shifouyujing = 0;
    END IF;
END//

DELIMITER ;
