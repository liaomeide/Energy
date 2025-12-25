package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YongdiantongjiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YongdiantongjiView;


/**
 * 用电统计
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface YongdiantongjiService extends IService<YongdiantongjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YongdiantongjiView> selectListView(Wrapper<YongdiantongjiEntity> wrapper);
   	
   	YongdiantongjiView selectView(@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YongdiantongjiEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YongdiantongjiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YongdiantongjiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YongdiantongjiEntity> wrapper);



}

