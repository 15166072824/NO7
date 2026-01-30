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

import com.cl.entity.KucunYujingJiluEntity;
import com.cl.entity.view.KucunYujingJiluView;

import com.cl.service.KucunYujingJiluService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 库存预警记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@RestController
@RequestMapping("/kucunYujingJilu")
public class KucunYujingJiluController {
    @Autowired
    private KucunYujingJiluService kucunYujingJiluService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KucunYujingJiluEntity kucunYujingJilu,
                                                                                                                                HttpServletRequest request){
                                    EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
                                                                                                                                                                                                    
        
        
        PageUtils page = kucunYujingJiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunYujingJilu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KucunYujingJiluEntity kucunYujingJilu,
		HttpServletRequest request){
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();

		PageUtils page = kucunYujingJiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunYujingJilu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KucunYujingJiluEntity kucunYujingJilu){
       	EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kucunYujingJilu, "kucunYujingJilu")); 
        return R.ok().put("data", kucunYujingJiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KucunYujingJiluEntity kucunYujingJilu){
        EntityWrapper< KucunYujingJiluEntity> ew = new EntityWrapper< KucunYujingJiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kucunYujingJilu, "kucunYujingJilu")); 
		KucunYujingJiluView kucunYujingJiluView =  kucunYujingJiluService.selectView(ew);
		return R.ok("查询库存预警记录成功").put("data", kucunYujingJiluView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KucunYujingJiluEntity kucunYujingJilu = kucunYujingJiluService.selectById(id);
		kucunYujingJilu = kucunYujingJiluService.selectView(new EntityWrapper<KucunYujingJiluEntity>().eq("id", id));
        return R.ok().put("data", kucunYujingJilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KucunYujingJiluEntity kucunYujingJilu = kucunYujingJiluService.selectById(id);
		kucunYujingJilu = kucunYujingJiluService.selectView(new EntityWrapper<KucunYujingJiluEntity>().eq("id", id));
        return R.ok().put("data", kucunYujingJilu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增库存预警记录")
    public R save(@RequestBody KucunYujingJiluEntity kucunYujingJilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(kucunYujingJilu);
        kucunYujingJiluService.insert(kucunYujingJilu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增库存预警记录")
    @RequestMapping("/add")
    public R add(@RequestBody KucunYujingJiluEntity kucunYujingJilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(kucunYujingJilu);
        kucunYujingJiluService.insert(kucunYujingJilu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改库存预警记录")
    public R update(@RequestBody KucunYujingJiluEntity kucunYujingJilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kucunYujingJilu);
        kucunYujingJiluService.updateById(kucunYujingJilu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除库存预警记录")
    public R delete(@RequestBody Long[] ids){
        kucunYujingJiluService.deleteBatchIds(Arrays.asList(ids));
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
		
		Wrapper<KucunYujingJiluEntity> wrapper = new EntityWrapper<KucunYujingJiluEntity>();
		if(map.get("remindstart")!=null) {
			wrapper.ge(MPUtil.camelToSnake(columnName), map.get("remindstart"));
		}
		if(map.get("remindend")!=null) {
			wrapper.le(MPUtil.camelToSnake(columnName), map.get("remindend"));
		}


		int count = kucunYujingJiluService.selectCount(wrapper);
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
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
        List<Map<String, Object>> result = MPUtil.snakeListToCamel(kucunYujingJiluService.selectValue(params, ew));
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
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = MPUtil.snakeListToCamel(kucunYujingJiluService.selectValue(params, ew));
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
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
        List<Map<String, Object>> result = MPUtil.snakeListToCamel(kucunYujingJiluService.selectTimeStatValue(params, ew));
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
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = MPUtil.snakeListToCamel(kucunYujingJiluService.selectTimeStatValue(params, ew));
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
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
        List<Map<String, Object>> result = MPUtil.snakeListToCamel(kucunYujingJiluService.selectGroup(params, ew));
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
    public R count(@RequestParam Map<String, Object> params,KucunYujingJiluEntity kucunYujingJilu, HttpServletRequest request){
        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<KucunYujingJiluEntity>();
        int count = kucunYujingJiluService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunYujingJilu), params), params));
        return R.ok().put("data", count);
    }



}