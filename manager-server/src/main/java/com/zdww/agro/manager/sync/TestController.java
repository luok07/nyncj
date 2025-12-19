package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.utils.TimeHelper;
import com.zdww.agro.manager.utils.UUIDTool;
import okhttp3.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.*;


@RestController
@RequestMapping("/client")
public class TestController {
    private OkHttpClient client = new OkHttpClient();
    private String BASE_URL = "http://localhost:8091";

    @GetMapping("/user/inserUser1")
    public Map<String, Object> inserUser1() throws IOException {

        String tokenApi = "/oauth/uaa/oauth/token";
        String tokenUrl =  String.format("%s%s", BASE_URL, tokenApi);

        RequestBody tbody = new FormBody.Builder()
                .add("grant_type","client_credentials").build();

        String credential = Credentials.basic("AM1485435945422557184", "zdww@2020");
        System.out.println(credential);
        Request trequest = new Request.Builder()
                .url(tokenUrl)
                .header("Authorization", credential)
                .post(tbody) //post请求
                .build();
        final Call tcall = client.newCall(trequest);
        Response tresponse = tcall.execute();
        String tres = tresponse.body().string();
        JSONObject abcd = JSONObject.parseObject(tres);
        String token = abcd.get("token").toString();
        Map<String,Object> dataMap = new HashMap<>();
        List<Map<String,Object>> dataList = new ArrayList<>();
//        String appCode = "AM1424667320286056449";
//        String createDate = "2022-10-27";
//        dataMap.put("appCode",appCode);
//        dataMap.put("createDate",createDate);
//        Map<String,Object> map1 = new HashMap<>();
//        map1.put("menuName", "菜单1");
//        map1.put("menuId","11");
//        map1.put("parentMenuId","");
//        map1.put("menuUrl","url11");
//        map1.put("menuSeq","1");
//        dataList.add(map1);
//
//        Map<String,Object> map2 = new HashMap<>();
//        map2.put("menuName", "菜单2");
//        map2.put("menuId","111");
//        map2.put("parentMenuId","11");
//        map2.put("menuUrl","url22");
//        map2.put("menuSeq","2");
//        dataList.add(map2);
//
//        Map<String,Object> map3 = new HashMap<>();
//        map3.put("menuName", "菜单3");
//        map3.put("menuId","1111");
//        map3.put("parentMenuId","11");
//        map3.put("menuUrl","url33");
//        map3.put("menuSeq","3");
//        dataList.add(map3);



//        dataMap.put("appCode",appCode);
//        dataMap.put("createDate",createDate);
//        Map<String,Object> map1 = new HashMap<>();
//        map1.put("areaId", "1");
//        map1.put("areaCode","320500");
//        map1.put("parentAreaCode","0");
//        map1.put("areaName","苏州市");
//        map1.put("grade","1");
//        dataList.add(map1);
//
//        Map<String,Object> map2 = new HashMap<>();
//        map2.put("areaId", "2");
//        map2.put("areaCode","320506000000");
//        map2.put("parentAreaCode","320500");
//        map2.put("areaName","吴中区");
//        map2.put("grade","2");
//        dataList.add(map2);
//
//        Map<String,Object> map3 = new HashMap<>();
//        map3.put("areaId", "3");
//        map3.put("areaCode","320583000000");
//        map3.put("parentAreaCode","320500");
//        map3.put("areaName","昆山市");
//        map3.put("grade","2");
//        dataList.add(map3);

//        String appCode = "AM1485435945422557184";
//        String createDate = "2022-11-18";
//        dataMap.put("appCode",appCode);
//        dataMap.put("createDate",createDate);
//
//        Map<String,Object> map1 = new HashMap<>();
//        map1.put("mechanismId", "111111111");
//        map1.put("mechanismName","农业农村局");
//        map1.put("mechanismCode","0001");
        //map1.put("mechanismType","2");
        //map1.put("areaCode","");
        //map1.put("parentMechanismCode","");
        //dataList.add(map1);
//
//        Map<String,Object> map2 = new HashMap<>();
//        map2.put("mechanismId", "2");
//        map2.put("mechanismName","机构2");
//        map2.put("mechanismCode","code2");
//        map2.put("mechanismType","2");
//        map2.put("areaCode","");
//        map2.put("parentMechanismCode","code1");
//        dataList.add(map2);


//        String appCode = "AM1424667320286056449";
//        String createDate = "2022-10-27";
//        dataMap.put("appCode",appCode);
//        dataMap.put("createDate",createDate);
//        for(int i=0;i<6;i++){
//            Map<String,Object> map = new HashMap<>();
//            map.put("roleId", "01"+i);
//            map.put("roleName","角色"+i);
//            map.put("roleDesc","miaoshu");
//            map.put("createDate", TimeHelper.getCurrentTime());
//            dataList.add(map);
//        }



//        String appCode = "AM1485435945422557184";
//        String createDate = "2022-11-19";
//        dataMap.put("appCode",appCode);
//        dataMap.put("createDate",createDate);
//        Map<String,Object> map = new HashMap<>();
//        //map.put("userId", UUIDTool.getUUID());
//        map.put("userAcctId","35b519736785433e80bb8fa5ddcee29d");
//        map.put("loginAccount","rtt");
//        map.put("userName","中文");
//        //map.put("loginPassword","222");
//        map.put("roleId","1c24e8ebd05c4e219476adc8736f2baf");
//        map.put("mechanismId","246");
//        //map.put("areaCode","320582100210");
//        //map.put("mechanismId","1");
//        map.put("userSex","1");
//        map.put("userTel","13890346666");
//        map.put("userEmail","132784734@qq.com");
//        dataList.add(map);
//        dataMap.put("dataList",dataList);
        JSONObject jsonObject = new JSONObject(dataMap);

        //String api = "/manager/mechanism/batchInsertOrUpdateMechanism";
        String api = "/manager/mechanism/deleteSyncMechanism";
        String url = String.format("%s%s", BASE_URL, api);
        RequestBody body = RequestBody.create(MediaType.parse("application/json;charset=utf-8"), jsonObject.toString());
        Request request = new Request.Builder()
                .url(url)
                .header("Authorization", "Bearer "+token)
                .post(body) //post请求
                .build();
        Call call = client.newCall(request);
        Response response = call.execute();
        String res = response.body().string();
        JSONObject abc = JSONObject.parseObject(res);
        Map<String, Object> maps = new HashMap<>();
        //循环转换
        for (Map.Entry<String, Object> entry : abc.entrySet()) {
            maps.put(entry.getKey(), entry.getValue());
        }
        return maps;
    }


    @GetMapping("/user/notice")
    public void notice() throws IOException {
        String url = "http://localhost:8888/uaa/login/oauth/notice";
        JSONObject json = new JSONObject();
        //向json中赋值
        List<String> list = Arrays.asList("accountInfo");
        json.put("interfaceName", list);
        json.put("createDate", TimeHelper.getCurrentDate());
        RequestBody requestBody = RequestBody.create(MediaType.parse("application/json; charset=utf-8"),String.valueOf(json));
        Request request = new Request.Builder()
                .url(url)
                .post(requestBody)
                .build();
        final Call call = client.newCall(request);
        Response response = call.execute();
        System.out.println(response.body().string());
    }

}
