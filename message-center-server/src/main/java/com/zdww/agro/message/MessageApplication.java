package com.zdww.agro.message;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.SpringCloudApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@SpringCloudApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.zdww.agro.message"})
public class MessageApplication {
    public static void main(String[] args) {
        SpringApplication.run(MessageApplication.class,args);
        System.out.println("消息中心服务启动成功(♥◠‿◠)ﾉﾞ");

    }
}
