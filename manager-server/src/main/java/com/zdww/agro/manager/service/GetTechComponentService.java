package com.zdww.agro.manager.service;

import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/8/4 10:40
 **/
public interface GetTechComponentService {

    /**
     * 获取用户表信息
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    public Map<String,Object> getAccountMap(String userAcctId) throws Exception;

    /**
     * 获取用户应用信息
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAccountApp(String userAcctId) throws Exception;

    /**
     * 获取用户角色信息
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAccountRole(String userAcctId) throws Exception;

    /**
     * 获取应用下所有角色
     *
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAppRoleList(String appCode) throws Exception;

    /**
     * 获取应用下所有人员
     *
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAppAccountList(String appCode) throws Exception;

    /**
     * 获取角色下所有人员
     *
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getRoleAccountList(String appCode,String roleId) throws Exception;

    /**
     * 通过用户Id查询给用户已授权的应用
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getAuthorizeAppList(String userAcctId) throws Exception;


    List<Map<String,Object>> getBusinessManager(String userAcctId) throws Exception;

}
