package com.zdww.agro.portal.model;
/**
 * TODO
 * [概述]: 记录门户点击应用系统日志
 *
 * @author shiwanhong
 * Date: 2021年11月18日 上午8:30:29
 */
public class PortalSsoLog {

    private int id;
    private String userName;
    private String appName;
    private String appCode;
    private String clickTime;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getClickTime() {
        return clickTime;
    }

    public void setClickTime(String clickTime) {
        this.clickTime = clickTime;
    }
}
