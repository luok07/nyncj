package com.zdww.agro.portal.plattoken;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.portal.plattoken.dto.AppTokenDto;
import com.zdww.agro.portal.plattoken.util.http.HttpClientResult;
import com.zdww.agro.portal.plattoken.util.http.HttpClientUtils;
import com.zdww.agro.portal.plattoken.util.sm2.Sm2Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * 刷新token示例
 */
public class RefreshToken {

    private static Logger logger = LoggerFactory.getLogger(RefreshToken.class);

//    public static void main(String[] args) {
//        //1.必要参数
//        //应用id
//        String appId = "2dbaf602635d4ab9819992303577ad63";
//        //应用公钥
//        String publicKey = "0431A22BE05CFD2A02BF79CF7369C25F67031510844D092361987EFEDE805CCC8D4D8907F7CC9D6F134B2F1F4CE85F588238A78648679A1B6FD0950495C1CE8F8F";
//        //应用秘钥
//        String securitKey = "5E33937C0103BEEC44979F3E0D052E956F732299C0589C1162A60CF87F81CA09";
//        //时间戳
//        String currTime = System.currentTimeMillis() + "";
//        // 生成access_token秘钥的url
//        String generateTokenUrl = "http://127.0.0.1:7008/auth/token";
//        // token刷新的url
//        String refreshTokenUrl = "http://127.0.0.1:7008/auth/refreshToken";
//        //2.获取token
//        AppTokenDto appTokenDto = getToken(generateTokenUrl, appId, publicKey, currTime);
//        if (null == appTokenDto) {
//            return;
//        }
//        //3.刷新token
//        refreshToken(refreshTokenUrl, appId, currTime, publicKey, appTokenDto.getRefreshToken());
//    }
//
//    private static AppTokenDto refreshToken(String refreshTokenUrl, String appId, String currTime, String publicKey, String refreshToken) {
//        AppTokenDto dto = null;
//        String gatewaySign = Sm2Utils.encrypt(publicKey, currTime + ":" + refreshToken);
//        Map<String, String> apiHeaders = new HashMap<String, String>(3);
//        apiHeaders.put("gatewayAppid", appId);
//        apiHeaders.put("gatewayRtime", currTime);
//        apiHeaders.put("gatewaySig", gatewaySign);
//        System.out.println("gatewayAppid:" + appId);
//        System.out.println("gatewayRtime:" + currTime);
//        System.out.println("gatewaySig:" + gatewaySign);
//        HttpClientResult tokenResult = new HttpClientResult();
//        try {
//            tokenResult = HttpClientUtils.doPost(refreshTokenUrl, apiHeaders, null);
//        } catch (Exception e) {
//            logger.error(e.getMessage());
//        }
//        int code = tokenResult.getCode();
//        if (code != 200) {
//            System.out.println("刷新应用token失败,返回数据：" + tokenResult.getContent());
//        } else {
//            JSONObject jsonObject = JSONObject.parseObject(tokenResult.getContent());
//            Object resultCode = jsonObject.get("code");
//            if ((Integer) resultCode == 0) {
//                dto = JSONObject.parseObject(jsonObject.get("body").toString(), AppTokenDto.class);
//                System.out.println("刷新应用token成功,返回数据：" + tokenResult.getContent());
//            } else {
//                System.out.println("刷新应用token失败,返回数据：" + tokenResult.getContent());
//            }
//        }
//        return dto;
//    }
//
//    private static AppTokenDto getToken(String generateTokenUrl, String appId, String publicKey, String timestamp) {
//        AppTokenDto dto = null;
//        String tokenSign = Sm2Utils.encrypt(publicKey, timestamp);
//        Map<String, String> tokenHeaders = new HashMap<String, String>(3);
//        tokenHeaders.put("gatewayAppid", appId);
//        tokenHeaders.put("gatewayRtime", timestamp);
//        tokenHeaders.put("gatewaySig", tokenSign);
//        System.out.println("获取token:gatewayAppid:" + appId + ",gatewayRtime:" + timestamp + ",gatewaySig:" + tokenSign);
//        HttpClientResult tokenResult = null;
//        try {
//            tokenResult = HttpClientUtils.doPost(generateTokenUrl, tokenHeaders, null);
//        } catch (Exception e) {
//            logger.error(e.getMessage());
//        }
//        int code = 0;
//        if(tokenResult != null){
//            code = tokenResult.getCode();
//            if (code != 200) {
//                System.out.println("获取应用token失败,返回数据：" + tokenResult.getContent());
//            } else {
//                JSONObject jsonObject = JSONObject.parseObject(tokenResult.getContent());
//                Object resultCode = jsonObject.get("code");
//                if ((Integer) resultCode == 0) {
//                    dto = JSONObject.parseObject(jsonObject.get("body").toString(), AppTokenDto.class);
//                    System.out.println("获取应用token成功,返回数据：" + tokenResult.getContent());
//                } else {
//                    System.out.println("获取应用token失败,返回数据：" + tokenResult.getContent());
//                }
//            }
//        }
//
//        return dto;
//    }

}
