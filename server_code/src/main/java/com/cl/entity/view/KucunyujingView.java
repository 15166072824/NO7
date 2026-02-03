package com.cl.entity.view;

import com.cl.entity.KucunyujingEntity;

import java.io.Serializable;

/**
 * 库存预警记录
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 */
public class KucunyujingView extends KucunyujingEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public KucunyujingView() {
    }

    public KucunyujingView(KucunyujingEntity kucunyujingEntity) {
        try {
            org.apache.commons.beanutils.BeanUtils.copyProperties(this, kucunyujingEntity);
        } catch (IllegalAccessException | java.lang.reflect.InvocationTargetException e) {
            e.printStackTrace();
        }
    }
}
