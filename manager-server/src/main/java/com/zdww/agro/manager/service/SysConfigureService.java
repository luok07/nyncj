package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysConfig;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/4/8.
 * @author yj
 */
public interface SysConfigureService {

    /**
     * 通过id查询配置信息
     * @param configId
     * @return
     * @throws Exception
     */
    public SysConfig findByConfigId(String configId) throws Exception;

    /**
     * 新增配置信息
     * @param sysConfig
     * @throws Exception
     */
    public void addConfig(SysConfig sysConfig) throws Exception;

    /**
     * 编辑配置信息
     * @param sysConfig
     * @throws Exception
     */
    public void editConfig(SysConfig sysConfig) throws Exception;

    /**
     * 启用配置信息
     * @param configId
     * @throws Exception
     */
    public void startConfig(String configId) throws Exception;

    /**
     * 停用配置信息
     * @param configId
     * @throws Exception
     */
    public void stopConfig(String configId) throws Exception;

    /**
     * 删除配置信息
     * @param groupId
     * @throws Exception
     */
    public void deleteConfig(List<String> groupId) throws Exception;

    /**
     * 分页查询configure表数据
     * @param platformId
     * @param paraTypeId
     * @param paraId
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> configureList(String platformId, String paraTypeId, String paraId, int pageSize, int start) throws Exception;

    /**
     * 获取configure表数据总量
     * @param platformId
     * @param paraTypeId
     * @param paraId
     * @return
     * @throws Exception
     */
    public Integer configureSize(String platformId, String paraTypeId, String paraId) throws Exception;

    /**
     * 查询配置图片是否唯一
     * @param configId
     * @param platformId
     * @param paraId
     * @return
     * @throws Exception
     */
    public SysConfig repeatCheck(String configId, String platformId, String paraId) throws Exception;

    /**
     * 通过platformId和paraId查询配置信息
     * @param platformId
     * @param paraCode
     * @return
     * @throws Exception
     */
    public SysConfig findByPlatformIdAndParaId(String platformId,String paraCode) throws Exception;


    /**
     * 获取首页背景图片
     * @param platIdList
     * @param platformArea
     * @param ptxztp
     * @param ptwxztp
     * @param ptmstp
     * @param ptdbjtp
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getIndexPicture(List<String> platIdList, String platformArea, String ptxztp, String ptwxztp, String ptmstp, String ptdbjtp) throws Exception;

    /**
     * 根据参数ID查询配置信息
     * @param paraId
     * @return
     * @throws Exception
     */
    public List<SysConfig> findByParaId(String paraId) throws Exception;

}
