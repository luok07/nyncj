package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysParameterTypeaDao;
import com.zdww.agro.manager.model.SysParameterType;
import com.zdww.agro.manager.service.SysParameterTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/3/21.
 * @author yj
 */
@Service(value = "sysParameterTypeServiceImpl")
public class SysParameterTypeServiceImpl implements SysParameterTypeService {

    @Autowired
    private SysParameterTypeaDao sysParameterTypeaDao;

    @Override
    public List<SysParameterType> getAllParameterType(String paraTypeName,String appCode,int pageSize,int start) {
        return sysParameterTypeaDao.getAllParameterType(paraTypeName,appCode,pageSize,start);
    }

    @Override
    public List<SysParameterType> getParameterTypeOne(String paraTypeId,String paraTypeName) {
        return sysParameterTypeaDao.getParameterTypeOne(paraTypeId,paraTypeName);
    }

    @Override
    public SysParameterType findByParaTypeId(String paraTypeId) throws Exception {
        return sysParameterTypeaDao.findByParaTypeId(paraTypeId);
    }

    @Override
    public List<SysParameterType> sysParameterTypesList(Integer pageSize, Integer start, String paraTypeName) {
        return sysParameterTypeaDao.sysParameterTypesList(pageSize,start,paraTypeName);
    }

    @Override
    public Integer sysParameterTypeSize(int pageSize, int start, String paraTypeName) {
        return sysParameterTypeaDao.sysParameterTypeSize(paraTypeName,pageSize,start);
    }

    @Override
    public void insertSysParameterType(SysParameterType SysParameterTypeEntity) {
        sysParameterTypeaDao.insertSysParameterType(SysParameterTypeEntity);
    }

    @Override
    public void updateSysParameterType(SysParameterType SysParameterTypeEntity) {
        sysParameterTypeaDao.updateSysParameterType(SysParameterTypeEntity);
    }

    @Override
    public void deleteSysParameterTypes(List<String> groupId) {
        sysParameterTypeaDao.deleteSysParameterTypes(groupId);
    }

    @Override
    public String checkParaTypeName(String paraTypeId, String paraTypeName) throws Exception {
        return sysParameterTypeaDao.checkParaTypeName(paraTypeId,paraTypeName);
    }

    @Override
    public List<Map<String, Object>> getSysParameters(String paraName, Integer page, Integer pageSize) throws Exception {
        return sysParameterTypeaDao.getSysParameters(paraName,page,pageSize);
    }

    /*********************************************第三方接口*********************************************/
    @Override
    public List<Map<String, Object>> getAllParameterSyncType(String appCode,String createDate) throws Exception {
        return sysParameterTypeaDao.getAllParameterSyncType(appCode,createDate);
    }

    @Override
    public Map<String, Object> getOneParameterSyncType(String appCode,String paraTypeName) throws Exception {
        return sysParameterTypeaDao.getOneParameterSyncType(appCode,paraTypeName);
    }

    @Override
    public int findParameterByParaTypeId(String paraTypeId) throws Exception {
        return sysParameterTypeaDao.findParameterByParaTypeId(paraTypeId);
    }

    @Override
    public void deleteSyncSysParameterType(String paraTypeId) throws Exception {
        sysParameterTypeaDao.deleteSyncSysParameterType(paraTypeId);
    }

}
