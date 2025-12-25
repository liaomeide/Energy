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

import com.cl.entity.GuzhangweixiuEntity;
import com.cl.entity.view.GuzhangweixiuView;

import com.cl.service.GuzhangweixiuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 故障维修
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/guzhangweixiu")
public class GuzhangweixiuController {
    @Autowired
    private GuzhangweixiuService guzhangweixiuService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GuzhangweixiuEntity guzhangweixiu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yunweirenyuan")) {
			guzhangweixiu.setRenyuanzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<GuzhangweixiuEntity> ew = new EntityWrapper<GuzhangweixiuEntity>();

		PageUtils page = guzhangweixiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guzhangweixiu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GuzhangweixiuEntity guzhangweixiu, 
		HttpServletRequest request){
        EntityWrapper<GuzhangweixiuEntity> ew = new EntityWrapper<GuzhangweixiuEntity>();

		PageUtils page = guzhangweixiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guzhangweixiu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GuzhangweixiuEntity guzhangweixiu){
       	EntityWrapper<GuzhangweixiuEntity> ew = new EntityWrapper<GuzhangweixiuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( guzhangweixiu, "guzhangweixiu")); 
        return R.ok().put("data", guzhangweixiuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GuzhangweixiuEntity guzhangweixiu){
        EntityWrapper< GuzhangweixiuEntity> ew = new EntityWrapper< GuzhangweixiuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( guzhangweixiu, "guzhangweixiu")); 
		GuzhangweixiuView guzhangweixiuView =  guzhangweixiuService.selectView(ew);
		return R.ok("查询故障维修成功").put("data", guzhangweixiuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GuzhangweixiuEntity guzhangweixiu = guzhangweixiuService.selectById(id);
		guzhangweixiu = guzhangweixiuService.selectView(new EntityWrapper<GuzhangweixiuEntity>().eq("id", id));
        return R.ok().put("data", guzhangweixiu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GuzhangweixiuEntity guzhangweixiu = guzhangweixiuService.selectById(id);
		guzhangweixiu = guzhangweixiuService.selectView(new EntityWrapper<GuzhangweixiuEntity>().eq("id", id));
        return R.ok().put("data", guzhangweixiu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GuzhangweixiuEntity guzhangweixiu, HttpServletRequest request){
    	guzhangweixiu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(guzhangweixiu);
        guzhangweixiuService.insert(guzhangweixiu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GuzhangweixiuEntity guzhangweixiu, HttpServletRequest request){
    	guzhangweixiu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(guzhangweixiu);
        guzhangweixiuService.insert(guzhangweixiu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GuzhangweixiuEntity guzhangweixiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(guzhangweixiu);
        guzhangweixiuService.updateById(guzhangweixiu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        guzhangweixiuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
