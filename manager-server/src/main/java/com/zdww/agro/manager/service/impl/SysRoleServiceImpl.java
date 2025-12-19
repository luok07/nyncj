package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysRoleDao;
import com.zdww.agro.manager.model.SysRole;
import com.zdww.agro.manager.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author yj
 */
@Service("sysRoleServiceImpl")
public class SysRoleServiceImpl implements SysRoleService {

    @Autowired
    private SysRoleDao sysRoleDao;

    @Override
    public List<SysRole> roleList(String appName,String roleName,String appCode, String roleState, String createTime, int pageSize, int start) throws Exception {
        return sysRoleDao.roleList(appName,roleName,appCode, roleState ,createTime, pageSize, start);
    }

    @Override
    public Integer roleSize(String appCode, String roleState, String createTime, int pageSize, int start) throws Exception {
        return sysRoleDao.roleSize(appCode, roleState ,createTime, pageSize, start);
    }

    @Override
    public List<Map<String,Object>> getRoleOne(String roleId, String roleName) throws Exception {
        return sysRoleDao.getRoleOne(roleId, roleName);
    }

    @Override
    public Integer roleCount() throws Exception {
        return sysRoleDao.roleCount();
    }

    @Override
    public String getRoleCount() throws Exception {
        return sysRoleDao.getRoleCount();
    }


    @Override
    public void addRole(SysRole SysRoleEntity) throws Exception {
        sysRoleDao.addRole(SysRoleEntity);
    }

    @Override
    public void editRole(SysRole SysRoleEntity) throws Exception {
        sysRoleDao.editRole(SysRoleEntity);
    }

    @Override
    public int findRole(String roleId) throws Exception {
        return sysRoleDao.findRole(roleId);
    }

    @Override
    public SysRole findByRoleId(String roleId) throws Exception {
        return sysRoleDao.findByRoleId(roleId);
    }

    @Override
    public void deleteRole(String roleId) throws Exception {
        sysRoleDao.deleteRole(roleId);
    }

    @Override
    public List<SysRole> getRoleList() throws Exception {
        return sysRoleDao.getRoleList();
    }

    @Override
    public void deleteMenusByRoleId(String roleId) throws Exception {
        sysRoleDao.deleteMenusByRoleId(roleId);
    }

    @Override
    public void deletePlatsByRoleId(String roleId) throws Exception {
        sysRoleDao.deletePlatsByRoleId(roleId);
    }

    @Override
    public void deleteOperatorByRoleId(String roleId) throws Exception {
        sysRoleDao.deleteOperatorByRoleId(roleId);
    }

    @Override
    public int insertMenusByRoleId(String roleMenuId, String menuId, String roleId) throws Exception {
        return sysRoleDao.insertMenusByRoleId(roleMenuId, menuId, roleId);
    }

    @Override
    public int insertPlatsByRoleId(String roleAppMenuRelId, String appCode, String roleId,String menuId,String createTime) throws Exception {
        return sysRoleDao.insertPlatsByRoleId(roleAppMenuRelId, appCode, roleId,menuId,createTime);
    }

    @Override
    public int insertOperatorByRoleId(String roleOperatorId, String operatorId, String roleId) throws Exception {
        return sysRoleDao.insertOperatorByRoleId(roleOperatorId,operatorId,roleId);
    }

    @Override
    public List<Map<String, Object>> getAuthorizationByRoleId(String roleId) throws Exception {
        return sysRoleDao.getAuthorizationByRoleId(roleId);
    }

    @Override
    public List<Map<String, Object>> getAppOfTree(String appCode) throws Exception {
        return sysRoleDao.getAppOfTree(appCode);
    }

    @Override
    public List<Map<String, Object>> getMenusOfTree(String appCode) throws Exception {
        return sysRoleDao.getMenusOfTree(appCode);
    }

    @Override
    public List<Map<String, Object>> getOperatorOfTree() throws Exception {
        return sysRoleDao.getOperatorOfTree();
    }

    @Override
    public String checkRoleName(String roleId, String roleName) throws Exception {
        return sysRoleDao.checkRoleName(roleId,roleName);
    }
    @Override
    public List<String> getRolesByUserId(String userAcctId)throws Exception{
        return sysRoleDao.getRolesByUserId(userAcctId);
    }

    /************************************第三方接口***************************************/
    @Override
    public List<Map<String,Object>> getRoleSyncList(String appCode,String createDate)throws Exception{
        return sysRoleDao.getRoleSyncList(appCode,createDate);
    }

    @Override
    public Map<String,Object> getRoleOneSyncList(String appCode,String initRoleId)throws Exception{
        return sysRoleDao.getRoleOneSyncList(appCode,initRoleId);
    }

    @Override
    public int countAcctRole(String userAcctId, String roleId) throws Exception {
        return sysRoleDao.countAcctRole(userAcctId,roleId);
    }

    @Override
    public List<Map<String, Object>> getRoleByUserId(String userAcctId) throws Exception {
        return sysRoleDao.getRoleByUserId(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getUserRoleTree(String[] appCodes) throws Exception {
        return sysRoleDao.getUserRoleTree(appCodes);
    }

    @Override
    public List<String> getRoleCodeByUserId(String userAcctId) throws Exception {
        return sysRoleDao.getRoleCodeByUserId(userAcctId);
    }

    @Override
    public List<Map<String,Object>> getSyncRoleByUserId(String userAcctId,String appCode) throws Exception {
        return sysRoleDao.getSyncRoleByUserId(userAcctId,appCode);
    }

    @Override
    public Map<String, Object> getRoleByInitRoleIdAndAppCode(String initRoleId, String appCode) throws Exception {
        return sysRoleDao.getRoleByInitRoleIdAndAppCode(initRoleId,appCode);
    }

    @Override
    public void syncEditRole(Map<String, Object> paraMap) throws Exception {
        sysRoleDao.syncEditRole(paraMap);
    }

    @Override
    public void syncAddRole(Map<String, Object> paraMap) throws Exception {
        sysRoleDao.syncAddRole(paraMap);
    }

    @Override
    public List<Map<String, Object>> getAuthorization(String appCode,String createDate) throws Exception {
        return sysRoleDao.getAuthorization(appCode,createDate);
    }

    @Override
    public Map<String, Object> getRoleByAppCodeAndRoleName(String appCode, String roleName) throws Exception {
        return sysRoleDao.getRoleByAppCodeAndRoleName(appCode,roleName);
    }

    @Override
    public String getRoleAreaName(String roleId) throws Exception {
        return sysRoleDao.getRoleAreaName(roleId);
    }

    @Override
    public List<String> getAppCodeByRoleId(String[] roleIds) throws Exception {
        return sysRoleDao.getAppCodeByRoleId(roleIds);
    }
}
