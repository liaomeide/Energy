package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.ShujucaijiEntity;
import com.cl.entity.view.ShujucaijiView;

import com.cl.service.ShujucaijiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 数据采集
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/shujucaiji")
public class ShujucaijiController {
    @Autowired
    private ShujucaijiService shujucaijiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShujucaijiEntity shujucaiji,
		HttpServletRequest request){
        EntityWrapper<ShujucaijiEntity> ew = new EntityWrapper<ShujucaijiEntity>();

		PageUtils page = shujucaijiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujucaiji), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShujucaijiEntity shujucaiji, 
		HttpServletRequest request){
        EntityWrapper<ShujucaijiEntity> ew = new EntityWrapper<ShujucaijiEntity>();

		PageUtils page = shujucaijiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujucaiji), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShujucaijiEntity shujucaiji){
       	EntityWrapper<ShujucaijiEntity> ew = new EntityWrapper<ShujucaijiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shujucaiji, "shujucaiji")); 
        return R.ok().put("data", shujucaijiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShujucaijiEntity shujucaiji){
        EntityWrapper< ShujucaijiEntity> ew = new EntityWrapper< ShujucaijiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shujucaiji, "shujucaiji")); 
		ShujucaijiView shujucaijiView =  shujucaijiService.selectView(ew);
		return R.ok("查询数据采集成功").put("data", shujucaijiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShujucaijiEntity shujucaiji = shujucaijiService.selectById(id);
		shujucaiji = shujucaijiService.selectView(new EntityWrapper<ShujucaijiEntity>().eq("id", id));
        return R.ok().put("data", shujucaiji);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShujucaijiEntity shujucaiji = shujucaijiService.selectById(id);
		shujucaiji = shujucaijiService.selectView(new EntityWrapper<ShujucaijiEntity>().eq("id", id));
        return R.ok().put("data", shujucaiji);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShujucaijiEntity shujucaiji, HttpServletRequest request){
    	shujucaiji.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shujucaiji);
        shujucaijiService.insert(shujucaiji);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShujucaijiEntity shujucaiji, HttpServletRequest request){
    	shujucaiji.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shujucaiji);
        shujucaijiService.insert(shujucaiji);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShujucaijiEntity shujucaiji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shujucaiji);
        shujucaijiService.updateById(shujucaiji);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shujucaijiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
