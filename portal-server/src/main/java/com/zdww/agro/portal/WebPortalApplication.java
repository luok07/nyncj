package com.zdww.agro.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cloud.client.SpringCloudApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * @ClassName WebPortalApplication
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/1/27
 * @Version V1.0
 **/

@EnableSwagger2
@SpringCloudApplication
@ServletComponentScan
@EnableFeignClients(basePackages = {"com.zdww.agro.manager"})
@EnableDiscoveryClient
public class WebPortalApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebPortalApplication.class, args);
    }

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate(RestTemplateBuilder builder){
        return builder.build();
    }

    @Bean(name="remoteRestTemplate")
    public RestTemplate restTemplateRemote() {
        return new RestTemplate();
    }
}
