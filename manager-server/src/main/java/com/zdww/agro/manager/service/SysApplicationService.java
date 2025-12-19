package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysApplication;

import java.util.List;

/**
 * 应用管理模块service接口
 *
 * @author shiwh
 */
public interface SysApplicationService {

    List<SysApplication> getApplicationList(String applicationName,String applicationState,int pageSize,int start) throws Exception;

    SysApplication getApplicationOne(String applicationName,String applicationCode,String applicationId) throws Exception;

    int saveApplication(SysApplication sysApplication) throws Exception;

    int updateApplication(SysApplication sysApplication) throws Exception;

    int deleteApplication(String applicationId) throws Exception;
}
