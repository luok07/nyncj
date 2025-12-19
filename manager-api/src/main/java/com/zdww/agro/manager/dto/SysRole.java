package com.zdww.agro.manager.dto;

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








    @Override
    public String toString() {
        return "SysRole{" +
                "roleId='" + roleId + '\'' +
                ", roleName='" + roleName + '\'' +
                ", roleDescription='" + roleDescription + '\'' +
                ", roleState='" + roleState + '\'' +
                ", createTime='" + createTime + '\'' +
                ", roleCode='" + roleCode + '\'' +
                ", appCode='" + appCode + '\'' +
                '}';
    }
}
