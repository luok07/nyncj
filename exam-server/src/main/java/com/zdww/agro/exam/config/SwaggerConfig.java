package com.zdww.agro.exam.config;

import com.github.xiaoymin.swaggerbootstrapui.annotations.EnableSwaggerBootstrapUI;
import io.swagger.annotations.ApiOperation;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.Contact;
import springfox.documentation.service.SecurityScheme;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.Collections;

/**
 * Swagger配置
 * @author bool
 * @date 2020/8/19 20:53
 */
@Configuration
@EnableSwagger2
@EnableSwaggerBootstrapUI
@ConfigurationProperties(prefix = "swagger")
@Profile({"dev","test"})
public class SwaggerConfig {


    @Bean
    public Docket examApi() {
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .groupName("exam_interface")
                .select()
                .apis(RequestHandlerSelectors.withMethodAnnotation(ApiOperation.class))
                .paths(PathSelectors.ant("/exam/api/**"))
                .build()
                .securitySchemes(Collections.singletonList(securityScheme()));
    }

    @Bean
    public Docket wjApi() {
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .groupName("wj_interface")
                .select()
                .apis(RequestHandlerSelectors.withMethodAnnotation(ApiOperation.class))
                .paths(PathSelectors.ant("/wj/api/**"))
                .build()
                .securitySchemes(Collections.singletonList(securityScheme()));
    }



    private ApiInfo apiInfo() {
        return new ApiInfoBuilder().title("考试及问卷系统接口")
                .description("考试及问卷系统接口")
                .contact("exam")
                .version("1.0.0")
                .build();
    }


    /**
     * 授权头部
     * @return
     */
    @Bean
    SecurityScheme securityScheme() {
        return new ApiKey("token", "Authorization", "header");
    }

}
