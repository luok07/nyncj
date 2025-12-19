package com.zdww.agro.bi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @ClassName app
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/11
 * @Version V1.0
 **/
@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients(basePackages = {"com.zdww.agro.manager"})
public class BiApplication {
    public static void main(String[] args) {
        SpringApplication.run(BiApplication.class, args);
    }
}
