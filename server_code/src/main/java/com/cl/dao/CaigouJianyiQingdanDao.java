package com.cl.dao;

import com.cl.entity.CaigouJianyiQingdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CaigouJianyiQingdanView;


/**
 * 采购建议清单
 * 
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface CaigouJianyiQingdanDao extends BaseMapper<CaigouJianyiQingdanEntity> {
	
	List<CaigouJianyiQingdanView> selectListView(@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);

	List<CaigouJianyiQingdanView> selectListView(Pagination page,@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);
	
	CaigouJianyiQingdanView selectView(@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);



}