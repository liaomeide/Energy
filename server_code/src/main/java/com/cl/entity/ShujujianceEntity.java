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
 * 数据监测
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@TableName("shujujiance")
public class ShujujianceEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShujujianceEntity() {
		
	}
	
	public ShujujianceEntity(T t) {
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
	 * 设备名称
	 */
					
	private String shebeimingcheng;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 设备位置
	 */
					
	private String shebeiweizhi;
	
	/**
	 * 电压
	 */
					
	private Double dianya;
	
	/**
	 * 电流
	 */
					
	private Double dianliu;
	
	/**
	 * 功率
	 */
					
	private Double gonglv;
	
	/**
	 * 频率
	 */
					
	private String pinlv;
	
	/**
	 * 节能减排
	 */
					
	private String jienengjianpai;
	
	/**
	 * 电力消耗
	 */
					
	private String dianlixiaohao;
	
	/**
	 * 采集类型
	 */
					
	private String caijileixing;
	
	/**
	 * 温度
	 */
					
	private String wendu;
	
	/**
	 * 湿度
	 */
					
	private String shidu;
	
	/**
	 * 监控时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date jiankongshijian;
	
	/**
	 * 诊断状态
	 */
					
	private String zhenduanzhuangtai;
	
	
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
	 * 设置：设备名称
	 */
	public void setShebeimingcheng(String shebeimingcheng) {
		this.shebeimingcheng = shebeimingcheng;
	}
	/**
	 * 获取：设备名称
	 */
	public String getShebeimingcheng() {
		return shebeimingcheng;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：设备位置
	 */
	public void setShebeiweizhi(String shebeiweizhi) {
		this.shebeiweizhi = shebeiweizhi;
	}
	/**
	 * 获取：设备位置
	 */
	public String getShebeiweizhi() {
		return shebeiweizhi;
	}
	/**
	 * 设置：电压
	 */
	public void setDianya(Double dianya) {
		this.dianya = dianya;
	}
	/**
	 * 获取：电压
	 */
	public Double getDianya() {
		return dianya;
	}
	/**
	 * 设置：电流
	 */
	public void setDianliu(Double dianliu) {
		this.dianliu = dianliu;
	}
	/**
	 * 获取：电流
	 */
	public Double getDianliu() {
		return dianliu;
	}
	/**
	 * 设置：功率
	 */
	public void setGonglv(Double gonglv) {
		this.gonglv = gonglv;
	}
	/**
	 * 获取：功率
	 */
	public Double getGonglv() {
		return gonglv;
	}
	/**
	 * 设置：频率
	 */
	public void setPinlv(String pinlv) {
		this.pinlv = pinlv;
	}
	/**
	 * 获取：频率
	 */
	public String getPinlv() {
		return pinlv;
	}
	/**
	 * 设置：节能减排
	 */
	public void setJienengjianpai(String jienengjianpai) {
		this.jienengjianpai = jienengjianpai;
	}
	/**
	 * 获取：节能减排
	 */
	public String getJienengjianpai() {
		return jienengjianpai;
	}
	/**
	 * 设置：电力消耗
	 */
	public void setDianlixiaohao(String dianlixiaohao) {
		this.dianlixiaohao = dianlixiaohao;
	}
	/**
	 * 获取：电力消耗
	 */
	public String getDianlixiaohao() {
		return dianlixiaohao;
	}
	/**
	 * 设置：采集类型
	 */
	public void setCaijileixing(String caijileixing) {
		this.caijileixing = caijileixing;
	}
	/**
	 * 获取：采集类型
	 */
	public String getCaijileixing() {
		return caijileixing;
	}
	/**
	 * 设置：温度
	 */
	public void setWendu(String wendu) {
		this.wendu = wendu;
	}
	/**
	 * 获取：温度
	 */
	public String getWendu() {
		return wendu;
	}
	/**
	 * 设置：湿度
	 */
	public void setShidu(String shidu) {
		this.shidu = shidu;
	}
	/**
	 * 获取：湿度
	 */
	public String getShidu() {
		return shidu;
	}
	/**
	 * 设置：监控时间
	 */
	public void setJiankongshijian(Date jiankongshijian) {
		this.jiankongshijian = jiankongshijian;
	}
	/**
	 * 获取：监控时间
	 */
	public Date getJiankongshijian() {
		return jiankongshijian;
	}
	/**
	 * 设置：诊断状态
	 */
	public void setZhenduanzhuangtai(String zhenduanzhuangtai) {
		this.zhenduanzhuangtai = zhenduanzhuangtai;
	}
	/**
	 * 获取：诊断状态
	 */
	public String getZhenduanzhuangtai() {
		return zhenduanzhuangtai;
	}

}
