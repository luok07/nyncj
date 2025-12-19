package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysAccess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by yj on 2018/6/6.
 * @author yj
 */
@Mapper
public interface SysAccessDao {

    /**
     * 获取SysAccess表数据
     * @param appCode
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<SysAccess> accessList(@Param("appCode") String appCode, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

    /**
     * 获取SysAccess表数据总量
     * @param appCode
     * @return
     * @throws Exception
     */
    public Integer accessSize(@Param("appCode") String appCode) throws Exception;

    /**
     * 新增syssAccess信息
     * @param sysAccess
     * @throws Exception
     */
    public void insertSysAccess(@Param("sysAccess") SysAccess sysAccess) throws Exception;

    /**
     * 删除syssAccess信息
     * @param sysAccess
     */
    public void deleteSysAccess(@Param("sysAccess") SysAccess sysAccess);

    /**
     * 编辑syssAccess信息
     * @param sysAccess
     */
    public void updateSysAccess(@Param("sysAccess") SysAccess sysAccess);

    /**
     * 根据主键查找sysAccess信息
     * @param clientId
     * @return
     * @throws Exception
     */
    public SysAccess findByClientId(@Param("clientId") String clientId) throws Exception;

    /**
     * 检查平台是否重复
     * @param platformName
     * @return
     * @throws Exception
     */
    public Integer checkPlatformId(@Param("platformName")String platformName,@Param("clientId") String clientId)throws Exception;

}
