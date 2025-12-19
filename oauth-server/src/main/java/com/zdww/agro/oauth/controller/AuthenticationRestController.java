package com.zdww.agro.oauth.controller;


import com.zdww.agro.oauth.oauth2.MyRedisTokenStore;
import com.zdww.agro.oauth.utils.HutoolRsaUtil;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

/**
* @Description: 系统登陆认证处理
* @Author: fengpeng
* @CreateDate: 2018/12/26 11:52
* @UpdateUser:
* @UpdateDate: 2018/12/26 11:52
* @UpdateRemark: 修改内容
* @Version: 1.0
*/
@RestController
public class AuthenticationRestController {

    private Logger logger = LoggerFactory.getLogger(AuthenticationRestController.class);


    @Autowired
    private RedisConnectionFactory redisConnection;


    /**
    * @Description: 获取公钥
    * @Author: fengpeng
    * @CreateDate: 2018/12/26 11:46
    * @UpdateUser:
    * @UpdateDate: 2018/12/26 11:46
    * @UpdateRemark: 修改内容
    * @Version: 1.0
    */
    @GetMapping(value = "/getkey")
    public Object getPublicKey(HttpServletRequest request) throws Exception {
        String keyId = request.getHeader("keyId");
        if(StringUtils.isEmpty(keyId)){
            return "未经授权的访问，请求被拒绝！";
        }else{
            String key = keyId.replace("==","");
            if(!"0012a9f810cf451f995f87136a124467".equals(key)){
                return "访问参数错误，请求被拒绝！";
            }
        }
        Map<String, String> result = new HashMap<>(16);
//        String publicKey = RSAUtil.generateBase64PublicKey();
        String publicKey = HutoolRsaUtil.generateBase64PublicKeyRedis();
        StringBuffer stringBuffer =  new StringBuffer();
        stringBuffer.append("`-----BEGIN PUBLIC KEY-----");
        stringBuffer.append('\r');
        stringBuffer.append('\n');
        stringBuffer.append(publicKey);
        stringBuffer.append('\r');
        stringBuffer.append('\n');
        stringBuffer.append("-----END PUBLIC KEY-----`");
        result.put("publicKey", stringBuffer.toString());
        return result;
    }

    /**
     * @Description: 清除redis中的内容
     * @Author: fengpeng
     * @CreateDate: 2018/12/26 11:47
     * @UpdateUser:
     * @UpdateDate: 2018/12/26 11:47
     * @UpdateRemark: 修改内容
     * @Version: 1.0
     */
    @GetMapping("/cleanRedisAuthInfo")
    public void cleanRedisAuthInfo(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> resMap = new HashMap<>();
        try {
            //应用主键
            String  token = request.getParameter("token").substring(7);
            new MyRedisTokenStore(redisConnection).removeAccessToken(token);

        } catch (Exception e) {
            logger.error("清除oauth2 redis中的内容异常：" + e.getMessage());
        }
    }

}
