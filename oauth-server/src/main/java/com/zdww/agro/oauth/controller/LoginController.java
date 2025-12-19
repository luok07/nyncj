package com.zdww.agro.oauth.controller;

import com.zdww.agro.manager.client.PortalServerClient;
import io.swagger.annotations.Api;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicNameValuePair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName LoginController
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/23
 * @Version V1.0
 **/

@RestController
@Api(tags = "网关进行登录")
@RequestMapping(value = "login", produces = "application/json;charset=UTF-8")
class LoginController {
    private Logger logger = LoggerFactory.getLogger(LoginController.class);
    private static final String RESPONSE_TYPE = "code";
    @Autowired
    private PortalServerClient portalServerClient;

    @RequestMapping(value = "doLogin", method = RequestMethod.POST)
    public String deviceInfo(HttpServletResponse response, @RequestBody Map<String, String> reqMap) {
        String response_type = reqMap.get("response_type");
        String client_id = reqMap.get("client_id");
        String redirect_uri = reqMap.get("redirect_uri");
        String username = reqMap.get("username");
        String password = reqMap.get("password");
        String appCode = reqMap.get("appCode");
        String appName = reqMap.get("appName");
        String isSync = reqMap.get("isSync");
        String publicKey = reqMap.get("publicKey");
        if (response_type == null) {
            response_type = RESPONSE_TYPE;
        }
        if (client_id == null) {
            client_id = "client";
        }
        if(redirect_uri == null){
            redirect_uri = "http://localhost:8888/uaa/fallBack/code";
        }
        Map<String, String> params = new HashMap<>();
        //password = RSAUtil.decryptBase64(password);
        params.put("publicKey", publicKey);
        params.put("username", username);
        params.put("password", password);
        //如果是业务账号或被绑定账号单点，则传递appCode在业务账号表中查询认证
        if("1".equals(isSync)){
            params.put("appCode", appCode);
            params.put("isSync", isSync);
        }else{
            params.put("appCode", "");
            params.put("isSync", "");
        }

        String locationUrl = "http://localhost:8888/uaa/oauth/authorize?response_type="+response_type+"&client_id=" + client_id + "&redirect_uri=" + redirect_uri;
//        String locationUrl = "http://localhost:8888/uaa/oauth/authorize?response_type=code&client_id=AM1424666648660545536&redirect_uri=http://localhost:8888/uaa/fallBack/code";
        String url = "http://localhost:8888/uaa/login";
        String result = "";
        try {
            //统计每个系统点击的数量
            portalServerClient.insertUserHitNum(appCode,appName);
            portalServerClient.insertPortalSsoLog(appCode,appName,username);
            // 创建HttpClientBuilder
            HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
            CloseableHttpClient closeableHttpClient = httpClientBuilder.build();
            HttpPost httpPost = new HttpPost(url);
            HttpPost post = new HttpPost(locationUrl);
            //添加http头信息
//            MultipartEntityBuilder builder = MultipartEntityBuilder.create();
////            params.forEach((k, v) -> {
////                builder.addPart(k, new StringBody(v, ContentType.MULTIPART_FORM_DATA));
////            });
////            HttpEntity postEntity = builder.build();
            List<NameValuePair> pairs = new ArrayList<NameValuePair>();
            for (Map.Entry<String, String> entry : params.entrySet()) {
                pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
            }
            httpPost.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            HttpEntity entity = null;
            try {
                //第一步:执行登录(用户名密码)(注意是POST请求方式),结果是302
                closeableHttpClient.execute(httpPost);
                //第二步:重定向,直接输入auth/login进行登录时,Location是auth的根目录,而我们需要跳转到(注意是POST请求方式)
                // /oauth/authorize?client_id=" + client_id + "&response_type=" + response_type这个路径,才能获取code,,结果是302还需要再次重定向
                HttpResponse execute = closeableHttpClient.execute(post);
                //这里我做了重定向到我自己的方法，这个是oauth2设置的回调地址
                //http://localhost:8888/uaa/fallBack/code（web_server_redirect_uri）,
                //直接将code通过后台换取access_token(注意是GET请求方式)
                Header location = execute.getFirstHeader("Location");
//                String locationAddr = "http://localhost:8888/uaa/fallBack/code";
                if(location != null){
                    result = location.getValue();
                }else{
                    result = redirect_uri;
                }
                System.out.println(result);
            } catch (ClientProtocolException e) {
                logger.error(e.getMessage());
            } catch (IOException e) {
                logger.error(e.getMessage());
            }
            // 关闭连接
            closeableHttpClient.close();
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return result;



    }

}

