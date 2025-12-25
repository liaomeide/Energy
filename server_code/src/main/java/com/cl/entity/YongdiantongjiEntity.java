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
 * 用电统计
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@TableName("yongdiantongji")
public class YongdiantongjiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YongdiantongjiEntity() {
		
	}
	
	public YongdiantongjiEntity(T t) {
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
	@TableId
	private Long id;
	/**
	 * 日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date riqi;
	
	/**
	 * 分区用电量
	 */
					
	private Double fenquyongdianliang;
	
	/**
	 * 工地用电量
	 */
					
	private Double gongdiyongdianliang;
	
	/**
	 * 设备用电量
	 */
					
	private Double shebeiyongdianliang;
	
	/**
	 * 高峰用电量
	 */
					
	private Double gaofengyongdianliang;
	
	/**
	 * 用电总量
	 */
					
	private Double yongdianzongliang;
	
	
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
	 * 设置：日期
	 */
	public void setRiqi(Date riqi) {
		this.riqi = riqi;
	}
	/**
	 * 获取：日期
	 */
	public Date getRiqi() {
		return riqi;
	}
	/**
	 * 设置：分区用电量
	 */
	public void setFenquyongdianliang(Double fenquyongdianliang) {
		this.fenquyongdianliang = fenquyongdianliang;
	}
	/**
	 * 获取：分区用电量
	 */
	public Double getFenquyongdianliang() {
		return fenquyongdianliang;
	}
	/**
	 * 设置：工地用电量
	 */
	public void setGongdiyongdianliang(Double gongdiyongdianliang) {
		this.gongdiyongdianliang = gongdiyongdianliang;
	}
	/**
	 * 获取：工地用电量
	 */
	public Double getGongdiyongdianliang() {
		return gongdiyongdianliang;
	}
	/**
	 * 设置：设备用电量
	 */
	public void setShebeiyongdianliang(Double shebeiyongdianliang) {
		this.shebeiyongdianliang = shebeiyongdianliang;
	}
	/**
	 * 获取：设备用电量
	 */
	public Double getShebeiyongdianliang() {
		return shebeiyongdianliang;
	}
	/**
	 * 设置：高峰用电量
	 */
	public void setGaofengyongdianliang(Double gaofengyongdianliang) {
		this.gaofengyongdianliang = gaofengyongdianliang;
	}
	/**
	 * 获取：高峰用电量
	 */
	public Double getGaofengyongdianliang() {
		return gaofengyongdianliang;
	}
	/**
	 * 设置：用电总量
	 */
	public void setYongdianzongliang(Double yongdianzongliang) {
		this.yongdianzongliang = yongdianzongliang;
	}
	/**
	 * 获取：用电总量
	 */
	public Double getYongdianzongliang() {
		return yongdianzongliang;
	}

}
