package com.zdww.agro.portal.service;

import java.util.List;
import java.util.Map;

/**
 * 菜单service接口
 *
 * @author lixr
 */
public interface SysMenuService {

    /**
     * 修改菜单在门户的显示状态
     * @param menuId
     * @throws Exception
     */
    public void editMenuPortalState(String menuId, String statePortal) throws Exception;


    void customMenu(String menuId,String userAcctId,String appCode)throws Exception;

    void deleteByUserIdAndAppCode(String userAcctId,String appCode)throws Exception;

    void customMenuNew(List<String> menuIds,String userAcctId,String appCode)throws Exception;

    void delCustomMenu(String menuId,String userAcctId) throws Exception;

    int getCustomNum(String appCode,String userAcctId)throws Exception;

    List<Map<String, Object>> getCustomMenu(String appCode,String userAcctId) throws Exception;


    List<Map<String, Object>> getHomeCustomMenu(String appCode,String userAcctId)throws Exception;
    /*****************************************第三方接口****************************************/


    /**
     * 通过appCode查询多个menu
     *
     * @param appCode
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getMenuSyncList(String appCode, String statePortal, String userAcctId)throws Exception;


    List<Map<String, Object>> getSyncUserMenus(String appCode, String userAcctId)throws Exception;

}


