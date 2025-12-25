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

import com.cl.entity.ShujujianceEntity;
import com.cl.entity.view.ShujujianceView;

import com.cl.service.ShujujianceService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 数据监测
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/shujujiance")
public class ShujujianceController {
    @Autowired
    private ShujujianceService shujujianceService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShujujianceEntity shujujiance,
		HttpServletRequest request){
        EntityWrapper<ShujujianceEntity> ew = new EntityWrapper<ShujujianceEntity>();

		PageUtils page = shujujianceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujujiance), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShujujianceEntity shujujiance, 
		HttpServletRequest request){
        EntityWrapper<ShujujianceEntity> ew = new EntityWrapper<ShujujianceEntity>();

		PageUtils page = shujujianceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujujiance), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShujujianceEntity shujujiance){
       	EntityWrapper<ShujujianceEntity> ew = new EntityWrapper<ShujujianceEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shujujiance, "shujujiance")); 
        return R.ok().put("data", shujujianceService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShujujianceEntity shujujiance){
        EntityWrapper< ShujujianceEntity> ew = new EntityWrapper< ShujujianceEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shujujiance, "shujujiance")); 
		ShujujianceView shujujianceView =  shujujianceService.selectView(ew);
		return R.ok("查询数据监测成功").put("data", shujujianceView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShujujianceEntity shujujiance = shujujianceService.selectById(id);
		shujujiance = shujujianceService.selectView(new EntityWrapper<ShujujianceEntity>().eq("id", id));
        return R.ok().put("data", shujujiance);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShujujianceEntity shujujiance = shujujianceService.selectById(id);
		shujujiance = shujujianceService.selectView(new EntityWrapper<ShujujianceEntity>().eq("id", id));
        return R.ok().put("data", shujujiance);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShujujianceEntity shujujiance, HttpServletRequest request){
    	shujujiance.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shujujiance);
        shujujianceService.insert(shujujiance);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShujujianceEntity shujujiance, HttpServletRequest request){
    	shujujiance.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shujujiance);
        shujujianceService.insert(shujujiance);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShujujianceEntity shujujiance, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shujujiance);
        shujujianceService.updateById(shujujiance);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shujujianceService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
