package com.zdww.agro.portal.model;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public class MediateAccessApp {
    private String immediateAccessAppId;
    private String accountId;
    private String appName;
    private String appIcon;
    private String appSort;
    private String appState;
    private String appCode;
    private String appUrl;

    public String getImmediateAccessAppId() {
        return immediateAccessAppId;
    }

    public void setImmediateAccessAppId(String immediateAccessAppId) {
        this.immediateAccessAppId = immediateAccessAppId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getAppIcon() {
        return appIcon;
    }

    public void setAppIcon(String appIcon) {
        this.appIcon = appIcon;
    }

    public String getAppSort() {
        return appSort;
    }

    public void setAppSort(String appSort) {
        this.appSort = appSort;
    }

    public String getAppState() {
        return appState;
    }

    public void setAppState(String appState) {
        this.appState = appState;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getAppUrl() {
        return appUrl;
    }

    public void setAppUrl(String appUrl) {
        this.appUrl = appUrl;
    }
}
