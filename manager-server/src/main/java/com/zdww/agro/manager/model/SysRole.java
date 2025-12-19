package com.zdww.agro.manager.model;

/**
 * <p>Copyright: Copyright (c) 2018</p>
 * <p>公司名称 : 中国电信甘肃万维公司</p>
 * <p>项目名称 : agro-bp2.0</p>
 * <p>创建时间 : 2018-3-27 早上09:43:42</p>
 * <p>类描述 : 角色实体        </p>
 *
 * @version 1.0.0
 * @author <a href=" ">lixr</a>
 */
public class SysRole {
    /**
     * 角色ID
     */
    private String roleId;
    /**
     * 对接系统角色ID
     */
    private String initRoleId;
    /**
     * 角色名称
     */
    private String roleName;
    /**
     * 角色描述
     */
    private String roleDescription;
    /**
     * 状态：0无效 1有效
     */
    private String roleState;
    /**
     * 创建时间
     */
    private String createTime;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    /**
     * 角色
     */
    private String role;





    /**
     * 编码
     */
    private String roleCode;




    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    /**
     * 应用id
     */
    private String appCode;

    private String areaId;

    private String roleLevel;

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    private String appName;

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    public String getRoleDescription() {
        return roleDescription;
    }

    public void setRoleDescription(String roleDescription) {
        this.roleDescription = roleDescription;
    }

    public SysRole() {
    }

    public SysRole(String roleName, String roleState) {
        this.roleName = roleName;
        this.roleState = roleState;
    }

    public SysRole(String roleName, String roleDesc, String roleState, String createTime) {
        this.roleName = roleName;
        this.roleDescription = roleDescription;
        this.roleState = roleState;
        this.createTime = createTime;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }



    public String getRoleState() {
        return roleState;
    }

    public void setRoleState(String roleState) {
        this.roleState = roleState;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getRoleLevel() {
        return roleLevel;
    }

    public void setRoleLevel(String roleLevel) {
        this.roleLevel = roleLevel;
    }

    public String getInitRoleId() {
        return initRoleId;
    }

    public void setInitRoleId(String initRoleId) {
        this.initRoleId = initRoleId;
    }

    @Override
    public String toString() {
        return "SysRole{" +
                "roleId='" + roleId + '\'' +
                ", roleName='" + roleName + '\'' +
                ", roleDescription='" + roleDescription + '\'' +
                ", roleState='" + roleState + '\'' +
                ", createTime='" + createTime + '\'' +
                ", role='" + role + '\'' +
                ", roleCode='" + roleCode + '\'' +
                ", appCode='" + appCode + '\'' +
                ", areaId='" + areaId + '\'' +
                ", roleLevel='" + roleLevel + '\'' +
                ", appName='" + appName + '\'' +
                '}';
    }
}
