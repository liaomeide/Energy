package com.cl.dao;

import com.cl.entity.GuzhangyujingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuzhangyujingView;


/**
 * 故障预警
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface GuzhangyujingDao extends BaseMapper<GuzhangyujingEntity> {
	
	List<GuzhangyujingView> selectListView(@Param("ew") Wrapper<GuzhangyujingEntity> wrapper);

	List<GuzhangyujingView> selectListView(Pagination page,@Param("ew") Wrapper<GuzhangyujingEntity> wrapper);
	
	GuzhangyujingView selectView(@Param("ew") Wrapper<GuzhangyujingEntity> wrapper);
	

}
