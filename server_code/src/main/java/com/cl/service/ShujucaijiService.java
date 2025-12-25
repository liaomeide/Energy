package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShujucaijiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShujucaijiView;


/**
 * 数据采集
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface ShujucaijiService extends IService<ShujucaijiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShujucaijiView> selectListView(Wrapper<ShujucaijiEntity> wrapper);
   	
   	ShujucaijiView selectView(@Param("ew") Wrapper<ShujucaijiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShujucaijiEntity> wrapper);
   	

}

