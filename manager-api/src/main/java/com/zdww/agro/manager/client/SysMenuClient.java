package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysMenuRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/29 15:09
 * 菜单组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysMenuRemoteHystrix.class)
public interface SysMenuClient {
    /**
     *登陆时获取该用户的菜单权限
     * @param loginName 登录名称
     * @param platformId 平台id
     * @param menuId 菜单id
     * @return 返回菜单表数据List
     */
    @GetMapping("/menu/{loginName}")
    List<SysMenu> getmenuList(@PathVariable String loginName, @RequestParam String platformId, String menuId);

    /**
     *获取菜单表数据
     * @param applicationName 平台ID
     * @param menuName 菜单名称
     * @param pageSize 页面大小
     * @param page 页码
     * @return 获取menu表PageResult
     */
    @GetMapping(value = "/menu/getMenuList")
    PageResult menuList(@RequestParam(value = "applicationName") String applicationName, @RequestParam(value = "menuName") String menuName, @RequestParam(value = "menuState") String menuState,@RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page);

    /**
     *获取菜单表数据
     * @param menuId 菜单ID
     * @param menuName 菜单名称
     * @return 获取menu表PageResult
     */
    @GetMapping(value = "/menu/getMenuList")
    public List<Map<String, Object>> getMenuOne(@RequestParam(value = "menuName") String menuName,@RequestParam(value = "menuId") String menuId);

    /**
     *新增菜单信息
     * @param SysMenuEntity 系统菜单
     * @return 返回菜单信息SysMenu
     */
    @PostMapping(value = "/menu/insertMenu")
    SysMenu menuAdd(@RequestBody SysMenu SysMenuEntity);

    /**
     *编辑菜单信息
     * @param SysMenuEntity 系统菜单实体
     * @return 返回更改菜单信息SysMenu
     */
    @PostMapping("/menu/updateMenu")
    SysMenu menuEdit(@RequestBody SysMenu SysMenuEntity);

    /**
     *通过platformId查询menuTree
     * @param platformId 平台id
     * @param menuId 菜单id
     * @return 返回查询menutree List
     */
    @GetMapping("/menu/getMenuTree")
    List<Map<String, Object>> getMenuTree(@RequestParam(value = "platformId") String platformId, @RequestParam(value = "menuId", required = false) String menuId);

    /**
     *删除菜单信息
     * @param menuId 菜单id
     * @param menuName 菜单名称
     * @return 返回删除信息String
     */
    @PostMapping(value = "/menu/deleteMenu", produces = "text/plain;charset=UTF-8")
    String menuDelete(@RequestParam(value = "menuId") String menuId,@RequestParam(value = "menuName") String menuName);

    /**
     *获取二级菜单
     * @return 返回二级菜单List
     */
    @GetMapping("/menu/submenus")
    List<SysMenu> submenus();

    /**
     *通过平台Id 获取菜单列表
     * @param applicationId 应用id
     * @return 返回菜单列表List
     */
    @GetMapping("/menu/getMenusByPlatForm")
    List<SysMenu> getMenusByPlatForm(@RequestParam(value = "applicationId") String applicationId);

    /**
     *通过父级菜单Id 获取菜单列表
     * @param parentMenuId 父级菜单id
     * @return 通过父级菜单id获取子菜单List
     */
    @GetMapping("/menu/getChildrenMenus")
    List<SysMenu> getChildrenMenus(@RequestParam(value = "parentMenuId") String parentMenuId);

    /**
     *查询菜单是否重复
     * @param menuId 菜单id
     * @param application_name 平台id
     * @param parentMenuId 父级平台id
     * @param menuName 菜单名称
     * @return  返回菜单是否重复信息String
     */
    @GetMapping(value = "/menu/menuNameRepeatCheck", produces = "text/plain;charset=utf-8")
    String menuNameRepeatCheck(@RequestParam(value = "menuId") String menuId, @RequestParam(value = "application_name") String application_name, @RequestParam(value = "parentMenuId") String parentMenuId, @RequestParam(value = "menuName") String menuName);

    /**
     *通过parentMenuId查询menus列表
     * @param parentMenuId 父级平台id
     * @param platformId 平台id
     * @return 获取menus列表List
     */
    @GetMapping("/menu/parentMenuId")
    List<SysMenu> parentMenuId(@RequestParam(value = "parentMenuId") String parentMenuId, @RequestParam(value = "platformId") String platformId);

    /**
     *通过平台Id 获取菜单列表
     * @param param 平台信息
     * @return 返回菜单列表List
     */
    @PostMapping("/menu/getMenusByPlatFormId")
    List<SysMenu> getMenusByPlatFormId(@RequestBody Map<String, Object> param);
    }
