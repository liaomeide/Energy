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


import com.cl.dao.GuzhangweixiuDao;
import com.cl.entity.GuzhangweixiuEntity;
import com.cl.service.GuzhangweixiuService;
import com.cl.entity.view.GuzhangweixiuView;

@Service("guzhangweixiuService")
public class GuzhangweixiuServiceImpl extends ServiceImpl<GuzhangweixiuDao, GuzhangweixiuEntity> implements GuzhangweixiuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GuzhangweixiuEntity> page = this.selectPage(
                new Query<GuzhangweixiuEntity>(params).getPage(),
                new EntityWrapper<GuzhangweixiuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GuzhangweixiuEntity> wrapper) {
		  Page<GuzhangweixiuView> page =new Query<GuzhangweixiuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GuzhangweixiuView> selectListView(Wrapper<GuzhangweixiuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GuzhangweixiuView selectView(Wrapper<GuzhangweixiuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
