package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysAreaEntity;

import java.util.List;
import java.util.Map;

public interface SysAreaManageService {


    int countTotal() throws Exception;

    Map<String, Object> getOneArea(int i) throws Exception;

    Map<String, Object> getByCode(String code) throws Exception;

    void insertData(Map<String,Object> map) throws Exception;
    /**
     * 通过父级Code获取机构
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getAreaTree(String parentAreaCode, String appCode) throws Exception;

    Map<String, Object> getAreaByAreaCode(String areaCode) throws Exception;

    List<Map<String, Object>> getAreaList(String parentAreaCode,String areaCode,String state) throws Exception;

    Map<String, Object> getAreaInfoByAreaId(String areaId,String areaCode) throws Exception;

    void insertArea(SysAreaEntity sysAreaManage) throws Exception;

    boolean isUnique(String areaCode) throws Exception;

    Integer updateArea(SysAreaEntity sysAreaManage) throws Exception;

    void updateAreaOfTimeAndState(SysAreaEntity sysAreaManage) throws Exception;

    String findByAreaId(String roreId)throws Exception;

    public Integer findByAreaCode(String areaCode)throws Exception;

    void deleteArea(String areaId) throws Exception;

    void insertHistory(SysAreaEntity sysAreaManage) throws Exception;

    boolean isHistoryUnique(SysAreaEntity sysAreaManage) throws Exception;

    List<Map<String, Object>> getHistoryById(String areaId) throws Exception;

    List<Map<String, Object>> getAppName(String areaId) throws Exception;

    Map<String, Object> getOneHistoryArea(String areaId,String appCode,String version,String recordYear) throws Exception;

    Map<String, Object> getHistoryArea(String historyId)throws Exception;

    List<Map<String, Object>> getSyncAreaList(String appCode,String createDate) throws Exception;

    Map<String, Object> getSyncAreaOne(String appCode,String areaCode) throws Exception;

    void updateSyncArea(Map<String,Object> map) throws Exception;

    List<Map<String, Object>> getAppOfArea() throws Exception;

    Map<String, Object> getRootNode(String appCode,String rootCode) throws Exception;

    List<Map<String, Object>> getRootArea(String appCode)throws Exception;

    List<SysAreaEntity> getAreaInfoByParentCode(String areaCode);
}
