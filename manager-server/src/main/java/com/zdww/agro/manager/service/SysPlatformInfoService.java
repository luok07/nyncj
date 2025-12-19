package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysArea;
import com.zdww.agro.manager.model.SysPlatformInfo;

import java.util.List;
import java.util.Map;

/**
 * Created by xqlu on 2018/03/22.
 *
 * @author xuxl
 * @description
 * @modify
 */
public interface SysPlatformInfoService {
    /***
     *获取全部平台信息
     * @return
     */
    public List<SysPlatformInfo> getAll();

    /**
     * 获取相应平台的ID值
     *
     * @param platformArea
     * @return
     */
    List<String> getPlatfromIdList(String platformArea);

    /**
     * 获取应用类型
     *
     * @param platIdList
     * @param platformId
     * @param platFormType
     * @param areaCode
     * @return
     */
    List<Map<String, Object>> getApplicationType(List<String> platIdList, String platformId, String platFormType, String areaCode,String accountId);

    /**
     * 获取应用类别
     *
     * @param platIdList
     * @param platformId
     * @param platFormType
     * @param jhlogotp
     * @param wjhlogotp
     * @param areaCode
     * @return
     */
    List<Map<String, Object>> getApplicationCategory(List<String> platIdList, String platformId, String platFormType, String jhlogotp, String wjhlogotp, String areaCode,String accountId);

    /**
     * 获取应用
     *
     * @param platIdList
     * @param platformId
     * @param platFormType
     * @param areaCode
     * @param paraCode
     * @return
     */
    List<Map<String, Object>> getFunctions(List<String> platIdList, String platformId, String platFormType, String areaCode, String paraCode,String accountId,Integer pageSize,Integer page);

    /***
     * 根据主键获得对象
     * @param id
     * @return
     */
    public SysPlatformInfo getPlatformById(String id);

    /**
     * 根据area_code获得对象
     * @param platformArea
     * @param paraCode
     * @return
     */
    public SysPlatformInfo getPlatformInfoByCode(String platformArea, String paraCode);

    /***
     * 根据主键获得对象
     * @param code
     * @return
     */
    public SysArea getPlatformAreaByCode(String code);

    /***
     * 通过平台id加载平台树，如果父id为空则加载父级数
     * 迭代增加数据
     * @param parentId
     * @return
     */
    public List<SysPlatformInfo> getPlatformTree(String parentId);

    /***
     * 行政区划
     * 通过平台id加载平台树，如果父id为空则加载父级数
     * 迭代增加数据
     * @param parentId
     * @return
     */
    public List<SysArea> getAreaChildren(String parentId);

    /**
     * 保存或更新平台对象实体
     * @param sysPlatformInfo
     * @return
     */
    public Integer updatePlatform(SysPlatformInfo sysPlatformInfo);

    /***
     * 插入平台信息
     * @param sysPlatformInfo
     * @return SysPlatformInfo
     */
    public SysPlatformInfo insertPlatform(SysPlatformInfo sysPlatformInfo);

    /**
     * 删除平台信息
     *
     * @param id
     * @return
     */
    public int deletePlatform(String id);

    /**
     * 分页查询平台信息
     * @param platformId
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getPlatformList(String platformId, int pageSize, int start) throws Exception;

    /**
     * 根据行政区划和平台类型查询平台信息
     * @param areaCode
     * @param platformType
     * @return
     * @throws Exception
     */
    public SysPlatformInfo getPlatformByAreaCodeAndPlatformType(String areaCode, String platformType) throws Exception;

    /**
     * 分页查询平台信息数量
     * @param platformId
     * @return
     * @throws Exception
     */
    public Integer getPlatformSize(String platformId) throws Exception;

    /**
     * 获取首页平台的资源
     *
     * @param platIdList   该用户下授过权的平台id集合
     * @param platformArea
     * @param paraCode
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getIndexPlatInfoList(List<String> platIdList, String platformArea, String paraCode,String accountId) throws Exception;

    /**
     * 通过父平台id，已授权平台id,行政区划，平台类型获取子平台信息
     *
     * @param platformId
     * @param platIdList
     * @param areaCode
     * @param platformType
     * @return
     * @throws Exception
     */
    public List<SysPlatformInfo> getPlatformByParams(String platformId, List<String> platIdList, String areaCode, String platformType,String accountId) throws Exception;

    /**
     * 通过用户id查询已授权的平台ID
     *
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public List<String> getPlatIdList(String userAcctId) throws Exception;

    /**
     * 获取平台授权树的数据
     *
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getTree(String category) throws Exception;

    /**
     * 获取行政区划树的数据
     *
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getAreaTree() throws Exception;

    /**
     * 判断平台是否有关联
     * @param platId
     * @return
     * @throws Exception
     */
    public boolean hasRelate(String platId) throws Exception;

    /**
     * 平台名称是否重复
     * @param id
     * @param name
     * @param parentId
     * @return
     * @throws Exception
     */
    public boolean isUnique(String id, String name, String parentId) throws Exception;
}
