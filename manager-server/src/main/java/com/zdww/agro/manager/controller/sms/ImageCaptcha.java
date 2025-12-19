package com.zdww.agro.manager.controller.sms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

@RestController
@RequestMapping("/captcha")
public class ImageCaptcha {

    private Logger logger = LoggerFactory.getLogger(ImageCaptcha.class);
    @Autowired
    private GenerateImageCaptcha generateImageCaptcha;

    @GetMapping("/getImageCaptcha")
    public Map<String,String> getImageCaptcha(HttpServletRequest request, HttpServletResponse response, String dateTime) {
        // 设置相应类型,告诉浏览器输出的内容为图片
        //response.setContentType("image/jpeg");
        // 设置响应头信息，告诉浏览器不要缓存此内容
        //response.setHeader("Pragma", "No-cache");
        //response.setHeader("Cache-Control", "no-cache");
        //response.setDateHeader("Expire", 0);
        response.setContentType("application/json;charset=UTF-8");
        Map<String, String> retMap = null;
        try {
            // 输出图片方法
            retMap = generateImageCaptcha.getRandCode(request,response);

        } catch (Exception e) {
            logger.error("获取验证码异常：{}", e);
        }
        return retMap;
    }
}
