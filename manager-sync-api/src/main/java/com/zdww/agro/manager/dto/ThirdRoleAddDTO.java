package com.zdww.agro.manager.dto;

/**
 * @ClassName ThirdRoleAddDTO
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class ThirdRoleAddDTO {
private String roleCode;
    private String roleDesc;
    private String roleName;

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    public String getRoleDesc() {
        return roleDesc;
    }

    public void setRoleDesc(String roleDesc) {
        this.roleDesc = roleDesc;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return "ThirdRoleAddDTO{" +
                "roleCode='" + roleCode + '\'' +
                ", roleDesc='" + roleDesc + '\'' +
                ", roleName='" + roleName + '\'' +
                '}';
    }
}
