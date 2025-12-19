package com.zdww.agro.portal.mapper;

import com.zdww.agro.portal.model.PortalSsoLog;
import io.swagger.models.auth.In;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface PortalSsoLogMapper {

    void insertPortalSsoLog(@Param("portalSsoLog") PortalSsoLog portalSsoLog);

    List<Map<String, Object>> getServiceRank(@Param("day")String day);

    Integer getServiceRankByAppCode(@Param("appCode")String appCode,@Param("day")String day);

    Integer selectLogNum();
}

