package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysRole;

import java.util.List;
import java.util.Map;

/**
 * 角色管理 service接口
 *
 * @author lixr
 */
public interface SysRoleService {

    /**
     * 分页查询role表数据
     * @param appName
     * @param appCode
     * @param roleState
     * @param createTime
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<SysRole> roleList(String appName,String roleName,String appCode, String roleState, String createTime, int pageSize, int start) throws Exception;

    /**
     * 获取role表数据总量
     *
     * @param appCode
     * @param roleState
     * @param createTime
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public Integer roleSize(String appCode, String roleState, String createTime, int pageSize, int start) throws Exception;

    /**
     * 查询单个角色信息
     *
     * @param roleId
     * @param roleName
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getRoleOne(String roleId, String roleName) throws Exception;


    /**
     * 角色数量
     *
     * @throws Exception
     */
    public Integer roleCount() throws Exception;

    /**
     * 角色数量
     *
     * @throws Exception
     */
    public String getRoleCount() throws Exception;

    /**
     * 新增操作信息
     *
     * @param SysRoleEntity
     * @throws Exception
     */
    public void addRole(SysRole SysRoleEntity) throws Exception;

    /**
     * 编辑角色信息
     *
     * @param SysRoleEntity
     * @throws Exception
     */
    public void editRole(SysRole SysRoleEntity) throws Exception;


    /**
     * 查询角色是否授权应用
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    public int findRole(String roleId) throws Exception;

    /**
     * 根据roleId查询角色实体
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    public SysRole findByRoleId(String roleId) throws Exception;

    /**
     * 删除角色信息
     *
     * @param roleId
     * @throws Exception
     */
    public void deleteRole(String roleId) throws Exception;

    /**
     * 查询全部角色信息
     *
     * @return
     * @throws Exception
     */
    public List<SysRole> getRoleList() throws Exception;

    /**
     * 根据角色id 删除与角色关联的所有的菜单id
     *
     * @param roleId
     * @throws Exception
     */
    public void deleteMenusByRoleId(String roleId) throws Exception;

    /**
     * 根据角色id 删除与角色关联的所有的平台id
     *
     * @param roleId
     * @throws Exception
     */
    public void deletePlatsByRoleId(String roleId) throws Exception;

    /**
     * 根据角色id 删除与角色关联的所有的操作id
     * @param roleId
     * @throws Exception
     */
    public void deleteOperatorByRoleId(String roleId) throws Exception;
    /**
     * 插入角色菜单信息
     * @param roleMenuId
     * @param menuId
     * @param roleId
     * @return
     * @throws Exception
     */
    public int insertMenusByRoleId(String roleMenuId, String menuId, String roleId) throws Exception;

    /**
     * 插入角色平台信息
     * @param roleAppMenuRelId
     * @param appCode
     * @param roleId
     * @param menuId
     * @return
     * @throws Exception
     */
    public int insertPlatsByRoleId(String roleAppMenuRelId, String appCode, String roleId,String menuId,String createTime) throws Exception;

    /**
     * 插入角色操作信息
     * @param roleOperatorId
     * @param operatorId
     * @param roleId
     * @return
     * @throws Exception
     */
    public int insertOperatorByRoleId( String roleOperatorId, String operatorId,String roleId)throws Exception;

    /**
     * 插入角色平台信息
     * @param roleId
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getAuthorizationByRoleId(String roleId) throws Exception;

    /**
     * 获取权限树中平台信息
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getAppOfTree(String appCode) throws Exception;

    /**
     * 获取权限树中菜单信息
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getMenusOfTree(String appCode) throws Exception;

    /**
     * 获取权限树中操作信息
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getOperatorOfTree() throws Exception;

    /**
     * 重复名称验证
     * @param roleId
     * @param roleName
     * @return
     * @throws Exception
     */
    public String checkRoleName(String roleId, String roleName) throws Exception;

    public List<String> getRolesByUserId(String userAcctId)throws Exception;

    /****************************************第三方接口*************************************/
    /**
     * 查询角色表数据
     * @param appCode
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getRoleSyncList(String appCode,String createDate) throws Exception;

    /**
     * 查询单个角色数据
     * @param appCode
     * @param initRoleId
     * @return
     * @throws Exception
     */
    public Map<String,Object> getRoleOneSyncList(String appCode,String initRoleId) throws Exception;


    int countAcctRole(String userAcctId,String roleId)throws Exception;

    List<Map<String,Object>> getRoleByUserId(String userAcctId) throws Exception;

    List<Map<String,Object>> getUserRoleTree(String[] appCodes) throws Exception;

    List<String> getRoleCodeByUserId(String userAcctId) throws Exception;

    List<Map<String,Object>> getSyncRoleByUserId(String userAcctId,String appCode)throws Exception;


    Map<String,Object> getRoleByInitRoleIdAndAppCode(String initRoleId,String appCode)throws Exception;

    void syncEditRole(Map<String, Object> paraMap)throws Exception;

    void syncAddRole(Map<String, Object> paraMap)throws Exception;

    List<Map<String,Object>> getAuthorization(String appCode,String createDate)throws Exception;

    Map<String,Object> getRoleByAppCodeAndRoleName(String appCode,String roleName)throws Exception;

    String getRoleAreaName(String roleId)throws Exception;

    List<String> getAppCodeByRoleId(String[] roleIds)throws Exception;
}
