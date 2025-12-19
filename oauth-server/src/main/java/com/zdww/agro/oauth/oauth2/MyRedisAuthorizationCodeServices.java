package com.zdww.agro.oauth.oauth2;

import com.zdww.agro.oauth.config.RedisUtil;
import org.apache.commons.codec.binary.Base64;
import org.springframework.security.oauth2.common.util.SerializationUtils;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.code.RandomValueAuthorizationCodeServices;

import javax.annotation.Resource;

public class MyRedisAuthorizationCodeServices extends RandomValueAuthorizationCodeServices {

    @Resource
    private RedisUtil redisUtil;

    @Override
    protected void store(String code, OAuth2Authentication authentication) {
        redisUtil.set(redisKey(code), new String(Base64.encodeBase64(SerializationUtils.serialize(authentication))), 10L);
    }

    @Override
    protected OAuth2Authentication remove(String code) {
        String codeKey = redisKey(code) ;
        OAuth2Authentication authentication;
        try {
            if(redisUtil.exists(codeKey)){
                String str = redisUtil.get(codeKey) + "";
                byte[] bytes = Base64.decodeBase64(str);
                authentication = SerializationUtils.deserialize(bytes);
                redisUtil.remove(codeKey);
            }else{
                return null;
            }
        }catch (Exception e){
            return null;
        }
        return authentication;
    }

    private String redisKey(String code) {
        return "oauth:code:" + code;
    }
}
