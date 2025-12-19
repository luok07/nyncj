package com.zdww.agro.manager.model;

import com.zdww.agro.manager.model.SysMechanismEntity;

import javax.persistence.Id;
import java.util.List;

/**
 * Created by yj on 2019/10/16.
 *
 * @author yj
 * @description sys_account_middle用户管理中间表
 * @modify
 */
public class SysAccountMiddle {

    @Id
    private String syncUserAcctId;

    private String syncLoginAccount;

    private String syncLoginPassword;

    private String appCode;

    private String appName;

    private String syncUserName;

    private String syncUserSex;

    private String syncUserBirthday;

    private String syncUserTele;

    private String syncUserEmail;

    private String createTime;

    private String updateTime;

    private String syncUserPosition;

    private String isCovert;

    /**
     * 机构集合
     */
    private List<SysMechanismEntity> mechanismEntities;
    /**
     * 角色集合
     */
    private List<SysRole> sysRoles;

    private List<ApplicationEntity> applicationEntities;

    private ApplicationEntity applicationEntity;

    private String roleNames;

    private String mechanismNames;

    private String appNames;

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


    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public List<SysMechanismEntity> getMechanismEntities() {
        return mechanismEntities;
    }

    public void setMechanismEntities(List<SysMechanismEntity> mechanismEntities) {
        this.mechanismEntities = mechanismEntities;
    }

    public List<SysRole> getSysRoles() {
        return sysRoles;
    }

    public void setSysRoles(List<SysRole> sysRoles) {
        this.sysRoles = sysRoles;
    }

    public ApplicationEntity getApplicationEntity() {
        return applicationEntity;
    }

    public void setApplicationEntity(ApplicationEntity applicationEntity) {
        this.applicationEntity = applicationEntity;
    }

    public String getRoleNames() {
        return roleNames;
    }

    public void setRoleNames(String roleNames) {
        this.roleNames = roleNames;
    }

    public String getMechanismNames() {
        return mechanismNames;
    }

    public void setMechanismNames(String mechanismNames) {
        this.mechanismNames = mechanismNames;
    }

    public List<ApplicationEntity> getApplicationEntities() {
        return applicationEntities;
    }

    public void setApplicationEntities(List<ApplicationEntity> applicationEntities) {
        this.applicationEntities = applicationEntities;
    }

    public String getAppNames() {
        return appNames;
    }

    public void setAppNames(String appNames) {
        this.appNames = appNames;
    }

    public String getSyncUserPosition() {
        return syncUserPosition;
    }

    public void setSyncUserPosition(String syncUserPosition) {
        this.syncUserPosition = syncUserPosition;
    }

    public String getIsCovert() {
        return isCovert;
    }

    public void setIsCovert(String isCovert) {
        this.isCovert = isCovert;
    }


    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}
