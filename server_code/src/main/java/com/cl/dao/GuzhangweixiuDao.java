package com.cl.dao;

import com.cl.entity.GuzhangweixiuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuzhangweixiuView;


/**
 * 故障维修
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface GuzhangweixiuDao extends BaseMapper<GuzhangweixiuEntity> {
	
	List<GuzhangweixiuView> selectListView(@Param("ew") Wrapper<GuzhangweixiuEntity> wrapper);

	List<GuzhangweixiuView> selectListView(Pagination page,@Param("ew") Wrapper<GuzhangweixiuEntity> wrapper);
	
	GuzhangweixiuView selectView(@Param("ew") Wrapper<GuzhangweixiuEntity> wrapper);
	

}
