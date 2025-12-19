package com.zdww.agro.bi.core.util;


import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public abstract class DateUtils {

    /**
     * Default time format :  yyyy-MM-dd HH:mm:ss
     */
    public static final String DEFAULT_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static DateTimeFormatter noSep = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    /**
     * Time format :  yyyy-MM-dd HH:mm
     */
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";
    public static final String HOUR_TIME_FORMAT = "yyyy-MM-dd HH";
    public static final String TIME_FORMAT = "HH:mm";

    /**
     * Default date format
     */
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    /**
     * Default month format
     */
    public static final String MONTH_FORMAT = "yyyy-MM";
    /**
     * Default day format
     */
    public static final String DAY_FORMAT = "dd";


    //Date pattern,  demo:  2013-09-11
    public static final String DATE_PATTERN = "^[0-9]{4}\\-[0-9]{2}\\-[0-9]{2}$";


    private DateUtils() {
    }

    /*
    * 判断是否为日期格式,如: 2016-12-12
    * */
    public static boolean isDate(String dateAsText) {
        return StringUtils.isNotEmpty(dateAsText) && dateAsText.matches(DATE_PATTERN);
    }

    public static Date now() {
        return new Date();
    }

    public static String toDateText(Date date) {
        return toDateText(date, DATE_FORMAT);
    }

    public static String toDateText(Date date, String pattern) {
        if (date == null || pattern == null) {
            return null;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        return dateFormat.format(date);
    }

    public static Date getDate(String dateText) {
        return getDate(dateText, DATE_FORMAT);
    }


    public static Date getDate(String dateText, String pattern) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        try {
            return dateFormat.parse(dateText);
        } catch (ParseException e) {
            throw new IllegalStateException("Parse date from [" + dateText + "," + pattern + "] failed", e);
        }
    }

    public static String toDateTime(Date date) {
        return toDateText(date, DATE_TIME_FORMAT);
    }


    /**
     * Return current year.
     *
     * @return Current year
     */
    public static int currentYear() {
        return calendar().get(Calendar.YEAR);
    }

    public static Calendar calendar() {
        return Calendar.getInstance();
    }

    /**
     * 获取当前日期往前推n个月的日期
     * @param monthNum 需往前推多少月
     * @return
     */
    public static String getDateBeforeMonth(int monthNum){
    	Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.MONTH, calendar.get(Calendar.MONTH)-monthNum);
        Date updateDate = calendar.getTime();
        String dateStr = DateUtils.toDateText(updateDate);
        return dateStr;
    }

    /**
     * 获取指定时间往前推n个小时的时间
     * @param hourNum 需往前推多少小时
     * @return
     */
    public static String getBeforeTime(Date time,int hourNum){
    	Calendar calendar = Calendar.getInstance();
        calendar.setTime(time);
        calendar.set(Calendar.HOUR, calendar.get(Calendar.HOUR)-hourNum);
        Date updateDate = calendar.getTime();
        String dateStr = toDateText(updateDate, DEFAULT_DATE_TIME_FORMAT);
        return dateStr;
    }

    /**
     * 获取指定时间往后推n个小时的时间
     * @param hourNum 需往后推多少小时
     * @return
     */
    public static String getAfterTime(Date time,int hourNum){
    	Calendar calendar = Calendar.getInstance();
    	calendar.setTime(time);
    	calendar.set(Calendar.HOUR, calendar.get(Calendar.HOUR)+hourNum);
    	Date updateDate = calendar.getTime();
    	String dateStr = toDateText(updateDate, DEFAULT_DATE_TIME_FORMAT);
    	return dateStr;
    }

    public static String formatDateOfNoSep(LocalDateTime date) {
        if (date == null) {
            return null;
        }
        return date.format(noSep);
    }

    /**
     * 计算两个日期相隔的天数
     * @param first
     * @param second
     * @return
     * @throws ParseException
     */
    public static int  longOfTwoDate(Date first,Date second) throws ParseException{
	     Calendar calendar = Calendar.getInstance();
	     calendar.setTime(first);
	     int cnt = 0;
	     while(calendar.getTime().compareTo(second)!=0){
	         calendar.add(Calendar.DATE, 1);
	         cnt++;
	     }
	     return cnt;
     }

    /**
     * 获取两个日期之间的间隔天数
     * @return
     */
     public static int getGapCount(Date startDate, Date endDate) {
             Calendar fromCalendar = Calendar.getInstance();
             fromCalendar.setTime(startDate);
             fromCalendar.set(Calendar.HOUR_OF_DAY, 0);
             fromCalendar.set(Calendar.MINUTE, 0);
             fromCalendar.set(Calendar.SECOND, 0);
             fromCalendar.set(Calendar.MILLISECOND, 0);

             Calendar toCalendar = Calendar.getInstance();
             toCalendar.setTime(endDate);
             toCalendar.set(Calendar.HOUR_OF_DAY, 0);
             toCalendar.set(Calendar.MINUTE, 0);
             toCalendar.set(Calendar.SECOND, 0);
             toCalendar.set(Calendar.MILLISECOND, 0);

             return (int) ((toCalendar.getTime().getTime() - fromCalendar.getTime().getTime()) / (1000 * 60 * 60 * 24));
     }

     /**
      * 获取今日时间的起点
      * @return
      */
     public static String getnowDateStart(){
    	 String start = "";
    	 String nowDate = toDateText(new Date());
    	 start = nowDate + " 00:00:00";
    	 return start;
     }

     /**
      * 获取今日时间的止点
      * @return
      */
     public static String getnowDateEnd(){
    	 String start = "";
    	 String nowDate = toDateText(new Date());
    	 start = nowDate + " 23:59:59";
    	 return start;
     }

     /**
      * 日期格式化，字符串转换为日期
      *
      * @param strDate 日期字符串
      * @return 返回Date型日期
      */
     public static LocalDateTime parse(String strDate) {
         return LocalDateTime.parse(strDate, dtf);
     }

//     public static void main(String[] args) {
//		String time = getDateBeforeMonth(11);
//		System.out.println(time);
//	}

}
