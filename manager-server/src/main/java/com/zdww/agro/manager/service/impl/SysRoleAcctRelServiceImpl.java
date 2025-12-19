package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysRoleAcctRelDao;
import com.zdww.agro.manager.model.SysRoleAcctRel;
import com.zdww.agro.manager.service.SysRoleAcctRelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/5/18.
 * @author yj
 */
@Service("sysRoleAcctRelServiceImpl")
public class SysRoleAcctRelServiceImpl implements SysRoleAcctRelService {

    @Autowired
    private SysRoleAcctRelDao sysRoleAcctRelDao;

    @Override
    public void deleteRoleAcctId(String roleId) throws Exception {
        sysRoleAcctRelDao.deleteRoleAcctId(roleId);
    }

    @Override
    public List<SysRoleAcctRel> findByRoleId(String roleId) {
        return sysRoleAcctRelDao.findByRoleId(roleId);
    }

    @Override
    public List<SysRoleAcctRel> findByUserAcctId(String userAcctId) {
        return sysRoleAcctRelDao.findByUserAcctId(userAcctId);
    }

    @Override
    public void insertRoleAcctRel(List<Map<String, String>> roleList) throws Exception {
        sysRoleAcctRelDao.insertRoleAcctRel(roleList);
    }

    @Override
    public void insertMechanismAcctRel(List<Map<String, String>> mechanismList) throws Exception {
        sysRoleAcctRelDao.insertMechanismAcctRel(mechanismList);
    }

    @Override
    public void deleteUserRoleRel(String userAcctId) throws Exception {
        sysRoleAcctRelDao.deleteUserRoleRel(userAcctId);
    }

    @Override
    public void deleteUserMechanismRel(String userAcctId) throws Exception {
        sysRoleAcctRelDao.deleteUserMechanismRel(userAcctId);
    }
}
