package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DianliangxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DianliangxinxiView;


/**
 * 电量信息
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface DianliangxinxiService extends IService<DianliangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DianliangxinxiView> selectListView(Wrapper<DianliangxinxiEntity> wrapper);
   	
   	DianliangxinxiView selectView(@Param("ew") Wrapper<DianliangxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DianliangxinxiEntity> wrapper);
   	

}

