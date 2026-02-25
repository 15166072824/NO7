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

import com.cl.entity.ChukujiluEntity;
import com.cl.entity.view.ChukujiluView;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.entity.YaopinyujingEntity;

import com.cl.service.ChukujiluService;
import com.cl.service.YaopinxinxiService;
import com.cl.service.YaopinyujingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

@RestController
@RequestMapping("/chukujilu")
public class ChukujiluController {
    @Autowired
    private ChukujiluService chukujiluService;

    @Autowired
    private YaopinxinxiService yaopinxinxiService;

    @Autowired
    private YaopinyujingService yaopinyujingService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChukujiluEntity chukujilu,
                                                                                HttpServletRequest request){
                                    EntityWrapper<ChukujiluEntity> ew = new EntityWrapper<ChukujiluEntity>();
        
        PageUtils page = chukujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chukujilu), params), params));
        return R.ok().put("data", page);
    }

	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChukujiluEntity chukujilu,
		HttpServletRequest request){
        EntityWrapper<ChukujiluEntity> ew = new EntityWrapper<ChukujiluEntity>();

		PageUtils page = chukujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chukujilu), params), params));
        return R.ok().put("data", page);
    }

	@RequestMapping("/lists")
    public R list( ChukujiluEntity chukujilu){
       	EntityWrapper<ChukujiluEntity> ew = new EntityWrapper<ChukujiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chukujilu, "chukujilu")); 
        return R.ok().put("data", chukujiluService.selectListView(ew));
    }

	@RequestMapping("/query")
    public R query(ChukujiluEntity chukujilu){
        EntityWrapper< ChukujiluEntity> ew = new EntityWrapper< ChukujiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chukujilu, "chukujilu")); 
		ChukujiluView chukujiluView =  chukujiluService.selectView(ew);
		return R.ok("查询出库记录成功").put("data", chukujiluView);
    }
	
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChukujiluEntity chukujilu = chukujiluService.selectById(id);
		chukujilu = chukujiluService.selectView(new EntityWrapper<ChukujiluEntity>().eq("id", id));
        return R.ok().put("data", chukujilu);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChukujiluEntity chukujilu = chukujiluService.selectById(id);
		chukujilu = chukujiluService.selectView(new EntityWrapper<ChukujiluEntity>().eq("id", id));
        return R.ok().put("data", chukujilu);
    }

    @RequestMapping("/save")
    @SysLog("新增出库记录")
    @Transactional
    public R save(@RequestBody ChukujiluEntity chukujilu, HttpServletRequest request){
        chukujiluService.insert(chukujilu);
        updateYaopinKucunAndCheckYujing(chukujilu.getYaopinmingcheng(), chukujilu.getKucun());
        return R.ok();
    }

    @SysLog("新增出库记录")
    @RequestMapping("/add")
    @Transactional
    public R add(@RequestBody ChukujiluEntity chukujilu, HttpServletRequest request){
        chukujiluService.insert(chukujilu);
        updateYaopinKucunAndCheckYujing(chukujilu.getYaopinmingcheng(), chukujilu.getKucun());
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改出库记录")
    public R update(@RequestBody ChukujiluEntity chukujilu, HttpServletRequest request){
        ChukujiluEntity oldChukujilu = chukujiluService.selectById(chukujilu.getId());
        chukujiluService.updateById(chukujilu);
        if(oldChukujilu != null && chukujilu.getKucun() != null && !chukujilu.getKucun().equals(oldChukujilu.getKucun())){
            int diff = chukujilu.getKucun() - (oldChukujilu.getKucun() != null ? oldChukujilu.getKucun() : 0);
            if(diff > 0){
                updateYaopinKucunAndCheckYujing(chukujilu.getYaopinmingcheng(), diff);
            }else{
                EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
                ew.eq("yaopinmingcheng", chukujilu.getYaopinmingcheng());
                YaopinxinxiEntity yaopin = yaopinxinxiService.selectOne(ew);
                if(yaopin != null){
                    int oldKucun = yaopin.getKucun() != null ? yaopin.getKucun() : 0;
                    yaopin.setKucun(oldKucun - diff);
                    yaopinxinxiService.updateById(yaopin);
                }
            }
        }
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除出库记录")
    @Transactional
    public R delete(@RequestBody Long[] ids){
        for(Long id : ids){
            ChukujiluEntity chukujilu = chukujiluService.selectById(id);
            if(chukujilu != null && chukujilu.getKucun() != null){
                EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
                ew.eq("yaopinmingcheng", chukujilu.getYaopinmingcheng());
                YaopinxinxiEntity yaopin = yaopinxinxiService.selectOne(ew);
                if(yaopin != null){
                    int oldKucun = yaopin.getKucun() != null ? yaopin.getKucun() : 0;
                    yaopin.setKucun(oldKucun + chukujilu.getKucun());
                    yaopinxinxiService.updateById(yaopin);
                }
            }
        }
        chukujiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    private void updateYaopinKucunAndCheckYujing(String yaopinmingcheng, Integer num){
        if(StringUtils.isBlank(yaopinmingcheng) || num == null){
            return;
        }
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        ew.eq("yaopinmingcheng", yaopinmingcheng);
        YaopinxinxiEntity yaopin = yaopinxinxiService.selectOne(ew);
        if(yaopin != null){
            int oldKucun = yaopin.getKucun() != null ? yaopin.getKucun() : 0;
            int newKucun = oldKucun - num;
            if(newKucun < 0){
                newKucun = 0;
            }
            yaopin.setKucun(newKucun);
            yaopinxinxiService.updateById(yaopin);
            checkAndCreateYujing(yaopin);
        }
    }

    private void checkAndCreateYujing(YaopinxinxiEntity yaopin){
        if(yaopin.getZuidikucun() != null && yaopin.getKucun() != null){
            if(yaopin.getKucun() <= yaopin.getZuidikucun()){
                EntityWrapper<YaopinyujingEntity> ew = new EntityWrapper<YaopinyujingEntity>();
                ew.eq("yaopinid", yaopin.getId());
                ew.eq("yujingzhuangtai", "未处理");
                ew.orderBy("yujingtime", false);
                ew.last("LIMIT 1");
                YaopinyujingEntity lastYujing = yaopinyujingService.selectOne(ew);
                if(lastYujing == null || !lastYujing.getDangqiankucun().equals(yaopin.getKucun())){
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

}
