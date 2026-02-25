package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.YaopinyujingEntity;
import com.cl.entity.view.YaopinyujingView;

import com.cl.service.YaopinyujingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

@RestController
@RequestMapping("/yaopinyujing")
public class YaopinyujingController {
    @Autowired
    private YaopinyujingService yaopinyujingService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YaopinyujingEntity yaopinyujing,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<YaopinyujingEntity> ew = new EntityWrapper<YaopinyujingEntity>();
        
        PageUtils page = yaopinyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaopinyujing), params), params));
        return R.ok().put("data", page);
    }

	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YaopinyujingEntity yaopinyujing,
		HttpServletRequest request){
        EntityWrapper<YaopinyujingEntity> ew = new EntityWrapper<YaopinyujingEntity>();

		PageUtils page = yaopinyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaopinyujing), params), params));
        return R.ok().put("data", page);
    }

	@RequestMapping("/lists")
    public R list( YaopinyujingEntity yaopinyujing){
       	EntityWrapper<YaopinyujingEntity> ew = new EntityWrapper<YaopinyujingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yaopinyujing, "yaopinyujing")); 
        return R.ok().put("data", yaopinyujingService.selectListView(ew));
    }

	@RequestMapping("/query")
    public R query(YaopinyujingEntity yaopinyujing){
        EntityWrapper< YaopinyujingEntity> ew = new EntityWrapper< YaopinyujingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yaopinyujing, "yaopinyujing")); 
		YaopinyujingView yaopinyujingView =  yaopinyujingService.selectView(ew);
		return R.ok("查询药品预警成功").put("data", yaopinyujingView);
    }
	
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YaopinyujingEntity yaopinyujing = yaopinyujingService.selectById(id);
		yaopinyujing = yaopinyujingService.selectView(new EntityWrapper<YaopinyujingEntity>().eq("id", id));
        return R.ok().put("data", yaopinyujing);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YaopinyujingEntity yaopinyujing = yaopinyujingService.selectById(id);
		yaopinyujing = yaopinyujingService.selectView(new EntityWrapper<YaopinyujingEntity>().eq("id", id));
        return R.ok().put("data", yaopinyujing);
    }

    @RequestMapping("/save")
    @SysLog("新增药品预警")
    public R save(@RequestBody YaopinyujingEntity yaopinyujing, HttpServletRequest request){
        yaopinyujingService.insert(yaopinyujing);
        return R.ok();
    }

    @SysLog("新增药品预警")
    @RequestMapping("/add")
    public R add(@RequestBody YaopinyujingEntity yaopinyujing, HttpServletRequest request){
        yaopinyujingService.insert(yaopinyujing);
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改药品预警")
    public R update(@RequestBody YaopinyujingEntity yaopinyujing, HttpServletRequest request){
        yaopinyujingService.updateById(yaopinyujing);
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除药品预警")
    public R delete(@RequestBody Long[] ids){
        yaopinyujingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,YaopinyujingEntity yaopinyujing, HttpServletRequest request){
        EntityWrapper<YaopinyujingEntity> ew = new EntityWrapper<YaopinyujingEntity>();
        int count = yaopinyujingService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaopinyujing), params), params));
        return R.ok().put("data", count);
    }

    @RequestMapping("/chuli/{id}")
    @SysLog("处理药品预警")
    public R chuli(@PathVariable("id") Long id, @RequestBody(required = false) Map<String, Object> params, HttpServletRequest request){
        YaopinyujingEntity yaopinyujing = yaopinyujingService.selectById(id);
        if(yaopinyujing != null){
            yaopinyujing.setYujingzhuangtai("已处理");
            yaopinyujing.setChulitime(new Date());
            if(params != null && params.get("chulibeizhu") != null){
                yaopinyujing.setChulibeizhu(params.get("chulibeizhu").toString());
            }
            yaopinyujingService.updateById(yaopinyujing);
            return R.ok();
        }
        return R.error("预警记录不存在");
    }

    @RequestMapping("/weichuliCount")
    public R weichuliCount(HttpServletRequest request){
        EntityWrapper<YaopinyujingEntity> ew = new EntityWrapper<YaopinyujingEntity>();
        ew.eq("yujingzhuangtai", "未处理");
        int count = yaopinyujingService.selectCount(ew);
        return R.ok().put("data", count);
    }

}
