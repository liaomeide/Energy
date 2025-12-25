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

import com.cl.entity.YunweirenyuanEntity;
import com.cl.entity.view.YunweirenyuanView;

import com.cl.service.YunweirenyuanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 运维人员
 * 后端接口
 * @author 
 * @email 
 * @date 2024-01-30 14:27:04
 */
@RestController
@RequestMapping("/yunweirenyuan")
public class YunweirenyuanController {
    @Autowired
    private YunweirenyuanService yunweirenyuanService;



    
	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		YunweirenyuanEntity u = yunweirenyuanService.selectOne(new EntityWrapper<YunweirenyuanEntity>().eq("renyuanzhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
		String token = tokenService.generateToken(u.getId(), username,"yunweirenyuan",  "运维人员" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody YunweirenyuanEntity yunweirenyuan){
    	//ValidatorUtils.validateEntity(yunweirenyuan);
    	YunweirenyuanEntity u = yunweirenyuanService.selectOne(new EntityWrapper<YunweirenyuanEntity>().eq("renyuanzhanghao", yunweirenyuan.getRenyuanzhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		yunweirenyuan.setId(uId);
        yunweirenyuanService.insert(yunweirenyuan);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        YunweirenyuanEntity u = yunweirenyuanService.selectById(id);
        return R.ok().put("data", u);
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	YunweirenyuanEntity u = yunweirenyuanService.selectOne(new EntityWrapper<YunweirenyuanEntity>().eq("renyuanzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        yunweirenyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YunweirenyuanEntity yunweirenyuan,
		HttpServletRequest request){
        EntityWrapper<YunweirenyuanEntity> ew = new EntityWrapper<YunweirenyuanEntity>();

		PageUtils page = yunweirenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yunweirenyuan), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YunweirenyuanEntity yunweirenyuan, 
		HttpServletRequest request){
        EntityWrapper<YunweirenyuanEntity> ew = new EntityWrapper<YunweirenyuanEntity>();

		PageUtils page = yunweirenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yunweirenyuan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YunweirenyuanEntity yunweirenyuan){
       	EntityWrapper<YunweirenyuanEntity> ew = new EntityWrapper<YunweirenyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yunweirenyuan, "yunweirenyuan")); 
        return R.ok().put("data", yunweirenyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YunweirenyuanEntity yunweirenyuan){
        EntityWrapper< YunweirenyuanEntity> ew = new EntityWrapper< YunweirenyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yunweirenyuan, "yunweirenyuan")); 
		YunweirenyuanView yunweirenyuanView =  yunweirenyuanService.selectView(ew);
		return R.ok("查询运维人员成功").put("data", yunweirenyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YunweirenyuanEntity yunweirenyuan = yunweirenyuanService.selectById(id);
		yunweirenyuan = yunweirenyuanService.selectView(new EntityWrapper<YunweirenyuanEntity>().eq("id", id));
        return R.ok().put("data", yunweirenyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YunweirenyuanEntity yunweirenyuan = yunweirenyuanService.selectById(id);
		yunweirenyuan = yunweirenyuanService.selectView(new EntityWrapper<YunweirenyuanEntity>().eq("id", id));
        return R.ok().put("data", yunweirenyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YunweirenyuanEntity yunweirenyuan, HttpServletRequest request){
    	yunweirenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yunweirenyuan);
    	YunweirenyuanEntity u = yunweirenyuanService.selectOne(new EntityWrapper<YunweirenyuanEntity>().eq("renyuanzhanghao", yunweirenyuan.getRenyuanzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		yunweirenyuan.setId(new Date().getTime());
        yunweirenyuanService.insert(yunweirenyuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YunweirenyuanEntity yunweirenyuan, HttpServletRequest request){
    	yunweirenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yunweirenyuan);
    	YunweirenyuanEntity u = yunweirenyuanService.selectOne(new EntityWrapper<YunweirenyuanEntity>().eq("renyuanzhanghao", yunweirenyuan.getRenyuanzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		yunweirenyuan.setId(new Date().getTime());
        yunweirenyuanService.insert(yunweirenyuan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YunweirenyuanEntity yunweirenyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yunweirenyuan);
        yunweirenyuanService.updateById(yunweirenyuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yunweirenyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
