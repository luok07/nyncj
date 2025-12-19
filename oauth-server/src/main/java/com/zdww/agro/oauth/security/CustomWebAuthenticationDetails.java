package com.zdww.agro.oauth.security;

import org.springframework.security.web.authentication.WebAuthenticationDetails;

import javax.servlet.http.HttpServletRequest;

public class CustomWebAuthenticationDetails extends WebAuthenticationDetails {

    private final String appCode;
    private final String isSync;

    private final String publicKey;

    public CustomWebAuthenticationDetails(HttpServletRequest request) {
        super(request);
        appCode = request.getParameter("appCode");
        isSync = request.getParameter("isSync");
        publicKey = request.getParameter("publicKey");
    }

    public String getAppCode() {
        return appCode;
    }

    public String getIsSync(){return isSync;}

    public String getPublicKey() {
        return publicKey;
    }

    @Override
    public String toString() {
        return "CustomWebAuthenticationDetails{" +
                "appCode='" + appCode + '\'' +
                ", isSync='" + isSync + '\'' +
                ", publicKey='" + publicKey + '\'' +
                '}';
    }
}
