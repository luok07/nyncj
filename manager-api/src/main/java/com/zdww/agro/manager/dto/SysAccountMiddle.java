package com.zdww.agro.manager.dto;

/**
 * Created by yj on 2019/10/16.
 *
 * @author yj
 * @description sys_account_middle用户管理中间表
 * @modify
 */
public class SysAccountMiddle {

    private String syncUserAcctId;

    private String syncLoginAccount;

    private String syncLoginPassword;

    private String appCode;

    private String syncUserName;

    private String syncUserSex;

    private String syncUserBirthday;

    private String syncUserTele;

    private String syncUserEmail;

    private String createTime;

    private ApplicationEntity applicationEntity;

    public String getSyncUserAcctId() {
        return syncUserAcctId;
    }

    public void setSyncUserAcctId(String syncUserAcctId) {
        this.syncUserAcctId = syncUserAcctId;
    }

    public String getSyncLoginAccount() {
        return syncLoginAccount;
    }

    public void setSyncLoginAccount(String syncLoginAccount) {
        this.syncLoginAccount = syncLoginAccount;
    }

    public String getSyncLoginPassword() {
        return syncLoginPassword;
    }

    public void setSyncLoginPassword(String syncLoginPassword) {
        this.syncLoginPassword = syncLoginPassword;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getSyncUserName() {
        return syncUserName;
    }

    public void setSyncUserName(String syncUserName) {
        this.syncUserName = syncUserName;
    }

    public String getSyncUserSex() {
        return syncUserSex;
    }

    public void setSyncUserSex(String syncUserSex) {
        this.syncUserSex = syncUserSex;
    }

    public String getSyncUserBirthday() {
        return syncUserBirthday;
    }

    public void setSyncUserBirthday(String syncUserBirthday) {
        this.syncUserBirthday = syncUserBirthday;
    }

    public String getSyncUserTele() {
        return syncUserTele;
    }

    public void setSyncUserTele(String syncUserTele) {
        this.syncUserTele = syncUserTele;
    }

    public String getSyncUserEmail() {
        return syncUserEmail;
    }

    public void setSyncUserEmail(String syncUserEmail) {
        this.syncUserEmail = syncUserEmail;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
