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
 *
 * @author 
 * @email 
 * @date 2025-02-03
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
     * 药品id
     */
    private Long yaopinid;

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
    private Integer zuikucunshuliang;

    /**
     * 预警类型（1：库存不足，2：库存积压）
     */
    private Integer yujingleixing;

    /**
     * 预警状态（0：未处理，1：已处理）
     */
    private Integer yujingzhuangtai;

    /**
     * 预警时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date yujingshijian;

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
     * 创建时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date updatetime;

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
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

    public Integer getZuikucunshuliang() {
        return zuikucunshuliang;
    }

    public void setZuikucunshuliang(Integer zuikucunshuliang) {
        this.zuikucunshuliang = zuikucunshuliang;
    }

    public Integer getYujingleixing() {
        return yujingleixing;
    }

    public void setYujingleixing(Integer yujingleixing) {
        this.yujingleixing = yujingleixing;
    }

    public Integer getYujingzhuangtai() {
        return yujingzhuangtai;
    }

    public void setYujingzhuangtai(Integer yujingzhuangtai) {
        this.yujingzhuangtai = yujingzhuangtai;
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

    public String getChulibeizhu() {
        return chulibeizhu;
    }

    public void setChulibeizhu(String chulibeizhu) {
        this.chulibeizhu = chulibeizhu;
    }

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtime(Date addtime) {
        this.addtime = addtime;
    }
}
