package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CaigoujianyiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CaigoujianyiView;


/**
 * 采购建议
 *
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface CaigoujianyiService extends IService<CaigoujianyiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CaigoujianyiView> selectListView(Wrapper<CaigoujianyiEntity> wrapper);
   	
   	CaigoujianyiView selectView(@Param("ew") Wrapper<CaigoujianyiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CaigoujianyiEntity> wrapper);
   	
   	void generatePurchaseSuggestions();
   	
   	List<CaigoujianyiEntity> getPendingSuggestions();
   	
   	void updateStatus(Long id, Integer status);
}
