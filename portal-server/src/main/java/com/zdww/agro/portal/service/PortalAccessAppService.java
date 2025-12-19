package com.zdww.agro.portal.service;

import com.zdww.agro.portal.model.SysMessage;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询应用信息
 *
 * @author zhuyd
 */
public interface PortalAccessAppService {

    List<Map<String, Object>> getAuthrizeApplication(String userAcctId,String appType) throws Exception;

    List<Map<String, Object>> getAppAllByAccount(String accountId);

    void editAccessAppState(String appCode, String state, String userActId);

    void addPortalApp(List<Map<String, Object>> list) throws Exception;

    void updataPortalApp(List<Map<String, Object>> list) throws Exception;

    Map<String, Object> getAppByCode(String appCode, String userActId);

    void updateSort(String appCode, String appSort, String userActId);

    String getAccountByUserId(String userActId);
}
