package com.cl.task;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.entity.ChukujiluEntity;
import com.cl.entity.KucunyujingEntity;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.entity.CaigoujianyiEntity;
import com.cl.service.ChukujiluService;
import com.cl.service.KucunyujingService;
import com.cl.service.YaopinxinxiService;
import com.cl.service.CaigoujianyiService;

@Component
public class KucunyujingTask {

    @Autowired
    private YaopinxinxiService yaopinxinxiService;
    
    @Autowired
    private KucunyujingService kucunyujingService;
    
    @Autowired
    private CaigoujianyiService caigoujianyiService;
    
    @Autowired
    private ChukujiluService chukujiluService;

    @Scheduled(cron = "0 0 8 * * ?")
    public void checkKucun() {
        System.out.println("开始执行库存检测定时任务: " + new Date());
        
        EntityWrapper<YaopinxinxiEntity> wrapper = new EntityWrapper<>();
        wrapper.isNotNull("zuidikucunyuzhi");
        wrapper.gt("zuidikucunyuzhi", 0);
        List<YaopinxinxiEntity> yaopinList = yaopinxinxiService.selectList(wrapper);
        
        for (YaopinxinxiEntity yaopin : yaopinList) {
            Integer zuidikucunyuzhi = yaopin.getZuidikucunyuzhi();
            Integer kucun = yaopin.getKucun();
            
            if (kucun != null && zuidikucunyuzhi != null && kucun < zuidikucunyuzhi) {
                EntityWrapper<KucunyujingEntity> existWrapper = new EntityWrapper<>();
                existWrapper.eq("yaopinxinxi_id", yaopin.getId());
                existWrapper.eq("chulizhuangtai", 0);
                KucunyujingEntity existYujing = kucunyujingService.selectOne(existWrapper);
                
                if (existYujing == null) {
                    KucunyujingEntity yujing = new KucunyujingEntity();
                    yujing.setYaopinxinxiId(yaopin.getId());
                    yujing.setYaopinmingcheng(yaopin.getYaopinmingcheng());
                    yujing.setGuige(yaopin.getGuige());
                    yujing.setDangqiankucun(kucun);
                    yujing.setZuidikucunyuzhi(zuidikucunyuzhi);
                    yujing.setYujingneirong("药品【" + yaopin.getYaopinmingcheng() + "】当前库存为" + kucun + "，低于最低库存阈值" + zuidikucunyuzhi + "，请及时补充！");
                    yujing.setChulizhuangtai(0);
                    yujing.setYujingshijian(new Date());
                    kucunyujingService.insert(yujing);
                    System.out.println("生成库存预警: " + yaopin.getYaopinmingcheng());
                }
            }
        }
        
        System.out.println("库存检测定时任务执行完成: " + new Date());
    }

    @Scheduled(cron = "0 0 1 1 * ?")
    public void generateCaigoujianyiMonthly() {
        System.out.println("开始执行采购建议生成定时任务: " + new Date());
        
        caigoujianyiService.generateCaigoujianyi();
        
        System.out.println("采购建议生成定时任务执行完成: " + new Date());
    }
}
