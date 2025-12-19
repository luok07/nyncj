package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysApplication;
import com.zdww.agro.manager.model.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 应用管理模块Dao接口
 *
 * @author shiwh
 */
@Mapper
public interface SysApplicationDao {

    List<SysApplication>  getApplicationList(@Param("applicationName") String applicationName,@Param("applicationState") String applicationState,@Param("pageSize") int pageSize,@Param("start") int start) throws Exception;


    SysApplication getApplicationOne(@Param("applicationName") String applicationName,@Param("applicationCode") String applicationCode,@Param("applicationId") String applicationId) throws Exception;

    int saveApplication(@Param("sysApplication") SysApplication sysApplication) throws Exception;

    int updateApplication(@Param("sysApplication") SysApplication sysApplication) throws Exception;

    int deleteApplication(@Param("applicationId") String applicationId) throws Exception;

}
