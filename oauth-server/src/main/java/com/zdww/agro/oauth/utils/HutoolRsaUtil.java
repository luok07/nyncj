/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.oauth.utils;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import com.zdww.agro.oauth.config.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.KeyPair;

/*
 * <p>szsn-agro-service-HutoolRsaUtil</p>
 * <p></p>
 *
 * @author mjl
 * @create 2022-12-21
 *
 */
@Slf4j
@Component
public class HutoolRsaUtil {
    private static RedisUtil redisUtil;

    @Autowired
    public void setRedisUtil(RedisUtil redisUtil) {
        HutoolRsaUtil.redisUtil = redisUtil;
    }

    public static final String RSA_PREFIX = "RSA:";

    public static String generateBase64PublicKeyRedis() {
        try {
            KeyPair pair = SecureUtil.generateKeyPair("RSA");
            byte[] privateEncode = pair.getPrivate().getEncoded();
            String privateKey = byte2String(privateEncode);
            byte[] publicEncode = pair.getPublic().getEncoded();
            String publicKey = byte2String(publicEncode);
            redisUtil.set(RSA_PREFIX + publicKey, privateKey, 24 * 3600L);
            return publicKey;
        } catch (Exception e) {
            log.error("{}", e.getMessage(), e);
        }
        return "";
    }

    private static String byte2String(byte[] encode) {
        return new String(Base64.encodeBase64(encode));
    }

    public static String decryptBase64Redis(String publicKeyStr, String encryptPd) {
        try {
            String privateKeyStr = (String) redisUtil.get(RSA_PREFIX + publicKeyStr);
//            if (redisUtil.exists(RSA_PREFIX + publicKeyStr)) {
//                redisUtil.remove(RSA_PREFIX + publicKeyStr);
//            }
            byte[] bytes = Base64.decodeBase64(encryptPd);
            RSA rsa = new RSA(privateKeyStr, null);
            byte[] plainText = rsa.decrypt(bytes, KeyType.PrivateKey);
            return new String(plainText);
        } catch (Exception e) {
            log.error("{}", e.getMessage(), e);
        }
        return "";
    }
}
