package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysMenu;
import com.zdww.agro.manager.model.SysPlatformInfo;
import com.zdww.agro.manager.service.*;

import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * 数据资源管理 - 系统管理 - 菜单管理
 *
 * @author lixr
 */
@RestController
@RequestMapping("/menu")
public class SysMenuController {
    private Logger logger = LoggerFactory.getLogger(SysMenuController.class);

    private final static String LEVEL_ONE_MENU_ID = "0";

    @Resource(name = "sysMenuServiceImpl")
    private SysMenuService sysMenuService;

    @Resource(name = "sysPlatformInfoServiceImpl")
    private SysPlatformInfoService sysPlatformInfoService;

    /*******************************fenng****************************************/
    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;

    @Resource(name = "dataSyncService")
    private DataSyncService dataSyncService;
    @Autowired
    private NoticeService noticeService;

//    /**
//     * 登陆时获取该用户的菜单权限
//     *
//     * @param loginName
//     * @param platformId
//     * @return
//     */
//    @GetMapping("/{loginName}")
//    @ApiOperation("登陆时获取该用户的菜单权限")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "loginName", value = "loginName", required = true, paramType = "String"),
//            @ApiImplicitParam(name = "platformId", value = "platformId", required = true, paramType = "String"),
//            @ApiImplicitParam(name = "menuId", value = "menuId", required = true, paramType = "String")
//    })
//    public List<SysMenu> getmenuList(@PathVariable String loginName, @RequestParam String platformId,String menuId) {
//        Map<String, Object> sysAccountMap = sysAccountService.getSysAccountByLoginName(loginName);
//        List<SysMenu> menuList = sysMenuService.menuListByAcctId(sysAccountMap.get("userAcctId").toString(), platformId,menuId);
//        return menuList;
//    }
    /*******************************fenng****************************************/
    /**
     * 获取应用表数据
     * @param appCode   应用编码
     * @param pageSize
     * @param page
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/appList")
    @ApiOperation("获取应用表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int")
    })
    public PageResult appList(String appCode, int pageSize, int page) throws Exception {
        PageResult pageResult = new PageResult();
        try {
            List<Map<String, Object>> appList = sysMenuService.appList(appCode,pageSize, page * pageSize);
            List<Map<String, Object>> countAppList = sysMenuService.appList(appCode,0, 0);
            pageResult.setData(appList);
            pageResult.setTotalCount(countAppList.size());
        } catch (Exception e) {
            logger.error("获取应用表数据异常：" +e.getMessage());
        }
        return pageResult;
    }

    /**
     * 获取菜单表数据
     * @param appCode   应用编码
     * @param pageSize
     * @param page
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getMenuList")
    @ApiOperation("获取菜单表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int")
    })
    public PageResult getMenuList(String appCode,int pageSize, int page) throws Exception {
        PageResult pageResult = new PageResult();
        try {
            List<Map<String, Object>> menuList = sysMenuService.menuList(appCode,pageSize, page * pageSize);
            List<Map<String, Object>> countMenuList = sysMenuService.menuList(appCode,0, 0);
            pageResult.setData(menuList);
            pageResult.setTotalCount(countMenuList.size());
        } catch (Exception e) {
            logger.error("获取menu表数据异常：" +e.getMessage());
        }
        return pageResult;
    }



    /**
     * 新增菜单信息
     * @param SysMenuEntity 菜单实体
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/insertMenu")
    @ApiOperation("新增菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysMenuEntity", value = "SysMenuEntity", required = true, paramType = "SysMenuEntity")
    })
    public String menuAdd(@RequestBody SysMenu SysMenuEntity) throws Exception {
        String msg = "";
        try {
            if (SysMenuEntity != null) {
                String parentMenuId = SysMenuEntity.getParentMenuId();
                if (!StringHelper.isNotBlack(parentMenuId)) {
                    SysMenuEntity.setParentMenuId("0");
                }
                SysMenuEntity.setMenuState("1");
                SysMenuEntity.setCreateTime(TimeHelper.getCurrentTime());
                SysMenuEntity.setMenuId(getUUID());
                //SysMenuEntity.setFunctionId(SysMenuEntity.getMenuId());
                sysMenuService.addMenu(SysMenuEntity);
                msg = "菜单保存成功";

            }
            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("SysMenuEntity",SysMenuEntity);
            dataSyncService.addOrUpdateMenuBatch(paraMap);

            //通知消息
            List<String> appCodeList = new ArrayList<>();
            appCodeList.add(SysMenuEntity.getAppCode());
            List<String> paraList = new ArrayList<>();
            paraList.add("menuInfo");
            noticeService.noticeUser(appCodeList,paraList);
        } catch (Exception e) {
            logger.error("新增菜单信息异常：" + e.getMessage());
            msg = "菜单保存失败";
        }
        return msg;
    }

    /**
     * 编辑菜单信息
     * @param SysMenuEntity 菜单实体
     * @return
     * @throws Exception
     */
    @PostMapping("/updateMenu")
    @ApiOperation("编辑菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysMenuEntity", value = "SysMenuEntity", required = true, paramType = "SysMenuEntity")
    })
    public SysMenu updateMenu(@RequestBody SysMenu SysMenuEntity) throws Exception {
        try {
            if (SysMenuEntity != null) {
                    if (!StringHelper.isNotBlack(SysMenuEntity.getParentMenuId())) {
                        SysMenuEntity.setParentMenuId("0");
                    }
                    SysMenuEntity.setCreateTime(TimeHelper.getCurrentTime());
                    sysMenuService.editMenu(SysMenuEntity);
            }
            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("SysMenuEntity",SysMenuEntity);
            dataSyncService.addOrUpdateMenuBatch(paraMap);
            //通知消息
            List<String> appCodeList = new ArrayList<>();
            appCodeList.add(SysMenuEntity.getAppCode());
            List<String> paraList = new ArrayList<>();
            paraList.add("menuInfo");
            noticeService.noticeUser(appCodeList,paraList);
        } catch (Exception e) {
            logger.error("编辑菜单信息异常：" + e.getMessage());
        }
        return SysMenuEntity;
    }

//    /**
//     * 通过platformId查询menuTree
//     * @param platformId
//     * @return
//     */
//    @GetMapping("/getMenuTree")
//    @ApiOperation("通过platformId查询menuTree")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "platformId", value = "platformId", required = true, paramType = "String"),
//            @ApiImplicitParam(name = "menuId", value = "menuId", required = true, paramType = "String")
//    })
//    public List<Map<String, Object>> getMenuTree(@RequestParam(value = "platformId") String platformId,@RequestParam(value = "menuId",required = false)String menuId) throws Exception{
//        List<Map<String, Object>> menuTree = null;
//        try {
//            menuTree = sysMenuService.getMenuTree(platformId,menuId);
//        } catch (Exception e) {
//            logger.error("通过platformId查询menuTree异常：" + e.getMessage());
//        }
//        return menuTree;
//    }

    /**
     * 删除菜单信息
     * @param menuId 菜单id
     * @param menuName 菜单名称
     * @throws Exception
     */
    @PostMapping(value = "/deleteMenu", produces = "text/plain;charset=UTF-8")
    @ApiOperation("删除菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuName", value = "menuName", required = true, paramType = "String"),
            @ApiImplicitParam(name = "menuId", value = "menuId", required = true, paramType = "String")
    })
    public String deleteMenu(@RequestParam(value = "menuId") String menuId,@RequestParam(value = "menuName") String menuName) throws Exception {
        String msg = "";
        try {
            // 判断此菜单是否有子菜单，如果有子菜单，不能直接删除，做出提示
            List<SysMenu> childrenMenus = sysMenuService.getChildrenMenus(menuId);
            if ((childrenMenus != null) && (childrenMenus.size() > 0)) {
                msg += "该菜单有子菜单，无法直接删除";
            }
            sysMenuService.deleteMenu(menuId);
            msg = "删除成功";
            dataSyncService.deleteMenuByMenuId(menuId);
        } catch (Exception e) {
            logger.error("删除菜单信息异常：" + e.getMessage());
        }
        return msg;
    }
    /**
     * 启用菜单
     *
     * @param menuId 菜单id
     * @return
     */
    @PostMapping(value = "/menuStart", produces = "text/plain;charset=UTF-8")
    @ApiOperation("启用菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "菜单id", required = true, paramType = "string")
    })
    public String menuStart(@RequestParam(value = "menuId") String menuId) throws Exception {
        StringBuffer msg = new StringBuffer();
        try {
            SysMenu sysMenu = sysMenuService.findByMenuId(menuId);
            if ("1".equals(sysMenu.getMenuState())) {
                msg.append("菜单已经启用！");
            } else if ("0".equals(sysMenu.getMenuState())) {
                sysMenuService.startMenu(menuId);
                msg.append("菜单启用成功！");
            }
        } catch (Exception e) {
            logger.error("启用账户信息异常：" + e.getMessage());
        }
        return msg.toString();
    }

    /**
     * 停用菜单
     *
     * @param menuId  菜单id
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/menuStop", produces = "text/plain;charset=UTF-8")
    @ApiOperation("停用菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "菜单id", required = true, paramType = "string")
    })
    public String menuStop(@RequestParam(value = "menuId") String menuId) throws Exception {
        StringBuffer msg = new StringBuffer();
        try {
            SysMenu sysMenu = sysMenuService.findByMenuId(menuId);
            if ("0".equals(sysMenu.getMenuState())) {
                msg.append("菜单已经停用！");
            } else if ("1".equals(sysMenu.getMenuState())) {
                sysMenuService.stopMenu(menuId);
                msg.append("菜单停用成功！");
            }
        } catch (Exception e) {
            logger.error("停用菜单信息异常：" + e.getMessage());
        }
        return msg.toString();
    }

//    /**
//     * 获取二级菜单
//     * @return
//     */
//    @GetMapping("/submenus")
//    @ApiOperation("获取二级菜单")
//    public List<SysMenu> submenus() {
//        return sysMenuService.getSubmenus();
//    }

    /***
     * 通过应用编码获取菜单列表
     * @param appCode 应用编码
     * @return
     */
    @GetMapping("/getMenusByPlatForm")
    @ApiOperation("通过应用编码获取菜单列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String")
    })
    public List<Map<String, Object>> getMenusByPlatForm(@RequestParam(value = "appCode") String appCode) {
        return sysMenuService.getMenusByPlatForm(appCode);
    }

    @GetMapping("/getChildMenu")
    @ApiOperation("通过菜单主键获取子菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "menuId", required = true, paramType = "String")
    })
    public List<SysMenu> getChildMenu(@RequestParam(value = "menuId") String menuId) {
        return sysMenuService.getChildMenu(menuId);
    }

    @GetMapping("/getMenusByLoginAccount")
    @ApiOperation("通过用户账号获取菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "String")
    })
    public List<SysMenu> getMenusByLoginAccount(@RequestParam(value = "loginAccount") String loginAccount) {
        List<SysMenu> list = null;
        try{
            list = sysMenuService.getMenuList(loginAccount);
        }catch (Exception e){
            logger.error("通过用户账号获取菜单异常：" + e.getMessage());
        }
        return list;
    }

    @GetMapping("/getMenusByUser")
    @ApiOperation("通过用户id获取授权菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "userId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string")
    })
    public List<Map<String, Object>> getMenusByUser(String userId,String appCode) {
        List<Map<String, Object>> dataList = null;
        try {
            dataList = sysMenuService.getMenusByUser(userId,appCode);
        } catch (Exception e) {
            logger.error("通过用户id获取授权菜单异常：" + e.getMessage());
        }
        return dataList;
    }
}
