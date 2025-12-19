package com.zdww.agro.oauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @ClassName OauthApplication
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/1/26
 * @Version V1.0
 **/
@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients(basePackages = {"com.zdww.agro.manager"})
public class OauthApplication {

    public static void main(String[] args) {
        SpringApplication.run(OauthApplication.class, args);
    }
}
