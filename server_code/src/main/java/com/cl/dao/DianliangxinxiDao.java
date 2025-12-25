package com.cl.dao;

import com.cl.entity.DianliangxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DianliangxinxiView;


/**
 * 电量信息
 * 
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
public interface DianliangxinxiDao extends BaseMapper<DianliangxinxiEntity> {
	
	List<DianliangxinxiView> selectListView(@Param("ew") Wrapper<DianliangxinxiEntity> wrapper);

	List<DianliangxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DianliangxinxiEntity> wrapper);
	
	DianliangxinxiView selectView(@Param("ew") Wrapper<DianliangxinxiEntity> wrapper);
	

}
