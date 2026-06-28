package com.example.hitboxer.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @Title:
 * @Package: com.ldartj.inspection.util
 * @Description:
 * @author: 创客软件工作室
 * @date: 2022/1/19 21:39
 * @version: V1.0
 */
public final class DateUtil {
    private static SimpleDateFormat formatSecondsLine = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static SimpleDateFormat formatSeconds = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
    private static SimpleDateFormat formatMinutes = new SimpleDateFormat("yyyy年MM月dd日 HH:mm");
    private static SimpleDateFormat format = new SimpleDateFormat("yyyy年MM月dd日");
    private static SimpleDateFormat formatLine = new SimpleDateFormat("yyyy-MM-dd");
    private static SimpleDateFormat formatYearMonthLine = new SimpleDateFormat("yyyy-MM");
    private static SimpleDateFormat formatMonthDay = new SimpleDateFormat("MM/dd");
    private static SimpleDateFormat formatMonth = new SimpleDateFormat("MM月");
    private static SimpleDateFormat formatYear = new SimpleDateFormat("yyyy年");

    public static String getMonthDay(long time) {
        return  formatMonthDay.format(new Date(time));
    }

    public static String getMonth(long time) {
        return  formatMonth.format(new Date(time));
    }

    public static String getYear(long time) {
        return  formatYear.format(new Date(time));
    }

    public static String getYearMonthLine(long time) {
        return  formatYearMonthLine.format(new Date(time));
    }

    public static String getDate(long time){
        return format.format(new Date(time));
    }

    public static String getDateLine(long time){
        return formatLine.format(new Date(time));
    }

    public static String getDateInMinutes(long time){
        return formatMinutes.format(new Date(time));
    }

    public static String getDateInSeconds(long time){
        return formatSeconds.format(new Date(time));
    }

    public static String getDateInSecondsLine(long time){
        return formatSecondsLine.format(new Date(time));
    }

    public static long parseYearMonthLine (String text) {
        try {
            return formatYearMonthLine.parse(text).getTime();
        } catch (ParseException e) {
            return 0;
        }
    }
}
