package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysAreaManageDao;
import com.zdww.agro.manager.model.SysAreaEntity;
import com.zdww.agro.manager.service.SysAreaManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
public class SysAreaManageServiceImpl implements SysAreaManageService {

    @Autowired
    private SysAreaManageDao sysAreaManageDao;

    @Override
    public int countTotal() throws Exception {
        return sysAreaManageDao.countTotal();
    }

    @Override
    public Map<String, Object> getOneArea(int i) throws Exception {
        return sysAreaManageDao.getOneArea(i);
    }

    @Override
    public Map<String, Object> getByCode(String code) throws Exception {
        return sysAreaManageDao.getByCode(code);
    }

    @Override
    public void insertData(Map<String,Object> map) throws Exception {
        sysAreaManageDao.insertData(map);
    }

    @Override
    public List<Map<String, Object>> getAreaTree(String parentAreaCode,String appCode) throws Exception {
        return sysAreaManageDao.getAreaTree(parentAreaCode,appCode);
    }

    @Override
    public Map<String, Object> getAreaByAreaCode(String areaCode) throws Exception {
        return sysAreaManageDao.getAreaByAreaCode(areaCode);
    }

    @Override
    public List<Map<String, Object>> getAreaList(String parentAreaCode, String areaCode, String state) throws Exception {
        return sysAreaManageDao.getAreaList(parentAreaCode,areaCode,state);
    }

    @Override
    public Map<String, Object> getAreaInfoByAreaId(String areaId,String areaCode) throws Exception {
        return sysAreaManageDao.getAreaInfoByAreaId(areaId,areaCode);
    }

    @Override
    public void insertArea(SysAreaEntity sysAreaManage) throws Exception {
        sysAreaManageDao.insertArea(sysAreaManage);
    }

    @Override
    public boolean isUnique(String areaCode) throws Exception {
        Integer unique = sysAreaManageDao.isUnique(areaCode);
        if (unique <= 1) {
            return true;
        }
        return false;
    }

    @Override
    public Integer updateArea(SysAreaEntity sysAreaManage) throws Exception {
        return sysAreaManageDao.updateArea(sysAreaManage);
    }

    @Override
    public void updateAreaOfTimeAndState(SysAreaEntity sysAreaManage) throws Exception {
        sysAreaManageDao.updateAreaOfTimeAndState(sysAreaManage);
    }

    @Override
    public String  findByAreaId(String roleId) throws Exception {
        return sysAreaManageDao.findByAreaId(roleId);
    }
    @Override
    public Integer findByAreaCode(String areaCode) throws Exception {
        return sysAreaManageDao.findByAreaCode(areaCode);
    }
    @Override
    public void deleteArea(String areaId) throws Exception {
          sysAreaManageDao.deleteArea(areaId);
    }

    @Override
    public void insertHistory(SysAreaEntity sysAreaManage) throws Exception {
        sysAreaManageDao.insertHistory(sysAreaManage);
    }

    @Override
    public boolean isHistoryUnique(SysAreaEntity sysAreaManage) throws Exception {
        Integer unique = sysAreaManageDao.isHistoryUnique(sysAreaManage);
        if (unique < 1) {
            return true;
        }
        return false;
    }

    @Override
    public List<Map<String, Object>> getHistoryById(String areaId) throws Exception {
        return sysAreaManageDao.getHistoryById(areaId);
    }

    @Override
    public List<Map<String, Object>> getAppName(String areaId) throws Exception {
        return sysAreaManageDao.getAppName(areaId);
    }

    @Override
    public Map<String, Object> getOneHistoryArea(String areaId, String appCode, String version, String recordYear) throws Exception {
        return sysAreaManageDao.getOneHistoryArea(areaId,appCode,version,recordYear);
    }

    @Override
    public Map<String, Object> getHistoryArea(String historyId) throws Exception {
        return sysAreaManageDao.getHistoryArea(historyId);
    }

    @Override
    public List<Map<String, Object>> getSyncAreaList(String appCode,String createDate) throws Exception {
        return sysAreaManageDao.getSyncAreaList(appCode,createDate);
    }

    @Override
    public Map<String, Object> getSyncAreaOne(String appCode, String areaCode) throws Exception {
        return sysAreaManageDao.getSyncAreaOne(appCode,areaCode);
    }

    @Override
    public void updateSyncArea(Map<String, Object> map) throws Exception {
        sysAreaManageDao.updateSyncArea(map);
    }

    @Override
    public List<Map<String, Object>> getAppOfArea() throws Exception {
        return sysAreaManageDao.getAppOfArea();
    }

    @Override
    public Map<String, Object> getRootNode(String appCode, String rootCode) throws Exception {
        return sysAreaManageDao.getRootNode(appCode,rootCode);
    }

    @Override
    public List<Map<String, Object>> getRootArea(String appCode) throws Exception {
        return sysAreaManageDao.getRootArea(appCode);
    }

    @Override
    public List<SysAreaEntity> getAreaInfoByParentCode(String areaCode) {
        List<SysAreaEntity> list = sysAreaManageDao.getAreaInfoByParentCode(areaCode);
        if (CollectionUtils.isEmpty(list)){
            return new ArrayList<>();
        }
        return list;
    }
}
