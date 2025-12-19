package com.zdww.agro.governanceserver.utils;

import com.alibaba.fastjson.JSON;
import com.zdww.agro.governanceserver.entity.UserInfo;
import com.zdww.agro.manager.client.SysAccountClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UserManageUtil {

    @Autowired
    private SysAccountClient sysAccountClient;

    public static UserInfo getUser(String userKey) {
        SysAccountClient accountClient = SpringUtils.getBean(SysAccountClient.class);
        Map<String, Object> sysAccount = accountClient.getAccountByUserAcctId(userKey);
        UserInfo userInfo = JSON.parseObject(JSON.toJSONString(sysAccount), UserInfo.class);
        if (userInfo == null || userInfo.getUserAcctId() == null) {
            return null;
        }
        return userInfo;
    }
}
