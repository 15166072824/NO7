package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.KucunYujingJiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KucunYujingJiluView;


/**
 * 库存预警记录
 *
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface KucunYujingJiluService extends IService<KucunYujingJiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KucunYujingJiluView> selectListView(Wrapper<KucunYujingJiluEntity> wrapper);
   	
   	KucunYujingJiluView selectView(@Param("ew") Wrapper<KucunYujingJiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KucunYujingJiluEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<KucunYujingJiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<KucunYujingJiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<KucunYujingJiluEntity> wrapper);



}