package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysMenuDao;
import com.zdww.agro.manager.dao.SysRoleDao;
import com.zdww.agro.manager.model.SysMenu;
import com.zdww.agro.manager.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 菜单接口实现类
 *
 * @author lixr
 */
@Service("sysMenuServiceImpl")
public class SysMenuServiceImpl implements SysMenuService {


    @Autowired
    private SysMenuDao sysMenuDao;

    @Autowired
    private SysRoleDao sysRoleDao;

    @Override
    public List<SysMenu> menuListByAcctId(String userAcctId, String platformId,String menuId) {
        // 根据用户主键获取角色
        List<String> menusList = sysRoleDao.getMenusByUserAcctId(userAcctId, platformId);
        List<SysMenu> menuList = new ArrayList<SysMenu>();
        if (menusList != null && !menusList.isEmpty()) {
            String[] menus = menusList.toArray(new String[0]);
            // 获取一级菜单
            List<SysMenu> oneLevelMenuList = sysMenuDao.getParentMenuListByMenuId(menus);
            // 获取二级菜单
            List<SysMenu> twoLevelMenuList = sysMenuDao.getMenuListByMenuId(menus);
            // 获取三级菜单
            List<SysMenu> thereLevelMenuList = sysMenuDao.getMenuListByMenuId(menus);
            for (SysMenu oneLevelMenu : oneLevelMenuList) {
                List<SysMenu> menuListTemp = new ArrayList<SysMenu>();
                for (SysMenu twoLevelMenu : twoLevelMenuList) {
                    if (oneLevelMenu != null && oneLevelMenu.getMenuId().equals(twoLevelMenu.getParentMenuId())) {
                        List<SysMenu> thereMenuListTemp = new ArrayList<SysMenu>();
                        for(SysMenu threeLevelMenu : thereLevelMenuList){
                            if (oneLevelMenu!=null && twoLevelMenu!=null && twoLevelMenu.getMenuId().equals(threeLevelMenu.getParentMenuId())){
                                //添加三级菜单
                                thereMenuListTemp.add(threeLevelMenu);
                            }
                        }
                        if (thereMenuListTemp.size() == 0){
                            twoLevelMenu.setChildren(null);
                        }else {
                            twoLevelMenu.setChildren(thereMenuListTemp);
                        }
                        //添加二级菜单
                        menuListTemp.add(twoLevelMenu);
                    }
                }
                if (oneLevelMenu != null) {
                    oneLevelMenu.setChildren(menuListTemp);
                    menuList.add(oneLevelMenu);
                }
            }
        }
        return menuList;
    }

    @Override
    public List<Map<String, Object>> appList(String appCode,int pageSize, int start) throws Exception {
        return sysMenuDao.appList(appCode, pageSize, start);
    }


    @Override
    public List<Map<String, Object>> menuList(String appCode,int pageSize, int start) throws Exception {
        return sysMenuDao.menuList(appCode, pageSize, start);
    }

    @Override
    public String getParentName(String temp) throws Exception {
        return sysMenuDao.getParentName(temp);
    }

    @Override
    public Integer menuSize(String appCode, String menuName) throws Exception {
        return sysMenuDao.menuSize(appCode, menuName);
    }

    @Override
    public List<Map<String, Object>> getMenuOne(String MenuId, String menuName) throws Exception {
        return sysMenuDao.getMenuOne(MenuId, menuName);
    }

    @Override
    public void addMenu(SysMenu SysMenuEntity) throws Exception {
        sysMenuDao.addMenu(SysMenuEntity);
    }

    @Override
    public void editMenu(SysMenu SysMenuEntity) throws Exception {
        sysMenuDao.editMenu(SysMenuEntity);
    }

    @Override
    public List<Map<String, Object>> getMenuTree(String platformId,String menuId) throws Exception {
        return sysMenuDao.getMenuTree(platformId,menuId);
    }

    @Override
    public SysMenu findByMenuId(String menuId) throws Exception {
        return sysMenuDao.findByMenuId(menuId);
    }

    @Override
    public void deleteMenu(String menuId) throws Exception {
        sysMenuDao.deleteMenu(menuId);
    }

    @Override
    public void startMenu(String menuId) throws Exception {
        sysMenuDao.startMenu(menuId);
    }

    @Override
    public void stopMenu(String menuId) throws Exception {
        sysMenuDao.stopMenu(menuId);
    }

    @Override
    public List<SysMenu> getSubmenus() {
        return sysMenuDao.getSubmenus();
    }

    @Override
    public List<Map<String, Object>> getMenusByPlatForm(String appCode) {
        return sysMenuDao.getMenusByPlatForm(appCode);
    }

    @Override
    public List<SysMenu> getChildrenMenus(String parentMenuId) {
        return sysMenuDao.getChildrenMenus(parentMenuId);
    }

    @Override
    public SysMenu getMenuByParams(String menuId, String application_name, String parentMenuId, String menuName) throws Exception {
        return sysMenuDao.getMenuByParams(menuId, application_name, parentMenuId, menuName);
    }

    @Override
    public List<SysMenu> findByParentMenuId(String parentMenuId, String platformId) throws Exception {
        return sysMenuDao.findByParentMenuId(parentMenuId, platformId);
    }
    /***************************************第三方接口************************************/


    @Override
    public List<Map<String, Object>> getMenuSyncList(String appCode,String createDate) {
        return sysMenuDao.getMenuSyncList(appCode,createDate);
    }

    @Override
    public Map<String, Object> getMenuOneSyncList(String functionId,String appCode) {
        return sysMenuDao.getMenuOneSyncList(functionId,appCode);
    }

    @Override
    public List<SysMenu> getChildMenu(String menuId) {
        return sysMenuDao.getChildMenu(menuId);
    }

    @Override
    public List<Map<String, Object>> getSyncMenuByRoleId(String roleId) {
        return sysMenuDao.getSyncMenuByRoleId(roleId);
    }

    @Override
    public String getParentMenuIdByAppCodeAndFunctionId(String functionId, String appCode) {
        return sysMenuDao.getParentMenuIdByAppCodeAndFunctionId(functionId,appCode);
    }

    @Override
    public void syncEditMenu(Map<String, Object> paraMap) throws Exception {
        sysMenuDao.syncEditMenu(paraMap);
    }

    @Override
    public void syncAddMenu(Map<String, Object> paraMap) throws Exception {
        sysMenuDao.syncAddMenu(paraMap);
    }

    @Override
    public List<SysMenu> getMenuList(String loginAccount) throws Exception {
        return sysMenuDao.getMenuList(loginAccount);
    }

    @Override
    public List<Map<String, Object>> getMenusByUser(String userId, String appCode) throws Exception {
        return sysMenuDao.getMenusByUser(userId,appCode);
    }
}
