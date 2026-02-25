package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YaopinyujingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YaopinyujingView;


public interface YaopinyujingService extends IService<YaopinyujingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YaopinyujingView> selectListView(Wrapper<YaopinyujingEntity> wrapper);
   	
   	YaopinyujingView selectView(@Param("ew") Wrapper<YaopinyujingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YaopinyujingEntity> wrapper);

}
