package com.zdww.agro.portal.mapper;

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
public interface SysMenuMapper {

    /**
     * 修改菜单在门户的显示状态
     *
     * @param menuId
     * @throws Exception
     */
    public void editMenuPortalState(@Param("menuId") String menuId,
                                    @Param("statePortal") String statePortal) throws Exception;


    void customMenu(@Param("menuId") String menuId,@Param("userAcctId") String userAcctId,@Param("appCode") String appCode)throws Exception;

    void deleteByUserIdAndAppCode(@Param("userAcctId") String userAcctId,@Param("appCode") String appCode)throws Exception;

    void customMenuNew(@Param("menuIds") List<String> menuIds,@Param("userAcctId") String userAcctId,@Param("appCode") String appCode)throws Exception;

    void delCustomMenu(@Param("menuId") String menuId,@Param("userAcctId") String userAcctId) throws Exception;


    int getCustomNum(@Param("appCode") String appCode,@Param("userAcctId") String userAcctId) throws Exception;

    List<Map<String, Object>> getCustomMenu(@Param("appCode") String appCode,@Param("userAcctId") String userAcctId)throws Exception;


    List<Map<String, Object>> getHomeCustomMenu(@Param("appCode") String appCode,@Param("userAcctId") String userAcctId)throws Exception;

    /***
     * 通过appCode获取多个菜单
     * @param appCode
     * @return
     */
    List<Map<String, Object>> getMenuSyncList(@Param("appCode") String appCode, @Param("statePortal") String statePortal,
                                              @Param("userAcctId") String userAcctId)throws Exception;

    List<Map<String, Object>> getSyncUserMenus(@Param("appCode") String appCode,@Param("userAcctId") String userAcctId)throws Exception;
}
