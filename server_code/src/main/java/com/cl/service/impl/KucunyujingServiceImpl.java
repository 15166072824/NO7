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

import com.cl.dao.KucunyujingDao;
import com.cl.entity.KucunyujingEntity;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.service.KucunyujingService;
import com.cl.service.YaopinxinxiService;
import com.cl.entity.view.KucunyujingView;

import java.util.Date;

@Service("kucunyujingService")
public class KucunyujingServiceImpl extends ServiceImpl<KucunyujingDao, KucunyujingEntity> implements KucunyujingService {

    @Autowired
    private YaopinxinxiService yaopinxinxiService;
    
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KucunyujingEntity> page = this.selectPage(
                new Query<KucunyujingEntity>(params).getPage(),
                new EntityWrapper<KucunyujingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KucunyujingEntity> wrapper) {
		  Page<KucunyujingView> page =new Query<KucunyujingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KucunyujingView> selectListView(Wrapper<KucunyujingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KucunyujingView selectView(Wrapper<KucunyujingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

	@Override
	public void checkAndCreateAlerts() {
		List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(
			new EntityWrapper<YaopinxinxiEntity>()
				.where("zuidikucun IS NOT NULL")
				.and("zuidikucun > 0")
		);
		
		for (YaopinxinxiEntity yaopin : yaopinList) {
			if (yaopin.getKucun() != null && yaopin.getZuidikucun() != null) {
				if (yaopin.getKucun() <= yaopin.getZuidikucun()) {
					EntityWrapper<KucunyujingEntity> wrapper = new EntityWrapper<>();
					wrapper.eq("yaopinmingcheng", yaopin.getYaopinmingcheng())
						.eq("chulizhuangtai", 0);
					List<KucunyujingEntity> existingAlerts = this.selectList(wrapper);
					
					if (existingAlerts.isEmpty()) {
						KucunyujingEntity alert = new KucunyujingEntity();
						alert.setYaopinmingcheng(yaopin.getYaopinmingcheng());
						alert.setDangqiankucun(yaopin.getKucun());
						alert.setZuidikucun(yaopin.getZuidikucun());
						alert.setYujingleixing("库存不足");
						alert.setYujingneirong("药品【" + yaopin.getYaopinmingcheng() + "】当前库存为" + yaopin.getKucun() + "，低于最低库存阈值" + yaopin.getZuidikucun() + "，请及时采购！");
						alert.setChulizhuangtai(0);
						alert.setYujingshijian(new Date());
						alert.setAddtime(new Date());
						this.insert(alert);
					}
					
					if (yaopin.getYujingzhuangtai() == null || yaopin.getYujingzhuangtai() == 0) {
						yaopin.setYujingzhuangtai(1);
						yaopinxinxiService.updateById(yaopin);
					}
				} else {
					if (yaopin.getYujingzhuangtai() != null && yaopin.getYujingzhuangtai() == 1) {
						yaopin.setYujingzhuangtai(0);
						yaopinxinxiService.updateById(yaopin);
					}
				}
			}
		}
	}

	@Override
	public List<KucunyujingEntity> getUnhandledAlerts() {
		return this.selectList(
			new EntityWrapper<KucunyujingEntity>()
				.eq("chulizhuangtai", 0)
				.orderBy("yujingshijian", false)
		);
	}

	@Override
	public void handleAlert(Long id, String handler, String remark) {
		KucunyujingEntity alert = this.selectById(id);
		if (alert != null) {
			alert.setChulizhuangtai(1);
			alert.setChuliren(handler);
			alert.setChulishijian(new Date());
			alert.setChulibeizhu(remark);
			this.updateById(alert);
		}
	}

}
