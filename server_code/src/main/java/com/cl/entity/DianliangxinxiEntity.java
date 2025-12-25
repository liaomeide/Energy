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
 * 电量信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@TableName("dianliangxinxi")
public class DianliangxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public DianliangxinxiEntity() {
		
	}
	
	public DianliangxinxiEntity(T t) {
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
	 * 电网编号
	 */
					
	private String dianwangbianhao;
	
	/**
	 * 电网名称
	 */
					
	private String dianwangmingcheng;
	
	/**
	 * 封面
	 */
					
	private String fengmian;
	
	/**
	 * 输入功率
	 */
					
	private Integer shurugonglv;
	
	/**
	 * 输出功率
	 */
					
	private Integer shuchugonglv;
	
	/**
	 * 多少元/度
	 */
					
	private Double dianliangjiage;
	
	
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
	 * 设置：电网编号
	 */
	public void setDianwangbianhao(String dianwangbianhao) {
		this.dianwangbianhao = dianwangbianhao;
	}
	/**
	 * 获取：电网编号
	 */
	public String getDianwangbianhao() {
		return dianwangbianhao;
	}
	/**
	 * 设置：电网名称
	 */
	public void setDianwangmingcheng(String dianwangmingcheng) {
		this.dianwangmingcheng = dianwangmingcheng;
	}
	/**
	 * 获取：电网名称
	 */
	public String getDianwangmingcheng() {
		return dianwangmingcheng;
	}
	/**
	 * 设置：封面
	 */
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
	/**
	 * 设置：输入功率
	 */
	public void setShurugonglv(Integer shurugonglv) {
		this.shurugonglv = shurugonglv;
	}
	/**
	 * 获取：输入功率
	 */
	public Integer getShurugonglv() {
		return shurugonglv;
	}
	/**
	 * 设置：输出功率
	 */
	public void setShuchugonglv(Integer shuchugonglv) {
		this.shuchugonglv = shuchugonglv;
	}
	/**
	 * 获取：输出功率
	 */
	public Integer getShuchugonglv() {
		return shuchugonglv;
	}
	/**
	 * 设置：多少元/度
	 */
	public void setDianliangjiage(Double dianliangjiage) {
		this.dianliangjiage = dianliangjiage;
	}
	/**
	 * 获取：多少元/度
	 */
	public Double getDianliangjiage() {
		return dianliangjiage;
	}

}
