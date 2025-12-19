package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysMechanismClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 16:57
 **/
@Component
public class SysMechanismRemoteHystrix implements SysMechanismClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);

    @Override
    public List<SysMechanismEntity> getChildrenList(String parentMechanismCode) {
        List<SysMechanismEntity> mechanismTree = null;
        logger.info("出错了，熔断......");
        return mechanismTree;
    }

    @Override
    public SysMechanismEntity insertMechanism(SysMechanismEntity mechanismEntity) {
        logger.info("出错了，熔断......");
        return mechanismEntity;
    }

    @Override
    public Map<String, Object> getMechanismById(String mechanismId) {
        Map<String, Object> resMap = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return resMap;
    }

    @Override
    public Map<String, Object> deleteMechanism(String mechanismId) {
        Map<String, Object> resMap = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return resMap;
    }

    @Override
    public Map<String, Object> updateMechanism(SysMechanismEntity mechanismEntity) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> getTreeByType(String userName) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> getTree(String userName) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public List<String> getMechanismChild(String mechanismId) {
        List<String> list = new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }

    @Override
    public List<String> getMechanismNameChild(String mechanismId) {
        List<String> list = new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }

    @Override
    public List<Map<String, Object>> getParentMechanism(String mechanismCode) {
        List<Map<String,Object>> list = new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }

    @Override
    public String mechanismObtain() {
        logger.info("出错了，熔断......");
        return "";
    }

    @Override
    public Map<String, Object> mechanismSync() {
        Map<String,Object> mapResult = new HashMap<>();
        logger.info("出错了，熔断......");
        return mapResult;
    }

    @Override
    public Map<String, Object> mechanismPush() {
        Map<String,Object> map = new HashMap<>();
        logger.info("出错了，熔断......");
        return map;
    }

    @Override
    public List<Map<String, Object>> getMechanismList(String appCode) {
        List<Map<String,Object>> list = new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }
}
