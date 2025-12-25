package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YongdiangoumaiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YongdiangoumaiView;


/**
 * 用电购买
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface YongdiangoumaiService extends IService<YongdiangoumaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YongdiangoumaiView> selectListView(Wrapper<YongdiangoumaiEntity> wrapper);
   	
   	YongdiangoumaiView selectView(@Param("ew") Wrapper<YongdiangoumaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YongdiangoumaiEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YongdiangoumaiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YongdiangoumaiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YongdiangoumaiEntity> wrapper);



}

