package com.cl.controller;

import java.text.SimpleDateFormat;
import java.util.*;
import javax.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.SysLog;

import com.cl.entity.KucunyujingEntity;
import com.cl.entity.view.KucunyujingView;

import com.cl.service.KucunyujingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

@RestController
@RequestMapping("/kucunyujing")
public class KucunyujingController {
    @Autowired
    private KucunyujingService kucunyujingService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, KucunyujingEntity kucunyujing,
                  HttpServletRequest request){
        EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
        if(StringUtils.isNotBlank(kucunyujing.getYaopinmingcheng())) {
            ew.like("yaopinmingcheng", kucunyujing.getYaopinmingcheng());
        }
        if(kucunyujing.getChulizhuangtai() != null) {
            ew.eq("chulizhuangtai", kucunyujing.getChulizhuangtai());
        }
        if(StringUtils.isNotBlank(kucunyujing.getYujingleixing())) {
            ew.eq("yujingleixing", kucunyujing.getYujingleixing());
        }
        ew.orderBy("yujingshijian", false);
        PageUtils page = kucunyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunyujing), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, KucunyujingEntity kucunyujing,
                  HttpServletRequest request){
        EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
        if(StringUtils.isNotBlank(kucunyujing.getYaopinmingcheng())) {
            ew.like("yaopinmingcheng", kucunyujing.getYaopinmingcheng());
        }
        if(kucunyujing.getChulizhuangtai() != null) {
            ew.eq("chulizhuangtai", kucunyujing.getChulizhuangtai());
        }
        ew.orderBy("yujingshijian", false);
        PageUtils page = kucunyujingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunyujing), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/unhandled")
    public R getUnhandledAlerts() {
        EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
        ew.eq("chulizhuangtai", 0);
        ew.orderBy("yujingshijian", false);
        List<KucunyujingEntity> list = kucunyujingService.selectList(ew);
        return R.ok().put("data", list);
    }

    @RequestMapping("/unhandled/count")
    public R getUnhandledCount() {
        EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
        ew.eq("chulizhuangtai", 0);
        int count = kucunyujingService.selectCount(ew);
        return R.ok().put("data", count);
    }

    @RequestMapping("/check")
    @SysLog("检查库存预警")
    public R checkAndCreateAlerts() {
        kucunyujingService.checkAndCreateAlerts();
        return R.ok();
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KucunyujingEntity kucunyujing = kucunyujingService.selectById(id);
        kucunyujing = kucunyujingService.selectView(new EntityWrapper<KucunyujingEntity>().eq("id", id));
        return R.ok().put("data", kucunyujing);
    }

    @RequestMapping("/save")
    @SysLog("新增库存预警")
    public R save(@RequestBody KucunyujingEntity kucunyujing, HttpServletRequest request){
        kucunyujing.setYujingshijian(new Date());
        kucunyujing.setChulizhuangtai(0);
        kucunyujingService.insert(kucunyujing);
        return R.ok();
    }

    @RequestMapping("/handle/{id}")
    @Transactional
    @SysLog("处理库存预警")
    public R handle(@PathVariable("id") Long id, @RequestBody Map<String, Object> params, HttpServletRequest request){
        String chuliren = (String) params.get("chuliren");
        kucunyujingService.handleAlert(id, chuliren);
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改库存预警")
    public R update(@RequestBody KucunyujingEntity kucunyujing, HttpServletRequest request){
        kucunyujingService.updateById(kucunyujing);
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除库存预警")
    public R delete(@RequestBody Long[] ids){
        kucunyujingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params, KucunyujingEntity kucunyujing, HttpServletRequest request){
        EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
        int count = kucunyujingService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunyujing), params), params));
        return R.ok().put("data", count);
    }
}
