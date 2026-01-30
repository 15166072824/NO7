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
 * 采购建议清单
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@TableName("caigou_jianyi_qingdan")
public class CaigouJianyiQingdanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public CaigouJianyiQingdanEntity() {
		
	}
	
	public CaigouJianyiQingdanEntity(T t) {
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
	 * 清单编号
	 */
					
	private String qingdanBianhao;
	
	/**
	 * 药品ID，关联yaopinxinxi表
	 */
					
	private Long yaopinId;
	
	/**
	 * 药品名称
	 */
					
	private String yaopinmingcheng;
	
	/**
	 * 规格
	 */
					
	private String guige;
	
	/**
	 * 单价
	 */
					
	private Double danjia;
	
	/**
	 * 当前库存
	 */
					
	private Integer dangqianKucun;
	
	/**
	 * 最低库存阈值
	 */
					
	private Integer zuidiKucun;
	
	/**
	 * 建议采购数量
	 */
					
	private Integer jianyiCaigouShuliang;
	
	/**
	 * 预计金额
	 */
					
	private Double yujisuJine;
	
	/**
	 * 清单状态(待处理/已采购/已取消)
	 */
					
	private String qingdanZhuangtai;
	
	/**
	 * 采购时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date caigouShijian;
	
	/**
	 * 采购人
	 */
					
	private String caigouRen;
	
	/**
	 * 备注
	 */
					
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
	/**
	 * 设置：清单编号
	 */
	public void setQingdanBianhao(String qingdanBianhao) {
		this.qingdanBianhao = qingdanBianhao;
	}
	/**
	 * 获取：清单编号
	 */
	public String getQingdanBianhao() {
		return qingdanBianhao;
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
	 * 设置：单价
	 */
	public void setDanjia(Double danjia) {
		this.danjia = danjia;
	}
	/**
	 * 获取：单价
	 */
	public Double getDanjia() {
		return danjia;
	}
	/**
	 * 设置：当前库存
	 */
	public void setDangqianKucun(Integer dangqianKucun) {
		this.dangqianKucun = dangqianKucun;
	}
	/**
	 * 获取：当前库存
	 */
	public Integer getDangqianKucun() {
		return dangqianKucun;
	}
	/**
	 * 设置：最低库存阈值
	 */
	public void setZuidiKucun(Integer zuidiKucun) {
		this.zuidiKucun = zuidiKucun;
	}
	/**
	 * 获取：最低库存阈值
	 */
	public Integer getZuidiKucun() {
		return zuidiKucun;
	}
	/**
	 * 设置：建议采购数量
	 */
	public void setJianyiCaigouShuliang(Integer jianyiCaigouShuliang) {
		this.jianyiCaigouShuliang = jianyiCaigouShuliang;
	}
	/**
	 * 获取：建议采购数量
	 */
	public Integer getJianyiCaigouShuliang() {
		return jianyiCaigouShuliang;
	}
	/**
	 * 设置：预计金额
	 */
	public void setYujisuJine(Double yujisuJine) {
		this.yujisuJine = yujisuJine;
	}
	/**
	 * 获取：预计金额
	 */
	public Double getYujisuJine() {
		return yujisuJine;
	}
	/**
	 * 设置：清单状态(待处理/已采购/已取消)
	 */
	public void setQingdanZhuangtai(String qingdanZhuangtai) {
		this.qingdanZhuangtai = qingdanZhuangtai;
	}
	/**
	 * 获取：清单状态(待处理/已采购/已取消)
	 */
	public String getQingdanZhuangtai() {
		return qingdanZhuangtai;
	}
	/**
	 * 设置：采购时间
	 */
	public void setCaigouShijian(Date caigouShijian) {
		this.caigouShijian = caigouShijian;
	}
	/**
	 * 获取：采购时间
	 */
	public Date getCaigouShijian() {
		return caigouShijian;
	}
	/**
	 * 设置：采购人
	 */
	public void setCaigouRen(String caigouRen) {
		this.caigouRen = caigouRen;
	}
	/**
	 * 获取：采购人
	 */
	public String getCaigouRen() {
		return caigouRen;
	}
	/**
	 * 设置：备注
	 */
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	/**
	 * 获取：备注
	 */
	public String getBeizhu() {
		return beizhu;
	}

}