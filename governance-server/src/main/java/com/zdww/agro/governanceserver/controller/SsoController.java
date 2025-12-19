package com.zdww.agro.governanceserver.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.governanceserver.common.Constant;
import com.zdww.agro.governanceserver.dto.HttpResult;
import com.zdww.agro.governanceserver.dto.OpenResponse;
import com.zdww.agro.manager.client.AppClient;
import com.zdww.agro.manager.client.SysAccountClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import okhttp3.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.*;
/**
 * @author liushubo
 * @date 2022-10-11
 */

@RestController
@RequestMapping("/ssologin")
@Api(value = "随手拍单点登录相关API", tags = "随手拍单点登录相关API")
@Slf4j
public class SsoController {

    @Autowired
    private AppClient appClient;

    @Autowired
    private SysAccountClient sysAccountClient;

    @Value("${sso-login.oauth-url}")
    private String OAUTH_BASE_URL;
    /**
     * h5前端地址
     */
    @Value("${sso-login.h5-url}")
    private String H5_URL;

    /**
     * pc前端地址
     */
    @Value("${sso-login.pc-url}")
    private String PC_URL;

    /**
     * h5重定向地址
     */
    @Value("${sso-login.h5-entrance-uri}")
    private String H5_ENTRANCE_URI;



    @GetMapping(value = "/h5Login")
    @ApiOperation("移动端单点登录")
    public void ssoLogin(@RequestParam(value = "userKey") String userKey, HttpServletResponse resp)throws IOException{
        OkHttpClient client = new OkHttpClient();
        //从总入口后台获取用户账号
        MediaType jsonMedia = MediaType.parse("application/json;charset=utf-8");
        cn.hutool.json.JSONObject json = new cn.hutool.json.JSONObject();
        json.put("userKey", userKey);
        json.put("appId", Constant.APP_ID);
        json.put("appSecret", Constant.APP_SECRET);
        RequestBody requestBody = RequestBody.create(jsonMedia, json.toString());
        Request request = new Request.Builder()
                .url(H5_ENTRANCE_URI)
                .header("Content-Type", "application/json")
                .post(requestBody) //post请求
                .build();
        final Call call = client.newCall(request);
        try{
            Response response = call.execute();
            String res = response.body().string();
            OpenResponse openResponse = JSONUtil.toBean(res,OpenResponse.class);
            String name = openResponse.getData().get(0).getName();
            String account = openResponse.getData().get(0).getAccount();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("mobile",account);
            jsonObject.put("nickname",name);
            jsonObject.put("name",name);
            jsonObject.put("sex","1");
            sysAccountClient.insertUsers(jsonObject);

            //获取token
            String oauthUrl = OAUTH_BASE_URL + "/uaa/oauth/token";
            RequestBody body = new FormBody.Builder()
                    .add("grant_type","client_credentials").build();
            String credential = Credentials.basic(Constant.APP_CLIENT_ID, "zdww@2020");
            Request request2 = new Request.Builder()
                    .url(oauthUrl)
                    .header("Authorization", credential)
                    .post(body) //post请求
                    .build();
            final Call call2 = client.newCall(request2);
            Response response2 = call2.execute();
            String res2 = response2.body().string();
            JSONObject abc2 = JSONObject.parseObject(res2);
            log.info("abc2=========="+abc2.toString());
            StringBuilder str = new StringBuilder(H5_URL);
            str.append("?").append("access_token").append("=").append(abc2.get("token"))
                    .append("&").append(Constant.AQUIRE_REFRESH_TOKEN).append("=").append(abc2.get("refreshToken"))
                    .append("&").append(Constant.EXPIRE_TIME).append("=").append(abc2.get("expiresIn"))
                    .append("&").append("login_account").append("=").append(URLEncoder.encode(account,"utf-8"));
            resp.sendRedirect(str.toString());
        }catch (IOException e){
            log.error("单点登录获取token失败！errMsg:{}", e.getMessage());
        }
    }


    @GetMapping("/pcLogin")
    @ApiOperation("pc端单点登录")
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
        System.out.println(credential);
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
            String userName = abc.get("userName").toString();

            String pcUrl = PC_URL.replace("localhost",serverIp);

            StringBuilder str = new StringBuilder(pcUrl);
            str.append("?").append("access_token").append("=").append(abc.get("token"))
                    .append("&").append(Constant.AQUIRE_REFRESH_TOKEN).append("=").append(abc.get("refreshToken"))
                    .append("&").append(Constant.EXPIRE_TIME).append("=").append(abc.get("expiresIn"))
                    .append("&").append("login_account").append("=").append(URLEncoder.encode(userName,"utf-8"));
            resp.sendRedirect(str.toString());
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
    private String get12(String areaCode){
        int s = 12 - areaCode.length();
        for (int i = 0;i<s;i++){
            areaCode += "0";
        }
        return areaCode;
    }

    @GetMapping("/getH5Token")
    @ApiOperation("h5端单点登录")
    public HttpResult getH5Token(){
        HashMap<String,Object> retMap = new HashMap<>();
        try{
            //获取token
            OkHttpClient client = new OkHttpClient();
            String oauthUrl = OAUTH_BASE_URL + "/uaa/oauth/token";
            RequestBody body = new FormBody.Builder()
                    .add("grant_type","client_credentials").build();
            String credential = Credentials.basic(Constant.APP_CLIENT_ID, "zdww@2020");
            Request request2 = new Request.Builder()
                    .url(oauthUrl)
                    .header("Authorization", credential)
                    .post(body) //post请求
                    .build();
            final Call call2 = client.newCall(request2);
            Response response2 = call2.execute();
            String res2 = response2.body().string();
            JSONObject abc2 = JSONObject.parseObject(res2);

            retMap.put("access_token",abc2.get("token"));
            retMap.put(Constant.AQUIRE_REFRESH_TOKEN,abc2.get("refreshToken"));
            retMap.put(Constant.EXPIRE_TIME,abc2.get("expiresIn"));

        }catch (IOException e){
            log.error("单点登录获取token失败！errMsg:{}", e.getMessage());
        }
        return HttpResult.ok(retMap);
    }



    @GetMapping("/getH5User")
    @ApiOperation("h5端单点登录")
    public HttpResult getH5User(@RequestParam(value = "suzhoudaoUserKey") String suzhoudaoUserKey){

        OkHttpClient client = new OkHttpClient();
        //从总入口后台获取用户账号
        MediaType jsonMedia = MediaType.parse("application/json;charset=utf-8");
        cn.hutool.json.JSONObject json = new cn.hutool.json.JSONObject();
        log.info("用户Key是："+suzhoudaoUserKey);
        json.put("userKey", suzhoudaoUserKey);
        json.put("appId", Constant.APP_ID);
        json.put("appSecret", Constant.APP_SECRET);
        RequestBody requestBody = RequestBody.create(jsonMedia, json.toString());
        Request request = new Request.Builder()
                .url(H5_ENTRANCE_URI)
                .header("Content-Type", "application/json")
                .post(requestBody) //post请求
                .build();
        final Call call = client.newCall(request);
        Map<String,Object> retMap = new HashMap<>();
        try{
            Response response = call.execute();
            String res = response.body().string();
            log.info("用户信息是："+res);
            OpenResponse openResponse = JSONUtil.toBean(res,OpenResponse.class);

            String name = openResponse.getData().get(0).getName();
            String account = openResponse.getData().get(0).getAccount();
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("mobile",account);
            jsonObject.put("nickname",name);
            jsonObject.put("name",name);
            jsonObject.put("sex","1");
            sysAccountClient.insertUsers(jsonObject);

            //获取token
            String oauthUrl = OAUTH_BASE_URL + "/uaa/oauth/token";
            RequestBody body = new FormBody.Builder()
                    .add("grant_type","client_credentials").build();
            String credential = Credentials.basic(Constant.APP_CLIENT_ID, "zdww@2020");
            Request request2 = new Request.Builder()
                    .url(oauthUrl)
                    .header("Authorization", credential)
                    .post(body) //post请求
                    .build();
            final Call call2 = client.newCall(request2);
            Response response2 = call2.execute();
            String res2 = response2.body().string();
            JSONObject abc2 = JSONObject.parseObject(res2);
            log.info("abc2=========="+abc2.toString());
            retMap = sysAccountClient.getAccountByloginAccount(account);
            log.info("usermapmap=========="+retMap);
            retMap.put("access_token",abc2.get("token"));
            retMap.put(Constant.AQUIRE_REFRESH_TOKEN,abc2.get("refreshToken"));
            retMap.put(Constant.EXPIRE_TIME,abc2.get("expiresIn"));

        }catch (IOException e){
            log.error("苏周到单点登录失败！errMsg:{}", e.getMessage());
        }
        return HttpResult.ok(retMap);
    }

}
