package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysAccessClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/30 9:42
 **/
@Component
public class SysAccessRemoteHystrix implements SysAccessClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccessRemoteHystrix.class);

    @Override
    public PageResult accessList(String platformId, int pageSize, int page) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public SysAccess accessAdd(SysAccess sysAccess) {
        SysAccess sysaccess = new SysAccess();
        logger.info("出错了，熔断......");
        return sysaccess;
    }

    @Override
    public Map<String, Object> deleteSysAccess(List<String> groupId) {
        Map<String, Object> map = new HashMap<>();
        logger.info("出错了，熔断......");
        return map;
    }

    @Override
    public SysAccess updateSysAccess(SysAccess sysAccess, String clientId) {
        SysAccess sysaccess = new SysAccess();
        logger.info("出错了，熔断......");
        return sysaccess;
    }

    @Override
    public Map<String, Object> generationCoding() {
        Map<String, Object> map = new HashMap<>();
        logger.info("c出错了,熔断......");
        return null;
    }

    @Override
    public boolean checkPlatformId(String platformName, String clientId) {
        boolean flag = false;
        logger.info("出错了，熔断......");
        return flag;
    }

    @Override
    public SysAccess getClientInfo(String clientId) {
        SysAccess sysaccess = new SysAccess();
        logger.info("出错了,熔断");
        return sysaccess;
    }
}
