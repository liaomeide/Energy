package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShujujianceEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShujujianceView;


/**
 * 数据监测
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface ShujujianceService extends IService<ShujujianceEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShujujianceView> selectListView(Wrapper<ShujujianceEntity> wrapper);
   	
   	ShujujianceView selectView(@Param("ew") Wrapper<ShujujianceEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShujujianceEntity> wrapper);
   	

}

