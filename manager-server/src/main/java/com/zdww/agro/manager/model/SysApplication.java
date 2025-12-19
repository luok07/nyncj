package com.zdww.agro.manager.model;

/**
 * 应用实体
 */
public class SysApplication {

    private String applicationId;

    private String applicationName;

    private String applicationCode;

    private String applicationType;

    private String applicationUrl;

    private String applicationDes;

    private String applicationSort;

    private String applicationState;

    private String createTime;


    public SysApplication() {
    }


    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getApplicationCode() {
        return applicationCode;
    }

    public void setApplicationCode(String applicationCode) {
        this.applicationCode = applicationCode;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getApplicationUrl() {
        return applicationUrl;
    }

    public void setApplicationUrl(String applicationUrl) {
        this.applicationUrl = applicationUrl;
    }

    public String getApplicationDes() {
        return applicationDes;
    }

    public void setApplicationDes(String applicationDes) {
        this.applicationDes = applicationDes;
    }

    public String getApplicationSort() {
        return applicationSort;
    }

    public void setApplicationSort(String applicationSort) {
        this.applicationSort = applicationSort;
    }

    public String getApplicationState() {
        return applicationState;
    }

    public void setApplicationState(String applicationState) {
        this.applicationState = applicationState;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }


    @Override
    public String toString() {
        return "SysApplication{" +
                "applicationId='" + applicationId + '\'' +
                ", applicationName='" + applicationName + '\'' +
                ", applicationCode='" + applicationCode + '\'' +
                ", applicationType='" + applicationType + '\'' +
                ", applicationUrl='" + applicationUrl + '\'' +
                ", applicationDes='" + applicationDes + '\'' +
                ", applicationSort='" + applicationSort + '\'' +
                ", applicationState='" + applicationState + '\'' +
                ", createTime='" + createTime + '\'' +
                '}';
    }
}
