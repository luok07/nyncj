package com.zdww.agro.portal.service.impl;

import com.zdww.agro.portal.mapper.SysMenuMapper;
import com.zdww.agro.portal.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 菜单接口实现类
 *
 * @author lixr
 */
@Service("sysMenuService")
public class SysMenuServiceImpl implements SysMenuService {


    @Autowired
    private SysMenuMapper sysMenuMapper;

    @Override
    public void editMenuPortalState(String menuId, String statePortal) throws Exception {
        sysMenuMapper.editMenuPortalState(menuId, statePortal);
    }

    @Override
    public void customMenu(String menuId, String userAcctId,String appCode) throws Exception {
        sysMenuMapper.customMenu(menuId,userAcctId,appCode);
    }

    @Override
    public void deleteByUserIdAndAppCode(String userAcctId, String appCode) throws Exception {
        sysMenuMapper.deleteByUserIdAndAppCode(userAcctId,appCode);
    }

    @Override
    public void customMenuNew(List<String> menuIds, String userAcctId, String appCode) throws Exception {
        sysMenuMapper.customMenuNew(menuIds,userAcctId,appCode);
    }

    @Override
    public void delCustomMenu(String menuId, String userAcctId) throws Exception {
        sysMenuMapper.delCustomMenu(menuId,userAcctId);
    }

    @Override
    public int getCustomNum(String appCode, String userAcctId) throws Exception {
        return sysMenuMapper.getCustomNum(appCode,userAcctId);
    }

    @Override
    public List<Map<String, Object>> getCustomMenu(String appCode, String userAcctId) throws Exception {
        return sysMenuMapper.getCustomMenu(appCode,userAcctId);
    }

    @Override
    public List<Map<String, Object>> getHomeCustomMenu(String appCode, String userAcctId) throws Exception {
        return sysMenuMapper.getHomeCustomMenu(appCode,userAcctId);
    }

    /***************************************第三方接口************************************/


    @Override
    public List<Map<String, Object>> getMenuSyncList(String appCode,String statePortal, String userAcctId) throws Exception{
        return sysMenuMapper.getMenuSyncList(appCode, statePortal, userAcctId);
    }

    @Override
    public List<Map<String, Object>> getSyncUserMenus(String appCode, String userAcctId) throws Exception {
        return sysMenuMapper.getSyncUserMenus(appCode,userAcctId);
    }

}
