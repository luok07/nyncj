package com.zdww.agro.oauth.oauth2;

import com.zdww.agro.manager.client.GatewayDataSyncClient;
import com.zdww.agro.manager.dto.AuthTokenDto;
import com.zdww.agro.oauth.controller.AuthenticationRestController;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @ClassName AuthTokenAspect
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/28
 * @Version V1.0
 **/
@Component
@Aspect
public class AuthTokenAspect {
    private Logger logger = LoggerFactory.getLogger(AuthTokenAspect.class);
    @Autowired
    GatewayDataSyncClient gatewayDataSyncClient;
    /// @Around注解 改变controller返回值的
    @Around("execution(* org.springframework.security.oauth2.provider.endpoint.TokenEndpoint.postAccessToken(..))")
    public Object handleControllerMethod(ProceedingJoinPoint pjp) throws Throwable {
        // 放行
        Object proceed = pjp.proceed();
        if (proceed != null) {
            ResponseEntity<OAuth2AccessToken> responseEntity = (ResponseEntity<OAuth2AccessToken>) proceed;
            OAuth2AccessToken body = responseEntity.getBody();
            // 返回token值
            AuthTokenDto accessToken = new AuthTokenDto();
            Map<String,Object> map = body.getAdditionalInformation();
            String userName = "";
            if(map.containsKey("user_name")){
                userName = body.getAdditionalInformation().get("user_name").toString();
            }
            String refreshToken = "";
            if(body.getRefreshToken() != null){
                refreshToken = body.getRefreshToken().getValue();
            }
            accessToken.setToken(body.getValue());
            accessToken.setExpiresIn(body.getExpiresIn());
            accessToken.setRefreshToken(refreshToken);
            accessToken.setUserName(userName);
            if(!"".equals(userName)){
                try{
                    gatewayDataSyncClient.addOrUpdateUserToken(accessToken,userName);
                }catch (Exception ex){
                    logger.error(ex.getMessage());
                }
            }
            return ResponseEntity.status(200).body(accessToken);
        }
        return ResponseEntity.status(200).body("");
    }

}
