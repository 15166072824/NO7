package com.cl.dao;

import com.cl.entity.KucunyujingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KucunyujingView;

/**
 * 库存预警记录
 * 
 * @author 
 * @email 
 * @date 2025-02-03
 */
public interface KucunyujingDao extends BaseMapper<KucunyujingEntity> {
	
	List<KucunyujingEntity> selectListView(@Param("ew") Wrapper<KucunyujingEntity> wrapper);

	List<KucunyujingView> selectListView(Pagination page,@Param("ew") Wrapper<KucunyujingEntity> wrapper);
	
	KucunyujingView selectView(@Param("ew") Wrapper<KucunyujingEntity> wrapper);
	
}
