package com.cl.entity.view;

import com.cl.entity.CaigoujianyiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

@TableName("caigoujianyi")
public class CaigoujianyiView  extends CaigoujianyiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CaigoujianyiView(){
	}
 
 	public CaigoujianyiView(CaigoujianyiEntity caigoujianyiEntity){
 	try {
			BeanUtils.copyProperties(this, caigoujianyiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
 		
	}



}
