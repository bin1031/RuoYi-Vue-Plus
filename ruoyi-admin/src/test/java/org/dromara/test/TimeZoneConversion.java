package org.dromara.test;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.TimeZone;

public class TimeZoneConversion {
    private static String getTimeWithZone(String dateTimeStr, String zoneId){
        // 定义日期时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 将字符串解析为LocalDateTime
        LocalDateTime localDateTime = LocalDateTime.parse(dateTimeStr, formatter);
        // 默认指定原始时区UTC+08:00
        ZoneId utc08 = ZoneId.of("UTC+08:00");
        // 转换为ZonedDateTime对象
        ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, utc08);
        // 定义目标时区
        ZoneId utc = ZoneId.of(zoneId);
        return formatter.format(zonedDateTime.withZoneSameInstant(utc));
    }

        public static void main(String[] args) {
            // 给定的时间字符串
            String dateTimeStr = "2024-11-03 00:30:00";
            String zoneId = "UTC+07:00";
            String timeWithZone = getTimeWithZone(dateTimeStr, zoneId);
            System.out.println(timeWithZone);
        }




}
