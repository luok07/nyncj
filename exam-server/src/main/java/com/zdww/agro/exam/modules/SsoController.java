package com.zdww.agro.exam.modules;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.client.AppClient;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/ssologin")
@Slf4j
public class SsoController {




    @Autowired
    private AppClient appClient;

    @Value("${sso-login.pc-url}")
    private String PC_URL;

    @Value("${sso-login.oauth-base-url}")
    private String OAUTH_BASE_URL;

    @GetMapping("/login")
    @ApiOperation("单点登录")
    public void ssoPCLogin(@RequestParam(value = "code") String code, HttpServletRequest req, HttpServletResponse resp){
        OkHttpClient client = new OkHttpClient();
        Map<String,String> urlMap = getServerIp(req,Constant.APP_CLIENT_ID);
        String redirectUrl = urlMap.get("url");
        String serverIp = urlMap.get("serverIp");
        String url = OAUTH_BASE_URL + "/uaa/oauth/token";
        //请求参数
        RequestBody body = new FormBody.Builder()
                .add("grant_type","authorization_code")
                .add("code",code)
                .add("redirect_uri",redirectUrl).build();

        String credential = Credentials.basic(Constant.APP_CLIENT_ID, "zdww@2020");
        Request request = new Request.Builder()
                .url(url)
                .header("Authorization", credential)
                .post(body) //post请求
                .build();
        final Call call = client.newCall(request);
        try{
            Response response = call.execute();
            String res = response.body().string();
            JSONObject abc = JSONObject.parseObject(res);
            if(abc.containsKey("userName")){
                String userName = abc.get("userName").toString();

                String pcUrl = PC_URL.replace("localhost",serverIp);

                StringBuilder str = new StringBuilder(pcUrl);
                str.append("?").append("accessToken").append("=").append(abc.get("token"))
                        .append("&").append("userName").append("=").append(URLEncoder.encode(userName,"utf-8"))
                        .append("&").append("expiresIn").append("=").append(abc.get("expiresIn"))
                        .append("&").append("refreshToken").append("=").append(abc.get("refreshToken"));
                resp.sendRedirect(str.toString());
            }else{
                log.info("userName为空");
            }
        }catch (IOException e){
           log.error("单点登录获取token失败！errMsg:{}", e.getMessage());
        }

    }


    private Map<String,String> getServerIp(HttpServletRequest request,String clientId){
        Map<String,String> urlMap = new HashMap<>();
        String url = request.getRequestURL().toString();
        String serverIp = request.getHeader(Constant.SERVER_REAL_IP);
        if (StrUtil.isNotBlank(serverIp)) {
            Map<String,Object> appMap = appClient.findByClientId(clientId);
            String appRedirectUri = "";
            if(appMap != null && appMap.get("web_server_redirect_uri") != null){
                appRedirectUri = appMap.get("web_server_redirect_uri").toString();
            }
            if (StrUtil.isNotBlank(appRedirectUri)) {
                String finalServerIp = serverIp;
                Optional<String> findFirst = Arrays.stream(appRedirectUri.split(",")).filter(u -> u.contains(finalServerIp)).findFirst();
                if (findFirst.isPresent()) {
                    url = findFirst.get();
                }
            }
        }
        if (StrUtil.isBlank(serverIp)) {
            serverIp = request.getRemoteAddr();
        }
        urlMap.put("url",url);
        urlMap.put("serverIp",serverIp);
        return urlMap;
    }


}
