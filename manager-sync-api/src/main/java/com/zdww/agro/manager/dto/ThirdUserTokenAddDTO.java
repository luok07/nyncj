package com.zdww.agro.manager.dto;

/**
 * @ClassName ThirdUserTokenAddDTO
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/27
 * @Version V1.0
 **/

public class ThirdUserTokenAddDTO {
    //过期时间
    private String expireSeconds;
    //开发商ID
    private String groupId;
    //开发商名称
    private String groupName;
    //用户id
    private String userId;
    //用户名
    private String userName;
    //用户token
    private String userToken;

    public String getExpireSeconds() {
        return expireSeconds;
    }

    public void setExpireSeconds(String expireSeconds) {
        this.expireSeconds = expireSeconds;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserToken() {
        return userToken;
    }

    public void setUserToken(String userToken) {
        this.userToken = userToken;
    }
}
