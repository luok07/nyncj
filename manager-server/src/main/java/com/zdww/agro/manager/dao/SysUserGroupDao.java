package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysUserGroupEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@Mapper
public interface SysUserGroupDao {
    /**
     * 获取user_group表数据
     * @return
     * @throws Exception
     */
     List<SysUserGroupEntity> userGroupList(@Param("userGroupName") String userGroupName,@Param("pageSize") int pageSize, @Param("start") int start);

    /**
     * 新增用户组信息
     *
     * @param sysUserGroupEntity
     * @throws Exception
     */
     void addUserGroup(@Param("sysUserGroupEntity") SysUserGroupEntity sysUserGroupEntity) throws Exception;
    /**
     * 编辑用户组信息
     *
     * @param sysUserGroupEntity
     * @throws Exception
     */
     void editUserGroup(@Param("sysUserGroupEntity") SysUserGroupEntity sysUserGroupEntity) throws Exception;
    /**
     * 启用账户信息
     * @param id
     * @throws Exception
     */
     void startUserGroup(@Param("id") String id) throws Exception;

    /**
     * 停用账户信息
     * @param id
     * @throws Exception
     */
     void stopUserGroup(@Param("id") String id) throws Exception;

    /**
     * 逻辑删除
     * @param id
     * @throws Exception
     */
    void updateState(@Param("id") String id) throws Exception;

    /**
     * 通过主键查询
     * @param id
     * @return
     * @throws Exception
     */
    SysUserGroupEntity getUserGroupById(@Param("id") String id) throws Exception;

    /**
     * 通过用户组编码查询
     * @param userGroupCode
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getUserGroupByCode(@Param("userGroupCode") String userGroupCode) throws Exception;


    List<SysUserGroupEntity> getUserGroup() throws Exception;

    List<String> getDistributionUserGroup(@Param("userAcctId") String userAcctId) throws Exception;

    void deleteByUserId(@Param("userAcctId") String userAcctId) throws Exception;

    void saveUserGroupBinding(@Param("relList") List<Map<String, Object>> relList) throws Exception;

    List<Map<String,Object>> getAllDepts() throws Exception;

    List<Map<String,Object>> getAllUsers() throws Exception;

    List<Map<String,String>>getUserGroupByUserId(@Param("userId") String userId)throws Exception;

    List<SysUserGroupEntity> findUserGroup(@Param("userGroupName") String userGroupName) throws Exception;
}
