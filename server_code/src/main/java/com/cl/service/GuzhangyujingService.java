package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GuzhangyujingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuzhangyujingView;


/**
 * 故障预警
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface GuzhangyujingService extends IService<GuzhangyujingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GuzhangyujingView> selectListView(Wrapper<GuzhangyujingEntity> wrapper);
   	
   	GuzhangyujingView selectView(@Param("ew") Wrapper<GuzhangyujingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GuzhangyujingEntity> wrapper);
   	

}

