package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysParameterTypeClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 10:25
 **/
@Component
public class SysParameterTypeRemoteHystrix implements SysParameterTypeClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public List<SysParameterType> paraTypeList(String applicationCode, String paraTypeState, String updateTime) {
        return null;
    }

    @Override
    public List<SysParameterType> getParaTypeOne(String paraTypeId, String paraTypeName) {
        return null;
    }

    @Override
    public PageResult paraTypes(Integer pageSize, Integer page, String paraTypeName) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public SysParameterType insertParaType(SysParameterType SysParameterTypeEntity) {
        return null;
    }



    @Override
    public SysParameterType updateParameterType(SysParameterType sysParameterType, String paraTypeId) {
        logger.info("出错了，熔断......");
        return sysParameterType;
    }

    @Override
    public Map<String, Object> deleteParaTypesCheck(List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> deleteParaTypes(List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public String checkParaTypeName(String paraTypeId, String paraTypeName) {
        String message = "";
        logger.info("出错了，熔断......");
        return message;
    }

    @Override
    public List<Map<String, Object>> getTree() {
        List<Map<String, Object>> tree = new ArrayList<>();
        logger.info("出错了，熔断......");
        return tree;
    }
}
