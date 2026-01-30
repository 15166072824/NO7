package com.cl.task;

import com.cl.service.CaigoujianyiService;
import com.cl.service.KucunyujingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class InventoryScheduledTask {

    @Autowired
    private KucunyujingService kucunyujingService;

    @Autowired
    private CaigoujianyiService caigoujianyiService;

    @Scheduled(cron = "0 0 8 * * ?")
    public void dailyInventoryCheck() {
        System.out.println("开始执行每日库存检查任务...");
        kucunyujingService.checkAndCreateAlerts();
        System.out.println("每日库存检查任务执行完成");
    }

    @Scheduled(cron = "0 0 9 1 * ?")
    public void monthlyPurchaseSuggestion() {
        System.out.println("开始执行月度采购建议生成任务...");
        caigoujianyiService.generatePurchaseSuggestions();
        System.out.println("月度采购建议生成任务执行完成");
    }

    @Scheduled(cron = "0 0 */4 * * ?")
    public void quarterlyInventoryCheck() {
        System.out.println("开始执行每4小时库存检查任务...");
        kucunyujingService.checkAndCreateAlerts();
        System.out.println("每4小时库存检查任务执行完成");
    }
}
