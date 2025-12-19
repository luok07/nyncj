package com.zdww.agro.portal.model;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public class SysMessage {
    private String messageId;
    private String userId;
    private String agencyMatterName;
    private String agencyMatterContent;
    private String agencyType;
    private String matterType;
    private String urgencyDegree;
    private String createTime;
    private String agencyEndTime;
    private String matterStatus;
    private String initMessageId;
    private String loginAccount;

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAgencyMatterName() {
        return agencyMatterName;
    }

    public void setAgencyMatterName(String agencyMatterName) {
        this.agencyMatterName = agencyMatterName;
    }

    public String getAgencyMatterContent() {
        return agencyMatterContent;
    }

    public void setAgencyMatterContent(String agencyMatterContent) {
        this.agencyMatterContent = agencyMatterContent;
    }

    public String getMatterType() {
        return matterType;
    }

    public void setMatterType(String matterType) {
        this.matterType = matterType;
    }

    public String getUrgencyDegree() {
        return urgencyDegree;
    }

    public void setUrgencyDegree(String urgencyDegree) {
        this.urgencyDegree = urgencyDegree;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getAgencyEndTime() {
        return agencyEndTime;
    }

    public void setAgencyEndTime(String agencyEndTime) {
        this.agencyEndTime = agencyEndTime;
    }

    public String getMatterStatus() {
        return matterStatus;
    }

    public void setMatterStatus(String matterStatus) {
        this.matterStatus = matterStatus;
    }

    public String getAgencyType() {
        return agencyType;
    }

    public void setAgencyType(String agencyType) {
        this.agencyType = agencyType;
    }

    public String getInitMessageId() {
        return initMessageId;
    }

    public void setInitMessageId(String initMessageId) {
        this.initMessageId = initMessageId;
    }

    public String getLoginAccount() {
        return loginAccount;
    }

    public void setLoginAccount(String loginAccount) {
        this.loginAccount = loginAccount;
    }
}
