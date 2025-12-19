package com.zdww.agro.manager.dto;

import java.util.List;

/**
 * @ClassName UserBindAppDTO
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class UserBindAppDTO {

    private List<String> appCode;
    private String userName;

    public List<String> getAppCode() {
        return appCode;
    }

    public void setAppCode(List<String> appCode) {
        this.appCode = appCode;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "UserBindAppDTO{" +
                "appCode=" + appCode +
                ", userName='" + userName + '\'' +
                '}';
    }
}
