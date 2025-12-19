package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.FileUploadRemoteHystrix;
import com.zdww.agro.utils.AjaxResult;
import feign.codec.Encoder;
import feign.form.spring.SpringFormEncoder;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;


@FeignClient(name = "file-center-server", configuration = FileUploadClient.FeignMultipartSupportConfig.class,fallback = FileUploadRemoteHystrix.class)
public interface FileUploadClient {

    @PostMapping(value = "/fileCenter/upLoad",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    AjaxResult upLoad(@RequestBody MultipartFile file, @RequestParam HttpServletRequest request);

    /**
     * 引用配置类MultipartSupportConfig.并且实例化
     */
    @Configuration
    public class FeignMultipartSupportConfig {
        @Autowired
        private ObjectFactory<HttpMessageConverters> messageConverters;

        @Bean
        @Primary
        @Scope("prototype")
        public Encoder multipartFormEncoder() {
            return new SpringFormEncoder(new SpringEncoder(messageConverters));
        }

        @Bean
        public feign.Logger.Level multipartLoggerLevel() {
            return feign.Logger.Level.FULL;
        }
    }


}
