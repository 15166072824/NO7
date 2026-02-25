package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;
import java.util.Date;
import java.util.Calendar;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;

import org.springframework.beans.factory.annotation.Autowired;

import com.cl.dao.CaigoujianyiDao;
import com.cl.entity.CaigoujianyiEntity;
import com.cl.entity.ChukujiluEntity;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.service.CaigoujianyiService;
import com.cl.service.ChukujiluService;
import com.cl.service.YaopinxinxiService;
import com.cl.entity.view.CaigoujianyiView;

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
	public void generateCaigoujianyi() {
		List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(
			new EntityWrapper<YaopinxinxiEntity>().isNotNull("zuidikucunyuzhi")
		);
		
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MONTH, -1);
		Date oneMonthAgo = cal.getTime();
		
		for (YaopinxinxiEntity yaopin : yaopinList) {
			Integer kucun = yaopin.getKucun();
			Integer yuzhi = yaopin.getZuidikucunyuzhi();
			
			if (yuzhi == null || kucun >= yuzhi) {
				continue;
			}
			
			int chukuCount = 0;
			List<ChukujiluEntity> chukuList = chukujiluService.selectList(
				new EntityWrapper<ChukujiluEntity>()
					.eq("yaopinmingcheng", yaopin.getYaopinmingcheng())
					.ge("chukushijian", oneMonthAgo)
			);
			
			for (ChukujiluEntity chuku : chukuList) {
				chukuCount += chuku.getKucun();
			}
			
			int jianyi = yuzhi * 2 - kucun;
			if (chukuCount > 0) {
				jianyi = Math.max(jianyi, chukuCount);
			}
			
			CaigoujianyiEntity exist = this.selectOne(
				new EntityWrapper<CaigoujianyiEntity>()
					.eq("yaopinxinxi_id", yaopin.getId())
					.eq("zhuangtai", 0)
			);
			
			if (exist == null) {
				CaigoujianyiEntity jianyiEntity = new CaigoujianyiEntity();
				jianyiEntity.setYaopinxinxiId(yaopin.getId());
				jianyiEntity.setYaopinmingcheng(yaopin.getYaopinmingcheng());
				jianyiEntity.setGuige(yaopin.getGuige());
				jianyiEntity.setDanjia(yaopin.getDanjia());
				jianyiEntity.setDangqiankucun(kucun);
				jianyiEntity.setZuidikucunyuzhi(yuzhi);
				jianyiEntity.setYuechukuliang(chukuCount);
				jianyiEntity.setJianyicaigoushuliang(jianyi);
				jianyiEntity.setShengchengshijian(new Date());
				jianyiEntity.setZhuangtai(0);
				jianyiEntity.setAddtime(new Date());
				this.insert(jianyiEntity);
			}
		}
	}

}
