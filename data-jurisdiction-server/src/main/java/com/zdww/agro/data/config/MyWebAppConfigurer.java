package com.zdww.agro.data.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/6/17 1:52
 */
@Configuration
public class MyWebAppConfigurer implements WebMvcConfigurer {

    @Autowired
    private PathInterceptor pathInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(pathInterceptor).addPathPatterns("/**").excludePathPatterns( "/static/**");//过滤静态资源//指定该类拦截的url;
    }


}
