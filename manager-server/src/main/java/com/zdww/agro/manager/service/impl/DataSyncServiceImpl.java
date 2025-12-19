package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.client.DataSyncClient;
import com.zdww.agro.manager.dao.SysAccountDao;
import com.zdww.agro.manager.dao.SysMechanismDao;
import com.zdww.agro.manager.dao.SysRoleDao;
import com.zdww.agro.manager.dao.SysUserGroupDao;
import com.zdww.agro.manager.dto.*;
import com.zdww.agro.manager.model.*;
import com.zdww.agro.manager.model.SysAccount;

import com.zdww.agro.manager.service.DataSyncService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service(value ="dataSyncService")
public class DataSyncServiceImpl implements DataSyncService {

    Logger logger = LoggerFactory.getLogger(DataSyncServiceImpl.class);
    @Autowired
    private DataSyncClient dataSyncClient;
    @Autowired
    private SysRoleDao sysRoleDao;
    @Autowired
    private SysMechanismDao sysMechanismDao;
    @Autowired
    private SysAccountDao sysAccountDao;
    @Autowired
    private SysUserGroupDao userGroupDao;


    @Override
    @Async
    public Map<String, Object> accountSync(Map<String,Object> paraMap) {
        Map<String,Object> retMap = null;
        List<String> roleCodeList = new ArrayList<>();
        List<String> deptCodeList = new ArrayList<>();
        List<String> userGroupCodeList = new ArrayList<>();
        SysAccount sysAccount = (SysAccount)paraMap.get("sysAccount");
        List<String> roleList = (List<String>)paraMap.get("roleList");
        List<String> mechanismList = (List<String>)paraMap.get("mechanismList");
        String userAcctId = (String)paraMap.get("userAcctId");
        boolean distributeUserGroup = (boolean)paraMap.get("distributeUserGroup");
        try{
            //如果是分配用户组
            if(distributeUserGroup){
                roleCodeList = sysRoleDao.getRoleCodeByUserId(userAcctId);
                deptCodeList = sysMechanismDao.getMechanismCodeByUserId(userAcctId);
                userGroupCodeList = userGroupDao.getDistributionUserGroup(userAcctId);
            }else{
                for(String roleId : roleList){
                    SysRole sysRole = sysRoleDao.findByRoleId(roleId);
                    roleCodeList.add(sysRole.getRoleCode());
                }
                for(String mechanismId : mechanismList){
                    SysMechanismEntity sysMechanismEntity = sysMechanismDao.getMechanismById(mechanismId);
                    deptCodeList.add(sysMechanismEntity.getMechanismCode());
                }
            }

            ThirdUserAddDTO thirdUserAddDTO = new ThirdUserAddDTO();
            thirdUserAddDTO.setUserId(userAcctId);
            thirdUserAddDTO.setDeptCodeList(deptCodeList);
            thirdUserAddDTO.setNickName(sysAccount.getUserName());
            thirdUserAddDTO.setRoleCodeList(roleCodeList);
            thirdUserAddDTO.setUserGroupCodeList(userGroupCodeList);
            thirdUserAddDTO.setUserName(sysAccount.getLoginAccount());
            thirdUserAddDTO.setUserPassword(sysAccount.getLoginPassword());
            thirdUserAddDTO.setSysRole(sysAccount.getUserType());
            List<ThirdUserAddDTO> userList = new ArrayList<>();
            userList.add(thirdUserAddDTO);
            //打印线程名称分辨是否为多线程操作
            retMap = dataSyncClient.accountAdd(userList);
        }catch (Exception e){
            logger.error("账号同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addOrUpdateRoleBatch(Map<String,Object> paraMap) {
        List<ThirdRoleAddDTO> roleList = new ArrayList<>();
        ThirdRoleAddDTO thirdRoleAddDTO = new ThirdRoleAddDTO();
        SysRole sysRole = (SysRole) paraMap.get("SysRoleEntity");
        thirdRoleAddDTO.setRoleCode(sysRole.getRoleCode());
        thirdRoleAddDTO.setRoleName(sysRole.getRoleName());
        thirdRoleAddDTO.setRoleDesc(sysRole.getRoleDescription());
        roleList.add(thirdRoleAddDTO);
        //打印线程名称分辨是否为多线程操作
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.addOrUpdateRoleBatch(roleList);
        }catch (Exception e){
            logger.error("角色同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addOrUpdateDepartmentBatch(Map<String,Object> paraMap) {
        SysMechanismEntity mechanismEntity = (SysMechanismEntity)paraMap.get("mechanismEntity");
        DepartmentAddDTO departmentAddDTO = new DepartmentAddDTO();
        departmentAddDTO.setCode(mechanismEntity.getMechanismCode());
        departmentAddDTO.setName(mechanismEntity.getMechanismName());
        departmentAddDTO.setParentCode(mechanismEntity.getParentMechanismCode());
        List<DepartmentAddDTO> deptList = new ArrayList<>();
        deptList.add(departmentAddDTO);
        //打印线程名称分辨是否为多线程操作
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.addOrUpdateDepartmentBatch(deptList);
        }catch (Exception e){
            logger.error("机构同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addOrUpdateMenuBatch(Map<String,Object> paraMap) {
        SysMenu sysMenu = (SysMenu) paraMap.get("SysMenuEntity");
        SysMenuDTO sysMenuDTO = new SysMenuDTO();
        sysMenuDTO.setIcon(sysMenu.getMenuIcon());
        sysMenuDTO.setMenuId(sysMenu.getMenuId());
        sysMenuDTO.setName(sysMenu.getMenuName());
        sysMenuDTO.setParentId(sysMenu.getParentMenuId());
        sysMenuDTO.setUrl(sysMenu.getMenuUrl());
        List<SysMenuDTO> menuList = new ArrayList<>();
        menuList.add(sysMenuDTO);
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.addOrUpdateMenuBatch(menuList);
        }catch (Exception e){
            logger.error("菜单同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addOrUpdateUserGroup(Map<String,Object> paraMap) {
        List<UserGroup> userGroupList = new ArrayList<>();
        SysUserGroupEntity sysUserGroupEntity = (SysUserGroupEntity)paraMap.get("sysUserGroupEntity");
        UserGroup userGroup = new UserGroup();
        userGroup.setCreateTime(sysUserGroupEntity.getCreateTime());
        userGroup.setUpdateTime(sysUserGroupEntity.getUpdateTime());
        userGroup.setDelFlag(sysUserGroupEntity.getDelFlag());
        userGroup.setId(sysUserGroupEntity.getId());
        userGroup.setUserGroupCode(sysUserGroupEntity.getUserGroupCode());
        userGroup.setUserGroupName(sysUserGroupEntity.getUserGroupName());
        userGroupList.add(userGroup);
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.addOrUpdateUserGroup(userGroupList);
        }catch (Exception e){
            logger.error("用户组同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> bindAppWithUserName(Map<String,Object> paraMap) {
        List<String> codeList = (List<String>)paraMap.get("codeList");
        String userAcctId = paraMap.get("userAcctId").toString();
        Map<String,Object> retMap = null;
        try{
            SysAccount sysAccount = sysAccountDao.findByUserAcctId(userAcctId);
            UserBindAppDTO userBindAppDTO = new UserBindAppDTO();
            userBindAppDTO.setAppCode(codeList);
            userBindAppDTO.setUserName(sysAccount.getLoginAccount());
            List<UserBindAppDTO> userBindAppList = new ArrayList<>();
            userBindAppList.add(userBindAppDTO);
            retMap = dataSyncClient.bindAppWithUserName(userBindAppList);
        }catch (Exception e){
            logger.error("用户绑定应用同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> deleteDeptByCode(String code) {
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.deleteDeptByCode(code);
        }catch (Exception e){
            logger.error("机构删除异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> deleteMenuByMenuId(String menuId) {
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.deleteMenuByMenuId(menuId);
        }catch (Exception e){
            logger.error("菜单删除异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> deleteRoleByRoleCode(String roleCode) {
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.deleteRoleByRoleCode(roleCode);
        }catch (Exception e){
            logger.error("角色删除异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> deleteUserByUserName(String userName) {
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.deleteUserByUserName(userName);
        }catch (Exception e){
            logger.error("用户删除异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> deleteUserGroupByCode(String groupCode) {
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.deleteUserGroupByCode(groupCode);
        }catch (Exception e){
            logger.error("用户组删除异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addOrUpdateUserToken(ThirdUserTokenAddDTO thirdUserTokenAddDTO) {
        Map<String,Object> retMap = new HashMap<>();
        try{
            Object object = dataSyncClient.addOrUpdateUserToken(thirdUserTokenAddDTO);
            retMap.put("result","success");
            retMap.put("msg",String.valueOf(object));
        }catch (Exception e){
            logger.error("同步或更新用户token异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> deleteUserToken(String userName) {
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.deleteUserToken(userName);
        }catch (Exception e){
            logger.error("删除用户token异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addDepartmentBatch(List<DepartmentAddDTO> deptList) {
        //打印线程名称分辨是否为多线程操作
        Map<String,Object> retMap = null;
        try{
            retMap = dataSyncClient.addOrUpdateDepartmentBatch(deptList);
        }catch (Exception e){
            logger.error("机构批量同步异常：" + e.getMessage());
        }
        return retMap;
    }

    @Override
    @Async
    public Map<String, Object> addUserBatch(List<ThirdUserAddDTO> userList) {
        Map<String, Object> retMap = null;
        try{
            //打印线程名称分辨是否为多线程操作
            retMap = dataSyncClient.accountAdd(userList);
        }catch (Exception e){
            logger.error("账号批量同步异常：" + e.getMessage());
        }
        return retMap;
    }
}
