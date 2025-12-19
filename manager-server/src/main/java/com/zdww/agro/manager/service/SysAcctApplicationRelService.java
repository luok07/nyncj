package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysAcctApplicationRel;

import java.util.List;

public interface SysAcctApplicationRelService {

    void deleteByUserId(String userAcctId) throws Exception;

    void saveUserApplication(List<SysAcctApplicationRel> relList) throws Exception;

    List<String> getAuthrizeApplication(String userAcctId) throws Exception;

    void insertUserInApp(List<String> appCodes,String userAcctId,String createTime)throws Exception;
}
