package com.zdww.agro.portal.model;

/**
 * TODO
 * [概述]: 统计每个系统点击的数量
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public class UserAccessStatistic {
    private String id;
    private String appCode;
    private String appName;
    private int hitNum;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public int getHitNum() {
        return hitNum;
    }

    public void setHitNum(int hitNum) {
        this.hitNum = hitNum;
    }
}
