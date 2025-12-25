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


import com.cl.dao.DianliangxinxiDao;
import com.cl.entity.DianliangxinxiEntity;
import com.cl.service.DianliangxinxiService;
import com.cl.entity.view.DianliangxinxiView;

@Service("dianliangxinxiService")
public class DianliangxinxiServiceImpl extends ServiceImpl<DianliangxinxiDao, DianliangxinxiEntity> implements DianliangxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DianliangxinxiEntity> page = this.selectPage(
                new Query<DianliangxinxiEntity>(params).getPage(),
                new EntityWrapper<DianliangxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DianliangxinxiEntity> wrapper) {
		  Page<DianliangxinxiView> page =new Query<DianliangxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DianliangxinxiView> selectListView(Wrapper<DianliangxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DianliangxinxiView selectView(Wrapper<DianliangxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
