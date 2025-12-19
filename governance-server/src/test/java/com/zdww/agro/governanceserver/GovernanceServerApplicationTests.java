package com.zdww.agro.governanceserver;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RandomUtil;

import cn.hutool.crypto.digest.DigestUtil;
import com.zdww.agro.utils.MD5Util;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.DigestUtils;

import java.security.NoSuchAlgorithmException;

@RunWith(SpringRunner.class)
@SpringBootTest
class GovernanceServerApplicationTests {

    @Test
    void contextLoads() {
    }


    public static void main(String[] args) throws NoSuchAlgorithmException {

        String appid = "20220630240396";
        String appkey = "D22AAD58F80F11ECAB1CFA163E6B2D25";
        String nonce = RandomUtil.randomString(6);
        long timestamp = DateUtil.currentSeconds();
        System.out.println(timestamp);
        System.out.println(nonce);
        String hc = appid + appkey + nonce + timestamp;
        String encrypt1 = MD5Util.encrypt(hc);
        String encrypt2 = DigestUtil.md5Hex(hc);
        String encrypt3 = DigestUtils.md5DigestAsHex(hc.getBytes());
        System.out.println(encrypt1.toUpperCase());
        System.out.println(encrypt2.toUpperCase());
        System.out.println(encrypt3.toUpperCase());
    }

}
