package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysAcctApplicationRelDao;
import com.zdww.agro.manager.model.SysAcctApplicationRel;
import com.zdww.agro.manager.service.SysAcctApplicationRelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户账号与应用关系
 *
 * @author shiwh
 */
@Service("sysAcctApplicationRelServiceImpl")
public class SysAcctApplicationRelServiceImpl implements SysAcctApplicationRelService {

    @Autowired
    private SysAcctApplicationRelDao sysAcctApplicationRelDao;


    @Override
    public void deleteByUserId(String userAcctId) throws Exception {
        sysAcctApplicationRelDao.deleteByUserId(userAcctId);
    }

    @Override
    public void saveUserApplication(List<SysAcctApplicationRel> relList) throws Exception {
        sysAcctApplicationRelDao.saveUserApplication(relList);
    }

    @Override
    public List<String> getAuthrizeApplication(String userAcctId) throws Exception {
        return sysAcctApplicationRelDao.getAuthrizeApplication(userAcctId);
    }

    @Override
    public void insertUserInApp(List<String> appCodes, String userAcctId,String createTime) throws Exception {
        sysAcctApplicationRelDao.insertUserInApp(appCodes,userAcctId,createTime);
    }
}
