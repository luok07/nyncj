package com.zdww.agro.data;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.cloud.client.SpringCloudApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringCloudApplication
@EnableDiscoveryClient
@EnableAutoConfiguration(exclude={SecurityAutoConfiguration.class})
@EnableFeignClients
public class DataApplication {
    public static void main(String[] args) {
        SpringApplication.run(DataApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  数据权限模块启动成功   ლ(´ڡ`ლ)ﾞ");
    }
}
