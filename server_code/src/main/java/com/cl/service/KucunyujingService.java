package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.KucunyujingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KucunyujingView;


public interface KucunyujingService extends IService<KucunyujingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KucunyujingView> selectListView(Wrapper<KucunyujingEntity> wrapper);
   	
   	KucunyujingView selectView(@Param("ew") Wrapper<KucunyujingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KucunyujingEntity> wrapper);
   	
   	Integer countUnprocessed();
}
