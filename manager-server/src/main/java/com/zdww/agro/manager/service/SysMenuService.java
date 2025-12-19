package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysMenu;

import java.util.List;
import java.util.Map;

/**
 * 菜单service接口
 *
 * @author lixr
 */
public interface SysMenuService {


    /**
     * 得到菜单List
     *
     * @param userAcctId
     * @param platformId
     * @return
     */
    List<SysMenu> menuListByAcctId(String userAcctId, String platformId,String menuId);

    /**
     * 获取应用列表数据
     *
     * @param appCode
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> appList(String appCode,int pageSize, int start) throws Exception;


    /**
     * 获取menu表数据
     *
     * @param appCode
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> menuList(String appCode,int pageSize, int start) throws Exception;

    /**
     * 获取父级菜单名称
     *
     * @param temp
     * @return
     * @throws Exception
     */
    public String getParentName(String temp) throws Exception;

    /**
     * 获取menu表数据总量
     *
     * @param appCode
     * @param menuName
     * @return
     * @throws Exception
     */
    public Integer menuSize(String appCode, String menuName) throws Exception;

    /**
     * 获取单个菜单列表
     *
     * @param menuName
     * @param MenuId
     * @return
     * @throws Exception
     */
    public  List<Map<String, Object>> getMenuOne(String menuName, String MenuId) throws Exception;

    /**
     * 新增菜单信息
     *
     * @param SysMenuEntity
     * @throws Exception
     */
    public void addMenu(SysMenu SysMenuEntity) throws Exception;

    /**
     * 编辑菜单信息
     *
     * @param SysMenuEntity
     * @throws Exception
     */
    public void editMenu(SysMenu SysMenuEntity) throws Exception;

    /**
     * 通过platformId查询menuTree
     * @param platformId
     * @param menuId
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getMenuTree(String platformId,String menuId) throws Exception;

    /**
     * 通过menuId查询菜单信息
     *
     * @param menuId
     * @return
     * @throws Exception
     */
    public SysMenu findByMenuId(String menuId) throws Exception;

    /**
     * 删除菜单信息
     *
     * @param menuId
     * @throws Exception
     */
    public void deleteMenu(String menuId) throws Exception;

    /**
     * 启用账户信息
     * @param menuId
     * @throws Exception
     */
    public void startMenu(String menuId) throws Exception;

    /**
     * 停用账户信息
     * @param menuId
     * @throws Exception
     */
    public void stopMenu(String menuId) throws Exception;

    /**
     * 获取二级菜单
     *
     * @return
     */
    List<SysMenu> getSubmenus();

    /***
     * 通过平台Id 获取菜单列表
     * @param appCode
     * @return
     */
    List<Map<String, Object>> getMenusByPlatForm(String appCode);


    /***
     * 通过父级菜单Id 获取菜单列表
     * @param parentMenuId
     * @return
     */
    List<SysMenu> getChildrenMenus(String parentMenuId);

    /**
     * 通过menuID、所属平台、父级菜单、菜单名称查询菜单
     * @param menuId
     * @param application_name
     * @param parentMenuId
     * @param menuName
     * @return
     * @throws Exception
     */
    SysMenu getMenuByParams(String menuId, String application_name, String parentMenuId, String menuName) throws Exception;

    /**
     * 通过parentMenuId查询menus列表
     *
     * @param parentMenuId
     * @param platformId
     * @return
     * @throws Exception
     */
    public List<SysMenu> findByParentMenuId(String parentMenuId, String platformId) throws Exception;


    /*****************************************第三方接口****************************************/


    /**
     * 通过appCode查询多个menu
     *
     * @param appCode
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getMenuSyncList(String appCode,String createDate);

    /**
     * 通过appCode查询单个menu
     *
     * @param appCode
     * @param functionId
     * @return
     * @throws Exception
     */
    Map<String, Object> getMenuOneSyncList(String functionId,String appCode);


    List<SysMenu> getChildMenu(String menuId);

    List<Map<String, Object>> getSyncMenuByRoleId(String roleId);

    String getParentMenuIdByAppCodeAndFunctionId(String functionId,String appCode);

    void syncEditMenu(Map<String,Object> paraMap)throws Exception;

    void syncAddMenu(Map<String,Object> paraMap)throws Exception;


    List<SysMenu> getMenuList(String loginAccount)throws Exception;

    List<Map<String, Object>> getMenusByUser(String userId,String appCode)throws Exception;
}


