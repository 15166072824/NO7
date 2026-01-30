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


import com.cl.dao.KucunYujingJiluDao;
import com.cl.entity.KucunYujingJiluEntity;
import com.cl.service.KucunYujingJiluService;
import com.cl.entity.view.KucunYujingJiluView;

@Service("kucunYujingJiluService")
public class KucunYujingJiluServiceImpl extends ServiceImpl<KucunYujingJiluDao, KucunYujingJiluEntity> implements KucunYujingJiluService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KucunYujingJiluEntity> page = this.selectPage(
                new Query<KucunYujingJiluEntity>(params).getPage(),
                new EntityWrapper<KucunYujingJiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KucunYujingJiluEntity> wrapper) {
		  Page<KucunYujingJiluView> page =new Query<KucunYujingJiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KucunYujingJiluView> selectListView(Wrapper<KucunYujingJiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KucunYujingJiluView selectView(Wrapper<KucunYujingJiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<KucunYujingJiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<KucunYujingJiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<KucunYujingJiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}