package com.zdww.agro.manager.dto;

import java.util.List;

/**
 * @ClassName ThirdUserAddDTO
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class ThirdUserAddDTO {

    private String userId;
    private String nickName;
    private List<String> deptCodeList;
    private List<String> roleCodeList;
    private List<String> userGroupCodeList;
    private String userName;
    private String userPassword;
    private String sysRole;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public List<String> getDeptCodeList() {
        return deptCodeList;
    }

    public void setDeptCodeList(List<String> deptCodeList) {
        this.deptCodeList = deptCodeList;
    }

    public List<String> getRoleCodeList() {
        return roleCodeList;
    }

    public void setRoleCodeList(List<String> roleCodeList) {
        this.roleCodeList = roleCodeList;
    }

    public List<String> getUserGroupCodeList() {
        return userGroupCodeList;
    }

    public void setUserGroupCodeList(List<String> userGroupCodeList) {
        this.userGroupCodeList = userGroupCodeList;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }


    public String getSysRole() {
        return sysRole;
    }

    public void setSysRole(String sysRole) {
        this.sysRole = sysRole;
    }

    @Override
    public String toString() {
        return "ThirdUserAddDTO{" +
                "userId='" + userId + '\'' +
                ", nickName='" + nickName + '\'' +
                ", deptCodeList=" + deptCodeList +
                ", roleCodeList=" + roleCodeList +
                ", userGroupCodeList=" + userGroupCodeList +
                ", userName='" + userName + '\'' +
                ", userPassword='" + userPassword + '\'' +
                ", sysRole='" + sysRole + '\'' +
                '}';
    }
}
