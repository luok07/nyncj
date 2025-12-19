package com.zdww.agro.manager.utils;
import java.util.Base64;


import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;

public class RSAUsing {

    /**
     * 获取公钥私钥密钥对
     * */
    static String getKeyPair(RSA rsa){
        StringBuilder rtnStb=new StringBuilder();
        //获得私钥
        //System.out.println(rsa.getPrivateKey());
        rtnStb.append("privateKey: ");
        rtnStb.append(rsa.getPrivateKeyBase64());
        rtnStb.append("\n");
        //获得公钥
        //System.out.println(rsa.getPublicKey());
        rtnStb.append("publicKey: ");
        rtnStb.append(rsa.getPublicKeyBase64());
        return rtnStb.toString();
    }

    //加密
    public static String getEncryptString(String str, RSA rsa){
        byte[] encrypt = rsa.encrypt(StrUtil.bytes(str, CharsetUtil.CHARSET_UTF_8), KeyType.PublicKey);
        return Base64.getEncoder().encodeToString(encrypt);
    }

    //解密
    public static String getDecryptString(String str, RSA rsa){
        byte[] aByte = Base64.getDecoder().decode(str);
        byte[] decrypt = rsa.decrypt(aByte, KeyType.PrivateKey);
        return new String(decrypt, CharsetUtil.CHARSET_UTF_8);
    }

}
