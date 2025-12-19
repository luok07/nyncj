package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysOperatorClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 9:12
 **/
@Component
public class SysOperatorRemoteHystrix implements SysOperatorClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public PageResult operatorList(String operatorName, int pageSize, int page, String menuId, String platId) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public SysOperator insertOperator(SysOperator sysOperator) {
        logger.info("出错了，熔断......");
        return sysOperator;
    }

    @Override
    public SysOperator updateOperator(SysOperator sysOperator, String operatorId) {
        logger.info("出错了，熔断......");
        return sysOperator;
    }

    @Override
    public String operatorStart(List<String> groupId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public String operatorStop(List<String> groupId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public String operatorDelete(List<String> groupId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public List<Map<String, Object>> queryByIdAndState(String menuId, String operatorState, String operatorType, String userId) {
        List<Map<String,Object>> mapList = new ArrayList<Map<String, Object>>();
        logger.info("出错了，熔断......");
        return mapList;
    }

    @Override
    public String checkOperatorName(String operatorId, String menuId, String operatorName, String operatorType) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public List<Map<String, Object>> getPlatform(String userId) {
        List<Map<String,Object>> list=new ArrayList<>();
        logger.info("出错了，熔断......");
        return list;
    }
}
