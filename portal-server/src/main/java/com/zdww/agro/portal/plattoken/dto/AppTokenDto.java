package com.zdww.agro.portal.plattoken.dto;

public class AppTokenDto {

    /**
     * 访问token
     */

    private String accessToken;

    /**
     * 刷新token
     */

    private String refreshToken;

    /**
     * 剩余有效期（单位：秒）
     */

    private Long expireIn;


    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Long getExpireIn() {
        return expireIn;
    }

    public void setExpireIn(Long expireIn) {
        this.expireIn = expireIn;
    }

    public AppTokenDto() {
    }

    public AppTokenDto(String accessToken, String refreshToken, Long expireIn) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expireIn = expireIn;
    }
}
