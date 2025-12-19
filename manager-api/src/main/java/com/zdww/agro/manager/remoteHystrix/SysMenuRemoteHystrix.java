package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysMenuClient;
import com.zdww.agro.manager.dto.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/30 17:13
 **/
@Component
public class SysMenuRemoteHystrix implements SysMenuClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public List<SysMenu> getmenuList(String loginName, String platformId, String menuId) {
        return null;
    }

    @Override
    public PageResult menuList(String applicationName, String menuName, String menuState, int pageSize, int page) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getMenuOne(String menuName, String menuId) {
        return null;
    }



    @Override
    public SysMenu menuAdd(SysMenu sysMenu) {
        logger.info("出错了，熔断......");
        return sysMenu;
    }

    @Override
    public SysMenu menuEdit(SysMenu SysMenuEntity) {
        return null;
    }


    @Override
    public List<Map<String, Object>> getMenuTree(String platformId, String menuId) {
        List<Map<String, Object>> menuTree = null;
        logger.info("出错了，熔断......");
        return menuTree;
    }

    @Override
    public String menuDelete(String menuId, String menuName) {
        return null;
    }



    @Override
    public List<SysMenu> submenus() {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public List<SysMenu> getMenusByPlatForm(String platId) {
        logger.info("出错了，熔断......");
        return new ArrayList<>();
    }

    @Override
    public List<SysMenu> getChildrenMenus(String parentMenuId) {
        logger.info("出错了，熔断......");
        return new ArrayList<>();
    }

    @Override
    public String menuNameRepeatCheck(String menuId, String platformId, String parentMenuId, String menuName) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public List<SysMenu> parentMenuId(String parentMenuId, String platformId) {
        List<SysMenu> menuList = null;
        logger.info("出错了，熔断......");
        return menuList;
    }

    @Override
    public List<SysMenu> getMenusByPlatFormId(Map<String, Object> param) {

        logger.info("出错了，熔断......");
        return new ArrayList<>();
    }
}
