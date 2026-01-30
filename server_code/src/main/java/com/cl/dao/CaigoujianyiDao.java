package com.cl.dao;

import com.cl.entity.CaigoujianyiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CaigoujianyiView;


/**
 * 采购建议
 * 
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface CaigoujianyiDao extends BaseMapper<CaigoujianyiEntity> {
	
	List<CaigoujianyiView> selectListView(@Param("ew") Wrapper<CaigoujianyiEntity> wrapper);

	List<CaigoujianyiView> selectListView(Pagination page,@Param("ew") Wrapper<CaigoujianyiEntity> wrapper);
	
	CaigoujianyiView selectView(@Param("ew") Wrapper<CaigoujianyiEntity> wrapper);
	

}
