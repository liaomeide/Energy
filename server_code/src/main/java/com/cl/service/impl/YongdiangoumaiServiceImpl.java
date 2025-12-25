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


import com.cl.dao.YongdiangoumaiDao;
import com.cl.entity.YongdiangoumaiEntity;
import com.cl.service.YongdiangoumaiService;
import com.cl.entity.view.YongdiangoumaiView;

@Service("yongdiangoumaiService")
public class YongdiangoumaiServiceImpl extends ServiceImpl<YongdiangoumaiDao, YongdiangoumaiEntity> implements YongdiangoumaiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YongdiangoumaiEntity> page = this.selectPage(
                new Query<YongdiangoumaiEntity>(params).getPage(),
                new EntityWrapper<YongdiangoumaiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YongdiangoumaiEntity> wrapper) {
		  Page<YongdiangoumaiView> page =new Query<YongdiangoumaiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YongdiangoumaiView> selectListView(Wrapper<YongdiangoumaiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YongdiangoumaiView selectView(Wrapper<YongdiangoumaiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YongdiangoumaiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YongdiangoumaiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YongdiangoumaiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
