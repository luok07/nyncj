package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysRoleAcctRel;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/5/18.
 * @author yj
 */
public interface SysRoleAcctRelService {

    /**
     * 根据roleId删除用户角色表中的信息
     * @param roleId
     * @throws Exception
     */
    public void deleteRoleAcctId(String roleId) throws Exception;

    /**
     * 通过账号id查询用户角色实体
     * @param roleId
     * @return
     */
    public List<SysRoleAcctRel> findByRoleId(String roleId);

    /**
     * 通过账号id查询用户角色实体
     * @param userAcctId
     * @return
     */
    public List<SysRoleAcctRel> findByUserAcctId(String userAcctId);

    /**
     * 批量同步账号时保存用户与角色关系
     * @param roleList
     * @throws Exception
     */
    void insertRoleAcctRel(List<Map<String,String>> roleList) throws Exception;

    /**
     * 批量同步账号时保存用户与机构关系
     * @param mechanismList
     * @throws Exception
     */
    void insertMechanismAcctRel(List<Map<String,String>> mechanismList) throws Exception;

    /**
     * 删除用户角色关系
     * @param userAcctId
     * @throws Exception
     */
    void deleteUserRoleRel(String userAcctId) throws Exception;


    void deleteUserMechanismRel(String userAcctId) throws Exception;
}
