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


import com.cl.dao.ShujucaijiDao;
import com.cl.entity.ShujucaijiEntity;
import com.cl.service.ShujucaijiService;
import com.cl.entity.view.ShujucaijiView;

@Service("shujucaijiService")
public class ShujucaijiServiceImpl extends ServiceImpl<ShujucaijiDao, ShujucaijiEntity> implements ShujucaijiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShujucaijiEntity> page = this.selectPage(
                new Query<ShujucaijiEntity>(params).getPage(),
                new EntityWrapper<ShujucaijiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShujucaijiEntity> wrapper) {
		  Page<ShujucaijiView> page =new Query<ShujucaijiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ShujucaijiView> selectListView(Wrapper<ShujucaijiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShujucaijiView selectView(Wrapper<ShujucaijiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
