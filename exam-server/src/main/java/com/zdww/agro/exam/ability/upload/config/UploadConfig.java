package com.zdww.agro.exam.ability.upload.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;


/**
 * 文件上传配置
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "fdfs")
public class UploadConfig {

    /**
     * 访问路径
     */
    private String domain;



}