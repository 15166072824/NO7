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

import com.cl.entity.RukujiluEntity;
import com.cl.entity.view.RukujiluView;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.entity.YaopinyujingEntity;

import com.cl.service.RukujiluService;
import com.cl.service.YaopinxinxiService;
import com.cl.service.YaopinyujingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

@RestController
@RequestMapping("/rukujilu")
public class RukujiluController {
    @Autowired
    private RukujiluService rukujiluService;

    @Autowired
    private YaopinxinxiService yaopinxinxiService;

    @Autowired
    private YaopinyujingService yaopinyujingService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,RukujiluEntity rukujilu,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<RukujiluEntity> ew = new EntityWrapper<RukujiluEntity>();
        
        PageUtils page = rukujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, rukujilu), params), params));
        return R.ok().put("data", page);
    }

	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,RukujiluEntity rukujilu,
		HttpServletRequest request){
        EntityWrapper<RukujiluEntity> ew = new EntityWrapper<RukujiluEntity>();

		PageUtils page = rukujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, rukujilu), params), params));
        return R.ok().put("data", page);
    }

	@RequestMapping("/lists")
    public R list( RukujiluEntity rukujilu){
       	EntityWrapper<RukujiluEntity> ew = new EntityWrapper<RukujiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( rukujilu, "rukujilu")); 
        return R.ok().put("data", rukujiluService.selectListView(ew));
    }

	@RequestMapping("/query")
    public R query(RukujiluEntity rukujilu){
        EntityWrapper< RukujiluEntity> ew = new EntityWrapper< RukujiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( rukujilu, "rukujilu")); 
		RukujiluView rukujiluView =  rukujiluService.selectView(ew);
		return R.ok("查询入库记录成功").put("data", rukujiluView);
    }
	
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        RukujiluEntity rukujilu = rukujiluService.selectById(id);
		rukujilu = rukujiluService.selectView(new EntityWrapper<RukujiluEntity>().eq("id", id));
        return R.ok().put("data", rukujilu);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        RukujiluEntity rukujilu = rukujiluService.selectById(id);
		rukujilu = rukujiluService.selectView(new EntityWrapper<RukujiluEntity>().eq("id", id));
        return R.ok().put("data", rukujilu);
    }

    @RequestMapping("/save")
    @SysLog("新增入库记录")
    @Transactional
    public R save(@RequestBody RukujiluEntity rukujilu, HttpServletRequest request){
        rukujiluService.insert(rukujilu);
        updateYaopinKucun(rukujilu.getYaopinmingcheng(), rukujilu.getKucun(), true);
        return R.ok();
    }

    @SysLog("新增入库记录")
    @RequestMapping("/add")
    @Transactional
    public R add(@RequestBody RukujiluEntity rukujilu, HttpServletRequest request){
        rukujiluService.insert(rukujilu);
        updateYaopinKucun(rukujilu.getYaopinmingcheng(), rukujilu.getKucun(), true);
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改入库记录")
    public R update(@RequestBody RukujiluEntity rukujilu, HttpServletRequest request){
        RukujiluEntity oldRukujilu = rukujiluService.selectById(rukujilu.getId());
        rukujiluService.updateById(rukujilu);
        if(oldRukujilu != null && rukujilu.getKucun() != null && !rukujilu.getKucun().equals(oldRukujilu.getKucun())){
            int diff = rukujilu.getKucun() - (oldRukujilu.getKucun() != null ? oldRukujilu.getKucun() : 0);
            updateYaopinKucun(rukujilu.getYaopinmingcheng(), diff, true);
        }
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除入库记录")
    @Transactional
    public R delete(@RequestBody Long[] ids){
        for(Long id : ids){
            RukujiluEntity rukujilu = rukujiluService.selectById(id);
            if(rukujilu != null && rukujilu.getKucun() != null){
                updateYaopinKucun(rukujilu.getYaopinmingcheng(), rukujilu.getKucun(), false);
            }
        }
        rukujiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    private void updateYaopinKucun(String yaopinmingcheng, Integer num, boolean isAdd){
        if(StringUtils.isBlank(yaopinmingcheng) || num == null){
            return;
        }
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        ew.eq("yaopinmingcheng", yaopinmingcheng);
        YaopinxinxiEntity yaopin = yaopinxinxiService.selectOne(ew);
        if(yaopin != null){
            int oldKucun = yaopin.getKucun() != null ? yaopin.getKucun() : 0;
            int newKucun = isAdd ? oldKucun + num : oldKucun - num;
            yaopin.setKucun(newKucun);
            yaopinxinxiService.updateById(yaopin);
        }
    }

    private void checkAndCreateYujing(YaopinxinxiEntity yaopin){
        if(yaopin.getZuidikucun() != null && yaopin.getKucun() != null){
            if(yaopin.getKucun() <= yaopin.getZuidikucun()){
                YaopinyujingEntity yujing = new YaopinyujingEntity();
                yujing.setYaopinid(yaopin.getId());
                yujing.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                yujing.setDangqiankucun(yaopin.getKucun());
                yujing.setZuidikucun(yaopin.getZuidikucun());
                if(yaopin.getKucun() == 0){
                    yujing.setYujingleixing("库存耗尽");
                }else if(yaopin.getKucun() <= yaopin.getZuidikucun() / 2){
                    yujing.setYujingleixing("库存过低");
                }else{
                    yujing.setYujingleixing("库存不足");
                }
                yujing.setYujingzhuangtai("未处理");
                yujing.setYujingtime(new Date());
                yaopinyujingService.insert(yujing);
            }
        }
    }

}
