package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysParameterClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 9:30
 **/
@Component
public class SysParameterRemoteHystrix implements SysParameterClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public List<SysParameter> parasList(String paraTypeId) {
        List<SysParameter> sysParameterList = null;
        logger.info("出错了，熔断......");
        return sysParameterList;
    }

    @Override
    public PageResult paras(int pageSize, int page, String paraName, String paraTypeId) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public SysParameter insertPara(SysParameter sysParameter) {
        logger.info("出错了，熔断......");
        return sysParameter;
    }

    @Override
    public SysParameter updateParameter(SysParameter sysParameter, String paraId) {
        logger.info("出错了，熔断......");
        return sysParameter;
    }

    @Override
    public Map<String, Object> deleteParasCheck(List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> deleteParas(List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public String paraNameRepeatCheck(String paraTypeId, String paraId, String paraName) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }


    @Override
    public SysParameter getParaByTypeAndCode(String paraTypeId, String paraCode) {
        SysParameter sysParameter = null;
        logger.info("出错了，熔断......");
        return sysParameter;
    }
}
