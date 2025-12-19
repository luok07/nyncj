package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysPlatformInfoClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 10:57
 **/
@Component
public class SysPlatformInfoRemoteHystrix implements SysPlatformInfoClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public PageResult platformInfoList(int pageSize, int page) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }


    @Override
    public List<SysPlatformInfo> getChildren(String parentId) {
        logger.info("出错了，熔断......");
        return null;
    }


    @Override
    public int update(SysPlatformInfo sysPlatformInfo) {
        logger.info("出错了，熔断......");
        return 0;
    }

    @Override
    public SysPlatformInfo insert(SysPlatformInfo sysPlatformInfo) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public int delete(String id) {
        logger.info("出错了，熔断......");
        return 0;
    }

    @Override
    public List<Map<String, Object>> getTree() {
        logger.info("出错了，熔断......");
        return null;
    }


    @Override
    public boolean hasRelate(String platId) {
        logger.info("出错了，熔断......");
        return false;
    }

    @Override
    public Map<String, Object> isUnique(SysPlatformInfo sysPlatformInfo) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }
}
