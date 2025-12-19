package com.gsww.iot.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.log.Log;
import com.gsww.iot.common.CommonUtil;
import okhttp3.*;

import java.net.URL;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @author cbx
 * @date 2020/7/3
 **/
public class OkHttpUtil {

    private static Log log = Log.get(OkHttpUtil.class);

    /**
     * 线程池数量：100
     */
    public static final String MAX_IDLE_CONNECTION = "100";

    /**
     * 连接超时：45000ms
     */
    public static final String CINNETC_TIMEOUT = "45000";

    /**
     * 读超时：45000ms
     */
    public static final String READ_TIMEOUT = "45000";

    /**
     * 保存长连接时间：1min
     */
    public static final String KEEP_ALIVE_DURATION = "1";

    private static OkHttpClient httpClient;

    static {
        httpClient = new OkHttpClient.Builder()
                .connectTimeout(Long.valueOf(CINNETC_TIMEOUT), TimeUnit.MILLISECONDS)
                .readTimeout(Long.valueOf(READ_TIMEOUT),TimeUnit.MILLISECONDS)
                .connectionPool(new ConnectionPool(Integer.valueOf(MAX_IDLE_CONNECTION), Long.valueOf(KEEP_ALIVE_DURATION), TimeUnit.MINUTES)).build();
    }



    public static String sendGet(String url, String param) {
        String result = "";
        try {
            String urlNameString = url + "?" + param;
            URL realUrl = new URL(urlNameString);

            Request request = new Request.Builder()
                    .url(realUrl)
                    .header("accept", "*/*")
                    .header("connection", "Keep-Alive")
                    .header("user-agent", "ehome-push")
                    .build();

            Response response = httpClient.newCall(request).execute();
            result = response.body().string();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public static String sendPost(String url, Map<String, Object> params) {
        String result = "";
        StringBuffer buffer  = new StringBuffer();
        try {

            MediaType jsonMedia = MediaType.parse("application/json;charset=utf-8");
            JSONObject json = new JSONObject();

            for (Map.Entry<String, Object> entry : params.entrySet()) {
                json.put(entry.getKey(), entry.getValue().toString());
            }
            System.out.println(json.toString());
            RequestBody requestBody = RequestBody.create(jsonMedia, json.toString());
            // 创建request
            URL realUrl = new URL(url);
            long timestamp = DateUtil.currentSeconds();
            String nonce = RandomUtil.randomString(6);
            String hc = CommonUtil.APP_ID + CommonUtil.APP_KEY + nonce + timestamp;
            String signature = DigestUtil.md5Hex(hc).toUpperCase();
            Request request = new Request.Builder()
                    .url(realUrl)
                    .header("accept", "*/*")
                    .header("connection", "Keep-Alive")
                    .header("user-agent", "ehome-push")
                    .header("Content-Type", "application/json")
                    .header("x-ng-appId", CommonUtil.APP_ID)
                    .header("x-ng-timestamp",String.valueOf(timestamp))
                    .header("x-ng-nonce",nonce)
                    .header("x-ng-signature",signature)
                    .post(requestBody)
                    .build();

            // 打印参数
            for (Map.Entry<String, Object> e : params.entrySet()) {
                buffer.append(e.getKey()).append("=").append(e.getValue()).append("&");
            }

            Response response = httpClient.newCall(request).execute();
            result = response.body().string();
//            log.info("返回数据： "+result);
        } catch (Exception e) {
           e.printStackTrace();
        }
        return result;
    }


    public static String sendVideoPost(String url, Map<String, Object> params) {
        String result = "";
        try {

            RequestBody requestBody = new FormBody.Builder()
                    .add("deviceId", params.get("deviceId").toString())
                    .add("channelId", params.get("channelId").toString())
                    .add("gb_id",params.get("gb_id").toString())
                    .build();
            // 创建request
            URL realUrl = new URL(url);
            long timestamp = DateUtil.currentSeconds();
            String nonce = RandomUtil.randomString(6);
            String hc = CommonUtil.APP_ID + CommonUtil.APP_KEY + nonce + timestamp;
            String signature = DigestUtil.md5Hex(hc).toUpperCase();
            Request request = new Request.Builder()
                    .url(realUrl)
                    .header("accept", "*/*")
                    .header("connection", "Keep-Alive")
                    .header("user-agent", "ehome-push")
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .header("x-ng-appId", CommonUtil.APP_ID)
                    .header("x-ng-timestamp",String.valueOf(timestamp))
                    .header("x-ng-nonce",nonce)
                    .header("x-ng-signature",signature)
                    .post(requestBody)
                    .build();


            Response response = httpClient.newCall(request).execute();
            result = response.body().string();
//            log.info("返回数据： "+result);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }


    public static String sendProvincePost(String url, JSONObject jsonObject) {
        String result = "";
        try {

            MediaType jsonMedia = MediaType.parse("application/json;charset=utf-8");
            RequestBody requestBody = RequestBody.create(jsonMedia, jsonObject.toString());
            // 创建request
            URL realUrl = new URL(url);
            Request request = new Request.Builder()
                    .url(realUrl)
                    .header("Content-Type", "application/json")
                    .post(requestBody)
                    .build();

            Response response = httpClient.newCall(request).execute();
            result = response.body().string();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

}
