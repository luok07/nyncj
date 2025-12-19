package com.zdww.agro.manager.dao;


import com.zdww.agro.manager.model.SysAreaEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysAreaManageDao {

    int countTotal() throws Exception;

    Map<String, Object> getOneArea(@Param("i") int i) throws Exception;

    Map<String, Object> getByCode(@Param("code") String code) throws Exception;

    void insertData(@Param("map") Map<String,Object> map) throws Exception;
    /**
     * 获取行政区划树信息
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getAreaTree(@Param("parentAreaCode") String parentAreaCode,
                                                 @Param("appCode") String appCode) throws Exception;

    Map<String, Object> getAreaByAreaCode(@Param("areaCode") String areaCode) throws Exception;

    List<Map<String, Object>> getAreaList(@Param("parentAreaCode") String parentAreaCode,@Param("areaCode") String areaCode,@Param("state") String state) throws Exception;

    public Map<String, Object> getAreaInfoByAreaId(@Param("areaId") String areaId,@Param("areaCode") String areaCode) throws Exception;

    public void insertArea(@Param("sysAreaManage") SysAreaEntity sysAreaManage) throws Exception;

    public Integer isUnique(@Param("areaCode") String areaCode) throws Exception;

    public Integer updateArea(@Param("sysAreaManage") SysAreaEntity sysAreaManage) throws Exception;

    void updateAreaOfTimeAndState(@Param("sysAreaManage") SysAreaEntity sysAreaManage) throws Exception;

    public String findByAreaId(@Param("areaId") String areaId) throws Exception;

    public Integer findByAreaCode(@Param("areaCode") String areaCode)throws Exception;

    public void deleteArea(@Param("areaId") String areaId)throws Exception;

    void insertHistory(@Param("sysAreaManage") SysAreaEntity sysAreaManage) throws Exception;

    Integer isHistoryUnique(@Param("sysAreaManage") SysAreaEntity sysAreaManage) throws Exception;

    List<Map<String, Object>> getHistoryById(@Param("areaId") String areaId) throws Exception;

    List<Map<String, Object>> getAppName(@Param("areaId") String areaId) throws Exception;

    Map<String, Object> getOneHistoryArea(@Param("areaId") String areaId,@Param("appCode") String appCode,@Param("version") String version,@Param("recordYear") String recordYear) throws Exception;

    Map<String, Object> getHistoryArea(@Param("historyId") String historyId) throws Exception;

    List<Map<String, Object>> getSyncAreaList(@Param("appCode") String appCode,@Param("createDate") String createDate) throws Exception;

    Map<String, Object> getSyncAreaOne(@Param("appCode") String appCode,@Param("areaCode") String areaCode) throws Exception;

    void updateSyncArea(@Param("map") Map<String,Object> map) throws Exception;

    List<Map<String, Object>> getAppOfArea() throws Exception;

    Map<String, Object> getRootNode(@Param("appCode") String appCode,@Param("rootCode") String rootCode) throws Exception;


    List<Map<String, Object>> getRootArea(@Param("appCode") String appCode)throws Exception;

    List<SysAreaEntity> getAreaInfoByParentCode(@Param("areaCode") String areaCode);
}
