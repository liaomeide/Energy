package com.cl.dao;

import com.cl.entity.YongdiantongjiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YongdiantongjiView;


/**
 * 用电统计
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface YongdiantongjiDao extends BaseMapper<YongdiantongjiEntity> {
	
	List<YongdiantongjiView> selectListView(@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);

	List<YongdiantongjiView> selectListView(Pagination page,@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);
	
	YongdiantongjiView selectView(@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YongdiantongjiEntity> wrapper);



}
