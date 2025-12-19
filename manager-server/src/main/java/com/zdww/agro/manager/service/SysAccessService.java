package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysAccess;

import java.util.List;

/**
 * Created by yj on 2018/6/6.
 * @author yj
 */
public interface SysAccessService {

    /**
     * 获取SysAccess表数据
     * @param appCode
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<SysAccess> accessList(String appCode, int pageSize, int start) throws Exception;

    /**
     * 获取SysAccess表数据总量
     * @param appCode
     * @return
     * @throws Exception
     */
    public Integer accessSize(String appCode) throws Exception;

    /**
     * 新增sysAccess信息
     * @param sysAccess
     * @throws Exception
     */
    public void insertSysAccess(SysAccess sysAccess) throws Exception;

    /**
     * 删除sysAccess信息
     * @param sysAccess
     * @throws Exception
     */
    public void deleteSysAccess(SysAccess sysAccess);

    /**
     * 编辑sysAccess信息
     * @param sysAccess
     * @throws Exception
     */
    public void editSysAccess(SysAccess sysAccess) ;

    /**
     * 根据主键查找sysAccess信息
     * @param clientId
     * @return
     * @throws Exception
     */
    public SysAccess findByClientId(String clientId) throws Exception;

    /**
     * 检查平台是否重复
     * @param platformName
     * @return
     * @throws Exception
     */
    public Integer checkPlatformId(String platformName,String clientId)throws Exception;
}
