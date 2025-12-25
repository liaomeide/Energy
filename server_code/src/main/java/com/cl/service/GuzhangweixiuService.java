package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GuzhangweixiuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuzhangweixiuView;


/**
 * 故障维修
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface GuzhangweixiuService extends IService<GuzhangweixiuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GuzhangweixiuView> selectListView(Wrapper<GuzhangweixiuEntity> wrapper);
   	
   	GuzhangweixiuView selectView(@Param("ew") Wrapper<GuzhangweixiuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GuzhangweixiuEntity> wrapper);
   	

}

