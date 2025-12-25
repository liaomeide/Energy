package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YunweirenyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YunweirenyuanView;


/**
 * 运维人员
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface YunweirenyuanService extends IService<YunweirenyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YunweirenyuanView> selectListView(Wrapper<YunweirenyuanEntity> wrapper);
   	
   	YunweirenyuanView selectView(@Param("ew") Wrapper<YunweirenyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YunweirenyuanEntity> wrapper);
   	

}

