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

import com.cl.entity.CaigoujianyiEntity;
import com.cl.entity.view.CaigoujianyiView;

import com.cl.service.CaigoujianyiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

@RestController
@RequestMapping("/caigoujianyi")
public class CaigoujianyiController {
    @Autowired
    private CaigoujianyiService caigoujianyiService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CaigoujianyiEntity caigoujianyi,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
                                                                                                                                        
        ew.orderBy("addtime", false);
        
        PageUtils page = caigoujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", page);
    }

    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CaigoujianyiEntity caigoujianyi,
		HttpServletRequest request){
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        ew.orderBy("addtime", false);
		PageUtils page = caigoujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R list( CaigoujianyiEntity caigoujianyi){
       	EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( caigoujianyi, "caigoujianyi")); 
        return R.ok().put("data", caigoujianyiService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(CaigoujianyiEntity caigoujianyi){
        EntityWrapper< CaigoujianyiEntity> ew = new EntityWrapper< CaigoujianyiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( caigoujianyi, "caigoujianyi")); 
		CaigoujianyiView caigoujianyiView =  caigoujianyiService.selectView(ew);
		return R.ok("查询采购建议成功").put("data", caigoujianyiView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CaigoujianyiEntity caigoujianyi = caigoujianyiService.selectById(id);
		caigoujianyi = caigoujianyiService.selectView(new EntityWrapper<CaigoujianyiEntity>().eq("id", id));
        return R.ok().put("data", caigoujianyi);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CaigoujianyiEntity caigoujianyi = caigoujianyiService.selectById(id);
		caigoujianyi = caigoujianyiService.selectView(new EntityWrapper<CaigoujianyiEntity>().eq("id", id));
        return R.ok().put("data", caigoujianyi);
    }

    @RequestMapping("/save")
    @SysLog("新增采购建议")
    public R save(@RequestBody CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        caigoujianyiService.insert(caigoujianyi);
        return R.ok();
    }

    @RequestMapping("/add")
    public R add(@RequestBody CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        caigoujianyiService.insert(caigoujianyi);
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改采购建议")
    public R update(@RequestBody CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        caigoujianyiService.updateById(caigoujianyi);
        return R.ok();
    }

    @RequestMapping("/queren/{id}")
    @Transactional
    @SysLog("确认采购建议")
    public R queren(@PathVariable("id") Long id, HttpServletRequest request){
        CaigoujianyiEntity caigoujianyi = caigoujianyiService.selectById(id);
        caigoujianyi.setZhuangtai(1);
        caigoujianyiService.updateById(caigoujianyi);
        return R.ok();
    }

    @IgnoreAuth
    @RequestMapping("/generate")
    @SysLog("生成采购建议")
    public R generate(HttpServletRequest request){
        caigoujianyiService.generateCaigoujianyi();
        return R.ok("采购建议生成成功");
    }

    @RequestMapping("/delete")
    @SysLog("删除采购建议")
    public R delete(@RequestBody Long[] ids){
        caigoujianyiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

}
