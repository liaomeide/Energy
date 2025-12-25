package com.cl.dao;

import com.cl.entity.ShujucaijiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShujucaijiView;


/**
 * 数据采集
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface ShujucaijiDao extends BaseMapper<ShujucaijiEntity> {
	
	List<ShujucaijiView> selectListView(@Param("ew") Wrapper<ShujucaijiEntity> wrapper);

	List<ShujucaijiView> selectListView(Pagination page,@Param("ew") Wrapper<ShujucaijiEntity> wrapper);
	
	ShujucaijiView selectView(@Param("ew") Wrapper<ShujucaijiEntity> wrapper);
	

}
