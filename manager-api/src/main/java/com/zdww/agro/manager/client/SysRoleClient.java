package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysRoleRemoteHystrix;
import com.zdww.agro.manager.dto.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author swh
 * @date 2021/6/29 15:39
 * 角色组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysRoleRemoteHystrix.class)
public interface SysRoleClient {

    /**
     * 分页获取角色列表
     * @param applicationName 应用名称
     * @param roleState 角色状态
     * @param createTime 创建时间
     * @param pageSize 分页大小
     * @param page 页数
     * @return 返回分页List
     */
    @GetMapping(value = "/role/roleList")
    PageResult rolesList(@RequestParam(value = "applicationName") String applicationName, @RequestParam(value = "roleState") String roleState, @RequestParam(value = "createTime") String createTime,@RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page);

    /**
     * 新增角色
     * @param sysRole 角色实体
     * @return 返回角色实体
     */
    @PostMapping(value = "/role/addRole")
    SysRole addRole(@RequestBody SysRole sysRole);

    /**
     * 编辑更新角色
     * @param sysRole 新的角色实体
     * @param roleId 旧的角色主键
     * @return 返回角色实体
     */
    @PostMapping(value = "/role/roleEdit{roleId}")
    SysRole roleEdit(@RequestBody SysRole sysRole, @PathVariable(value = "roleId") String roleId);

    /**
     * 角色删除校验
     * @param groupId 角色主键List
     * @return 返回是否重复信息Map<String,Object>
     */
    @PostMapping(value = "/role/roleDeleteCheck")
    Map<String,Object> roleDeleteCheck(@RequestBody List<String> groupId);

    /**
     * 删除角色信息
     * @param groupId 角色主键List
     * @return 返回是否删除Map<String,Object>
     */
    @PostMapping(value = "/role/roleDelete")
    Map<String,Object> roleDelete(@RequestBody List<String> groupId);

    /**
     * 验证角色名是否重复
     * @param roleId 角色主键
     * @param roleName 角色名称
     * @return 返回验证信息String
     */
    @GetMapping("/role/checkRoleName")
    String checkRoleName(@RequestParam(value = "roleId") String roleId,@RequestParam(value = "roleName") String roleName);

    /**
     * 获取授权树的数据
     * @return 返回包含平台、菜单、操作信息的List<Map<String, Object>>
     */
    @GetMapping(value = "/role/getTree")
    List<Map<String, Object>> getTree();

    /**
     * 给角色授权
     * @param param json串，包含角色主键、平台主键、菜单主键、操作主键
     * @return 返回授权是否成功Map<String, Object>
     */
    @PostMapping(value = "/role/authorizationByRoleId")
    Map<String, Object> authorizationByRoleId(@RequestBody String param);

    /**
     * 获取角色已授权的菜单主键和平台主键
     * @param roleId 角色主键
     * @return 返回菜单主键和平台主键List<Map<String, Object>>
     */
    @GetMapping(value = "/role/getAuthorizationByRoleId")
    List<Map<String, Object>> getAuthorizationByRoleId(@RequestParam(value = "roleId") String roleId);

    /**
     * 根据用户主键获取用户角色
     * @param userId 用户主键
     * @return 返回角色主键集合List<String>
     */
    @GetMapping("/role/getUserRole")
    List<String> getUserRole(@RequestParam(value = "userId")String userId);

    @GetMapping("/role/getUserRoles")
    public List<String> getUserRoles(@RequestParam(value = "userId")String userId);

    @GetMapping("/tech/getAppRole")
    List<Map<String, Object>> getRoleByApp(@RequestParam(value = "appCode") String appCode);

    /**
     * 通过用户id获取所有用户角色
     * @param userAcctId
     * @return
     */
    @GetMapping("/role/getRoleByUserId")
    List<Map<String, Object>> getRoleByUserId(@RequestParam("userAcctId")String userAcctId);

}
