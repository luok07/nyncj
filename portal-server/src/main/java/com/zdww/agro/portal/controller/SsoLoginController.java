package com.zdww.agro.portal.controller;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiOperation;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(value = "ssoLogin", produces = "application/json;charset=UTF-8")
public class SsoLoginController {

    @Value("${ssoPortalServerIp}")
    private String ssoPortalServerIp;
    @Value("${ssoCollectServerIp}")
    private String ssoCollectServerIp;
    @Value("${ssoBpServerIp}")
    private String ssoBpServerIp;
    @Value("${ssoCollectRedirectUrl}")
    private String ssoCollectRedirectUrl;


    private Logger logger = LoggerFactory.getLogger(SsoLoginController.class);


    @GetMapping("/collectSsoLogin")
    @ApiOperation("门户单点登录-采集系统")
    public String CollectSsoLogin(@RequestParam(value = "code") String code, HttpServletRequest request, HttpServletResponse response){
        String redirectUrl = ssoCollectRedirectUrl;
        String clientId = "AM1485435945422557184";
        logger.info("采集系统单点登录进来了=============");
        Map<String,String> paraMap = AuthorizationFCode(code,clientId,redirectUrl);
        String msg = "";
        if(CollectionUtils.isEmpty(paraMap)){
            msg = "单点登录失败";
            return msg;
        }
        String userName = paraMap.get("userName");
        String token = paraMap.get("token");
        //Long expires_in = Long.parseLong(paraMap.get("expires_in"));
        StringBuilder redirectUri = new StringBuilder(ssoCollectServerIp);
        redirectUri.append("/#/base/").append("?").append("access_token=").append(token).append("&").append("sso_url=").append(ssoPortalServerIp)
                .append("&").append("userName=").append(userName)
                .append("&").append("ssologin=").append(true);
        try {
            logger.info("门户单点登录，地址：{}。", redirectUri);
            //response.setStatus(301);
            //response.setHeader("Location", redirectUri.toString());
            response.sendRedirect(redirectUri.toString());
        }catch (Exception e){
            logger.error("门户单点登录失败：{}",e.getMessage());
        }
        return msg;
    }

    @GetMapping("/bpSsoLogin")
    @ApiOperation("门户单点登录-资源目录管理系统")
    public String bpSsoLogin(@RequestParam(value = "code") String code, HttpServletRequest request, HttpServletResponse response){
        String redirectUrl = "http://localhost:8088/base/welcome";
        String clientId = "AM1433723039798928088";
        Map<String,String> paraMap = AuthorizationFCode(code,clientId,redirectUrl);
        String msg = "";
        if(CollectionUtils.isEmpty(paraMap)){
            msg = "单点登录失败";
            return msg;
        }
        String userName = paraMap.get("userName");
        String token = paraMap.get("token");
        //Long expires_in = Long.parseLong(paraMap.get("expires_in"));
        StringBuilder redirectUri = new StringBuilder(ssoCollectServerIp);
        redirectUri.append("?").append("access_token").append(token).append("&").append("sso_url=").append(ssoPortalServerIp)
                .append("&").append("userName").append(userName)
                .append("&").append("ssologin").append(true);
        try {
            logger.info("门户单点登录，地址：{}。", redirectUrl);
            response.sendRedirect(redirectUrl.toString());
        }catch (IOException e){
            logger.error("门户单点登录失败：{}",e.getMessage());
        }
        return msg;
    }
    //授权码认证
    public Map<String,String> AuthorizationFCode(String code,String clientId,String redirectUrl){
        Map<String,String> retMap = new HashMap<>();
        OkHttpClient client = new OkHttpClient();
        String BASE_URL = "http://2.46.8.206:28090";
        String api = "/interface/oauth/uaa/oauth/token";
        String url = String.format("%s%s", BASE_URL, api);
        //请求参数
        RequestBody body = new FormBody.Builder()
                .add("grant_type","authorization_code")
                .add("code",code)
                .add("redirect_uri",redirectUrl).build();
        logger.info("code========="+code);
        logger.info("redirectUrl========="+redirectUrl);
        String credential = Credentials.basic(clientId, "zdww@2020");
        Request request = new Request.Builder()
                .url(url)
                .header("Authorization", credential)
                .post(body) //post请求
                .build();
        final Call call = client.newCall(request);
        Response response = null;
        String res = null;
        try{
            response = call.execute();
            logger.info("response========="+response.toString());
            res = response.body().string();
        }catch (IOException e){
            logger.error("单点登录授权码获取token异常",e.getMessage());
        }

        JSONObject abc = JSONObject.parseObject(res);
        logger.info("abc========="+abc.toJSONString());

        String userName = abc.getString("userName");
        String token = getToken(clientId);
        retMap.put("userName",userName);
        retMap.put("token",token);
        return retMap;
    }

    //凭证模式获取token
    public String getToken(String clientId){
        OkHttpClient client = new OkHttpClient();
        String BASE_URL = "http://2.46.8.206:28090";
        String api = "/interface/oauth/uaa/oauth/token";
        String url = String.format("%s%s", BASE_URL, api);
        //请求参数
        RequestBody body = new FormBody.Builder()
                .add("grant_type","client_credentials").build();
        String credential = Credentials.basic(clientId, "zdww@2020");
        System.out.println(credential);
        Request request = new Request.Builder()
                .url(url)
                .header("Authorization", credential)
                .post(body) //post请求
                .build();
        final Call call = client.newCall(request);
        Response response = null;
        String res = null;
        try{
            response = call.execute();
            res = response.body().string();
        }catch (IOException e){
            logger.error("单点登录授权码获取token异常",e.getMessage());
        }

        JSONObject abc = JSONObject.parseObject(res);
        logger.info("defdef========="+abc.toJSONString());
        String token = abc.getString("token");
        return token;
    }

}
