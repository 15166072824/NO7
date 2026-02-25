package com.cl.dao;

import com.cl.entity.YaopinyujingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YaopinyujingView;


public interface YaopinyujingDao extends BaseMapper<YaopinyujingEntity> {
	
	List<YaopinyujingView> selectListView(@Param("ew") Wrapper<YaopinyujingEntity> wrapper);

	List<YaopinyujingView> selectListView(Pagination page,@Param("ew") Wrapper<YaopinyujingEntity> wrapper);
	
	YaopinyujingView selectView(@Param("ew") Wrapper<YaopinyujingEntity> wrapper);

}
