package com.cl.entity.view;

import com.cl.entity.GuzhangzhenduanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 故障诊断
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@TableName("guzhangzhenduan")
public class GuzhangzhenduanView  extends GuzhangzhenduanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GuzhangzhenduanView(){
	}
 
 	public GuzhangzhenduanView(GuzhangzhenduanEntity guzhangzhenduanEntity){
 	try {
			BeanUtils.copyProperties(this, guzhangzhenduanEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
