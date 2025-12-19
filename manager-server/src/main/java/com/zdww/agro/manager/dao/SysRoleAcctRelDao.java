package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysRoleAcctRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 用户角色实体Dao接口
 *
 * @author lixr
 */
@Mapper
public interface SysRoleAcctRelDao {

    /**
     * 通过账号id查询用户角色实体
     * @param userAcctId
     * @return
     */
    public List<SysRoleAcctRel> findByUserAcctId(@Param("userAcctId") String userAcctId);

    /**
     * 通过roleId查询用户角色实体
     * @param roleId
     * @return
     */
    public List<SysRoleAcctRel> findByRoleId(@Param("roleId") String roleId);

    /**
     * 根据主键删除用户角色表中的信息
     * @param roleAcctId
     */
    public void deleteRoleAcct(@Param("roleAcctId") String roleAcctId);

    /**
     * 根据roleId删除用户角色表中的信息
     * @param roleId
     */
    public void deleteRoleAcctId(@Param("roleId") String roleId);

    /**
     * 保存用户角色信息
     * @param userAcctId
     * @param roleId
     */
    public void saveUserRole(@Param("roleAcctId") String roleAcctId,@Param("userAcctId") String userAcctId, @Param("roleId") String roleId);


    void saveUserMechanism(@Param("acctMechanismId") String acctMechanismId,@Param("userAcctId") String userAcctId, @Param("mechanismId") String mechanismId) throws Exception;

    /**
     * 批量同步账号时保存用户与角色关系
     * @param roleList
     * @throws Exception
     */
    void insertRoleAcctRel(@Param("roleList") List<Map<String, String>> roleList) throws Exception;

    /**
     * 批量同步账号时保存用户与机构关系
     * @param mechanismList
     * @throws Exception
     */
    void insertMechanismAcctRel(@Param("mechanismList") List<Map<String, String>> mechanismList) throws Exception;

    /**
     * 删除用户角色关系
     * @param userAcctId
     * @throws Exception
     */
    void deleteUserRoleRel(@Param("userAcctId")String userAcctId) throws Exception;


    void deleteUserMechanismRel(@Param("userAcctId")String userAcctId) throws Exception;
}
