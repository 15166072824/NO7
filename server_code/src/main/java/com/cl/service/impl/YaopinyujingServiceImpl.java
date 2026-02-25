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


import com.cl.dao.YaopinyujingDao;
import com.cl.entity.YaopinyujingEntity;
import com.cl.service.YaopinyujingService;
import com.cl.entity.view.YaopinyujingView;

@Service("yaopinyujingService")
public class YaopinyujingServiceImpl extends ServiceImpl<YaopinyujingDao, YaopinyujingEntity> implements YaopinyujingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YaopinyujingEntity> page = this.selectPage(
                new Query<YaopinyujingEntity>(params).getPage(),
                new EntityWrapper<YaopinyujingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YaopinyujingEntity> wrapper) {
		  Page<YaopinyujingView> page =new Query<YaopinyujingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YaopinyujingView> selectListView(Wrapper<YaopinyujingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YaopinyujingView selectView(Wrapper<YaopinyujingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}
