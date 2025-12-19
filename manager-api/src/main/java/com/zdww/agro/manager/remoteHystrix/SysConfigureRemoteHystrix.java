package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysConfigureClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author fqc
 * @date 2021/6/30 15:30
 **/
@Component
public class SysConfigureRemoteHystrix implements SysConfigureClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public PageResult getConfigureList(String platformId, String paraTypeId, String paraId, int pageSize, int page) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public SysConfig addConfigure(SysConfig sysConfig) {
        logger.info("出错了，熔断......");
        return sysConfig;
    }

    @Override
    public SysConfig configureEdit(SysConfig sysConfig, String configId) {
        logger.info("出错了，熔断......");
        return sysConfig;
    }

    @Override
    public String configureStart(List<String> groupId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public String configureStop(List<String> groupId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public List<String> configureDelete(List<String> groupId) {
        logger.info("出错了，熔断......");
        return groupId;
    }

    @Override
    public String dataRepeatCheck(String configId, String platformId, String paraId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public String getParaCodeByParaId(String paraId) {
        String paraCode = "";
        logger.info("出错了，熔断......");
        return paraCode;
    }
}
