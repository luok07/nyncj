package com.zdww.agro.manager.dto;

/**
 * @ClassName AuthTokenDto
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/28
 * @Version V1.0
 **/

public class AuthTokenDto {
    String token;
    int expiresIn;
    String refreshToken;
    String userName;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(int expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
