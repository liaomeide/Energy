package com.cl.dao;

import com.cl.entity.YunweirenyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YunweirenyuanView;


/**
 * 运维人员
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface YunweirenyuanDao extends BaseMapper<YunweirenyuanEntity> {
	
	List<YunweirenyuanView> selectListView(@Param("ew") Wrapper<YunweirenyuanEntity> wrapper);

	List<YunweirenyuanView> selectListView(Pagination page,@Param("ew") Wrapper<YunweirenyuanEntity> wrapper);
	
	YunweirenyuanView selectView(@Param("ew") Wrapper<YunweirenyuanEntity> wrapper);
	

}
