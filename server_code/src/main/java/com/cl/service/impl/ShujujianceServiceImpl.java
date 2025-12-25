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


import com.cl.dao.ShujujianceDao;
import com.cl.entity.ShujujianceEntity;
import com.cl.service.ShujujianceService;
import com.cl.entity.view.ShujujianceView;

@Service("shujujianceService")
public class ShujujianceServiceImpl extends ServiceImpl<ShujujianceDao, ShujujianceEntity> implements ShujujianceService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShujujianceEntity> page = this.selectPage(
                new Query<ShujujianceEntity>(params).getPage(),
                new EntityWrapper<ShujujianceEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShujujianceEntity> wrapper) {
		  Page<ShujujianceView> page =new Query<ShujujianceView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ShujujianceView> selectListView(Wrapper<ShujujianceEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShujujianceView selectView(Wrapper<ShujujianceEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
