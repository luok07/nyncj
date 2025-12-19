package com.zdww.agro.portal.controller;

import com.zdww.agro.portal.model.PortalSsoLog;
import com.zdww.agro.portal.model.UserAccessStatistic;
import com.zdww.agro.portal.service.PortalSsoLogService;
import com.zdww.agro.portal.service.SysMessageService;
import com.zdww.agro.portal.service.UserAccessStatisticService;
import com.zdww.agro.utils.TimeHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * TODO
 * [概述]: 统计每个系统点击的数量
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@RestController
@RequestMapping("/count")
public class UserAccessStatisticController {
    private Logger logger = LoggerFactory.getLogger(UserAccessStatisticController.class);
    @Autowired
    private UserAccessStatisticService userAccessStatisticService;
    @Autowired
    private PortalSsoLogService portalSsoLogService;
    @Autowired
    private SysMessageService sysMessageService;

    @GetMapping(value = "/insertUserHitNum")
    public void insertUserHitNum(String appCode,String appName){
        //先查表里是否有该应用
        UserAccessStatistic userTotalHit = null;
        try {
            userTotalHit = userAccessStatisticService.getUserTotalHit(appCode);
            if (null == userTotalHit){
                UserAccessStatistic userAccessStatistic = new UserAccessStatistic();
                userAccessStatistic.setAppCode(appCode);
                userAccessStatistic.setAppName(appName);
                userAccessStatistic.setHitNum(1);
                userAccessStatistic.setId(getUUID());
                userAccessStatisticService.insertUserHitNum(userAccessStatistic);
            }else {
                int hitNum = userTotalHit.getHitNum();
                hitNum += 1;
                userTotalHit.setHitNum(hitNum);
                userAccessStatisticService.updateUserHitNum(userTotalHit);
            }
        } catch (Exception e) {
            logger.error("统计用户点击量信息异常：" + e.getMessage());
        }

    }

    @GetMapping(value = "/insertPortalSsoLog")
    public void insertPortalSsoLog(String appCode,String appName,String userName){
        try {
            PortalSsoLog portalSsoLog = new PortalSsoLog();
            portalSsoLog.setUserName(userName);
            portalSsoLog.setAppCode(appCode);
            portalSsoLog.setAppName(appName);
            portalSsoLog.setClickTime(TimeHelper.getCurrentTime());
            portalSsoLogService.insertPortalSsoLog(portalSsoLog);
        } catch (Exception e) {
            logger.error("统计用户点击量信息异常：" + e.getMessage());
        }

    }
    /**
     * 自动生成32位的UUid，对应数据库的主键id进行插入用。
     *
     * @return
     */
    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }


    @GetMapping(value = "/insertUserLoginLog")
    public void insertUserLoginLog(String userAcctId){
        try {
            userAccessStatisticService.insertUserLoginLog(userAcctId, TimeHelper.getCurrentTime());
        } catch (Exception e) {
            logger.error("保存用户登录日志异常：" + e.getMessage());
        }

    }

    /**
     * 查询用户总量数据
     * @return
     */
    @GetMapping(value = "/getUserNum")
    public Map<String,Object> getUserNum(){
        Map<String,Object> retMap = new HashMap<>();
        try {
            Map<String,Object> map = userAccessStatisticService.getUserNum();
            retMap.put("code","200");
            retMap.put("data",map);
        } catch (Exception e) {
            logger.error("查询用户总量数据异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 查询登录次数
     * @return
     */
    @GetMapping(value = "/getLoginUserNum")
    public Map<String,Object> getLoginUserNum(){
        Map<String,Object> retMap = new HashMap<>();
        try {
            Map<String,Object> map = userAccessStatisticService.getLoginUserNum();
            retMap.put("code","200");
            retMap.put("data",map);
        } catch (Exception e) {
            logger.error("查询登录次数异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 查询活跃用户数量
     * @return
     */
    @GetMapping(value = "/getLivenessUser")
    public Map<String,Object> getLivenessUser(){
        Map<String,Object> retMap = new HashMap<>();
        try {
            Map<String,Object> map = userAccessStatisticService.getLivenessUser();
            Map<String,Object> livenessMap = userAccessStatisticService.getLivenessLevelUser();
            if(map != null){
                livenessMap.put("livenessNum",map.get("livenessNum"));
            }
            retMap.put("code","200");
            retMap.put("data",livenessMap);
        } catch (Exception e) {
            logger.error("询活跃用户数量异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 查询用户操作日志
     * @return
     */
    @GetMapping(value = "/getOperateLog")
    public Map<String,Object> getOperateLog(int page,int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        try {
            int size = 0;
            int size1 = 0;
            int size2 = 0;
            if(pageSize % 2 == 0){
                size = pageSize;
                size1 = size/2;
                size2 = size/2;
            }else{
                size = pageSize - 1;
                size1 = size/2 + 1;
                size2 = size/2;
            }
            List<Map<String,Object>> list = userAccessStatisticService.getOperateLog(page * size1,size1);
            List<Map<String,Object>> list1 = userAccessStatisticService.getSsoLoginLog(page * size2,size2);
            for(Map map : list1){
                list.add(map);
            }
            //用户总数
            Map<String,Object> totalUserNum = userAccessStatisticService.getUserNum();
            //登录次数
            Map<String,Object> totalLoginNum = userAccessStatisticService.getLoginUserNum();
            //活跃用户
            Map<String,Object> livenessNum = userAccessStatisticService.getLivenessUser();
            Map<String,Object> livenessUser = userAccessStatisticService.getLivenessLevelUser();
            if(livenessNum != null){
                livenessUser.put("livenessNum",livenessNum.get("livenessNum"));
            }
            Map<String,Object> dataMap = new HashMap<>();
            dataMap.put("totalUserNum",totalUserNum);
            dataMap.put("totalLoginNum",totalLoginNum);
            dataMap.put("livenessUser",livenessUser);
            dataMap.put("operateLog",list);
            retMap.put("code","200");
            retMap.put("data",dataMap);
        } catch (Exception e) {
            logger.error("询活跃用户数量异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 系统访问量排名
     * @return
     */
    @GetMapping(value = "/getServiceRank")
    public Map<String,Object> getServiceRank(){
        Map<String,Object> retMap = new HashMap<>();
        String year = TimeHelper.getCurrentYear();
        String month = TimeHelper.getCurrentYear() + "-" + TimeHelper.getCurrentMonth();
        String day = TimeHelper.getCurrentYear() + "-" + TimeHelper.getCurrentMonth() + "-" +TimeHelper.getCurrentDay();
        year = "2022";
        month = "2022-01";
        day = "2022-01-01";
        try {
            List<Map<String,Object>> yearList = portalSsoLogService.getServiceRank(year);
            for(Map<String,Object> map : yearList){
                Integer monthCount = portalSsoLogService.getServiceRankByAppCode(map.get("appCode").toString(),month);
                Integer dayCount = portalSsoLogService.getServiceRankByAppCode(map.get("appCode").toString(),day);
                map.put("appMonthNum",monthCount);
                map.put("appDayNum",dayCount);
            }
            retMap.put("code",200);
            retMap.put("data",yearList);
        } catch (Exception e) {
            logger.error("查询系统访问量排名异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 软硬件数据
     * @return
     */
    @GetMapping(value = "/getServerData")
    public Map<String,Object> getServerData(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        Integer logNum = portalSsoLogService.selectLogNum();
        Map<String,Object> map1 = new HashMap<>();
        Map<String,Object> map2 = new HashMap<>();
        Map<String,Object> map3 = new HashMap<>();
        Map<String,Object> map4 = new HashMap<>();
        Map<String,Object> map5 = new HashMap<>();
        map1.put("label","数据源监控");
        map1.put("value",9);
        map2.put("label","数据表监控");
        map2.put("value",235);
        map3.put("label","日志监控");
        map3.put("value",logNum);
        map4.put("label","监控主机");
        map4.put("value",24);
        map5.put("label","监控端口");
        map5.put("value",38);
        retList.add(map1);
        retList.add(map2);
        retList.add(map3);
        retList.add(map4);
        retList.add(map5);
        retMap.put("code",200);
        retMap.put("data",retList);
        return retMap;
    }

    @GetMapping(value = "/getServiceFluxCount")
    public Map<String,Object> getServiceFluxCount(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        try {
            int intervals = 7;
            for (int i = intervals -1; i >= 0; i--) {
                String date = getPastDate(i);
                SecureRandom ranGen = new SecureRandom();
                double a = ranGen.nextDouble() * (10-1) + 1;
                DecimalFormat df = new DecimalFormat("#0.00");
                HashMap<String, Object> myMap = new HashMap<String, Object>() {{
                    put("date", date);
                    put("total", df.format(a));
                }};
                retList.add(myMap);
            }

            retMap.put("msg","操作成功");
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("查询网关流量异常：" + e.getMessage());
        }
        return retMap;
    }

    @GetMapping(value = "/getServiceVisitCount")
    public Map<String,Object> getServiceVisitCount(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        try {
            int intervals = 7;
            for (int i = intervals -1; i >= 0; i--) {
                String date = getPastDate(i);
                int max = 50;
                SecureRandom ranGen = new SecureRandom();
                int a = ranGen.nextInt(max);
                HashMap<String, Object> myMap = new HashMap<String, Object>() {{
                    put("date", date);
                    put("total", a);
                }};
                retList.add(myMap);
            }

            retMap.put("msg","操作成功");
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("查询网关流量异常：" + e.getMessage());
        }
        return retMap;
    }



    @GetMapping(value = "/getUserHitCount")
    public Map<String,Object> getUserHitCount(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        try {
            Map<String,Object> map1 = new HashMap<>();
            Map<String,Object> map2 = new HashMap<>();
            Map<String,Object> map3 = new HashMap<>();
            Map<String,Object> map4 = new HashMap<>();
            Map<String,Object> map5 = new HashMap<>();
            map1.put("HIT_NUM","26");
            map1.put("APP_CODE","111111");
            map1.put("APP_NAME","业务融合");
            map2.put("HIT_NUM","55");
            map2.put("APP_CODE","545454");
            map2.put("APP_NAME","管控系统");
            map3.put("HIT_NUM","35");
            map3.put("APP_CODE","333333");
            map3.put("APP_NAME","三资系统");
            map4.put("HIT_NUM","76");
            map4.put("APP_CODE","444444");
            map4.put("APP_NAME","畜牧系统");
            map5.put("HIT_NUM","24");
            map5.put("APP_CODE","555555");
            map5.put("APP_NAME","农机系统");
            retList.add(map1);
            retList.add(map2);
            retList.add(map3);
            retList.add(map4);
            retList.add(map5);
            retMap.put("msg","操作成功");
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("询活跃用户数量异常：" + e.getMessage());
        }
        return retMap;
    }


    @GetMapping(value = "/getServiceFluxCount2")
    public Map<String,Object> getServiceFluxCount2(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        try {
            Map<String,Object> map1 = new HashMap<>();
            Map<String,Object> map2 = new HashMap<>();
            Map<String,Object> map3 = new HashMap<>();
            Map<String,Object> map4 = new HashMap<>();
            Map<String,Object> map5 = new HashMap<>();
            map1.put("date","2021-11-19");
            map1.put("total","1111");
            map2.put("date","2021-11-20");
            map2.put("total","2222");
            map3.put("date","2021-11-21");
            map3.put("total","3333");
            map4.put("date","2021-11-22");
            map4.put("total","4444");
            map5.put("date","2021-11-23");
            map5.put("total","5555");
            retList.add(map1);
            retList.add(map2);
            retList.add(map3);
            retList.add(map4);
            retList.add(map5);
            retMap.put("msg","操作成功");
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("询活跃用户数量异常：" + e.getMessage());
        }
        return retMap;
    }

    @GetMapping(value = "/getServiceRegister")
    public Map<String,Object> getServiceRegister(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        try {
            Map<String,Object> map1 = new HashMap<>();
            Map<String,Object> map2 = new HashMap<>();
            map1.put("total","2");
            map1.put("appCode","555555");
            map1.put("appName","云平台业务融合系统");
            map2.put("total","4");
            map2.put("appCode","555555");
            map2.put("appName","云平台管控系统");
            retList.add(map1);
            retList.add(map2);
            retMap.put("msg","操作成功");
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("询活跃用户数量异常：" + e.getMessage());
        }
        return retMap;
    }

    @GetMapping(value = "/getServiceSubscribeCount")
    public Map<String,Object> getServiceSubscribeCount(){
        Map<String,Object> retMap = new HashMap<>();
        List<Map<String,Object>> retList = new ArrayList<>();
        try {
            Map<String,Object> map1 = new HashMap<>();
            Map<String,Object> map2 = new HashMap<>();
            Map<String,Object> map3 = new HashMap<>();
            map1.put("total","5");
            map1.put("appCode","23435");
            map1.put("appName","云平台业务融合系统");
            map2.put("total","6");
            map2.put("appCode","56565");
            map2.put("appName","云平台管控系统");
            map3.put("total","7");
            map3.put("appCode","867676");
            map3.put("appName","农村牧区集体“三资”监管平台");
            retList.add(map1);
            retList.add(map2);
            retList.add(map3);
            retMap.put("msg","操作成功");
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("询活跃用户数量异常：" + e.getMessage());
        }
        return retMap;
    }

    @GetMapping(value = "/getLabelMessageTotal")
    public Map<String,Object> getLabelMessageTotal(HttpServletRequest request){
        List<Map<String,Object>> retList = new ArrayList<>();
        Map<String,Object> retMap = new HashMap<>();
        String userId = request.getHeader("uid");
        try {
            logger.info("userid====="+userId);
            String loginAccount = sysMessageService.getLoginAccountById(userId);
            Map<String,Object> dataMap = sysMessageService.getLabelMessageTotal(loginAccount);
            Map<String,Object> map1 = new HashMap<>();
            Map<String,Object> map2 = new HashMap<>();
            Map<String,Object> map3 = new HashMap<>();
            Map<String,Object> map4 = new HashMap<>();
            Map<String,Object> map5 = new HashMap<>();
            map1.put("label","待阅消息");
            map1.put("num",dataMap.get("unread_total") == null ? 0 : dataMap.get("unread_total"));
            map2.put("label","待办消息");
            map2.put("num",dataMap.get("unhandle_total") == null ? 0 : dataMap.get("unhandle_total"));
            map3.put("label","已办消息");
            map3.put("num",dataMap.get("handle_done_total") == null ? 0 : dataMap.get("handle_done_total"));
            map4.put("label","未读邮件");
            map4.put("num",dataMap.get("unread_mail_total") == null ? 0 : dataMap.get("unread_mail_total"));
            map5.put("label","今日已办消息");
            map5.put("num",dataMap.get("present_day_handle_done") == null ? 0 : dataMap.get("present_day_handle_done"));
            retList.add(map1);
            retList.add(map2);
            retList.add(map3);
            retList.add(map4);
            retList.add(map5);
            retMap.put("code",200);
            retMap.put("data",retList);
        } catch (Exception e) {
            logger.error("获取首页标签数据异常：" + e.getMessage());
        }
        return retMap;
    }


    /**
     * 获取过去第几天的日期
     * @param past
     * @return
     */
    public static String getPastDate(int past) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_YEAR, calendar.get(Calendar.DAY_OF_YEAR) - past);
        Date today = calendar.getTime();
        SimpleDateFormat format = new SimpleDateFormat("MM-dd");
        String result = format.format(today);
        return result;
    }
}
