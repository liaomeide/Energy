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


import com.cl.dao.GuzhangzhenduanDao;
import com.cl.entity.GuzhangzhenduanEntity;
import com.cl.service.GuzhangzhenduanService;
import com.cl.entity.view.GuzhangzhenduanView;

@Service("guzhangzhenduanService")
public class GuzhangzhenduanServiceImpl extends ServiceImpl<GuzhangzhenduanDao, GuzhangzhenduanEntity> implements GuzhangzhenduanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GuzhangzhenduanEntity> page = this.selectPage(
                new Query<GuzhangzhenduanEntity>(params).getPage(),
                new EntityWrapper<GuzhangzhenduanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GuzhangzhenduanEntity> wrapper) {
		  Page<GuzhangzhenduanView> page =new Query<GuzhangzhenduanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GuzhangzhenduanView> selectListView(Wrapper<GuzhangzhenduanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GuzhangzhenduanView selectView(Wrapper<GuzhangzhenduanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<GuzhangzhenduanEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<GuzhangzhenduanEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<GuzhangzhenduanEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
