package com.cl.entity.view;

import com.cl.entity.KucunyujingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

@TableName("kucunyujing")
public class KucunyujingView  extends KucunyujingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public KucunyujingView(){
	}
 
 	public KucunyujingView(KucunyujingEntity kucunyujingEntity){
 	try {
			BeanUtils.copyProperties(this, kucunyujingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
 		
	}



}
