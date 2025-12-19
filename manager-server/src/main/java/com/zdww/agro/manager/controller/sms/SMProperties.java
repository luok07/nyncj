package com.zdww.agro.manager.controller.sms;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
public class SMProperties {
    /**
     * 短信发送域名
     */
    @Value("${sm.vendorDomain}")
    private String vendorDomain;
    /**
     * 命名空间
     */
    @Value("${sm.namespace}")
    private String namespace;
    /**
     * 用户id
     */
    @Value("${sm.userId}")
    private String userId;
    /**
     * 密钥
     */
    @Value("${sm.userSecret}")
    private String userSecret;
    /**
     * 虚拟接入码
     */
    @Value("${sm.extno}")
    private String extno;
}
