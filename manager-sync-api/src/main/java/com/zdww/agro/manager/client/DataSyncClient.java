package com.zdww.agro.manager.client;


import com.zdww.agro.manager.dto.*;
import com.zdww.agro.manager.remoteHystrix.DataSyncRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/***
 *
 */

@FeignClient(name = "gateway-system", fallback = DataSyncRemoteHystrix.class)
public interface DataSyncClient {

    /***
     * 新增或更新机构信息
     * @param userList
     * @return
     */
    @PostMapping("/synchronize/addOrUpdateDepartmentBatch")
    Map<String,Object> addOrUpdateDepartmentBatch(@RequestBody List<DepartmentAddDTO> userList);
    /***
     * 同步用户，添加用户信息
     * @param userList
     * @return
     */
    @PostMapping("/synchronize/addOrUpdateUser")
    Map<String,Object> accountAdd(@RequestBody List<ThirdUserAddDTO> userList);

    /***
     * 新增或更新菜单信息
     * @return
     */
    @PostMapping("/synchronize/addOrUpdateMenuBatch")
    Map<String,Object> addOrUpdateMenuBatch(@RequestBody List<SysMenuDTO> userList);

    /***
     * 新增或更新角色信息
     * @return
     */
    @PostMapping("/synchronize/addOrUpdateRoleBatch")
    Map<String,Object> addOrUpdateRoleBatch(@RequestBody List<ThirdRoleAddDTO> userList);

    /***
     * 新增用户组
     * @return
     */
    @PostMapping("/synchronize/addOrUpdateUserGroup")
    Map<String,Object> addOrUpdateUserGroup(@RequestBody List<UserGroup> userList);

    /***
     * 用户绑定管理应用
     * @return
     */
    @PostMapping("/synchronize/bindAppWithUserName")
    Map<String,Object> bindAppWithUserName(@RequestBody List<UserBindAppDTO> userList);

    /***
     * 删除机构信息
     * @return
     */
    @PostMapping("/synchronize/deleteDeptByCode")
    Map<String,Object> deleteDeptByCode(@RequestParam(value = "code") String code );

    /***
     * 删除菜单信息
     * @return
     */
    @PostMapping("/synchronize/deleteMenuByMenuId")
    Map<String,Object> deleteMenuByMenuId(@RequestParam(value = "menuId") String menuId);

    /***
     * 删除角色信息
     * @return
     */
    @PostMapping("/synchronize/deleteRoleByRoleCode")
    Map<String,Object> deleteRoleByRoleCode(@RequestParam(value = "roleCode")  String roleCode);

    /***
     * 删除用户信息
     * @return
     */
    @PostMapping("/synchronize/deleteUserByUserName")
    Map<String,Object> deleteUserByUserName(@RequestParam(value = "userName") String userName);

    /***
     * 根据code删除用户组
     * @return
     */
    @PostMapping("/synchronize/deleteUserGroupByCode/{groupCode}")
    Map<String,Object> deleteUserGroupByCode(@PathVariable(value = "groupCode")  String groupCode);

    /***
     * 根据用户名获取用户可管理的应用列表
     * @return
     */
    @PostMapping("/synchronize/getAppByUserName/{userName}")
    Map<String,Object> getAppByUserName(@PathVariable(value = "userName")  String userName);

    /***
     * 同步用户token
     * 新增或修改接口
     * @param thirdUserTokenAddDTO
     * @return
     */
    @PostMapping("/synchronize/addOrUpdateUserToken")
    Object addOrUpdateUserToken(@RequestBody ThirdUserTokenAddDTO thirdUserTokenAddDTO);

    /***
     * 向网关同步用户token信息
     * 用户登出时，调用用户删除token接口
     * @param userName
     * @return
     */
    @PostMapping("/synchronize/deleteUserToken")
    Map<String,Object>deleteUserToken(@RequestParam(value = "userName") String userName);
}
