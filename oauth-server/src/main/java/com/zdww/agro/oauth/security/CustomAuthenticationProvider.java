package com.zdww.agro.oauth.security;

import com.zdww.agro.oauth.utils.HutoolRsaUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;

import java.util.Map;

/**
 * 自定义身份认证验证组件,使登陆成功后跳到登录前页面：
 *
 * @author xuxl.
 */
@Slf4j
public class CustomAuthenticationProvider implements AuthenticationProvider {

    @Autowired
    private MyUserDetailsService userDetailsService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        // 获取认证的用户名 & 密码
        String name = authentication.getName();
        String password = authentication.getCredentials().toString();
        String appCode = "";
        String isSync = "";
        String publicKey = "";
        Object details = authentication.getDetails();
        if(!(details instanceof WebAuthenticationDetails)){
            Map<String,Object> paraMap = (Map<String,Object>)authentication.getDetails();
            appCode = paraMap.get("appCode").toString();
            publicKey = paraMap.get("publicKey").toString();
            log.info("!(details instanceof WebAuthenticationDetails=============+++++++++++");
        }else{
            CustomWebAuthenticationDetails detail = (CustomWebAuthenticationDetails) authentication.getDetails();
            appCode = detail.getAppCode();
            isSync = detail.getIsSync();
            publicKey = detail.getPublicKey();
            log.info("details instanceof WebAuthenticationDetails=============+++++++++++");
        }

        log.info("publicKey==============+++++++++"+publicKey);
        log.info("isSync=============+++++++++++"+isSync);
        // 认证逻辑
        UserDetails userDetails = userDetailsService.loadUserByUsernameAndAppCode(name,appCode);
        return new UsernamePasswordAuthenticationToken(name, password, userDetails.getAuthorities());
//        if (null != userDetails) {
//            String rawPd = "";
//            if(StringUtils.isEmpty(isSync) && !StringUtils.isEmpty(publicKey)){
//                log.info("publicKeyPEM============="+publicKeyPEM);
//                rawPd = HutoolRsaUtil.decryptBase64Redis(publicKeyPEM, password);
//                //rawPassword = password;
//                String encodePassword = userDetails.getPassword().substring(8);
//                if (new BCryptPasswordEncoder().matches(rawPd,encodePassword)) {
//                    // 这里设置权限和角色
//                    // 生成令牌 这里令牌里面存入了:name,password,authorities, 当然你也可以放其他内容
//                    Authentication auth = new UsernamePasswordAuthenticationToken(name, password, userDetails.getAuthorities());
//                    return auth;
//                } else {
//                    throw new BadCredentialsException("密码错误");
//                }
//            }else{
//                Authentication auth = new UsernamePasswordAuthenticationToken(name, password, userDetails.getAuthorities());
//                return auth;
//            }
//
//        } else {
//            throw new UsernameNotFoundException("用户不存在");
//        }
    }

    /**
     * 是否可以提供输入类型的认证服务
     * @param authentication
     * @return
     */
    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }

}
