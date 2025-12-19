package com.zdww.agro.manager.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.service.NoticeService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.utils.TimeHelper;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.util.List;
@Service(value ="noticeService")
public class NoticeServiceImpl implements NoticeService {

    Logger logger = LoggerFactory.getLogger(NoticeServiceImpl.class);
    private OkHttpClient client = new OkHttpClient();
    @Autowired
    private SysAccountService sysAccountService;


    @Override
    @Async
    public void noticeUser(List<String> appCodes,List<String> interfaceNames) {
        try{
            for(String appCode : appCodes){
                //当获取到的状态为2时，说明该应用不需要消息通知
                if(sysAccountService.getNeedNotfiy(appCode) == 2){
                    continue;
                }else{
                    logger.info("通知appCode==========="+appCode);
                    String url = sysAccountService.getNotfiyUrl(appCode);
                    logger.info("通知url==========="+url);
                    JSONObject json = new JSONObject();
                    //向json中赋值
                    json.put("interfaceName", interfaceNames);
                    json.put("createDate", TimeHelper.getCurrentDate());
                    System.out.println(json.toString());
//                  private String BASE_URL = url;
                    RequestBody requestBody = RequestBody.create(MediaType.parse("application/json; charset=utf-8"),String.valueOf(json));
                    //          String credential = Credentials.basic("4aff75d4eb8d4f95b2a96742dc9df444", "zdww@2020");
                    //          System.out.println(credential);
                    Request request = new Request.Builder()
                            .url(url)
//                          .header("Authorization", credential)
                            //.get()
                            .post(requestBody)
                            //post请求
                            .build();
                    final Call call = client.newCall(request);
                    Response response = call.execute();
                    logger.info("通知结果==========="+response.body().string());
                    //获取到token
                    //通过token获取用户信息及菜单信息
                    //调用页面展示数据 themleaf(本工程中的页面）
                }
            }
        }catch (Exception e){
            logger.error("账号通知消息异常：" + e.getMessage());
        }

    }
}
