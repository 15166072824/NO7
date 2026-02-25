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
	
	@TableId(type = IdType.AUTO)
	private Long id;
	
	private Long yaopinxinxiId;
	
	private String yaopinmingcheng;
	
	private String guige;
	
	private Integer dangqiankucun;
	
	private Integer zuidikucunyuzhi;
	
	private String yujingneirong;
	
	private Integer chulizhuangtai;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date yujingshijian;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date chulishijian;
	
	private String chuliren;
	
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
	
	public String getYujingneirong() {
		return yujingneirong;
	}
	
	public void setYujingneirong(String yujingneirong) {
		this.yujingneirong = yujingneirong;
	}
	
	public Integer getChulizhuangtai() {
		return chulizhuangtai;
	}
	
	public void setChulizhuangtai(Integer chulizhuangtai) {
		this.chulizhuangtai = chulizhuangtai;
	}
	
	public Date getYujingshijian() {
		return yujingshijian;
	}
	
	public void setYujingshijian(Date yujingshijian) {
		this.yujingshijian = yujingshijian;
	}
	
	public Date getChulishijian() {
		return chulishijian;
	}
	
	public void setChulishijian(Date chulishijian) {
		this.chulishijian = chulishijian;
	}
	
	public String getChuliren() {
		return chuliren;
	}
	
	public void setChuliren(String chuliren) {
		this.chuliren = chuliren;
	}
	
	public String getBeizhu() {
		return beizhu;
	}
	
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}

}
