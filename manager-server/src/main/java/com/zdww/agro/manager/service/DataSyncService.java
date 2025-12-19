package com.zdww.agro.manager.service;

import com.zdww.agro.manager.dto.*;

import java.util.List;
import java.util.Map;

public interface DataSyncService {

    /**
     * 新增或修改用户数据
     * @param paraMap
     * @return
     */
    Map<String,Object> accountSync(Map<String,Object> paraMap);

    /**
     * 新增或修改角色数据
     * @param paraMap
     * @return
     */
    Map<String,Object> addOrUpdateRoleBatch(Map<String,Object> paraMap);

    /**
     * 新增或修改机构数据
     * @param paraMap
     * @return
     */
    Map<String,Object> addOrUpdateDepartmentBatch(Map<String,Object> paraMap);

    /**
     * 新增或修改菜单数据
     * @param paraMap
     * @return
     */
    Map<String,Object> addOrUpdateMenuBatch(Map<String,Object> paraMap);

    /**
     * 新增或修改用户组数据
     * @param paraMap
     * @return
     */
    Map<String,Object> addOrUpdateUserGroup(Map<String,Object> paraMap);

    /**
     * 用户绑定管理应用
     * @param paraMap
     * @return
     */
    Map<String,Object> bindAppWithUserName(Map<String,Object> paraMap);

    /**
     * 删除机构
     * @param code
     * @return
     */
    Map<String,Object> deleteDeptByCode(String code);

    /**
     * 删除菜单
     * @param menuId
     * @return
     */
    Map<String,Object> deleteMenuByMenuId(String menuId);

    /**
     * 删除角色
     * @param roleCode
     * @return
     */
    Map<String,Object> deleteRoleByRoleCode(String roleCode);

    /**
     * 删除用户
     * @param userName
     * @return
     */
    Map<String,Object> deleteUserByUserName(String userName);

    /**
     * 删除用户组
     * @param groupCode
     * @return
     */
    Map<String,Object> deleteUserGroupByCode(String groupCode);

    /***
     * 调用网关服务，同步用户token信息
     * @param thirdUserTokenAddDTO
     * @return
     */
    Map<String,Object>addOrUpdateUserToken(ThirdUserTokenAddDTO thirdUserTokenAddDTO);

    /***
     * 调用网关，删除用户token
     * 用户退出时调用
     * @param userName
     * @return
     */
    Map<String,Object>deleteUserToken(String userName);

    /**
     * 批量同步机构数据
     * @param deptList
     * @return
     */
    Map<String,Object> addDepartmentBatch(List<DepartmentAddDTO> deptList);

    /**
     * 批量同步用户数据
     * @param userList
     * @return
     */
    Map<String,Object> addUserBatch(List<ThirdUserAddDTO> userList);


}
