package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysApplicationClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author shiwh
 * @date 2021/6/30 10:04
 **/
@Component
public class SysApplicationRemoteHystrix implements SysApplicationClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysApplicationRemoteHystrix.class);


    @Override
    public PageResult getApplicationList(Map<String, String> map) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public SysApplication getApplicationOne(Map<String, String> map) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public int addApplication(SysApplication sysApplication) {
        logger.info("出错了，熔断......");
        return 0;
    }

    @Override
    public int updateApplication(SysApplication sysApplication) {
        logger.info("出错了，熔断......");
        return 0;
    }

    @Override
    public int deleteApplication(String applicationId) {
        logger.info("出错了，熔断......");
        return 0;
    }
}
