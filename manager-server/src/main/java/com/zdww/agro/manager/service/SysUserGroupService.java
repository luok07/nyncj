package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.model.SysUserGroupEntity;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public interface SysUserGroupService {
     List<SysUserGroupEntity> userGroupList(String userGroupName,int pageSize, int start);
    /**
     * 新增操作信息
     *
     * @param sysUserGroupEntity
     * @throws Exception
     */
     void addUserGroup(SysUserGroupEntity sysUserGroupEntity) throws Exception;
    /**
     * 编辑信息
     *
     * @param sysUserGroupEntity
     * @throws Exception
     */
     void editUserGroup(SysUserGroupEntity sysUserGroupEntity) throws Exception;

    /**
     * 逻辑删除
     * @param id
     * @throws Exception
     */
    void updateState(String id) throws Exception;

    /**
     * 通过主键查询
     * @param id
     * @return
     * @throws Exception
     */
    SysUserGroupEntity getUserGroupById(String id) throws Exception;

    /**
     * 通过用户组编码查询
     * @param userGroupCode
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getUserGroupByCode(String userGroupCode) throws Exception;


    List<SysUserGroupEntity> getUserGroup() throws Exception;

    List<String> getDistributionUserGroup(String userAcctId) throws Exception;


    void deleteByUserId(String userAcctId) throws Exception;

    void saveUserGroupBinding(List<Map<String,Object>> relList) throws Exception;


    List<Map<String,Object>> getAllDepts() throws Exception;

    List<Map<String,Object>> getAllUsers() throws Exception;

    /**
     * 启用账户信息
     * @param id
     * @throws Exception
     */
     void startUserGroup(String id) throws Exception;

    /**
     * 停用账户信息
     * @param id
     * @throws Exception
     */
     void stopUserGroup(String id) throws Exception;

    List<Map<String,String>> getUserGroupByUserId(String userId)throws Exception;

    List<SysUserGroupEntity> findUserGroup(String userGroupName) throws Exception;

}
