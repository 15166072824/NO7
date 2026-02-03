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

import com.cl.entity.YaopinxinxiEntity;
import com.cl.entity.view.YaopinxinxiView;
import com.cl.entity.KucunyujingEntity;
import com.cl.entity.RukujiluEntity;
import com.cl.entity.ChukujiluEntity;

import com.cl.service.YaopinxinxiService;
import com.cl.service.TokenService;
import com.cl.service.KucunyujingService;
import com.cl.service.RukujiluService;
import com.cl.service.ChukujiluService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 药品信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@RestController
@RequestMapping("/yaopinxinxi")
public class YaopinxinxiController {
    @Autowired
    private YaopinxinxiService yaopinxinxiService;

    @Autowired
    private KucunyujingService kucunyujingService;

    @Autowired
    private RukujiluService rukujiluService;

    @Autowired
    private ChukujiluService chukujiluService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YaopinxinxiEntity yaopinxinxi,
                                                                                                                                HttpServletRequest request){
                                    EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = yaopinxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaopinxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YaopinxinxiEntity yaopinxinxi,
		HttpServletRequest request){
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();

		PageUtils page = yaopinxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaopinxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YaopinxinxiEntity yaopinxinxi){
       	EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yaopinxinxi, "yaopinxinxi")); 
        return R.ok().put("data", yaopinxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YaopinxinxiEntity yaopinxinxi){
        EntityWrapper< YaopinxinxiEntity> ew = new EntityWrapper< YaopinxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yaopinxinxi, "yaopinxinxi")); 
		YaopinxinxiView yaopinxinxiView =  yaopinxinxiService.selectView(ew);
		return R.ok("查询药品信息成功").put("data", yaopinxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YaopinxinxiEntity yaopinxinxi = yaopinxinxiService.selectById(id);
		yaopinxinxi = yaopinxinxiService.selectView(new EntityWrapper<YaopinxinxiEntity>().eq("id", id));
        return R.ok().put("data", yaopinxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YaopinxinxiEntity yaopinxinxi = yaopinxinxiService.selectById(id);
		yaopinxinxi = yaopinxinxiService.selectView(new EntityWrapper<YaopinxinxiEntity>().eq("id", id));
        return R.ok().put("data", yaopinxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增药品信息")
    public R save(@RequestBody YaopinxinxiEntity yaopinxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yaopinxinxi);
        yaopinxinxiService.insert(yaopinxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增药品信息")
    @RequestMapping("/add")
    public R add(@RequestBody YaopinxinxiEntity yaopinxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yaopinxinxi);
        yaopinxinxiService.insert(yaopinxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改药品信息")
    public R update(@RequestBody YaopinxinxiEntity yaopinxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yaopinxinxi);
        yaopinxinxiService.updateById(yaopinxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除药品信息")
    public R delete(@RequestBody Long[] ids){
        yaopinxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request, 
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {
		map.put("column", columnName);
		map.put("type", type);
		
		if(type.equals("2")) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			Date remindStartDate = null;
			Date remindEndDate = null;
			if(map.get("remindstart")!=null) {
				Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
				c.setTime(new Date()); 
				c.add(Calendar.DAY_OF_MONTH,remindStart);
				remindStartDate = c.getTime();
				map.put("remindstart", sdf.format(remindStartDate));
			}
			if(map.get("remindend")!=null) {
				Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
				c.setTime(new Date());
				c.add(Calendar.DAY_OF_MONTH,remindEnd);
				remindEndDate = c.getTime();
				map.put("remindend", sdf.format(remindEndDate));
			}
		}
		
		Wrapper<YaopinxinxiEntity> wrapper = new EntityWrapper<YaopinxinxiEntity>();
		if(map.get("remindstart")!=null) {
			wrapper.ge(MPUtil.camelToSnake(columnName), map.get("remindstart"));
		}
		if(map.get("remindend")!=null) {
			wrapper.le(MPUtil.camelToSnake(columnName), map.get("remindend"));
		}


		int count = yaopinxinxiService.selectCount(wrapper);
		return R.ok().put("count", count);
	}
	





    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", MPUtil.camelToSnake(xColumnName));
        params.put("yColumn", MPUtil.camelToSnake(yColumnName));
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        List<Map<String, Object>> result = MPUtil.snakeListToCamel(yaopinxinxiService.selectValue(params, ew));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }

        Collections.sort(result, (map1, map2) -> {
            // 假设 total 总是存在并且是数值类型
            Number total1 = (Number) map1.get("total");
            Number total2 = (Number) map2.get("total");
            if(total1==null)
            {
                total1 = 0;
            }
            if(total2==null)
            {
                total2 = 0;
            }
            String order = request.getParameter("order");
            if(StringUtils.isNotBlank(order)&&order.equals("desc")){
                return Double.compare(total2.doubleValue(), total1.doubleValue());
            }
            return Double.compare(total1.doubleValue(), total2.doubleValue());
        });

        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, HttpServletRequest request) {
        String[] yColumnNames = MPUtil.camelToSnake(yColumnNameMul).split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", MPUtil.camelToSnake(xColumnName));
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = MPUtil.snakeListToCamel(yaopinxinxiService.selectValue(params, ew));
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
        params.put("xColumn", MPUtil.camelToSnake(xColumnName));
        params.put("yColumn", MPUtil.camelToSnake(yColumnName));
        params.put("timeStatType", timeStatType);
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        List<Map<String, Object>> result = MPUtil.snakeListToCamel(yaopinxinxiService.selectTimeStatValue(params, ew));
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
        String[] yColumnNames = MPUtil.camelToSnake(yColumnNameMul).split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = MPUtil.snakeListToCamel(yaopinxinxiService.selectTimeStatValue(params, ew));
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
        params.put("column", MPUtil.camelToSnake(columnName));
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        List<Map<String, Object>> result = MPUtil.snakeListToCamel(yaopinxinxiService.selectGroup(params, ew));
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
    public R count(@RequestParam Map<String, Object> params,YaopinxinxiEntity yaopinxinxi, HttpServletRequest request){
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        int count = yaopinxinxiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaopinxinxi), params), params));
        return R.ok().put("data", count);
    }

    /**
     * 检查库存预警
     * 自动检查所有药品库存，低于阈值时生成预警记录
     */
    @RequestMapping("/checkStockWarning")
    @Transactional
    @SysLog("检查库存预警")
    public R checkStockWarning(HttpServletRequest request){
        // 查询所有药品
        List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(null);
        int warningCount = 0;

        for(YaopinxinxiEntity yaopin : yaopinList){
            Integer kucun = yaopin.getKucun();
            Integer minStock = yaopin.getZuikucunshuliang();

            // 如果设置了最低库存阈值且当前库存低于阈值
            if(minStock != null && kucun != null && kucun < minStock){
                // 检查是否已存在未处理的预警记录
                EntityWrapper<KucunyujingEntity> ew = new EntityWrapper<KucunyujingEntity>();
                ew.eq("yaopinid", yaopin.getId());
                ew.eq("yujingzhuangtai", 0);
                int existCount = kucunyujingService.selectCount(ew);

                if(existCount == 0){
                    // 创建新的预警记录
                    KucunyujingEntity warning = new KucunyujingEntity();
                    warning.setYaopinid(yaopin.getId());
                    warning.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                    warning.setDangqiankucun(kucun);
                    warning.setZuikucunshuliang(minStock);
                    warning.setYujingleixing(1); // 库存不足
                    warning.setYujingzhuangtai(0); // 未处理
                    warning.setYujingshijian(new Date());
                    kucunyujingService.insert(warning);

                    // 更新药品预警状态
                    yaopin.setShifouyujing(1);
                    yaopinxinxiService.updateById(yaopin);

                    warningCount++;
                }
            }
        }

        return R.ok().put("data", warningCount);
    }

    /**
     * 获取库存预警药品列表
     */
    @RequestMapping("/warningList")
    public R warningList(HttpServletRequest request){
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<YaopinxinxiEntity>();
        ew.eq("shifouyujing", 1);
        List<YaopinxinxiEntity> list = yaopinxinxiService.selectList(ew);
        return R.ok().put("data", list);
    }

    /**
     * 生成采购建议清单
     */
    @RequestMapping("/purchaseSuggestion")
    public R purchaseSuggestion(HttpServletRequest request){
        // 查询所有库存低于阈值的药品
        List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(null);
        List<Map<String, Object>> suggestionList = new ArrayList<>();

        for(YaopinxinxiEntity yaopin : yaopinList){
            Integer kucun = yaopin.getKucun();
            Integer minStock = yaopin.getZuikucunshuliang();

            if(minStock != null && kucun != null && kucun < minStock){
                Map<String, Object> suggestion = new HashMap<>();
                suggestion.put("yaopinid", yaopin.getId());
                suggestion.put("yaopinmingcheng", yaopin.getYaopinxinxi());
                suggestion.put("guige", yaopin.getGuige());
                suggestion.put("dangqiankucun", kucun);
                suggestion.put("zuikucunshuliang", minStock);
                suggestion.put("jianyicaigoushuliang", minStock * 2 - kucun); // 建议采购量 = 最低阈值*2 - 当前库存
                suggestion.put("danjia", yaopin.getDanjia());
                suggestion.put("yujiZongjia", yaopin.getDanjia() * (minStock * 2 - kucun));

                // 获取近30天出库量作为参考
                EntityWrapper<ChukujiluEntity> chukuEw = new EntityWrapper<ChukujiluEntity>();
                chukuEw.eq("yaopinmingcheng", yaopin.getYaopinmingcheng());
                Calendar cal = Calendar.getInstance();
                cal.add(Calendar.DAY_OF_MONTH, -30);
                chukuEw.ge("chukushijian", cal.getTime());
                List<ChukujiluEntity> chukuList = chukujiluService.selectList(chukuEw);

                int totalChuku = 0;
                for(ChukujiluEntity chuku : chukuList){
                    totalChuku += chuku.getKucun() != null ? chuku.getKucun() : 0;
                }
                suggestion.put("jin30tianchuku", totalChuku);

                suggestionList.add(suggestion);
            }
        }

        return R.ok().put("data", suggestionList);
    }

    /**
     * 同步库存数据
     * 根据入库和出库记录重新计算库存
     */
    @RequestMapping("/syncStock")
    @Transactional
    @SysLog("同步库存数据")
    public R syncStock(HttpServletRequest request){
        List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(null);
        int updatedCount = 0;

        for(YaopinxinxiEntity yaopin : yaopinList){
            String yaopinmingcheng = yaopin.getYaopinmingcheng();

            // 计算总入库量
            EntityWrapper<RukujiluEntity> rukuEw = new EntityWrapper<RukujiluEntity>();
            rukuEw.eq("yaopinmingcheng", yaopinmingcheng);
            List<RukujiluEntity> rukuList = rukujiluService.selectList(rukuEw);
            int totalRuku = 0;
            for(RukujiluEntity ruku : rukuList){
                totalRuku += ruku.getKucun() != null ? ruku.getKucun() : 0;
            }

            // 计算总出库量
            EntityWrapper<ChukujiluEntity> chukuEw = new EntityWrapper<ChukujiluEntity>();
            chukuEw.eq("yaopinmingcheng", yaopinmingcheng);
            List<ChukujiluEntity> chukuList = chukujiluService.selectList(chukuEw);
            int totalChuku = 0;
            for(ChukujiluEntity chuku : chukuList){
                totalChuku += chuku.getKucun() != null ? chuku.getKucun() : 0;
            }

            // 更新库存
            int newKucun = totalRuku - totalChuku;
            if(newKucun < 0) newKucun = 0;

            if(newKucun != yaopin.getKucun()){
                yaopin.setKucun(newKucun);
                yaopinxinxiService.updateById(yaopin);
                updatedCount++;
            }
        }

        return R.ok().put("data", updatedCount);
    }

    /**
     * 清除预警状态
     */
    @RequestMapping("/clearWarning/{id}")
    @Transactional
    @SysLog("清除药品预警状态")
    public R clearWarning(@PathVariable("id") Long id, HttpServletRequest request){
        YaopinxinxiEntity yaopin = yaopinxinxiService.selectById(id);
        if(yaopin != null){
            yaopin.setShifouyujing(0);
            yaopinxinxiService.updateById(yaopin);
        }
        return R.ok();
    }


}
