package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.GetTechComponentDao;
import com.zdww.agro.manager.service.GetTechComponentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.xml.bind.annotation.adapters.CollapsedStringAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/8/4 10:49
 **/
@Service("getTechComponentImpl")
public class GetTechComponentImpl implements GetTechComponentService {
    @Autowired
    private GetTechComponentDao getTechComponentDao;

    @Override
    public Map<String, Object> getAccountMap(String userAcctId) throws Exception{
        return getTechComponentDao.getAccountMap(userAcctId);
    }

    @Override
    public List<Map<String,Object>> getAccountApp(String userAcctId) throws Exception{
        return getTechComponentDao.getAccountApp(userAcctId);
    }

    @Override
    public List<Map<String,Object>> getAccountRole(String userAcctId) throws Exception{
        return getTechComponentDao.getAccountRole(userAcctId);
    }

    @Override
    public List<Map<String,Object>> getAppRoleList(String appCode) throws Exception{
        return getTechComponentDao.getAppRoleList(appCode);
    }

    @Override
    public List<Map<String,Object>> getAppAccountList(String appCode) throws Exception{
        return getTechComponentDao.getAppAccountList(appCode);
    }

    @Override
    public List<Map<String,Object>> getRoleAccountList(String appCode,String roleId) throws Exception{
        return getTechComponentDao.getRoleAccountList(appCode,roleId);
    }

    @Override
    public List<Map<String, Object>> getAuthorizeAppList(String userAcctId) throws Exception {
        return getTechComponentDao.getAuthorizeAppList(userAcctId);
    }

    @Override
    public List<Map<String,Object>> getBusinessManager(String userAcctId) throws Exception {
        List<Map<String, Object>> list = new ArrayList<>();
        List<Map<String, Object>> appList = getTechComponentDao.getAuthorizeAppList(userAcctId);
        if(!CollectionUtils.isEmpty(appList)){
            for(Map map : appList){
                Map<String, Object> dataMap = getTechComponentDao.getBusinessManager(map.get("appCode").toString());
                dataMap.put("appCode",map.get("appCode").toString());
                list.add(dataMap);
            }
        }
        return list;
    }

}
