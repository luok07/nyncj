package com.zdww.agro.utils;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Base64;

/**
 * @Description
 * @Author fenng
 * @Date 10:42
 **/
public class Base64Coded {
    private static Logger logger = LoggerFactory.getLogger(Base64Coded.class);
    private static final String DATA = "nydsjjcpt@123";
    public static void main(String[] args) {
        try {
            // BASE64加密
            Base64.Encoder encoder = Base64.getEncoder();
            byte[] data = encoder.encode(DATA.getBytes());
            System.out.println("BASE64加密：" + new String(data));
            // 或者采用以下方法，但是不赞成使用该方法，源码也做了@deprecation标记
            System.out.println("BASE64加密：" + encoder.encodeToString(DATA.getBytes()));
//    		-----------------------------------------------------------
//            @SuppressWarnings("deprecation")
//            public String encodeToString(byte[] src) {
//                byte[] encoded = encode(src);
//                return new String(encoded, 0, 0, encoded.length);
//            }
//    		-----------------------------------------------------------

            // BASE64解密
            Base64.Decoder decoder = Base64.getDecoder();
            byte[] bytes = decoder.decode("eWxzQDEyMw==");
            System.out.println("BASE64解密：" + new String(bytes));

            // 结果
            // BASE64加密：Y29tLmJhc2U2NC5kZW1v
            // BASE64解密：com.base64.demo
        } catch (Exception e) {
            logger.error("BASE64加解密异常");
        }
    }
}
