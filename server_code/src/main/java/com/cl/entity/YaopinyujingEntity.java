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


@TableName("yaopinyujing")
public class YaopinyujingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YaopinyujingEntity() {
		
	}
	
	public YaopinyujingEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	@TableId(type = IdType.AUTO)
	private Long id;
	
	private Long yaopinid;
	
	private String yaopinmingcheng;
	
	private Integer dangqiankucun;
	
	private Integer zuidikucun;
	
	private String yujingleixing;
	
	private String yujingzhuangtai;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date yujingtime;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date chulitime;
	
	private String chulibeizhu;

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
	public Long getYaopinid() {
		return yaopinid;
	}
	public void setYaopinid(Long yaopinid) {
		this.yaopinid = yaopinid;
	}
	public String getYaopinmingcheng() {
		return yaopinmingcheng;
	}
	public void setYaopinmingcheng(String yaopinmingcheng) {
		this.yaopinmingcheng = yaopinmingcheng;
	}
	public Integer getDangqiankucun() {
		return dangqiankucun;
	}
	public void setDangqiankucun(Integer dangqiankucun) {
		this.dangqiankucun = dangqiankucun;
	}
	public Integer getZuidikucun() {
		return zuidikucun;
	}
	public void setZuidikucun(Integer zuidikucun) {
		this.zuidikucun = zuidikucun;
	}
	public String getYujingleixing() {
		return yujingleixing;
	}
	public void setYujingleixing(String yujingleixing) {
		this.yujingleixing = yujingleixing;
	}
	public String getYujingzhuangtai() {
		return yujingzhuangtai;
	}
	public void setYujingzhuangtai(String yujingzhuangtai) {
		this.yujingzhuangtai = yujingzhuangtai;
	}
	public Date getYujingtime() {
		return yujingtime;
	}
	public void setYujingtime(Date yujingtime) {
		this.yujingtime = yujingtime;
	}
	public Date getChulitime() {
		return chulitime;
	}
	public void setChulitime(Date chulitime) {
		this.chulitime = chulitime;
	}
	public String getChulibeizhu() {
		return chulibeizhu;
	}
	public void setChulibeizhu(String chulibeizhu) {
		this.chulibeizhu = chulibeizhu;
	}

}
