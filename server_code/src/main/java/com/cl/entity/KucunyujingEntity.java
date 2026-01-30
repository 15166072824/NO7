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
@TableName("kucunyujing")
public class KucunyujingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public KucunyujingEntity() {
		
	}
	
	public KucunyujingEntity(T t) {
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
	 * 当前库存
	 */
					
	private Integer dangqiankucun;
	
	/**
	 * 最低库存阈值
	 */
					
	private Integer zuidikucun;
	
	/**
	 * 预警类型
	 */
					
	private String yujingleixing;
	
	/**
	 * 预警内容
	 */
					
	private String yujingneirong;
	
	/**
	 * 处理状态 0:未处理 1:已处理
	 */
					
	private Integer chulizhuangtai;
	
	/**
	 * 处理人
	 */
					
	private String chuliren;
	
	/**
	 * 处理时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date chulishijian;
	
	/**
	 * 处理备注
	 */
					
	private String chulibeizhu;
	
	/**
	 * 预警时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date yujingshijian;
	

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
	 * 设置：预警类型
	 */
	public void setYujingleixing(String yujingleixing) {
		this.yujingleixing = yujingleixing;
	}
	/**
	 * 获取：预警类型
	 */
	public String getYujingleixing() {
		return yujingleixing;
	}
	/**
	 * 设置：预警内容
	 */
	public void setYujingneirong(String yujingneirong) {
		this.yujingneirong = yujingneirong;
	}
	/**
	 * 获取：预警内容
	 */
	public String getYujingneirong() {
		return yujingneirong;
	}
	/**
	 * 设置：处理状态
	 */
	public void setChulizhuangtai(Integer chulizhuangtai) {
		this.chulizhuangtai = chulizhuangtai;
	}
	/**
	 * 获取：处理状态
	 */
	public Integer getChulizhuangtai() {
		return chulizhuangtai;
	}
	/**
	 * 设置：处理人
	 */
	public void setChuliren(String chuliren) {
		this.chuliren = chuliren;
	}
	/**
	 * 获取：处理人
	 */
	public String getChuliren() {
		return chuliren;
	}
	/**
	 * 设置：处理时间
	 */
	public void setChulishijian(Date chulishijian) {
		this.chulishijian = chulishijian;
	}
	/**
	 * 获取：处理时间
	 */
	public Date getChulishijian() {
		return chulishijian;
	}
	/**
	 * 设置：处理备注
	 */
	public void setChulibeizhu(String chulibeizhu) {
		this.chulibeizhu = chulibeizhu;
	}
	/**
	 * 获取：处理备注
	 */
	public String getChulibeizhu() {
		return chulibeizhu;
	}
	/**
	 * 设置：预警时间
	 */
	public void setYujingshijian(Date yujingshijian) {
		this.yujingshijian = yujingshijian;
	}
	/**
	 * 获取：预警时间
	 */
	public Date getYujingshijian() {
		return yujingshijian;
	}

}
