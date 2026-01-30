package com.cl.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;

import com.cl.dao.CaigoujianyiDao;
import com.cl.entity.CaigoujianyiEntity;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.entity.ChukujiluEntity;
import com.cl.service.CaigoujianyiService;
import com.cl.service.YaopinxinxiService;
import com.cl.service.ChukujiluService;
import com.cl.entity.view.CaigoujianyiView;

import java.util.Date;
import java.util.Calendar;

@Service("caigoujianyiService")
public class CaigoujianyiServiceImpl extends ServiceImpl<CaigoujianyiDao, CaigoujianyiEntity> implements CaigoujianyiService {

    @Autowired
    private YaopinxinxiService yaopinxinxiService;
    
    @Autowired
    private ChukujiluService chukujiluService;
    
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CaigoujianyiEntity> page = this.selectPage(
                new Query<CaigoujianyiEntity>(params).getPage(),
                new EntityWrapper<CaigoujianyiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CaigoujianyiEntity> wrapper) {
		  Page<CaigoujianyiView> page =new Query<CaigoujianyiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<CaigoujianyiView> selectListView(Wrapper<CaigoujianyiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CaigoujianyiView selectView(Wrapper<CaigoujianyiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

	@Override
	public void generatePurchaseSuggestions() {
		List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(
			new EntityWrapper<YaopinxinxiEntity>()
				.where("zuidikucun IS NOT NULL")
				.and("zuidikucun > 0")
		);
		
		for (YaopinxinxiEntity yaopin : yaopinList) {
			if (yaopin.getKucun() != null && yaopin.getZuidikucun() != null) {
				if (yaopin.getKucun() <= yaopin.getZuidikucun() * 1.5) {
					EntityWrapper<CaigoujianyiEntity> wrapper = new EntityWrapper<>();
					wrapper.eq("yaopinmingcheng", yaopin.getYaopinmingcheng())
						.eq("zhuangtai", 0);
					List<CaigoujianyiEntity> existingSuggestions = this.selectList(wrapper);
					
					if (existingSuggestions.isEmpty()) {
						int averageMonthlyConsumption = calculateAverageMonthlyConsumption(yaopin.getYaopinmingcheng());
						int suggestedQuantity = calculateSuggestedQuantity(yaopin, averageMonthlyConsumption);
						
						CaigoujianyiEntity suggestion = new CaigoujianyiEntity();
						suggestion.setYaopinmingcheng(yaopin.getYaopinmingcheng());
						suggestion.setGuige(yaopin.getGuige());
						suggestion.setDangqiankucun(yaopin.getKucun());
						suggestion.setZuidikucun(yaopin.getZuidikucun());
						suggestion.setJianyicaigoushuliang(suggestedQuantity);
						suggestion.setPingjunyuexiaohaoliang(averageMonthlyConsumption);
						suggestion.setJianyicaigouriqi(new Date());
						suggestion.setJianyishuoming(generateSuggestionDescription(yaopin, suggestedQuantity, averageMonthlyConsumption));
						suggestion.setZhuangtai(0);
						suggestion.setShengchengshijian(new Date());
						suggestion.setAddtime(new Date());
						this.insert(suggestion);
					}
				}
			}
		}
	}

	private int calculateAverageMonthlyConsumption(String yaopinmingcheng) {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.MONTH, -3);
		Date threeMonthsAgo = calendar.getTime();
		
		List<ChukujiluEntity> chukuList = chukujiluService.selectList(
			new EntityWrapper<ChukujiluEntity>()
				.eq("yaopinmingcheng", yaopinmingcheng)
				.ge("chukushijian", threeMonthsAgo)
		);
		
		if (chukuList == null || chukuList.isEmpty()) {
			return 0;
		}
		
		int totalConsumption = chukuList.stream()
			.mapToInt(ChukujiluEntity::getKucun)
			.sum();
		
		return totalConsumption / 3;
	}

	private int calculateSuggestedQuantity(YaopinxinxiEntity yaopin, int averageMonthlyConsumption) {
		int safetyStock = yaopin.getZuidikucun();
		int currentStock = yaopin.getKucun();
		int monthlyDemand = Math.max(averageMonthlyConsumption, safetyStock);
		int suggestedQuantity = monthlyDemand * 2 - currentStock;
		return Math.max(suggestedQuantity, safetyStock);
	}

	private String generateSuggestionDescription(YaopinxinxiEntity yaopin, int suggestedQuantity, int averageMonthlyConsumption) {
		StringBuilder sb = new StringBuilder();
		sb.append("药品【").append(yaopin.getYaopinmingcheng()).append("】");
		sb.append("当前库存：").append(yaopin.getKucun()).append("，");
		sb.append("最低库存阈值：").append(yaopin.getZuidikucun()).append("，");
		sb.append("月均消耗量：").append(averageMonthlyConsumption).append("，");
		sb.append("建议采购数量：").append(suggestedQuantity);
		return sb.toString();
	}

	@Override
	public List<CaigoujianyiEntity> getPendingSuggestions() {
		return this.selectList(
			new EntityWrapper<CaigoujianyiEntity>()
				.eq("zhuangtai", 0)
				.orderBy("shengchengshijian", false)
		);
	}

	@Override
	public void updateStatus(Long id, Integer status) {
		CaigoujianyiEntity suggestion = this.selectById(id);
		if (suggestion != null) {
			suggestion.setZhuangtai(status);
			this.updateById(suggestion);
		}
	}

}
