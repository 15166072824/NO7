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
	
	@TableId(type = IdType.AUTO)
	private Long id;
	
	private Long yaopinid;
	
	private String yaopinmingcheng;
	
	private String guige;
	
	private Integer dangqiankucun;
	
	private Integer zuidikucun;
	
	private Integer jianyicaigouliang;
	
	private Double danjia;
	
	private Double yujijine;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date jianyitime;
	
	private String jianyizhuangtai;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date caigoutime;
	
	private String beizhu;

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
	public String getGuige() {
		return guige;
	}
	public void setGuige(String guige) {
		this.guige = guige;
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
	public Integer getJianyicaigouliang() {
		return jianyicaigouliang;
	}
	public void setJianyicaigouliang(Integer jianyicaigouliang) {
		this.jianyicaigouliang = jianyicaigouliang;
	}
	public Double getDanjia() {
		return danjia;
	}
	public void setDanjia(Double danjia) {
		this.danjia = danjia;
	}
	public Double getYujijine() {
		return yujijine;
	}
	public void setYujijine(Double yujijine) {
		this.yujijine = yujijine;
	}
	public Date getJianyitime() {
		return jianyitime;
	}
	public void setJianyitime(Date jianyitime) {
		this.jianyitime = jianyitime;
	}
	public String getJianyizhuangtai() {
		return jianyizhuangtai;
	}
	public void setJianyizhuangtai(String jianyizhuangtai) {
		this.jianyizhuangtai = jianyizhuangtai;
	}
	public Date getCaigoutime() {
		return caigoutime;
	}
	public void setCaigoutime(Date caigoutime) {
		this.caigoutime = caigoutime;
	}
	public String getBeizhu() {
		return beizhu;
	}
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}

}
