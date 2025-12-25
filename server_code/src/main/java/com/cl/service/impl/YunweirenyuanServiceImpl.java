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


import com.cl.dao.YunweirenyuanDao;
import com.cl.entity.YunweirenyuanEntity;
import com.cl.service.YunweirenyuanService;
import com.cl.entity.view.YunweirenyuanView;

@Service("yunweirenyuanService")
public class YunweirenyuanServiceImpl extends ServiceImpl<YunweirenyuanDao, YunweirenyuanEntity> implements YunweirenyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YunweirenyuanEntity> page = this.selectPage(
                new Query<YunweirenyuanEntity>(params).getPage(),
                new EntityWrapper<YunweirenyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YunweirenyuanEntity> wrapper) {
		  Page<YunweirenyuanView> page =new Query<YunweirenyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YunweirenyuanView> selectListView(Wrapper<YunweirenyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YunweirenyuanView selectView(Wrapper<YunweirenyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
