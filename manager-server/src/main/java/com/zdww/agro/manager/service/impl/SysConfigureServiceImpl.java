package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysConfigureDao;
import com.zdww.agro.manager.model.SysConfig;
import com.zdww.agro.manager.service.SysConfigureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/4/8.
 * @author yj
 */
@Service("sysConfigureServiceImpl")
public class SysConfigureServiceImpl implements SysConfigureService {

    @Autowired
    private SysConfigureDao sysConfigureDao;

    @Override
    public SysConfig findByConfigId(String configId) throws Exception {
        return sysConfigureDao.findByConfigId(configId);
    }

    @Override
    public void addConfig(SysConfig sysConfig) throws Exception {
        sysConfigureDao.addConfig(sysConfig);
    }

    @Override
    public void editConfig(SysConfig sysConfig) throws Exception {
        sysConfigureDao.editConfig(sysConfig);
    }

    @Override
    public void startConfig(String configId) throws Exception {
        sysConfigureDao.startConfig(configId);
    }

    @Override
    public void stopConfig(String configId) throws Exception {
        sysConfigureDao.stopConfig(configId);
    }

    @Override
    public void deleteConfig(List<String> groupId) throws Exception {
        sysConfigureDao.deleteConfig(groupId);
    }

    @Override
    public List<Map<String, Object>> configureList(String platformId, String paraTypeId, String paraId, int pageSize, int start) throws Exception {
        return sysConfigureDao.configureList(platformId, paraTypeId, paraId,pageSize,start);
    }

    @Override
    public Integer configureSize(String platformId, String paraTypeId, String paraId) throws Exception {
        return sysConfigureDao.configureSize(platformId, paraTypeId, paraId);
    }

    @Override
    public SysConfig repeatCheck(String configId, String platformId, String paraId) throws Exception {
        return sysConfigureDao.repeatCheck(configId, platformId, paraId);
    }

    @Override
    public SysConfig findByPlatformIdAndParaId(String platformId, String paraCode) throws Exception {
        return sysConfigureDao.findByPlatformIdAndParaId(platformId,paraCode);
    }

    @Override
    public List<Map<String, Object>> getIndexPicture(List<String> platIdList, String platformArea, String ptxztp, String ptwxztp, String ptmstp, String ptdbjtp) throws Exception {
        return sysConfigureDao.getIndexPicture(platIdList, platformArea, ptxztp, ptwxztp, ptmstp, ptdbjtp);
    }

    @Override
    public List<SysConfig> findByParaId(String paraId) throws Exception {
        return sysConfigureDao.findByParaId(paraId);
    }
}
