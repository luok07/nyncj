package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysAreaClient;
import org.springframework.stereotype.Component;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

@Component
public class SysAreaRemoteHystrix implements SysAreaClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAreaRemoteHystrix.class);

    @Override
    public List<Map<String, Object>> getAreaList(String parentAreaCode, String areaCode, String state) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public Map<String, Object> getAreaInfoByAreaId(String areaId, String areaCode) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public SysAreaEntity insertArea(SysAreaEntity areaEntity) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public Map<String, Object> updateArea(SysAreaEntity areaEntity) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public Map<String, Object> deleteArea(String areaId) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public List<SysAreaEntity> getAreaInfoByParentCode(String areaCode) {
        logger.info("出错了，熔断......");
        return null;
    }
}
