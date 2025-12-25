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


import com.cl.dao.YongdiantongjiDao;
import com.cl.entity.YongdiantongjiEntity;
import com.cl.service.YongdiantongjiService;
import com.cl.entity.view.YongdiantongjiView;

@Service("yongdiantongjiService")
public class YongdiantongjiServiceImpl extends ServiceImpl<YongdiantongjiDao, YongdiantongjiEntity> implements YongdiantongjiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YongdiantongjiEntity> page = this.selectPage(
                new Query<YongdiantongjiEntity>(params).getPage(),
                new EntityWrapper<YongdiantongjiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YongdiantongjiEntity> wrapper) {
		  Page<YongdiantongjiView> page =new Query<YongdiantongjiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YongdiantongjiView> selectListView(Wrapper<YongdiantongjiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YongdiantongjiView selectView(Wrapper<YongdiantongjiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YongdiantongjiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YongdiantongjiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YongdiantongjiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
