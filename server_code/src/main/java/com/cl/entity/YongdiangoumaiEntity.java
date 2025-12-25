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
 * 用电购买
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@TableName("yongdiangoumai")
public class YongdiangoumaiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YongdiangoumaiEntity() {
		
	}
	
	public YongdiangoumaiEntity(T t) {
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
	 * 输入功率
	 */
					
	private String shurugonglv;
	
	/**
	 * 输出功率
	 */
					
	private String shuchugonglv;
	
	/**
	 * 多少元/度
	 */
					
	private Double dianliangjiage;
	
	/**
	 * 电量数量
	 */
					
	private Integer dianliangshuliang;
	
	/**
	 * 总价
	 */
					
	private Double zongjia;
	
	/**
	 * 购买时间
	 */
					
	private String goumaishijian;
	
	/**
	 * 用户账号
	 */
					
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
					
	private String yonghuxingming;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 回复内容
	 */
					
	private String shhf;
	
	/**
	 * 是否支付
	 */
					
	private String ispay;
	
	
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
	 * 设置：输入功率
	 */
	public void setShurugonglv(String shurugonglv) {
		this.shurugonglv = shurugonglv;
	}
	/**
	 * 获取：输入功率
	 */
	public String getShurugonglv() {
		return shurugonglv;
	}
	/**
	 * 设置：输出功率
	 */
	public void setShuchugonglv(String shuchugonglv) {
		this.shuchugonglv = shuchugonglv;
	}
	/**
	 * 获取：输出功率
	 */
	public String getShuchugonglv() {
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
	/**
	 * 设置：电量数量
	 */
	public void setDianliangshuliang(Integer dianliangshuliang) {
		this.dianliangshuliang = dianliangshuliang;
	}
	/**
	 * 获取：电量数量
	 */
	public Integer getDianliangshuliang() {
		return dianliangshuliang;
	}
	/**
	 * 设置：总价
	 */
	public void setZongjia(Double zongjia) {
		this.zongjia = zongjia;
	}
	/**
	 * 获取：总价
	 */
	public Double getZongjia() {
		return zongjia;
	}
	/**
	 * 设置：购买时间
	 */
	public void setGoumaishijian(String goumaishijian) {
		this.goumaishijian = goumaishijian;
	}
	/**
	 * 获取：购买时间
	 */
	public String getGoumaishijian() {
		return goumaishijian;
	}
	/**
	 * 设置：用户账号
	 */
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
	/**
	 * 设置：用户姓名
	 */
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：回复内容
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
	/**
	 * 设置：是否支付
	 */
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}

}
