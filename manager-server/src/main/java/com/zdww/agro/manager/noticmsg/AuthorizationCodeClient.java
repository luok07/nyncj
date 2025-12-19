package com.zdww.agro.manager.noticmsg;

import com.alibaba.fastjson.JSONObject;
import com.github.structlog4j.ILogger;
import com.zdww.agro.manager.service.SysAccountService;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName AuthorizationCodeClient
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/31
 * @Version V1.0
 **/
@RestController
@RequestMapping("/notice")
public class AuthorizationCodeClient {
    private Logger logger = LoggerFactory.getLogger(AuthorizationCodeClient.class);
    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;
//[{"appcode":"123","interface":["areainfo","accountinfo","menuinfo"],"createDate":"2021-08-03"},
// {"appcode":"1236","interface":["areainfo","accountinfo","menuinfo"],"createDate":"2021-08-03"}]
    private OkHttpClient client = new OkHttpClient();

    @GetMapping(value = "/noticeUser")
    public void testPost() throws Exception {
        try {
            String url = "http://4220127j2q.qicp.vip/api/XCPManage/ApiSSONotice/GetSSoNotices";
            JSONObject json = new JSONObject();
            //向json中赋值
            //Map<String,Object> paraMap = new HashMap<>();
            //paraMap.put("accountInfo","accountInfo");
            List<String> paraList = new ArrayList<>();
            paraList.add("accountInfo");
            json.put("interfaceName", paraList);
            json.put("createDate", "2021-11-05");
//                  private String BASE_URL = url;
            RequestBody requestBody = RequestBody.create(MediaType.parse("application/json; charset=utf-8"),String.valueOf(json));
            //          String credential = Credentials.basic("4aff75d4eb8d4f95b2a96742dc9df444", "zdww@2020");
            //          System.out.println(credential);
            Request request = new Request.Builder()
                    .url(url)
//                          .header("Authorization", credential)
                    .post(requestBody)
                    //post请求
                    .build();
            final Call call = client.newCall(request);
            Response response = call.execute();
            System.out.println(response.body().string());
        }catch (Exception e){
            logger.error(e.getMessage());
        }
    }
}
