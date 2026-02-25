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
	
	private Long yaopinxinxiId;
	
	private String yaopinmingcheng;
	
	private String guige;
	
	private Double danjia;
	
	private Integer dangqiankucun;
	
	private Integer zuidikucunyuzhi;
	
	private Integer yuechukuliang;
	
	private Integer jianyicaigoushuliang;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date shengchengshijian;
	
	private Integer zhuangtai;
	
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
	
	public Long getYaopinxinxiId() {
		return yaopinxinxiId;
	}
	
	public void setYaopinxinxiId(Long yaopinxinxiId) {
		this.yaopinxinxiId = yaopinxinxiId;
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
	
	public Double getDanjia() {
		return danjia;
	}
	
	public void setDanjia(Double danjia) {
		this.danjia = danjia;
	}
	
	public Integer getDangqiankucun() {
		return dangqiankucun;
	}
	
	public void setDangqiankucun(Integer dangqiankucun) {
		this.dangqiankucun = dangqiankucun;
	}
	
	public Integer getZuidikucunyuzhi() {
		return zuidikucunyuzhi;
	}
	
	public void setZuidikucunyuzhi(Integer zuidikucunyuzhi) {
		this.zuidikucunyuzhi = zuidikucunyuzhi;
	}
	
	public Integer getYuechukuliang() {
		return yuechukuliang;
	}
	
	public void setYuechukuliang(Integer yuechukuliang) {
		this.yuechukuliang = yuechukuliang;
	}
	
	public Integer getJianyicaigoushuliang() {
		return jianyicaigoushuliang;
	}
	
	public void setJianyicaigoushuliang(Integer jianyicaigoushuliang) {
		this.jianyicaigoushuliang = jianyicaigoushuliang;
	}
	
	public Date getShengchengshijian() {
		return shengchengshijian;
	}
	
	public void setShengchengshijian(Date shengchengshijian) {
		this.shengchengshijian = shengchengshijian;
	}
	
	public Integer getZhuangtai() {
		return zhuangtai;
	}
	
	public void setZhuangtai(Integer zhuangtai) {
		this.zhuangtai = zhuangtai;
	}
	
	public String getBeizhu() {
		return beizhu;
	}
	
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}

}
