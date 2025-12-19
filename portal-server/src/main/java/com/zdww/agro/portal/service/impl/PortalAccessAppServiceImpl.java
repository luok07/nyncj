package com.zdww.agro.portal.service.impl;

import com.alibaba.fastjson.JSON;
import com.zdww.agro.portal.mapper.PortalAccessAppMapper;
import com.zdww.agro.portal.model.PortalAccessApp;
import com.zdww.agro.portal.service.PortalAccessAppService;
import com.zdww.agro.utils.UUIDTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author zhuyd
 */
@Service("PortalAccessAppService")
public class PortalAccessAppServiceImpl implements PortalAccessAppService {

    @Autowired
    private PortalAccessAppMapper accessAppMapper;

    @Override
    public List<Map<String, Object>> getAuthrizeApplication(String userAcctId,String appType) throws Exception {
        return accessAppMapper.getAuthrizeApplication(userAcctId,appType);
    }

    @Override
    public List<Map<String, Object>> getAppAllByAccount(String accountId) {
        return accessAppMapper.getAppAllByAccount(accountId);
    }

    @Override
    public void editAccessAppState(String appCode, String state, String userActId) {
        accessAppMapper.editAccessAppState(appCode, state, userActId);
    }

    @Override
    public void addPortalApp(List<Map<String, Object>> list) throws Exception {
        if (list!=null && !list.isEmpty()) {
            for (Map<String, Object > map : list) {
                String appCode = map.get("APP_CODE")!=null?map.get("APP_CODE").toString():"";
                String userActId = map.get("USER_ACCT_ID")!=null?map.get("USER_ACCT_ID").toString():"";
                String acctSource = map.get("ACCT_SOURCE")!=null?map.get("ACCT_SOURCE").toString():"";
                if (accessAppMapper.getAppByCode(appCode, userActId)==null) {
                    PortalAccessApp app = new PortalAccessApp();
                    app.setAppId(UUIDTool.getUUID());
                    app.setAccountId(userActId);
                    app.setAppCode(appCode);
                    app.setAppName(map.get("name")!=null?map.get("name").toString():"");
                    app.setAppURL("");
                    app.setAppSort("1");
                    app.setAppState("1");
                    app.setClientId(map.get("client_id")!=null?map.get("client_id").toString():"");
                    app.setWebServerRedirectUri(map.get("web_server_redirect_uri")!=null?map.get("web_server_redirect_uri").toString():"");
                    app.setAccountSource(acctSource);
                    accessAppMapper.insert(app);
                }
            }
        }
    }

    @Override
    public void updataPortalApp(List<Map<String, Object>> list) throws Exception {
        if (list!=null && !list.isEmpty()) {
            for (Map<String, Object > map : list) {
                PortalAccessApp app = JSON.parseObject(JSON.toJSONString(map), PortalAccessApp.class);
                accessAppMapper.updateByPrimaryKey(app);
            }
        }
    }

    @Override
    public Map<String, Object> getAppByCode(String appCode, String userActId) {
        return accessAppMapper.getAppByCode(appCode, userActId);
    }

    @Override
    public void updateSort(String appCode, String appSort, String userActId) {
        accessAppMapper.updateSort(appCode, appSort, userActId);
    }

    @Override
    public String getAccountByUserId(String userActId) {
        return accessAppMapper.getAccountByUserId(userActId);
    }


}
