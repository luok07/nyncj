/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.manager.model;

import javax.persistence.Transient;

/*
 * <p>szsn-agro-service-GatewayUserAction</p>
 * <p></p>
 *
 * @author mjl
 * @create 2022-12-08 15:59
 *
 */
public class GatewayUserAction {
    private String requestId;
    /**
     * 接收到请求的时间
     */
    private String requestTime;
    /**
     * 系统用户ID
     */
    private String userAcctId;
    /**
     * 服务名前缀
     */
    private String servicePrefix;
    /**
     * 请求方式POST/GET
     */
    private String requestMethod;
    /**
     * 请求地址
     */
    private String requestPath;
    /**
     * 请求来源ip
     */
    private String userIp;
    /**
     * 请求来源UA
     */
    private String userAgent;
    /**
     * GET请求路径参数 ?key1=value1&key2=value2
     */
    private String queryParams;

    /**
     * POST请求参数
     */
    private String requestBody;
    /**
     * 相应耗时-毫秒
     */
    private long costTime;
    /**
     * HTTP响应码
     */
    private int resultCode;

    @Transient
    private String userName;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(String requestTime) {
        this.requestTime = requestTime;
    }

    public String getUserAcctId() {
        return userAcctId;
    }

    public void setUserAcctId(String userAcctId) {
        this.userAcctId = userAcctId;
    }

    public String getServicePrefix() {
        return servicePrefix;
    }

    public void setServicePrefix(String servicePrefix) {
        this.servicePrefix = servicePrefix;
    }

    public String getRequestMethod() {
        return requestMethod;
    }

    public void setRequestMethod(String requestMethod) {
        this.requestMethod = requestMethod;
    }

    public String getRequestPath() {
        return requestPath;
    }

    public void setRequestPath(String requestPath) {
        this.requestPath = requestPath;
    }

    public String getUserIp() {
        return userIp;
    }

    public void setUserIp(String userIp) {
        this.userIp = userIp;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getQueryParams() {
        return queryParams;
    }

    public void setQueryParams(String queryParams) {
        this.queryParams = queryParams;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public long getCostTime() {
        return costTime;
    }

    public void setCostTime(long costTime) {
        this.costTime = costTime;
    }

    public int getResultCode() {
        return resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
