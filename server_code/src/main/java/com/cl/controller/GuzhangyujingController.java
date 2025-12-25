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

import com.cl.entity.GuzhangyujingEntity;
import com.cl.entity.view.GuzhangyujingView;

import com.cl.service.GuzhangyujingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 故障预警
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/guzhangyujing")
public class GuzhangyujingController {
    @Autowired
    private GuzhangyujingService guzhangyujingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GuzhangyujingEntity guzhangyujing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yunweirenyuan")) {
			guzhangyujing.setRenyuanzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<GuzhangyujingEntity> ew = new EntityWrapper<GuzhangyujingEntity>();

		PageUtils page = guzhangyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guzhangyujing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GuzhangyujingEntity guzhangyujing, 
		HttpServletRequest request){
        EntityWrapper<GuzhangyujingEntity> ew = new EntityWrapper<GuzhangyujingEntity>();

		PageUtils page = guzhangyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guzhangyujing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GuzhangyujingEntity guzhangyujing){
       	EntityWrapper<GuzhangyujingEntity> ew = new EntityWrapper<GuzhangyujingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( guzhangyujing, "guzhangyujing")); 
        return R.ok().put("data", guzhangyujingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GuzhangyujingEntity guzhangyujing){
        EntityWrapper< GuzhangyujingEntity> ew = new EntityWrapper< GuzhangyujingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( guzhangyujing, "guzhangyujing")); 
		GuzhangyujingView guzhangyujingView =  guzhangyujingService.selectView(ew);
		return R.ok("查询故障预警成功").put("data", guzhangyujingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GuzhangyujingEntity guzhangyujing = guzhangyujingService.selectById(id);
		guzhangyujing = guzhangyujingService.selectView(new EntityWrapper<GuzhangyujingEntity>().eq("id", id));
        return R.ok().put("data", guzhangyujing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GuzhangyujingEntity guzhangyujing = guzhangyujingService.selectById(id);
		guzhangyujing = guzhangyujingService.selectView(new EntityWrapper<GuzhangyujingEntity>().eq("id", id));
        return R.ok().put("data", guzhangyujing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GuzhangyujingEntity guzhangyujing, HttpServletRequest request){
    	guzhangyujing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(guzhangyujing);
        guzhangyujingService.insert(guzhangyujing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GuzhangyujingEntity guzhangyujing, HttpServletRequest request){
    	guzhangyujing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(guzhangyujing);
        guzhangyujingService.insert(guzhangyujing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GuzhangyujingEntity guzhangyujing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(guzhangyujing);
        guzhangyujingService.updateById(guzhangyujing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        guzhangyujingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
