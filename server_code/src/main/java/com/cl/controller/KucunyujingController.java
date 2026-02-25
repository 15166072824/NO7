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

import com.cl.entity.KucunyujingEntity;
import com.cl.entity.view.KucunyujingView;

import com.cl.service.KucunyujingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

@RestController
@RequestMapping("/kucunyujing")
public class KucunyujingController {
    @Autowired
    private KucunyujingService kucunyujingService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KucunyujingEntity kucunyujing,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
                                                                                                                                        
        ew.orderBy("addtime", false);
        
        PageUtils page = kucunyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunyujing), params), params));
        return R.ok().put("data", page);
    }

    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KucunyujingEntity kucunyujing,
		HttpServletRequest request){
        EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
        ew.orderBy("addtime", false);
		PageUtils page = kucunyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunyujing), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R list( KucunyujingEntity kucunyujing){
       	EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kucunyujing, "kucunyujing")); 
        return R.ok().put("data", kucunyujingService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(KucunyujingEntity kucunyujing){
        EntityWrapper< KucunyujingEntity> ew = new EntityWrapper< KucunyujingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kucunyujing, "kucunyujing")); 
		KucunyujingView kucunyujingView =  kucunyujingService.selectView(ew);
		return R.ok("查询库存预警成功").put("data", kucunyujingView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KucunyujingEntity kucunyujing = kucunyujingService.selectById(id);
		kucunyujing = kucunyujingService.selectView(new EntityWrapper<KucunyujingEntity>().eq("id", id));
        return R.ok().put("data", kucunyujing);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KucunyujingEntity kucunyujing = kucunyujingService.selectById(id);
		kucunyujing = kucunyujingService.selectView(new EntityWrapper<KucunyujingEntity>().eq("id", id));
        return R.ok().put("data", kucunyujing);
    }

    @RequestMapping("/save")
    @SysLog("新增库存预警")
    public R save(@RequestBody KucunyujingEntity kucunyujing, HttpServletRequest request){
        kucunyujingService.insert(kucunyujing);
        return R.ok();
    }

    @RequestMapping("/add")
    public R add(@RequestBody KucunyujingEntity kucunyujing, HttpServletRequest request){
        kucunyujingService.insert(kucunyujing);
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改库存预警")
    public R update(@RequestBody KucunyujingEntity kucunyujing, HttpServletRequest request){
        kucunyujingService.updateById(kucunyujing);
        return R.ok();
    }

    @RequestMapping("/chuli/{id}")
    @Transactional
    @SysLog("处理库存预警")
    public R chuli(@PathVariable("id") Long id, HttpServletRequest request){
        KucunyujingEntity kucunyujing = kucunyujingService.selectById(id);
        kucunyujing.setChulizhuangtai(1);
        kucunyujing.setChulishijian(new Date());
        kucunyujingService.updateById(kucunyujing);
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除库存预警")
    public R delete(@RequestBody Long[] ids){
        kucunyujingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @IgnoreAuth
    @RequestMapping("/count/unprocessed")
    public R countUnprocessed(){
        Integer count = kucunyujingService.countUnprocessed();
        return R.ok().put("data", count);
    }

}
