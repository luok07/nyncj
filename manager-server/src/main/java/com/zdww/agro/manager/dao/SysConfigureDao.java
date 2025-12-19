package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/4/8.
 * @author yj
 */
@Mapper
public interface SysConfigureDao {

    /**
     * 通过id查询配置信息
     * @param configId
     * @return
     * @throws Exception
     */
    public SysConfig findByConfigId(@Param("configId") String configId) throws Exception;

    /**
     * 新增配置信息
     * @param sysConfig
     * @throws Exception
     */
    public void addConfig(@Param("sysConfig") SysConfig sysConfig) throws Exception;

    /**
     * 编辑配置信息
     * @param sysConfig
     * @throws Exception
     */
    public void editConfig(@Param("sysConfig") SysConfig sysConfig) throws Exception;
    /**
     * 启用配置信息
     * @param configId
     * @throws Exception
     */
    public void startConfig(@Param("configId") String configId) throws Exception;

    /**
     * 停用配置信息
     * @param configId
     * @throws Exception
     */
    public void stopConfig(@Param("configId") String configId) throws Exception;

    /**
     * 删除配置信息
     * @param groupId
     */
    public void deleteConfig(@Param("groupId") List<String> groupId);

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
    public List<Map<String, Object>> configureList(@Param("platformId") String platformId, @Param("paraTypeId") String paraTypeId, @Param("paraId") String paraId, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

    /**
     * 查询configure表数据总量
     * @param platformId
     * @param paraTypeId
     * @param paraId
     * @return
     * @throws Exception
     */
    public Integer configureSize(@Param("platformId") String platformId, @Param("paraTypeId") String paraTypeId, @Param("paraId") String paraId) throws Exception;

    /**
     * 查询配置图片是否唯一
     * @param configId
     * @param platformId
     * @param paraId
     * @return
     * @throws Exception
     */
    public SysConfig repeatCheck(@Param("configId") String configId, @Param("platformId") String platformId, @Param("paraId")String paraId) throws Exception;

    /**
     * 通过platformId和paraId查询配置信息
     * @param platformId
     * @param paraCode
     * @return
     * @throws Exception
     */
    public SysConfig findByPlatformIdAndParaId(@Param("platformId") String platformId,@Param("paraCode") String paraCode) throws Exception;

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
    public List<Map<String, Object>> getIndexPicture(@Param("platIdList") List<String> platIdList, @Param("platformArea")String platformArea,
                                                     @Param("ptxztp")String ptxztp, @Param("ptwxztp") String ptwxztp,
                                                     @Param("ptmstp") String ptmstp,@Param("ptdbjtp") String ptdbjtp) throws Exception;

    /**
     * 根据参数ID查询配置信息
     * @param paraId
     * @return
     * @throws Exception
     */
    public List<SysConfig> findByParaId(@Param("paraId") String paraId) throws Exception;
}
