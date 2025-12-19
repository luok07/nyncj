package com.zdww.agro.portal.model;

import javax.persistence.Id;

/**
 * TODO
 * [概述]: 快速访问应用
 *
 * @author zhuyd
 */
public class PortalAccessApp {
    @Id
    private String appId;
    private String accountId;
    private String appName;
    private String appIcon;
    private String appSort;
    private String appState;
    private String appCode;
    private String appUrl;
    private String clientId;
    private String webServerRedirectUri;
    private String accountSource;

    public String getAppUrl() {
        return appUrl;
    }

    public void setAppUrl(String appUrl) {
        this.appUrl = appUrl;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getWebServerRedirectUri() {
        return webServerRedirectUri;
    }

    public void setWebServerRedirectUri(String webServerRedirectUri) {
        this.webServerRedirectUri = webServerRedirectUri;
    }

    public PortalAccessApp() {
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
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

    public String getAppURL() {
        return appUrl;
    }

    public void setAppURL(String appUrl) {
        this.appUrl = appUrl;
    }

    public String getAccountSource() {
        return accountSource;
    }

    public void setAccountSource(String accountSource) {
        this.accountSource = accountSource;
    }
}
