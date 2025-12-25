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
 * 故障预警
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@TableName("guzhangyujing")
public class GuzhangyujingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public GuzhangyujingEntity() {
		
	}
	
	public GuzhangyujingEntity(T t) {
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
	 * 设备位置
	 */
					
	private String shebeiweizhi;
	
	/**
	 * 电压
	 */
					
	private String dianya;
	
	/**
	 * 电流
	 */
					
	private String dianliu;
	
	/**
	 * 功率
	 */
					
	private String gonglv;
	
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
	 * 诊断结果
	 */
					
	private String zhenduanjieguo;
	
	/**
	 * 预警问题
	 */
					
	private String yujingwenti;
	
	/**
	 * 人员账号
	 */
					
	private String renyuanzhanghao;
	
	/**
	 * 人员姓名
	 */
					
	private String renyuanxingming;
	
	/**
	 * 预警时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date yujingshijian;
	
	/**
	 * 运行状态
	 */
					
	private String yunxingzhuangtai;
	
	/**
	 * 路线状态
	 */
					
	private String luxianzhuangtai;
	
	/**
	 * 电力负荷
	 */
					
	private String dianlifuhe;
	
	/**
	 * 变电站状态
	 */
					
	private String biandianzhanzhuangtai;
	
	/**
	 * 发电机运行
	 */
					
	private String fadianjiyunxing;
	
	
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
	public void setDianya(String dianya) {
		this.dianya = dianya;
	}
	/**
	 * 获取：电压
	 */
	public String getDianya() {
		return dianya;
	}
	/**
	 * 设置：电流
	 */
	public void setDianliu(String dianliu) {
		this.dianliu = dianliu;
	}
	/**
	 * 获取：电流
	 */
	public String getDianliu() {
		return dianliu;
	}
	/**
	 * 设置：功率
	 */
	public void setGonglv(String gonglv) {
		this.gonglv = gonglv;
	}
	/**
	 * 获取：功率
	 */
	public String getGonglv() {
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
	 * 设置：诊断结果
	 */
	public void setZhenduanjieguo(String zhenduanjieguo) {
		this.zhenduanjieguo = zhenduanjieguo;
	}
	/**
	 * 获取：诊断结果
	 */
	public String getZhenduanjieguo() {
		return zhenduanjieguo;
	}
	/**
	 * 设置：预警问题
	 */
	public void setYujingwenti(String yujingwenti) {
		this.yujingwenti = yujingwenti;
	}
	/**
	 * 获取：预警问题
	 */
	public String getYujingwenti() {
		return yujingwenti;
	}
	/**
	 * 设置：人员账号
	 */
	public void setRenyuanzhanghao(String renyuanzhanghao) {
		this.renyuanzhanghao = renyuanzhanghao;
	}
	/**
	 * 获取：人员账号
	 */
	public String getRenyuanzhanghao() {
		return renyuanzhanghao;
	}
	/**
	 * 设置：人员姓名
	 */
	public void setRenyuanxingming(String renyuanxingming) {
		this.renyuanxingming = renyuanxingming;
	}
	/**
	 * 获取：人员姓名
	 */
	public String getRenyuanxingming() {
		return renyuanxingming;
	}
	/**
	 * 设置：预警时间
	 */
	public void setYujingshijian(Date yujingshijian) {
		this.yujingshijian = yujingshijian;
	}
	/**
	 * 获取：预警时间
	 */
	public Date getYujingshijian() {
		return yujingshijian;
	}
	/**
	 * 设置：运行状态
	 */
	public void setYunxingzhuangtai(String yunxingzhuangtai) {
		this.yunxingzhuangtai = yunxingzhuangtai;
	}
	/**
	 * 获取：运行状态
	 */
	public String getYunxingzhuangtai() {
		return yunxingzhuangtai;
	}
	/**
	 * 设置：路线状态
	 */
	public void setLuxianzhuangtai(String luxianzhuangtai) {
		this.luxianzhuangtai = luxianzhuangtai;
	}
	/**
	 * 获取：路线状态
	 */
	public String getLuxianzhuangtai() {
		return luxianzhuangtai;
	}
	/**
	 * 设置：电力负荷
	 */
	public void setDianlifuhe(String dianlifuhe) {
		this.dianlifuhe = dianlifuhe;
	}
	/**
	 * 获取：电力负荷
	 */
	public String getDianlifuhe() {
		return dianlifuhe;
	}
	/**
	 * 设置：变电站状态
	 */
	public void setBiandianzhanzhuangtai(String biandianzhanzhuangtai) {
		this.biandianzhanzhuangtai = biandianzhanzhuangtai;
	}
	/**
	 * 获取：变电站状态
	 */
	public String getBiandianzhanzhuangtai() {
		return biandianzhanzhuangtai;
	}
	/**
	 * 设置：发电机运行
	 */
	public void setFadianjiyunxing(String fadianjiyunxing) {
		this.fadianjiyunxing = fadianjiyunxing;
	}
	/**
	 * 获取：发电机运行
	 */
	public String getFadianjiyunxing() {
		return fadianjiyunxing;
	}

}
