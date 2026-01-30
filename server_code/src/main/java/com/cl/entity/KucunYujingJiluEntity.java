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
 * 库存预警记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@TableName("kucun_yujing_jilu")
public class KucunYujingJiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public KucunYujingJiluEntity() {
		
	}
	
	public KucunYujingJiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 药品ID，关联yaopinxinxi表
	 */
					
	private Long yaopinId;
	
	/**
	 * 药品名称
	 */
					
	private String yaopinmingcheng;
	
	/**
	 * 当前库存数量
	 */
					
	private Integer dangqianKucun;
	
	/**
	 * 预警时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date yujingShijian;
	
	/**
	 * 预警类型(低库存/过期预警)
	 */
					
	private String yujingLeixing;
	
	/**
	 * 预警状态(未处理/已处理)
	 */
					
	private String yujingZhuangtai;
	
	/**
	 * 处理时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date chuliShijian;
	
	/**
	 * 处理人
	 */
					
	private String chuliRen;
	
	/**
	 * 处理备注
	 */
					
	private String chuliBeizhu;
	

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
	 * 设置：药品ID，关联yaopinxinxi表
	 */
	public void setYaopinId(Long yaopinId) {
		this.yaopinId = yaopinId;
	}
	/**
	 * 获取：药品ID，关联yaopinxinxi表
	 */
	public Long getYaopinId() {
		return yaopinId;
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
	 * 设置：当前库存数量
	 */
	public void setDangqianKucun(Integer dangqianKucun) {
		this.dangqianKucun = dangqianKucun;
	}
	/**
	 * 获取：当前库存数量
	 */
	public Integer getDangqianKucun() {
		return dangqianKucun;
	}
	/**
	 * 设置：预警时间
	 */
	public void setYujingShijian(Date yujingShijian) {
		this.yujingShijian = yujingShijian;
	}
	/**
	 * 获取：预警时间
	 */
	public Date getYujingShijian() {
		return yujingShijian;
	}
	/**
	 * 设置：预警类型(低库存/过期预警)
	 */
	public void setYujingLeixing(String yujingLeixing) {
		this.yujingLeixing = yujingLeixing;
	}
	/**
	 * 获取：预警类型(低库存/过期预警)
	 */
	public String getYujingLeixing() {
		return yujingLeixing;
	}
	/**
	 * 设置：预警状态(未处理/已处理)
	 */
	public void setYujingZhuangtai(String yujingZhuangtai) {
		this.yujingZhuangtai = yujingZhuangtai;
	}
	/**
	 * 获取：预警状态(未处理/已处理)
	 */
	public String getYujingZhuangtai() {
		return yujingZhuangtai;
	}
	/**
	 * 设置：处理时间
	 */
	public void setChuliShijian(Date chuliShijian) {
		this.chuliShijian = chuliShijian;
	}
	/**
	 * 获取：处理时间
	 */
	public Date getChuliShijian() {
		return chuliShijian;
	}
	/**
	 * 设置：处理人
	 */
	public void setChuliRen(String chuliRen) {
		this.chuliRen = chuliRen;
	}
	/**
	 * 获取：处理人
	 */
	public String getChuliRen() {
		return chuliRen;
	}
	/**
	 * 设置：处理备注
	 */
	public void setChuliBeizhu(String chuliBeizhu) {
		this.chuliBeizhu = chuliBeizhu;
	}
	/**
	 * 获取：处理备注
	 */
	public String getChuliBeizhu() {
		return chuliBeizhu;
	}

}