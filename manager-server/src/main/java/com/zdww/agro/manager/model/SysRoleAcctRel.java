package com.zdww.agro.manager.model;

/**
 *用户角色实体
 *
 * @author lixr
 */
public class SysRoleAcctRel {
    /**
     * 角色账号关系ID
     */
    private String roleAcctId;
    /**
     * 角色ID
     */
    private String roleId;
    /**
     * 用户账号ID
     */
    private String userAcctId;

    public SysRoleAcctRel() {
    }

    public SysRoleAcctRel(String roleAcctId, String roleId, String userAcctId) {
        this.roleAcctId = roleAcctId;
        this.roleId = roleId;
        this.userAcctId = userAcctId;
    }

    public String getRoleAcctId() {
        return roleAcctId;
    }

    public void setRoleAcctId(String roleAcctId) {
        this.roleAcctId = roleAcctId;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getUserAcctId() {
        return userAcctId;
    }

    public void setUserAcctId(String userAcctId) {
        this.userAcctId = userAcctId;
    }

    @Override
    public String toString() {
        return "SysRoleAcctRel{" +
                "roleAcctId='" + roleAcctId + '\'' +
                ", roleId='" + roleId + '\'' +
                ", userAcctId='" + userAcctId + '\'' +
                '}';
    }
}

