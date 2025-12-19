package com.zdww.agro.manager.dto;

/**
 * @ClassName UserGroup
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class UserGroup {
    private String createAt;
    private String createTime;
    private String delFlag;
    private String id;
    private String status;
    private String updateAt;
    private String updateTime;
    private String userGroupCode;
    private String userGroupName;



    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(String updateAt) {
        this.updateAt = updateAt;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getUserGroupCode() {
        return userGroupCode;
    }

    public void setUserGroupCode(String userGroupCode) {
        this.userGroupCode = userGroupCode;
    }

    public String getUserGroupName() {
        return userGroupName;
    }

    public void setUserGroupName(String userGroupName) {
        this.userGroupName = userGroupName;
    }

    @Override
    public String toString() {
        return "UserGroup{" +
                "createAt='" + createAt + '\'' +
                ", createTime='" + createTime + '\'' +
                ", delFlag='" + delFlag + '\'' +
                ", id='" + id + '\'' +
                ", status='" + status + '\'' +
                ", updateAt='" + updateAt + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", userGroupCode='" + userGroupCode + '\'' +
                ", userGroupName='" + userGroupName + '\'' +
                '}';
    }
}
