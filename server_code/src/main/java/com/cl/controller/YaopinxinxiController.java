package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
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

import com.cl.service.YaopinxinxiService;
import com.cl.service.TokenService;
import com.cl.service.KucunYujingJiluService;
import com.cl.service.CaigouJianyiQingdanService;
import com.cl.service.RukujiluService;
import com.cl.service.ChukujiluService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

import com.cl.entity.KucunYujingJiluEntity;
import com.cl.entity.CaigouJianyiQingdanEntity;
import com.cl.entity.RukujiluEntity;
import com.cl.entity.ChukujiluEntity;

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
    private KucunYujingJiluService kucunYujingJiluService;
    
    @Autowired
    private CaigouJianyiQingdanService caigouJianyiQingdanService;
    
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
     * 刷新库存预警
     */
    @RequestMapping("/refreshAlert")
    @SysLog("刷新库存预警")
    public R refreshAlert(HttpServletRequest request){
        try {
            // 获取所有药品信息
            List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(new EntityWrapper<YaopinxinxiEntity>());
            
            // 当前时间
            Date now = new Date();
            
            // 遍历所有药品，检查库存和有效期
            for (YaopinxinxiEntity yaopin : yaopinList) {
                // 检查库存预警
                if (yaopin.getZuidiKucunYuzhi() != null && yaopin.getZuidiKucunYuzhi() > 0) {
                    if (yaopin.getKucun() < yaopin.getZuidiKucunYuzhi()) {
                        // 库存低于阈值，创建预警记录
                        KucunYujingJiluEntity yujing = new KucunYujingJiluEntity();
                        yujing.setYaopinId(yaopin.getId());
                        yujing.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                        yujing.setDangqianKucun(yaopin.getKucun());
                        yujing.setYujingShijian(now);
                        yujing.setYujingLeixing("低库存");
                        yujing.setYujingZhuangtai("未处理");
                        
                        // 检查是否已有相同的未处理预警
                        EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<>();
                        ew.eq("yaopin_id", yaopin.getId());
                        ew.eq("yujing_leixing", "低库存");
                        ew.eq("yujing_zhuangtai", "未处理");
                        List<KucunYujingJiluEntity> existYujing = kucunYujingJiluService.selectList(ew);
                        
                        if (existYujing.isEmpty()) {
                            kucunYujingJiluService.insert(yujing);
                        }
                        
                        // 更新药品预警状态
                        yaopin.setYujingZhuangtai("低库存");
                        yaopin.setYujingShijian(now);
                        yaopinxinxiService.updateById(yaopin);
                    } else {
                        // 库存正常，更新药品预警状态
                        yaopin.setYujingZhuangtai("正常");
                        yaopinxinxiService.updateById(yaopin);
                    }
                }
                
                // 检查有效期预警（假设有效期格式为yyyy-MM-dd）
                if (yaopin.getYouxiaoqi() != null && !yaopin.getYouxiaoqi().isEmpty()) {
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        Date youxiaoqiDate = sdf.parse(yaopin.getYouxiaoqi());
                        
                        // 计算距离过期还有多少天
                        long diff = youxiaoqiDate.getTime() - now.getTime();
                        int days = (int) (diff / (1000 * 60 * 60 * 24));
                        
                        // 如果距离过期不足30天，创建预警
                        if (days > 0 && days <= 30) {
                            KucunYujingJiluEntity yujing = new KucunYujingJiluEntity();
                            yujing.setYaopinId(yaopin.getId());
                            yujing.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                            yujing.setDangqianKucun(yaopin.getKucun());
                            yujing.setYujingShijian(now);
                            yujing.setYujingLeixing("即将过期");
                            yujing.setYujingZhuangtai("未处理");
                            
                            // 检查是否已有相同的未处理预警
                            EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<>();
                            ew.eq("yaopin_id", yaopin.getId());
                            ew.eq("yujing_leixing", "即将过期");
                            ew.eq("yujing_zhuangtai", "未处理");
                            List<KucunYujingJiluEntity> existYujing = kucunYujingJiluService.selectList(ew);
                            
                            if (existYujing.isEmpty()) {
                                kucunYujingJiluService.insert(yujing);
                            }
                            
                            // 更新药品预警状态
                            yaopin.setYujingZhuangtai("即将过期");
                            yaopin.setYujingShijian(now);
                            yaopinxinxiService.updateById(yaopin);
                        }
                    } catch (ParseException e) {
                        // 忽略日期解析错误
                    }
                }
            }
            
            return R.ok("库存预警刷新成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("库存预警刷新失败：" + e.getMessage());
        }
    }
    
    /**
     * 生成采购建议清单
     */
    @RequestMapping("/generatePurchaseList")
    @SysLog("生成采购建议清单")
    public R generatePurchaseList(HttpServletRequest request){
        try {
            // 获取所有库存低于阈值的药品
            EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<>();
            ew.gt("zuidi_kucun_yuzhi", 0); // 最低库存阈值大于0
            List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(ew);
            
            // 当前时间
            Date now = new Date();
            
            // 清单编号（使用时间戳）
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String qingdanBianhao = "CG" + sdf.format(now);
            
            // 创建采购建议清单
            for (YaopinxinxiEntity yaopin : yaopinList) {
                if (yaopin.getKucun() < yaopin.getZuidiKucunYuzhi()) {
                    CaigouJianyiQingdanEntity caigou = new CaigouJianyiQingdanEntity();
                    caigou.setQingdanBianhao(qingdanBianhao);
                    caigou.setYaopinId(yaopin.getId());
                    caigou.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                    caigou.setGuige(yaopin.getGuige());
                    caigou.setDanjia(yaopin.getDanjia());
                    caigou.setDangqianKucun(yaopin.getKucun());
                    caigou.setZuidiKucun(yaopin.getZuidiKucunYuzhi());
                    
                    // 建议采购数量 = 最低库存阈值 - 当前库存 + 额外缓冲量(假设为最低库存阈值的50%)
                    int jianyiShuliang = yaopin.getZuidiKucunYuzhi() - yaopin.getKucun() + (yaopin.getZuidiKucunYuzhi() / 2);
                    caigou.setJianyiCaigouShuliang(jianyiShuliang);
                    
                    // 预计金额 = 建议采购数量 * 单价
                    double yujisuJine = jianyiShuliang * yaopin.getDanjia();
                    caigou.setYujisuJine(yujisuJine);
                    
                    caigou.setQingdanZhuangtai("待处理");
                    
                    caigouJianyiQingdanService.insert(caigou);
                }
            }
            
            return R.ok("采购建议清单生成成功，清单编号：" + qingdanBianhao);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("采购建议清单生成失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取库存预警统计
     */
    @RequestMapping("/getAlertStatistics")
    public R getAlertStatistics(HttpServletRequest request){
        try {
            // 统计各类预警数量
            EntityWrapper<KucunYujingJiluEntity> ew = new EntityWrapper<>();
            ew.eq("yujing_zhuangtai", "未处理");
            List<KucunYujingJiluEntity> unprocessedAlerts = kucunYujingJiluService.selectList(ew);
            
            int lowStockCount = 0;
            int expiringCount = 0;
            
            for (KucunYujingJiluEntity alert : unprocessedAlerts) {
                if ("低库存".equals(alert.getYujingLeixing())) {
                    lowStockCount++;
                } else if ("即将过期".equals(alert.getYujingLeixing())) {
                    expiringCount++;
                }
            }
            
            Map<String, Object> statistics = new HashMap<>();
            statistics.put("lowStockCount", lowStockCount);
            statistics.put("expiringCount", expiringCount);
            statistics.put("totalCount", lowStockCount + expiringCount);
            
            // 统计待处理采购建议数量
            EntityWrapper<CaigouJianyiQingdanEntity> ew2 = new EntityWrapper<>();
            ew2.eq("qingdan_zhuangtai", "待处理");
            int pendingPurchaseCount = caigouJianyiQingdanService.selectCount(ew2);
            statistics.put("pendingPurchaseCount", pendingPurchaseCount);
            
            return R.ok().put("data", statistics);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("获取预警统计失败：" + e.getMessage());
        }
    }
    
    /**
     * 历史数据同步
     */
    @RequestMapping("/syncHistoricalData")
    @SysLog("历史数据同步")
    public R syncHistoricalData(HttpServletRequest request){
        try {
            // 获取所有药品信息
            List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(new EntityWrapper<YaopinxinxiEntity>());
            
            // 遍历所有药品，计算实际库存
            for (YaopinxinxiEntity yaopin : yaopinList) {
                // 获取该药品的入库记录
                EntityWrapper<RukujiluEntity> rukuew = new EntityWrapper<>();
                rukuew.eq("yaopinmingcheng", yaopin.getYaopinmingcheng());
                List<RukujiluEntity> rukujiluList = rukujiluService.selectList(rukuew);
                
                // 计算总入库数量
                int totalRuku = 0;
                for (RukujiluEntity rukujilu : rukujiluList) {
                    totalRuku += rukujilu.getKucun();
                }
                
                // 获取该药品的出库记录
                EntityWrapper<ChukujiluEntity> chukuew = new EntityWrapper<>();
                chukuew.eq("yaopinmingcheng", yaopin.getYaopinmingcheng());
                List<ChukujiluEntity> chukujiluList = chukujiluService.selectList(chukuew);
                
                // 计算总出库数量
                int totalChuku = 0;
                for (ChukujiluEntity chukujilu : chukujiluList) {
                    totalChuku += chukujilu.getKucun();
                }
                
                // 计算实际库存 = 总入库 - 总出库
                int actualKucun = totalRuku - totalChuku;
                
                // 更新药品库存
                yaopin.setKucun(actualKucun);
                yaopinxinxiService.updateById(yaopin);
                
                // 检查库存预警
                if (yaopin.getZuidiKucunYuzhi() != null && yaopin.getZuidiKucunYuzhi() > 0) {
                    if (actualKucun < yaopin.getZuidiKucunYuzhi()) {
                        // 库存低于阈值，更新预警状态
                        yaopin.setYujingZhuangtai("低库存");
                        yaopin.setYujingShijian(new Date());
                    } else {
                        // 库存正常，更新预警状态
                        yaopin.setYujingZhuangtai("正常");
                    }
                    yaopinxinxiService.updateById(yaopin);
                }
            }
            
            // 同步完成后，刷新预警
            refreshAlert(request);
            
            return R.ok("历史数据同步成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("历史数据同步失败：" + e.getMessage());
        }
    }

}
