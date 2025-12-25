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

import com.cl.entity.YongdiantongjiEntity;
import com.cl.entity.view.YongdiantongjiView;

import com.cl.service.YongdiantongjiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 用电统计
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/yongdiantongji")
public class YongdiantongjiController {
    @Autowired
    private YongdiantongjiService yongdiantongjiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YongdiantongjiEntity yongdiantongji,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date riqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date riqiend,
                @RequestParam(required = false) Double yongdianzongliangstart,
                @RequestParam(required = false) Double yongdianzongliangend,
		HttpServletRequest request){
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
                if(riqistart!=null) ew.ge("riqi", riqistart);
                if(riqiend!=null) ew.le("riqi", riqiend);
                if(yongdianzongliangstart!=null) ew.ge("yongdianzongliang", yongdianzongliangstart);
                if(yongdianzongliangend!=null) ew.le("yongdianzongliang", yongdianzongliangend);

		PageUtils page = yongdiantongjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yongdiantongji), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YongdiantongjiEntity yongdiantongji, 
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date riqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date riqiend,
                @RequestParam(required = false) Double yongdianzongliangstart,
                @RequestParam(required = false) Double yongdianzongliangend,
		HttpServletRequest request){
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
                if(riqistart!=null) ew.ge("riqi", riqistart);
                if(riqiend!=null) ew.le("riqi", riqiend);
                if(yongdianzongliangstart!=null) ew.ge("yongdianzongliang", yongdianzongliangstart);
                if(yongdianzongliangend!=null) ew.le("yongdianzongliang", yongdianzongliangend);

		PageUtils page = yongdiantongjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yongdiantongji), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YongdiantongjiEntity yongdiantongji){
       	EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yongdiantongji, "yongdiantongji")); 
        return R.ok().put("data", yongdiantongjiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YongdiantongjiEntity yongdiantongji){
        EntityWrapper< YongdiantongjiEntity> ew = new EntityWrapper< YongdiantongjiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yongdiantongji, "yongdiantongji")); 
		YongdiantongjiView yongdiantongjiView =  yongdiantongjiService.selectView(ew);
		return R.ok("查询用电统计成功").put("data", yongdiantongjiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YongdiantongjiEntity yongdiantongji = yongdiantongjiService.selectById(id);
		yongdiantongji = yongdiantongjiService.selectView(new EntityWrapper<YongdiantongjiEntity>().eq("id", id));
        return R.ok().put("data", yongdiantongji);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YongdiantongjiEntity yongdiantongji = yongdiantongjiService.selectById(id);
		yongdiantongji = yongdiantongjiService.selectView(new EntityWrapper<YongdiantongjiEntity>().eq("id", id));
        return R.ok().put("data", yongdiantongji);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YongdiantongjiEntity yongdiantongji, HttpServletRequest request){
    	yongdiantongji.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yongdiantongji);
        yongdiantongjiService.insert(yongdiantongji);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YongdiantongjiEntity yongdiantongji, HttpServletRequest request){
    	yongdiantongji.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yongdiantongji);
        yongdiantongjiService.insert(yongdiantongji);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YongdiantongjiEntity yongdiantongji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yongdiantongji);
        yongdiantongjiService.updateById(yongdiantongji);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yongdiantongjiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	





    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
        List<Map<String, Object>> result = yongdiantongjiService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = yongdiantongjiService.selectValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public R valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
        List<Map<String, Object>> result = yongdiantongjiService.selectTimeStatValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public R valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,@RequestParam String yColumnNameMul,HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = yongdiantongjiService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    public R group(@PathVariable("columnName") String columnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
        List<Map<String, Object>> result = yongdiantongjiService.selectGroup(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }




    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,YongdiantongjiEntity yongdiantongji, HttpServletRequest request){
        EntityWrapper<YongdiantongjiEntity> ew = new EntityWrapper<YongdiantongjiEntity>();
        int count = yongdiantongjiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yongdiantongji), params), params));
        return R.ok().put("data", count);
    }


}
