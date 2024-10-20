package org.dromara.web.task;

import lombok.extern.slf4j.Slf4j;
import org.dromara.web.service.IEqEquipmentLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * @ClassName : DataTask
 * @Author : ZZC
 * @Date : 2024/10/18 23:53
 * @Description : 数据任务
 **/
@Component
@Slf4j
public class DataTask {

    @Autowired
    private IEqEquipmentLogService logService;

//    cron表达式
//    秒，分，时，日，月，星期

//    "0 0 * * * *"                    表示每小时0分0秒执行一次
//    " */10 * * * * *"                表示每10秒执行一次
//    "0 0 8-10 * * *"                 表示每天8，9，10点执行
//    "0 0/30 8-10 * * *"              表示每天8点到10点，每半小时执行
//    "0 0 9-17 * * MON-FRI"           表示每周一至周五，9点到17点的0分0秒执行
//    "0 0 0 25 12 ?"                  表示每年圣诞节（12月25日）0时0分0秒执行
//  @Scheduled(fixedRate = 5000) 每隔5秒执行一次定时任务
//  @Scheduled(fixedRate = 5000) ：上一次开始执行时间点之后5秒再执行
//  @Scheduled(fixedDelay = 5000) ：上一次执行完毕时间点之后5秒再执行
//  @Scheduled(initialDelay=1000, fixedRate=5000) ：第一次延迟1秒后执行，之后按fixedRate的规则每5秒执行一次


//    @Scheduled(cron = "0/5 * * * * ?") //每5秒执行一次
//    @Scheduled(cron = "0 0 * * * ?") //每小时执行一次（在每小时的开始处）
//    @Scheduled(cron = "0 0 0 * * ?")//每天执行一次（在每天的开始处）
    @Scheduled(cron = "0 0 0 1 * ?")//每月执行一次（在每月的第一天的开始处）
//    @Scheduled(cron = "0 0 0 1 1 ?")//每年执行一次（在每年的1月1日的开始处）
    public void timeTask(){
        log.info("定时任务："+new Date());
        LocalDate currentDate = LocalDate.now();
        LocalDate startTime = currentDate.minusMonths(12);//获取当前日期的前12个月
        String yearMonthDay = startTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        int deleteNum = logService.deleteLogBeforeDate(yearMonthDay);
        log.info("定时删除日志数量："+deleteNum);
    }

}
