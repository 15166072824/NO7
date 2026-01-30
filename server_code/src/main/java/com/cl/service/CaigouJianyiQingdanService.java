package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CaigouJianyiQingdanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CaigouJianyiQingdanView;


/**
 * 采购建议清单
 *
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface CaigouJianyiQingdanService extends IService<CaigouJianyiQingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CaigouJianyiQingdanView> selectListView(Wrapper<CaigouJianyiQingdanEntity> wrapper);
   	
   	CaigouJianyiQingdanView selectView(@Param("ew") Wrapper<CaigouJianyiQingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CaigouJianyiQingdanEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<CaigouJianyiQingdanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<CaigouJianyiQingdanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<CaigouJianyiQingdanEntity> wrapper);



}