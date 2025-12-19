package com.zdww.agro.governanceserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = {"com.zdww.agro.manager"})
@SpringBootApplication
@EnableDiscoveryClient
public class GovernanceServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GovernanceServerApplication.class, args);
    }

}
