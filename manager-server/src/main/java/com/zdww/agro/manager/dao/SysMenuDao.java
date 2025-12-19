package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 菜单Dao接口
 *
 * @author lixr
 */
@Mapper
public interface SysMenuDao {

    /**
     * 获取应用列表数据
     *
     * @param appCode
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> appList(@Param("appCode") String appCode, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;


    /**
     * 获取menu表数据
     *
     * @param appCode
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> menuList(@Param("appCode") String appCode, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

    /**
     * 获取menu表数据
     *
     * @param temp
     * @return
     * @throws Exception
     */
    public String getParentName(@Param("temp") String temp) throws Exception;

    /**
     * 获取menu表数据总量
     *
     * @param appCode
     * @param menuName
     * @return
     * @throws Exception
     */
    public Integer menuSize(@Param("appCode") String appCode, @Param("menuName") String menuName) throws Exception;

    /**
     * 获取单个菜单列表
     *
     * @param menuName
     * @param menuId
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getMenuOne(@Param("menuName") String menuName, @Param("menuId") String menuId) throws Exception;

    /**
     * 新增菜单信息
     *
     * @param SysMenuEntity
     * @throws Exception
     */
    public void addMenu(@Param("SysMenuEntity") SysMenu SysMenuEntity) throws Exception;

    /**
     * 编辑菜单信息
     *
     * @param SysMenuEntity
     * @throws Exception
     */
    public void editMenu(@Param("SysMenuEntity") SysMenu SysMenuEntity) throws Exception;

    /**
     * 通过platformId查询menuTree
     * @param platformId
     * @param menuId
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getMenuTree(@Param("platformId") String platformId,@Param("menuId") String menuId) throws Exception;

    /**
     * 通过menuId查询菜单信息
     *
     * @param menuId
     * @return
     * @throws Exception
     */
    public SysMenu findByMenuId(@Param("menuId") String menuId) throws Exception;

    /**
     * 删除菜单信息
     *
     * @param menuId
     * @throws Exception
     */
    public void deleteMenu(@Param("menuId") String menuId) throws Exception;

    /**
     * 启用菜单信息
     *
     * @param menuId
     * @throws Exception
     */
    public void startMenu(@Param("menuId") String menuId) throws Exception;

    /**
     * 停用菜单信息
     *
     * @param menuId
     * @throws Exception
     */
    public void stopMenu(@Param("menuId") String menuId) throws Exception;

    /**
     * 查询菜单信息根据父级菜单id
     *
     * @param modules
     * @return
     */
    public List<SysMenu> getParentMenuListByMenuId(@Param("modules") String[] modules);

    /**
     * 根据菜单id查询菜单信息
     *
     * @param modules
     * @return
     */
    public List<SysMenu> getMenuListByMenuId(@Param("modules") String[] modules);

    /**
     * 获取二级菜单
     *
     * @return
     */
    public List<SysMenu> getSubmenus();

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
     * 通过menuId、所属平台、父级菜单、菜单名称查询菜单
     * @param menuId
     * @param application_name
     * @param parentMenuId
     * @param menuName
     * @return
     * @throws Exception
     */
    SysMenu getMenuByParams(@Param("menuId") String menuId, @Param("application_name") String application_name, @Param("parentMenuId") String parentMenuId, @Param("menuName") String menuName) throws Exception;

    /**
     * 通过parentMenuId查询menus列表
     *
     * @param parentMenuId
     * @param platformId
     * @return
     * @throws Exception
     */
    public List<SysMenu> findByParentMenuId(@Param("parentMenuId") String parentMenuId, @Param("platformId") String platformId) throws Exception;



    /****************************************************第三方接口****************************************/

    /***
     * 通过appCode获取多个菜单
     * @param appCode
     * @return
     */
    List<Map<String, Object>> getMenuSyncList(@Param("appCode") String appCode,@Param("createDate") String createDate);

    /***
     * 通过appCode获取单个菜单
     * @param appCode
     * @return
     */
    Map<String, Object> getMenuOneSyncList(@Param("functionId") String functionId,@Param("appCode") String appCode);



    List<SysMenu> getChildMenu(@Param("menuId") String menuId);


    List<Map<String, Object>> getSyncMenuByRoleId(@Param("roleId") String roleId);

    String getParentMenuIdByAppCodeAndFunctionId(@Param("functionId") String functionId,@Param("appCode") String appCode);


    void syncEditMenu(@Param("paraMap") Map<String, Object> paraMap)throws Exception;

    void syncAddMenu(@Param("paraMap") Map<String, Object> paraMap)throws Exception;


    List<SysMenu> getMenuList(@Param("loginAccount")String loginAccount)throws Exception;

    List<Map<String, Object>> getMenusByUser(@Param("userId")String userId,@Param("appCode")String appCode);
}
