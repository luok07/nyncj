package com.zdww.agro.oauth.security;

import com.zdww.agro.manager.client.SysAccountClient;
import com.zdww.agro.manager.client.SysRoleClient;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * 登陆验证时，通过username获取用户的所有权限信息,并返回User放到spring的全局缓存SecurityContextHolder中，以供授权器使用
 */
@Component
public class MyUserDetailsService implements UserDetailsService {
    Logger log = LoggerFactory.getLogger(MyUserDetailsService.class);

    @Autowired
    private SysAccountClient sysAccountClient;
    @Autowired
    private SysRoleClient sysRoleClient;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Map<String,Object> sysAccount = managerClient.getSysAccountByLoginName(AuthConstant.AUTHORIZATION_OAUTH_SERVICE,username);
        Map<String,Object> accountMap = sysAccountClient.getAccountByloginAccount(username);
        if (accountMap == null) {
            throw new UsernameNotFoundException("用户名：" + username + "不存在！");
        }
        String password = (String)accountMap.get("loginPassword");

        Collection<SimpleGrantedAuthority> collection = new HashSet<>();
        String userAcctId = (String) accountMap.get("userAcctId");
        List<String> list = sysRoleClient.getUserRoles(userAcctId);
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            collection.add(new SimpleGrantedAuthority(iterator.next()));
        }

        /*return new User(username, password, AuthorityUtils.commaSeparatedStringToAuthorityList("ROLE_ADMIN"));*/
        return new User(username, password, collection);
    }

    public UserDetails loadUserByUsernameAndAppCode(String username,String appCode) throws UsernameNotFoundException {
//        Map<String,Object> sysAccount = managerClient.getSysAccountByLoginName(AuthConstant.AUTHORIZATION_OAUTH_SERVICE,username);
        Map<String,Object> accountMap = null;
        if(StringUtils.isEmpty(appCode)){
            accountMap = sysAccountClient.getAccountByloginAccount(username);
        }else{
            accountMap = sysAccountClient.getAccountByloginAccountAndAppCode(username,appCode);
        }
        if (accountMap == null) {
            throw new UsernameNotFoundException("用户名：" + username + "不存在！");
        }
        String password = (String)accountMap.get("loginPassword");

        Collection<SimpleGrantedAuthority> collection = new HashSet<>();
        String userAcctId = (String) accountMap.get("userAcctId");
        List<String> list = sysRoleClient.getUserRoles(userAcctId);
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            collection.add(new SimpleGrantedAuthority(iterator.next()));
        }

        /*return new User(username, password, AuthorityUtils.commaSeparatedStringToAuthorityList("ROLE_ADMIN"));*/
        return new User(username, password, collection);
    }



}
