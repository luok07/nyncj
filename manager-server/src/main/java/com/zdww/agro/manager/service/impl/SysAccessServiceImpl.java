package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysAccessDao;
import com.zdww.agro.manager.model.SysAccess;
import com.zdww.agro.manager.service.SysAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author yj
 */
@Service(value ="sysAccessServiceImpl")
public class SysAccessServiceImpl implements SysAccessService {

    @Autowired
    private SysAccessDao sysAccessDao;

    @Override
    public List<SysAccess> accessList(String appCode, int pageSize, int start) throws Exception {
        return sysAccessDao.accessList(appCode,pageSize,start);
    }

    @Override
    public Integer accessSize(String appCode) throws Exception {
        return sysAccessDao.accessSize(appCode);
    }

    @Override
    public void insertSysAccess(SysAccess sysAccess) throws Exception {
        sysAccessDao.insertSysAccess(sysAccess);
    }

    @Override
    public void deleteSysAccess(SysAccess sysAccess) {
        sysAccessDao.deleteSysAccess(sysAccess);
    }

    @Override
    public void editSysAccess(SysAccess sysAccess){
        sysAccessDao.updateSysAccess(sysAccess);
    }

    @Override
    public SysAccess findByClientId(String clientId) throws Exception {
        return sysAccessDao.findByClientId(clientId);
    }

    @Override
    public Integer checkPlatformId(String platformName,String clientId) throws Exception {
        return sysAccessDao.checkPlatformId(platformName,clientId);
    }
}
