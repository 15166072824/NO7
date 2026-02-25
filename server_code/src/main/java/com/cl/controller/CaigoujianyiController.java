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
import com.cl.entity.YaopinxinxiEntity;

import com.cl.service.CaigoujianyiService;
import com.cl.service.YaopinxinxiService;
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

    @Autowired
    private YaopinxinxiService yaopinxinxiService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CaigoujianyiEntity caigoujianyi,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        
        PageUtils page = caigoujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", page);
    }

	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CaigoujianyiEntity caigoujianyi,
		HttpServletRequest request){
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();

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

    @SysLog("新增采购建议")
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

    @RequestMapping("/delete")
    @SysLog("删除采购建议")
    public R delete(@RequestBody Long[] ids){
        caigoujianyiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,CaigoujianyiEntity caigoujianyi, HttpServletRequest request){
        EntityWrapper<CaigoujianyiEntity> ew = new EntityWrapper<CaigoujianyiEntity>();
        int count = caigoujianyiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoujianyi), params), params));
        return R.ok().put("data", count);
    }

    @RequestMapping("/generate")
    @SysLog("生成采购建议清单")
    public R generate(HttpServletRequest request){
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        ew.isNotNull("zuidikucun");
        List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(ew);
        
        List<CaigoujianyiEntity> jianyiList = new ArrayList<>();
        for(YaopinxinxiEntity yaopin : yaopinList){
            if(yaopin.getZuidikucun() != null && yaopin.getKucun() != null){
                if(yaopin.getKucun() < yaopin.getZuidikucun()){
                    CaigoujianyiEntity jianyi = new CaigoujianyiEntity();
                    jianyi.setYaopinid(yaopin.getId());
                    jianyi.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                    jianyi.setGuige(yaopin.getGuige());
                    jianyi.setDangqiankucun(yaopin.getKucun());
                    jianyi.setZuidikucun(yaopin.getZuidikucun());
                    int jianyiCaigouLiang = yaopin.getZuidikucun() * 3 - yaopin.getKucun();
                    jianyi.setJianyicaigouliang(jianyiCaigouLiang);
                    jianyi.setDanjia(yaopin.getDanjia());
                    if(yaopin.getDanjia() != null){
                        jianyi.setYujijine(yaopin.getDanjia() * jianyiCaigouLiang);
                    }
                    jianyi.setJianyitime(new Date());
                    jianyi.setJianyizhuangtai("待采购");
                    jianyiList.add(jianyi);
                }
            }
        }
        
        for(CaigoujianyiEntity jianyi : jianyiList){
            caigoujianyiService.insert(jianyi);
        }
        
        return R.ok().put("data", jianyiList.size()).put("msg", "成功生成" + jianyiList.size() + "条采购建议");
    }

    @RequestMapping("/caigou/{id}")
    @SysLog("标记为已采购")
    public R caigou(@PathVariable("id") Long id, HttpServletRequest request){
        CaigoujianyiEntity jianyi = caigoujianyiService.selectById(id);
        if(jianyi != null){
            jianyi.setJianyizhuangtai("已采购");
            jianyi.setCaigoutime(new Date());
            caigoujianyiService.updateById(jianyi);
            
            if(jianyi.getYaopinid() != null && jianyi.getJianyicaigouliang() != null){
                YaopinxinxiEntity yaopin = yaopinxinxiService.selectById(jianyi.getYaopinid());
                if(yaopin != null){
                    yaopin.setKucun(yaopin.getKucun() + jianyi.getJianyicaigouliang());
                    yaopinxinxiService.updateById(yaopin);
                }
            }
            return R.ok();
        }
        return R.error("采购建议记录不存在");
    }

    @RequestMapping("/ignore/{id}")
    @SysLog("忽略采购建议")
    public R ignore(@PathVariable("id") Long id, HttpServletRequest request){
        CaigoujianyiEntity jianyi = caigoujianyiService.selectById(id);
        if(jianyi != null){
            jianyi.setJianyizhuangtai("已忽略");
            caigoujianyiService.updateById(jianyi);
            return R.ok();
        }
        return R.error("采购建议记录不存在");
    }

}
