package com.cl.dao;

import com.cl.entity.GuzhangzhenduanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuzhangzhenduanView;


/**
 * 故障诊断
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface GuzhangzhenduanDao extends BaseMapper<GuzhangzhenduanEntity> {
	
	List<GuzhangzhenduanView> selectListView(@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);

	List<GuzhangzhenduanView> selectListView(Pagination page,@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);
	
	GuzhangzhenduanView selectView(@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<GuzhangzhenduanEntity> wrapper);



}
