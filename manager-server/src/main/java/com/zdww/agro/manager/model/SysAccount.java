package com.zdww.agro.manager.model;

import com.zdww.agro.manager.model.SysMechanismEntity;

import java.util.List;

/**
 * 用户账号管理实体类
 *
 * @author lixr
 */
public class SysAccount {
    /**
     * 账号id
     */
    private String userAcctId;

    /**
     * 登录账号
     */
    private String loginAccount;

    /**
     * 登录密码
     */
    private String loginPassword;
    /**
     * 人员姓名
     */
    private String userName;
    /**
     * 用户类型
     */
    private String userType;

    /**
     * 性别 1男 2女
     */
    private String userSex;

    /**
     * 出生日期 1985-05-12
     */
    private String userBirthday;

    /**
     * 职位(编码)
     */
    private String userPosition;

    /**
     * 联系电话
     */
    private String userTele;


    /**
     * 邮箱
     */
    private String userEmail;


    /**
     * 状态 0停用 1启用
     */
    private String userState;
    /**
     * 删除标志
     */
    private String delState;

    /**
     * 创建时间
     */
    private String createTime;
    /**

     * 修改时间
     */

    private String updateTime;

    /**
     * 是否弱密码检测后改变密码 默认0 更改后为1
     */
    private String isWeakPdChange;

    /**
     * appCode
     */
    private String appCode;

    /**
     * 机构集合
     */
    private List<SysMechanismEntity> mechanismEntities;
    /**
     * 角色集合
     */
    private List<SysRole> sysRoles;

    /**
     * 绑定同步账号集合
     */
    private List<SysAccountMiddle> sysAccountMiddles;
    /**
     * 授权应用集合
     */
    private List<ApplicationEntity> applicationEntities;

    private String roleNames;

    private String syncAccountNames;

    private String appNames;

    private String mechanismNames;

    public String getUserAcctId() {
        return userAcctId;
    }

    public void setUserAcctId(String userAcctId) {
        this.userAcctId = userAcctId;
    }

    public String getLoginAccount() {
        return loginAccount;
    }

    public void setLoginAccount(String loginAccount) {
        this.loginAccount = loginAccount;
    }

    public String getLoginPassword() {
        return loginPassword;
    }

    public void setLoginPassword(String loginPassword) {
        this.loginPassword = loginPassword;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUserSex() {
        return userSex;
    }

    public void setUserSex(String userSex) {
        this.userSex = userSex;
    }

    public String getUserBirthday() {
        return userBirthday;
    }

    public void setUserBirthday(String userBirthday) {
        this.userBirthday = userBirthday;
    }

    public String getUserPosition() {
        return userPosition;
    }

    public void setUserPosition(String userPosition) {
        this.userPosition = userPosition;
    }

    public String getUserTele() {
        return userTele;
    }

    public void setUserTele(String userTele) {
        this.userTele = userTele;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserState() {
        return userState;
    }

    public void setUserState(String userState) {
        this.userState = userState;
    }

    public String getDelState() {
        return delState;
    }

    public void setDelState(String delState) {
        this.delState = delState;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }


    public String getIsWeakPdChange() {
        return isWeakPdChange;
    }

    public void setIsWeakPdChange(String isWeakPdChange) {
        this.isWeakPdChange = isWeakPdChange;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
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

    public List<SysAccountMiddle> getSysAccountMiddles() {
        return sysAccountMiddles;
    }

    public void setSysAccountMiddles(List<SysAccountMiddle> sysAccountMiddles) {
        this.sysAccountMiddles = sysAccountMiddles;
    }


    public List<ApplicationEntity> getApplicationEntities() {
        return applicationEntities;
    }

    public void setApplicationEntities(List<ApplicationEntity> applicationEntities) {
        this.applicationEntities = applicationEntities;
    }

    public String getRoleNames() {
        return roleNames;
    }

    public void setRoleNames(String roleNames) {
        this.roleNames = roleNames;
    }

    public String getSyncAccountNames() {
        return syncAccountNames;
    }

    public void setSyncAccountNames(String syncAccountNames) {
        this.syncAccountNames = syncAccountNames;
    }

    public String getAppNames() {
        return appNames;
    }

    public void setAppNames(String appNames) {
        this.appNames = appNames;
    }

    public String getMechanismNames() {
        return mechanismNames;
    }

    public void setMechanismNames(String mechanismNames) {
        this.mechanismNames = mechanismNames;
    }

}
