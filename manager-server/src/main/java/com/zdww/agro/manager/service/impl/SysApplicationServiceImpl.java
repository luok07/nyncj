package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysApplicationDao;
import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysApplication;
import com.zdww.agro.manager.service.SysApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 应用管理模块service接口
 *
 * @author shiwh
 */
@Service("sysApplicationService")
public class SysApplicationServiceImpl implements SysApplicationService {

    @Autowired
    private SysApplicationDao sysApplicationDao;

    @Override
    public List<SysApplication> getApplicationList(String applicationName, String applicationState, int pageSize, int start) throws Exception {
        return sysApplicationDao.getApplicationList(applicationName,applicationState,pageSize,start);
    }

    @Override
    public SysApplication getApplicationOne(String applicationName, String applicationCode, String applicationId) throws Exception {
        return sysApplicationDao.getApplicationOne(applicationName,applicationCode,applicationId);
    }

    @Override
    public int saveApplication(SysApplication sysApplication) throws Exception {
        return sysApplicationDao.saveApplication(sysApplication);
    }

    @Override
    public int updateApplication(SysApplication sysApplication) throws Exception {
        return sysApplicationDao.updateApplication(sysApplication);
    }

    @Override
    public int deleteApplication(String applicationId) throws Exception {
        return sysApplicationDao.deleteApplication(applicationId);
    }
}
