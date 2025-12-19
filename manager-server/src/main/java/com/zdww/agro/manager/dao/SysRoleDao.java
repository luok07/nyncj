package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 角色管理 Dao接口
 *
 * @author lixr
 */
@Mapper
public interface SysRoleDao {

    /**
     * 通过UserId得到对应的role
     *
     * @param userAcctId
     * @return
     */
    public List<String> getRolesByUserId(String userAcctId);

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
    public List<SysRole> roleList(@Param("appName") String appName,@Param("roleName") String roleName,@Param("appCode") String appCode, @Param("roleState") String roleState, @Param("createTime") String createTime, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

    /**
     * 查询role表数据总量
     * @param appCode
     * @param roleState
     * @param createTime
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public Integer roleSize(@Param("appCode") String appCode, @Param("roleState") String roleState, @Param("createTime") String createTime, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

    /**
     * 查询单个角色信息
     *
     * @param roleId
     * @param roleName
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getRoleOne(@Param("roleId") String roleId, @Param("roleName") String roleName) throws Exception;


    /**
     * 角色数量
     *
     * @return
     * @throws Exception
     */
    public Integer roleCount() throws Exception;

    /**
     * 角色数量
     *
     * @return
     * @throws Exception
     */
    public String getRoleCount() throws Exception;


    /**
     * 新增角色信息
     *
     * @param SysRoleEntity
     * @throws Exception
     */
    public void addRole(@Param("SysRoleEntity") SysRole SysRoleEntity) throws Exception;

    /**
     * 编辑角色信息
     *
     * @param SysRoleEntity
     * @throws Exception
     */
    public void editRole(@Param("SysRoleEntity") SysRole SysRoleEntity) throws Exception;

    /**
     * 查询角色是否授权
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    public int findRole(@Param("roleId") String roleId) throws Exception;

    /**
     * 根据roleId查询角色实体
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    public SysRole findByRoleId(@Param("roleId") String roleId) throws Exception;

    /**
     * 删除角色信息
     *
     * @param roleId
     * @throws Exception
     */
    public void deleteRole(@Param("roleId") String roleId) throws Exception;

    /**
     * 查询全部角色信息
     *
     * @return
     * @throws Exception
     */
    public List<SysRole> getRoleList() throws Exception;

    /**
     * 通过用户id获取角色权限List
     *
     * @param userAcctId
     * @return
     */
    public List<String> getModulesByUserAcctId(@Param("userAcctId") String userAcctId);


    /**
     * 根据角色id 删除与角色关联的所有的菜单id
     *
     * @param roleId
     * @throws Exception
     */
    public void deleteMenusByRoleId(@Param("roleId") String roleId) throws Exception;

    /**
     * 根据角色id 删除与角色关联的所有的平台id
     *
     * @param roleId
     * @throws Exception
     */
    public void deletePlatsByRoleId(@Param("roleId") String roleId) throws Exception;

    /**
     * 根据角色id 删除与角色关联的所有的操作id
     * @param roleId
     * @throws Exception
     */
    public void deleteOperatorByRoleId(@Param("roleId") String roleId) throws Exception;
    /**
     * 插入角色菜单信息
     * @param roleMenuId
     * @param menuId
     * @param roleId
     * @return
     * @throws Exception
     */
    public int insertMenusByRoleId(@Param("roleMenuId") String roleMenuId, @Param("menuId") String menuId, @Param("roleId") String roleId) throws Exception;

    /**
     * 插入角色平台信息
     * @param roleAppMenuRelId
     * @param appCode
     * @param roleId
     * @param menuId
     * @return
     * @throws Exception
     */
    public int insertPlatsByRoleId(@Param("roleAppMenuRelId") String roleAppMenuRelId, @Param("appCode") String appCode, @Param("roleId") String roleId, @Param("menuId") String menuId,@Param("createTime") String createTime) throws Exception;

    /**
     * 插入角色操作信息
     * @param roleOperatorId
     * @param operatorId
     * @param roleId
     * @return
     * @throws Exception
     */
    public int insertOperatorByRoleId(@Param("roleOperatorId") String roleOperatorId, @Param("operatorId") String operatorId, @Param("roleId") String roleId)throws Exception;
    /**
     * 获取角色已授权的菜单id和平台id
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getAuthorizationByRoleId(@Param("roleId") String roleId) throws Exception;


    /**
     * 通过用户id获取角色所包含的菜单
     *
     * @param userAcctId
     * @param platformId
     * @return
     */
    public List<String> getMenusByUserAcctId(@Param("userAcctId") String userAcctId, @Param("platformId") String platformId);


    /**
     * 获取权限树中平台信息
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getAppOfTree(@Param("appCode") String appCode) throws Exception;

    /**
     * 获取权限树中菜单信息
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getMenusOfTree(@Param("appCode") String appCode) throws Exception;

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
    public String checkRoleName(@Param("roleId") String roleId, @Param("roleName") String roleName) throws Exception;


    List<String> getRoleCodeByUserId(@Param("userAcctId") String userAcctId) throws Exception;

    /**********************************第三方接口*************************************************/

    /**
     * 查询角色表数据
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getRoleSyncList(@Param("appCode") String appCode,@Param("createDate") String createDate) throws Exception;

    /**
     * 查询角色表数据
     * @return
     * @throws Exception
     */
    public Map<String, Object> getRoleOneSyncList(@Param("appCode") String appCode,@Param("initRoleId") String initRoleId) throws Exception;

    int countAcctRole(@Param("userAcctId") String userAcctId,@Param("roleId") String roleId) throws Exception;

    List<Map<String, Object>> getRoleByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    List<Map<String, Object>> getUserRoleTree(@Param("appCodes") String[] appCodes) throws Exception;

    List<Map<String,Object>> getSyncRoleByUserId(@Param("userAcctId") String userAcctId,@Param("appCode") String appCode) throws Exception;

    Map<String,Object> getRoleByInitRoleIdAndAppCode(@Param("initRoleId") String initRoleId,@Param("appCode") String appCode) throws Exception;

    void syncEditRole(@Param("paraMap") Map<String, Object> paraMap)throws Exception;

    void syncAddRole(@Param("paraMap") Map<String, Object> paraMap)throws Exception;

    List<Map<String,Object>> getAuthorization(@Param("appCode") String appCode,@Param("createDate") String createDate)throws Exception;

    Map<String,Object> getRoleByAppCodeAndRoleName(@Param("appCode") String appCode,@Param("roleName") String roleName)throws Exception;

    String getRoleAreaName(@Param("roleId") String roleId)throws Exception;

    List<String> getAppCodeByRoleId(@Param("roleIds") String[] roleIds)throws Exception;
}
