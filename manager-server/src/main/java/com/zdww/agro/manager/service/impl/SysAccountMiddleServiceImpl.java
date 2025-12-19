package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysAccountMiddleDao;
import com.zdww.agro.manager.model.SysAccountMiddle;
import com.zdww.agro.manager.service.SysAccountMiddleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service(value ="sysAccountMiddleService")
public class SysAccountMiddleServiceImpl implements SysAccountMiddleService {

    @Autowired
    private SysAccountMiddleDao sysAccountMiddleDao;

    public Map<String,Object> selectMiddleAccountByLoginAccount(String loginAccount,String isSuzhoudao) throws Exception{
        return sysAccountMiddleDao.selectMiddleAccountByLoginAccount(loginAccount,isSuzhoudao);
    }

    @Override
    public void updateAccount(SysAccountMiddle sysAccountMiddle) throws Exception {
        sysAccountMiddleDao.updateAccount(sysAccountMiddle);
    }

    @Override
    public SysAccountMiddle getMiddleAccountByLoginAccount(String loginAccount) throws Exception {
        return sysAccountMiddleDao.getMiddleAccountByLoginAccount(loginAccount);
    }


}
