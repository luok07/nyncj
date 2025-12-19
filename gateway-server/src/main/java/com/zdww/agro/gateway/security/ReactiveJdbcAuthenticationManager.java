package com.zdww.agro.gateway.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.common.exceptions.InvalidTokenException;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.DefaultAccessTokenConverter;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.oauth2.server.resource.BearerTokenAuthenticationToken;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * @ClassName ReactiveJdbcAuthenticationManager
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/2/7
 * @Version V1.0
 **/
public class ReactiveJdbcAuthenticationManager implements ReactiveAuthenticationManager {
    private Logger log = LoggerFactory.getLogger(ReactiveJdbcAuthenticationManager.class);

    private TokenStore tokenStore;

    public ReactiveJdbcAuthenticationManager(TokenStore tokenStore){
        this.tokenStore = tokenStore;
    }

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        return Mono.justOrEmpty(authentication)
                .filter(a -> a instanceof BearerTokenAuthenticationToken)
                .cast(BearerTokenAuthenticationToken.class)
                .map(BearerTokenAuthenticationToken::getToken)
                .flatMap((accessToken ->{
                    log.info("accessToken is :{}",accessToken);
                    OAuth2AccessToken oAuth2AccessToken = this.tokenStore.readAccessToken(accessToken);
                    //根据access_token从数据库获取不到OAuth2AccessToken
                    if(oAuth2AccessToken == null){
                        return Mono.error(new InvalidTokenException("invalid access token,please check"));
                    }else if(oAuth2AccessToken.isExpired()){
                        return Mono.error(new InvalidTokenException("access token has expired,please reacquire token"));
                    }

                    //OAuth2Authentication oAuth2Authentication =this.tokenStore.readAuthentication(accessToken);
                    Map<String,Object> map = new HashMap<>(16);
                    Map<String,Object> additionalInformatio = oAuth2AccessToken.getAdditionalInformation();
                    map.put("scope",oAuth2AccessToken.getScope());
                    map.put("client_id","");
                    map.put("grant_type","");
                    map.put("user_name",additionalInformatio.get("user_name"));

                    DefaultAccessTokenConverter defaultAccessTokenConverter = new DefaultAccessTokenConverter();
                    OAuth2Authentication oAuth2Authentication = defaultAccessTokenConverter.extractAuthentication(map);
                    if(oAuth2Authentication == null){
                        return Mono.error(new InvalidTokenException("Access Token 无效!"));
                    }else {
                        return Mono.just(oAuth2Authentication);
                    }
                })).cast(Authentication.class);
    }
}
