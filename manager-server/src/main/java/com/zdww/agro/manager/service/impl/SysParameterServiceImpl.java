package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysParameterDao;
import com.zdww.agro.manager.model.SysParameter;
import com.zdww.agro.manager.service.SysParameterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/3/22.
 * @author yj
 */
@Service(value = "sysParameterServiceImpl")
public class SysParameterServiceImpl implements SysParameterService {

    @Autowired
    private SysParameterDao sysParameterDao;

    @Override
    public List<SysParameter> getAllParameter(String paraTypeId,int pageSize,int start) {
        return sysParameterDao.getAllParameter(paraTypeId,pageSize,start);
    }

    @Override
    public List<SysParameter> sysParametersList(int pageSize, int start, String paraName, String paraTypeId) {
        return sysParameterDao.sysParametersList(pageSize,start,paraName,paraTypeId);
    }

    @Override
    public List<SysParameter> sysParametersListById(int pageSize, int start, String paraTypeId) {
        return sysParameterDao.sysParametersListById(pageSize,start,paraTypeId);
    }

    @Override
    public List<Map<String, Object>> sysParametersListByIdMap(String paraTypeId) {
        return sysParameterDao.sysParametersListMapById(paraTypeId);
    }

    @Override
    public List<Map<String, Object>> sysParametersListByIdMapForDegree(String paraTypeId) {
         return sysParameterDao.sysParametersListMapByIdForDegree(paraTypeId);
    }

    @Override
    public Integer sysParameterSize(int pageSize, int start, String paraName, String paraTypeId) {
        return sysParameterDao.sysParameterSize(paraName,pageSize,start,paraTypeId);
    }

    @Override
    public Integer sysParameterSizeById(int pageSize, int start, String paraTypeId) {
        return sysParameterDao.sysParameterSizeById(paraTypeId,pageSize,start);
    }

    @Override
    public void insertSysParameter(SysParameter sysParameter) {
        sysParameterDao.insertSysParameter(sysParameter);
    }

    @Override
    public void updateSysParameter(SysParameter sysParameter) {
        sysParameterDao.updateSysParameter(sysParameter);
    }

    @Override
    public void deleteSysParameters(List<String> groupId) {
        sysParameterDao.deleteSysParameters(groupId);
    }

    @Override
    public SysParameter getParameterByCode(String paraTypeId, String paraId, String code) {
        return sysParameterDao.getParameterByCode(paraTypeId, paraId, code);
    }

    @Override
    public SysParameter findByParaId(String paraId) throws Exception {
        return sysParameterDao.findByParaId(paraId);
    }

    @Override
    public SysParameter findByParaName(String paraName) throws Exception {
        return sysParameterDao.findByParaName(paraName);
    }

    @Override
    public List<Map<String, Object>> getFieldTypeList(String paraTypeName) throws Exception {
        return sysParameterDao.getFieldTypeList(paraTypeName);
    }
/***************************************第三方接口***********************************************/
    @Override
    public List<Map<String,Object>> getSyncAllParameter(String paraTypeId,String createDate) throws Exception {
        return sysParameterDao.getSyncAllParameter(paraTypeId,createDate);
    }

    @Override
    public int getParameter(String paraTypeId) throws Exception {
        return sysParameterDao.getParameter(paraTypeId);
    }

    @Override
    public void deleteSyncPara(String paraId) throws Exception {
        sysParameterDao.deleteSyncPara(paraId);
    }

    @Override
    public Map<String, Object> getOneParameterSync(String paraId) throws Exception {
        return sysParameterDao.getOneParameterSync(paraId);
    }
}
