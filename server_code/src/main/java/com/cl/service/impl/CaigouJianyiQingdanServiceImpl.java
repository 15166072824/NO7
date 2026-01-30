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


import com.cl.dao.CaigouJianyiQingdanDao;
import com.cl.entity.CaigouJianyiQingdanEntity;
import com.cl.service.CaigouJianyiQingdanService;
import com.cl.entity.view.CaigouJianyiQingdanView;

@Service("caigouJianyiQingdanService")
public class CaigouJianyiQingdanServiceImpl extends ServiceImpl<CaigouJianyiQingdanDao, CaigouJianyiQingdanEntity> implements CaigouJianyiQingdanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CaigouJianyiQingdanEntity> page = this.selectPage(
                new Query<CaigouJianyiQingdanEntity>(params).getPage(),
                new EntityWrapper<CaigouJianyiQingdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CaigouJianyiQingdanEntity> wrapper) {
		  Page<CaigouJianyiQingdanView> page =new Query<CaigouJianyiQingdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<CaigouJianyiQingdanView> selectListView(Wrapper<CaigouJianyiQingdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CaigouJianyiQingdanView selectView(Wrapper<CaigouJianyiQingdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<CaigouJianyiQingdanEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<CaigouJianyiQingdanEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<CaigouJianyiQingdanEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}