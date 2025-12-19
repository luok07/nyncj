package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysAccountMiddle;

import java.util.Map;

public interface SysAccountMiddleService {

    Map<String,Object> selectMiddleAccountByLoginAccount(String loginAccount,String isSuzhoudao)throws Exception;


    void updateAccount(SysAccountMiddle sysAccountMiddle)throws Exception;

    SysAccountMiddle getMiddleAccountByLoginAccount(String loginAccount)throws Exception;

}
