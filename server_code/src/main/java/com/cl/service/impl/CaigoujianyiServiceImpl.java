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


import com.cl.dao.CaigoujianyiDao;
import com.cl.entity.CaigoujianyiEntity;
import com.cl.service.CaigoujianyiService;
import com.cl.entity.view.CaigoujianyiView;

@Service("caigoujianyiService")
public class CaigoujianyiServiceImpl extends ServiceImpl<CaigoujianyiDao, CaigoujianyiEntity> implements CaigoujianyiService {

    	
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

}
