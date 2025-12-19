package com.zdww.agro.portal.config;

import com.zdww.agro.portal.plattoken.GetToken;
import com.zdww.agro.portal.plattoken.dto.AppTokenDto;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;


/**
 * @author xuxxl
 **/
@Component
public class ApplicationRunnerImpl implements ApplicationRunner {
    private Logger logger = LoggerFactory.getLogger(ApplicationRunnerImpl.class);

    @Value("${app.publicKey}")
    private String appPublicKey;
    @Value("${app.appId}")
    private String appId;
    @Value("${app.generateTokenUrl}")
    private String generateTokenUrl;
    @Resource
    private RedisUtil redisUtil;
    @Override
    public void run(ApplicationArguments args) throws Exception {
        logger.info("---------------获取appToken------------------");
        //时间戳
        String CURR_TIME = System.currentTimeMillis() + "";
        String appToken = String.valueOf(redisUtil.get("appToken"));
        if(!StringUtils.isEmpty(appToken)){
            AppTokenDto appTokenDto = GetToken.getToken(generateTokenUrl, appId, appPublicKey, CURR_TIME);
            if(appTokenDto != null){
                redisUtil.set("appToken",appTokenDto.getAccessToken(),appTokenDto.getExpireIn());
            }
        }
    }

}
