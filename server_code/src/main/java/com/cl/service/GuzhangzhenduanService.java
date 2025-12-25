package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GuzhangzhenduanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuzhangzhenduanView;


/**
 * 故障诊断
 *
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface GuzhangzhenduanService extends IService<GuzhangzhenduanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GuzhangzhenduanView> selectListView(Wrapper<GuzhangzhenduanEntity> wrapper);
   	
   	GuzhangzhenduanView selectView(@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GuzhangzhenduanEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<GuzhangzhenduanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<GuzhangzhenduanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<GuzhangzhenduanEntity> wrapper);



}

