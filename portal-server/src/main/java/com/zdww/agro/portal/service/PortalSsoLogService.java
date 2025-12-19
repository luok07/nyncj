package com.zdww.agro.portal.service;

import com.zdww.agro.portal.model.PortalSsoLog;
import io.swagger.models.auth.In;

import java.util.List;
import java.util.Map;

public interface PortalSsoLogService {

    void insertPortalSsoLog(PortalSsoLog portalSsoLog);

    List<Map<String,Object>>  getServiceRank(String day);

    Integer getServiceRankByAppCode(String appCode,String day);

    Integer selectLogNum();

}
