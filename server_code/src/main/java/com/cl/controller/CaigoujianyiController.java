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

import com.cl.entity.CaigoujianyiEntity;
import com.cl.entity.view.CaigoujianyiView;

import com.cl.service.CaigoujianyiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

@RestController
@RequestMapping("/caigoujianyi")
public class CaigoujianyiController {
    @Autowired
    private CaigoujianyiService caigoujianyiService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, CaigoujianyiEntity caigoujianyi,
                  HttpServletRequest request){
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        if(StringUtils.isNotBlank(caigoujianyi.getYaopinmingcheng())) {
            ew.like("yaopinmingcheng", caigoujianyi.getYaopinmingcheng());
        }
        if(caigoujianyi.getZhuangtai() != null) {
            ew.eq("zhuangtai", caigoujianyi.getZhuangtai());
        }
        ew.orderBy("addtime", false);
        PageUtils page = caigoujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, CaigoujianyiEntity caigoujianyi,
                  HttpServletRequest request){
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        if(StringUtils.isNotBlank(caigoujianyi.getYaopinmingcheng())) {
            ew.like("yaopinmingcheng", caigoujianyi.getYaopinmingcheng());
        }
        if(caigoujianyi.getZhuangtai() != null) {
            ew.eq("zhuangtai", caigoujianyi.getZhuangtai());
        }
        ew.orderBy("addtime", false);
        PageUtils page = caigoujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/pending")
    public R getPendingSuggestions() {
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        ew.eq("zhuangtai", 0);
        ew.orderBy("addtime", false);
        List<CaigoujianyiEntity> list = caigoujianyiService.selectList(ew);
        return R.ok().put("data", list);
    }

    @RequestMapping("/pending/count")
    public R getPendingCount() {
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        ew.eq("zhuangtai", 0);
        int count = caigoujianyiService.selectCount(ew);
        return R.ok().put("data", count);
    }

    @RequestMapping("/generate")
    @SysLog("生成采购建议")
    public R generateSuggestions() {
        caigoujianyiService.generatePurchaseSuggestions();
        return R.ok();
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CaigoujianyiEntity caigoujianyi = caigoujianyiService.selectById(id);
        caigoujianyi = caigoujianyiService.selectView(new EntityWrapper<CaigoujianyiEntity>().eq("id", id));
        return R.ok().put("data", caigoujianyi);
    }

    @RequestMapping("/save")
    @SysLog("新增采购建议")
    public R save(@RequestBody CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        caigoujianyi.setAddtime(new Date());
        caigoujianyi.setZhuangtai(0);
        caigoujianyiService.insert(caigoujianyi);
        return R.ok();
    }

    @RequestMapping("/update/status/{id}")
    @Transactional
    @SysLog("更新采购建议状态")
    public R updateStatus(@PathVariable("id") Long id, @RequestBody Map<String, Object> params, HttpServletRequest request){
        Integer zhuangtai = (Integer) params.get("zhuangtai");
        CaigoujianyiEntity caigoujianyi = caigoujianyiService.selectById(id);
        if(caigoujianyi != null) {
            caigoujianyi.setZhuangtai(zhuangtai);
            caigoujianyiService.updateById(caigoujianyi);
        }
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改采购建议")
    public R update(@RequestBody CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        caigoujianyiService.updateById(caigoujianyi);
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除采购建议")
    public R delete(@RequestBody Long[] ids){
        caigoujianyiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params, CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        int count = caigoujianyiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", count);
    }
}
