package com.cl.dao;

import com.cl.entity.KucunYujingJiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KucunYujingJiluView;


/**
 * 库存预警记录
 * 
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface KucunYujingJiluDao extends BaseMapper<KucunYujingJiluEntity> {
	
	List<KucunYujingJiluView> selectListView(@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);

	List<KucunYujingJiluView> selectListView(Pagination page,@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);
	
	KucunYujingJiluView selectView(@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);



}