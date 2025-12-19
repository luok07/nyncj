package com.zdww.agro.portal.controller;

import com.zdww.agro.portal.plattoken.util.http.HttpClientUtils;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName GatewayAuthController
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/2
 * @Version V1.0
 **/
@RestController
@RequestMapping("/gateway")
public class GatewayAuthController {

    private Logger logger = LoggerFactory.getLogger(AccessAppController.class);
    @GetMapping(value = "/getTest")
    public void getAppByAccount(HttpServletRequest request, HttpServletResponse response){
        String url = "http://10.18.101.197:30278/service/message-center-server/msg/message/getMessageByIdList?appId=5A20DB60";
        Map<String, String> parameter = (Map<String, String>)request.getAttribute("customizedRequestHeader");
        try {
            Object msg = HttpClientUtils.doGet(url,parameter,null);
            System.out.println(msg);
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }
}
