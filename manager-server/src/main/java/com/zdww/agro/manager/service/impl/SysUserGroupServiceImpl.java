package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysUserGroupDao;
import com.zdww.agro.manager.model.SysUserGroupEntity;
import com.zdww.agro.manager.service.SysUserGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@Service("sysUserGroupServiceImpl")
public class SysUserGroupServiceImpl implements SysUserGroupService {
    @Autowired
    private SysUserGroupDao userGroupDao;

    @Override
    public List<SysUserGroupEntity> userGroupList(String userGroupName,int pageSize, int start) {
        return userGroupDao.userGroupList(userGroupName,pageSize,start);
    }
    @Override
    public void addUserGroup(SysUserGroupEntity sysUserGroupEntity) throws Exception {
        userGroupDao.addUserGroup(sysUserGroupEntity);
    }

    @Override
    public void editUserGroup(SysUserGroupEntity sysUserGroupEntity) throws Exception {
        userGroupDao.editUserGroup(sysUserGroupEntity);
    }

    @Override
    public void updateState(String id) throws Exception {
        userGroupDao.updateState(id);
    }

    @Override
    public SysUserGroupEntity getUserGroupById(String id) throws Exception {
        return userGroupDao.getUserGroupById(id);
    }

    @Override
    public List<Map<String, Object>> getUserGroupByCode(String userGroupCode) throws Exception {
        return userGroupDao.getUserGroupByCode(userGroupCode);
    }

    @Override
    public List<SysUserGroupEntity> getUserGroup() throws Exception {
        return userGroupDao.getUserGroup();
    }

    @Override
    public List<String> getDistributionUserGroup(String userAcctId) throws Exception {
        return userGroupDao.getDistributionUserGroup(userAcctId);
    }

    @Override
    public void deleteByUserId(String userAcctId) throws Exception {
        userGroupDao.deleteByUserId(userAcctId);
    }

    @Override
    public void saveUserGroupBinding(List<Map<String, Object>> relList) throws Exception {
        userGroupDao.saveUserGroupBinding(relList);
    }

    @Override
    public List<Map<String, Object>> getAllDepts() throws Exception {
        return userGroupDao.getAllDepts();
    }

    @Override
    public List<Map<String, Object>> getAllUsers() throws Exception {
        return userGroupDao.getAllUsers();
    }

    @Override
    public void startUserGroup(String id) throws Exception {
        userGroupDao.startUserGroup(id);
    }

    @Override
    public void stopUserGroup(String id) throws Exception {
        userGroupDao.stopUserGroup(id);
    }
    @Override
    public List<Map<String,String>> getUserGroupByUserId(String userId) throws Exception{
        return userGroupDao.getUserGroupByUserId(userId);
    }

    @Override
    public List<SysUserGroupEntity> findUserGroup(String userGroupName) throws Exception {
        return userGroupDao.findUserGroup(userGroupName);
    }
}
