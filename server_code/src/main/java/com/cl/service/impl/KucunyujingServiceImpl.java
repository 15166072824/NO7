package com.cl.service.impl;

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
import com.cl.service.KucunyujingService;
import com.cl.entity.view.KucunyujingView;

@Service("kucunyujingService")
public class KucunyujingServiceImpl extends ServiceImpl<KucunyujingDao, KucunyujingEntity> implements KucunyujingService {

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
	public Integer countUnprocessed() {
		return baseMapper.selectCount(new EntityWrapper<KucunyujingEntity>().eq("chulizhuangtai", 0));
	}

}
