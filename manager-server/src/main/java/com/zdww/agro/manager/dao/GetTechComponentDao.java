package com.zdww.agro.manager.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/8/4 10:51
 **/
@Mapper
public interface GetTechComponentDao {
    /**
     * 获取用户表信息
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    public Map<String,Object> getAccountMap(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 获取用户应用信息
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAccountApp(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 获取用户角色信息
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAccountRole(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 获取应用下所有角色
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAppRoleList(@Param("appCode") String appCode);

    /**
     * 获取应用下所有人员
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAppAccountList(@Param("appCode")String appCode);

    /**
     * 获取角色下所有人员
     * @param appCode 应用编码
     * @param roleId 角色id
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getRoleAccountList(@Param("appCode")String appCode,@Param("roleId")String roleId);

    /**
     *
     * @param userAcctId
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getAuthorizeAppList(@Param("userAcctId")String userAcctId) throws Exception;



    Map<String,Object> getBusinessManager(@Param("appCode")String appCode) throws Exception;
}
