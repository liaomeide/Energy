package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.GuzhangyujingDao;
import com.cl.entity.GuzhangyujingEntity;
import com.cl.service.GuzhangyujingService;
import com.cl.entity.view.GuzhangyujingView;

@Service("guzhangyujingService")
public class GuzhangyujingServiceImpl extends ServiceImpl<GuzhangyujingDao, GuzhangyujingEntity> implements GuzhangyujingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GuzhangyujingEntity> page = this.selectPage(
                new Query<GuzhangyujingEntity>(params).getPage(),
                new EntityWrapper<GuzhangyujingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GuzhangyujingEntity> wrapper) {
		  Page<GuzhangyujingView> page =new Query<GuzhangyujingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GuzhangyujingView> selectListView(Wrapper<GuzhangyujingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GuzhangyujingView selectView(Wrapper<GuzhangyujingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
