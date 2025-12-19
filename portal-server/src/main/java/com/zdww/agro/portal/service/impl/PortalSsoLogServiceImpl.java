package com.zdww.agro.portal.service.impl;

import com.zdww.agro.portal.mapper.PortalSsoLogMapper;
import com.zdww.agro.portal.model.PortalSsoLog;
import com.zdww.agro.portal.service.PortalSsoLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("portalSsoLogService")
public class PortalSsoLogServiceImpl implements PortalSsoLogService {

    @Autowired
    private PortalSsoLogMapper portalSsoLogMapper;

    @Override
    public void insertPortalSsoLog(PortalSsoLog portalSsoLog) {
        portalSsoLogMapper.insertPortalSsoLog(portalSsoLog);
    }

    @Override
    public List<Map<String, Object>> getServiceRank(String day) {
        return portalSsoLogMapper.getServiceRank(day);
    }

    @Override
    public Integer getServiceRankByAppCode(String appCode,String day) {
        return portalSsoLogMapper.getServiceRankByAppCode(appCode,day);
    }

    @Override
    public Integer selectLogNum() {
        return portalSsoLogMapper.selectLogNum();
    }


}
