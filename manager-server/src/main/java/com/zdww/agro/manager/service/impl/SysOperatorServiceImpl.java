package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysOperatorDao;
import com.zdww.agro.manager.model.SysOperator;
import com.zdww.agro.manager.service.SysOperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author lixr
 */
@Service("sysOperatorServiceImpl")
public class SysOperatorServiceImpl implements SysOperatorService {

    @Autowired
    private SysOperatorDao sysOperatorDao;

    @Override
    public List<SysOperator> getOperateList(String appCode, String businessName, int pageSize, int start) {
        return sysOperatorDao.getOperateList(appCode,businessName,pageSize,start);
    }

    @Override
    public void insertOperate(SysOperator sysOperator) {
        sysOperatorDao.insertOperate(sysOperator);
    }

    @Override
    public void updateOperate(SysOperator sysOperator) {
        sysOperatorDao.updateOperate(sysOperator);
    }

    @Override
    public void deleteOperate(int id) {
        sysOperatorDao.deleteOperate(id);
    }
}
