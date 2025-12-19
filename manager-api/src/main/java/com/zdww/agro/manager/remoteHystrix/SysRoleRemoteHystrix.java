package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysRoleClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 11:12
 **/
@Component
public class SysRoleRemoteHystrix implements SysRoleClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);



    @Override
    public PageResult rolesList(String applicationName, String roleState, String createTime, int pageSize, int page) {
        return null;
    }

    @Override
    public SysRole addRole(SysRole sysRole) {
        logger.info("出错了，熔断......");
        return sysRole;
    }

    @Override
    public SysRole roleEdit(SysRole sysRole, String roleId) {
        logger.info("出错了，熔断......");
        return sysRole;
    }

    @Override
    public Map<String, Object> roleDeleteCheck(List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> roleDelete(List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> authorizationByRoleId(String param) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public List<Map<String, Object>> getAuthorizationByRoleId(String roleId) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public List<Map<String, Object>> getTree() {
        List<Map<String, Object>> platsOfTree = new ArrayList<>();
        logger.info("出错了，熔断......");
        return platsOfTree;
    }

    @Override
    public String checkRoleName(String roleId, String roleName) {
        String message = "";
        logger.info("出错了，熔断......");
        return message;
    }

    @Override
    public List<String> getUserRole(String userId) {
        List<String> list=new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }
    @Override
    public List<String> getUserRoles(String userId){
        List<String> list=new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }

    @Override
    public List<Map<String, Object>> getRoleByApp(String appCode) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getRoleByUserId(String userAcctId) {
        return null;
    }


}
