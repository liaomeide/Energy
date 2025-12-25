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

import com.cl.entity.DianliangxinxiEntity;
import com.cl.entity.view.DianliangxinxiView;

import com.cl.service.DianliangxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 电量信息
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/dianliangxinxi")
public class DianliangxinxiController {
    @Autowired
    private DianliangxinxiService dianliangxinxiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DianliangxinxiEntity dianliangxinxi,
		HttpServletRequest request){
        EntityWrapper<DianliangxinxiEntity> ew = new EntityWrapper<DianliangxinxiEntity>();

		PageUtils page = dianliangxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dianliangxinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DianliangxinxiEntity dianliangxinxi, 
		HttpServletRequest request){
        EntityWrapper<DianliangxinxiEntity> ew = new EntityWrapper<DianliangxinxiEntity>();

		PageUtils page = dianliangxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dianliangxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DianliangxinxiEntity dianliangxinxi){
       	EntityWrapper<DianliangxinxiEntity> ew = new EntityWrapper<DianliangxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dianliangxinxi, "dianliangxinxi")); 
        return R.ok().put("data", dianliangxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DianliangxinxiEntity dianliangxinxi){
        EntityWrapper< DianliangxinxiEntity> ew = new EntityWrapper< DianliangxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dianliangxinxi, "dianliangxinxi")); 
		DianliangxinxiView dianliangxinxiView =  dianliangxinxiService.selectView(ew);
		return R.ok("查询电量信息成功").put("data", dianliangxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DianliangxinxiEntity dianliangxinxi = dianliangxinxiService.selectById(id);
		dianliangxinxi = dianliangxinxiService.selectView(new EntityWrapper<DianliangxinxiEntity>().eq("id", id));
        return R.ok().put("data", dianliangxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DianliangxinxiEntity dianliangxinxi = dianliangxinxiService.selectById(id);
		dianliangxinxi = dianliangxinxiService.selectView(new EntityWrapper<DianliangxinxiEntity>().eq("id", id));
        return R.ok().put("data", dianliangxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DianliangxinxiEntity dianliangxinxi, HttpServletRequest request){
    	dianliangxinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(dianliangxinxi);
        dianliangxinxiService.insert(dianliangxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DianliangxinxiEntity dianliangxinxi, HttpServletRequest request){
    	dianliangxinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(dianliangxinxi);
        dianliangxinxiService.insert(dianliangxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DianliangxinxiEntity dianliangxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dianliangxinxi);
        dianliangxinxiService.updateById(dianliangxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        dianliangxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
