package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 采购建议
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@TableName("caigoujianyi")
public class CaigoujianyiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public CaigoujianyiEntity() {
		
	}
	
	public CaigoujianyiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 药品名称
	 */
					
	private String yaopinmingcheng;
	
	/**
	 * 规格
	 */
					
	private String guige;
	
	/**
	 * 当前库存
	 */
					
	private Integer dangqiankucun;
	
	/**
	 * 最低库存阈值
	 */
					
	private Integer zuidikucun;
	
	/**
	 * 建议采购数量
	 */
					
	private Integer jianyicaigoushuliang;
	
	/**
	 * 平均月消耗量
	 */
					
	private Integer pingjunyuexiaohaoliang;
	
	/**
	 * 建议采购日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date jianyicaigouriqi;
	
	/**
	 * 建议说明
	 */
					
	private String jianyishuoming;
	
	/**
	 * 状态 0:待处理 1:已采购 2:已忽略
	 */
					
	private Integer zhuangtai;
	
	/**
	 * 生成时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date shengchengshijian;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：药品名称
	 */
	public void setYaopinmingcheng(String yaopinmingcheng) {
		this.yaopinmingcheng = yaopinmingcheng;
	}
	/**
	 * 获取：药品名称
	 */
	public String getYaopinmingcheng() {
		return yaopinmingcheng;
	}
	/**
	 * 设置：规格
	 */
	public void setGuige(String guige) {
		this.guige = guige;
	}
	/**
	 * 获取：规格
	 */
	public String getGuige() {
		return guige;
	}
	/**
	 * 设置：当前库存
	 */
	public void setDangqiankucun(Integer dangqiankucun) {
		this.dangqiankucun = dangqiankucun;
	}
	/**
	 * 获取：当前库存
	 */
	public Integer getDangqiankucun() {
		return dangqiankucun;
	}
	/**
	 * 设置：最低库存阈值
	 */
	public void setZuidikucun(Integer zuidikucun) {
		this.zuidikucun = zuidikucun;
	}
	/**
	 * 获取：最低库存阈值
	 */
	public Integer getZuidikucun() {
		return zuidikucun;
	}
	/**
	 * 设置：建议采购数量
	 */
	public void setJianyicaigoushuliang(Integer jianyicaigoushuliang) {
		this.jianyicaigoushuliang = jianyicaigoushuliang;
	}
	/**
	 * 获取：建议采购数量
	 */
	public Integer getJianyicaigoushuliang() {
		return jianyicaigoushuliang;
	}
	/**
	 * 设置：平均月消耗量
	 */
	public void setPingjunyuexiaohaoliang(Integer pingjunyuexiaohaoliang) {
		this.pingjunyuexiaohaoliang = pingjunyuexiaohaoliang;
	}
	/**
	 * 获取：平均月消耗量
	 */
	public Integer getPingjunyuexiaohaoliang() {
		return pingjunyuexiaohaoliang;
	}
	/**
	 * 设置：建议采购日期
	 */
	public void setJianyicaigouriqi(Date jianyicaigouriqi) {
		this.jianyicaigouriqi = jianyicaigouriqi;
	}
	/**
	 * 获取：建议采购日期
	 */
	public Date getJianyicaigouriqi() {
		return jianyicaigouriqi;
	}
	/**
	 * 设置：建议说明
	 */
	public void setJianyishuoming(String jianyishuoming) {
		this.jianyishuoming = jianyishuoming;
	}
	/**
	 * 获取：建议说明
	 */
	public String getJianyishuoming() {
		return jianyishuoming;
	}
	/**
	 * 设置：状态
	 */
	public void setZhuangtai(Integer zhuangtai) {
		this.zhuangtai = zhuangtai;
	}
	/**
	 * 获取：状态
	 */
	public Integer getZhuangtai() {
		return zhuangtai;
	}
	/**
	 * 设置：生成时间
	 */
	public void setShengchengshijian(Date shengchengshijian) {
		this.shengchengshijian = shengchengshijian;
	}
	/**
	 * 获取：生成时间
	 */
	public Date getShengchengshijian() {
		return shengchengshijian;
	}

}
