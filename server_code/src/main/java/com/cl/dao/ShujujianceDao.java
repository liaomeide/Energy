package com.cl.dao;

import com.cl.entity.ShujujianceEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShujujianceView;


/**
 * 数据监测
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface ShujujianceDao extends BaseMapper<ShujujianceEntity> {
	
	List<ShujujianceView> selectListView(@Param("ew") Wrapper<ShujujianceEntity> wrapper);

	List<ShujujianceView> selectListView(Pagination page,@Param("ew") Wrapper<ShujujianceEntity> wrapper);
	
	ShujujianceView selectView(@Param("ew") Wrapper<ShujujianceEntity> wrapper);
	

}
