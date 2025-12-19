package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysMenu;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.service.SysMenuService;
import com.zdww.agro.manager.service.SysPlatformInfoService;
import com.zdww.agro.manager.utils.TimeHelper;
import com.zdww.agro.manager.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据资源管理 - 系统管理 - 菜单管理
 *
 * @author fqc
 * @date 2021/8/4 17:03
 */
@RestController
@RequestMapping("/menu")
public class SysMenuSyncController {
    private Logger logger = LoggerFactory.getLogger(SysMenuSyncController.class);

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

/*********************************************************第三方接口********************************************************/
    /**
     * 批量增加或更改菜单信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/batchInsertOrUpdateMenu")
    @ApiOperation("批量增加或更改菜单信息")
    public Map<String,Object> batchInsertOrUpdateMenu(@RequestBody JSONObject paramsMap) {
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String createTime = paramsMap.getString("createDate");
            List<Map<String,Object>> menuList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for (int i = 0;i < menuList.size();i++){
                Map<String,Object> map = menuList.get(i);
                String menuName = map.get("menuName") == null ? "":map.get("menuName").toString();
                String menuId = map.get("menuId") == null ? "":map.get("menuId").toString();
                String parentMenuId = map.get("parentMenuId") == null||"".equals(map.get("parentMenuId")) ? "0":map.get("parentMenuId").toString();
                String menuUrl = map.get("menuUrl") == null ? "":map.get("menuUrl").toString();
                String menuSeq = map.get("menuSeq") == null ? "":map.get("menuSeq").toString();
                if(StringUtils.isEmpty(menuId)){
                    sysMap.put("code","0");
                    sysMap.put("msg","菜单id不能为空");
                    return sysMap;
                }
                if(StringUtils.isEmpty(menuName)){
                    sysMap.put("code","0");
                    sysMap.put("msg","菜单名称不能为空");
                    return sysMap;
                }

                Map<String, Object> paraMap = new HashMap<>();
                paraMap.put("appCode",appCode);
                paraMap.put("createTime",createTime);
                paraMap.put("menuId", UUIDTool.getUUID());
                paraMap.put("functionId",menuId);
                paraMap.put("menuName",menuName);
                paraMap.put("menuUrl",menuUrl);
                paraMap.put("menuSeq",menuSeq);
                paraMap.put("menuState","1");
                paraMap.put("createTime",createTime);
                if(!"0".equals(parentMenuId)){
                    parentMenuId = sysMenuService.getParentMenuIdByAppCodeAndFunctionId(parentMenuId,appCode);
                    if(StringUtils.isEmpty(parentMenuId)){
                        sysMap.put("code","0");
                        sysMap.put("msg","没有找到父级菜单，请先同步父级菜单");
                        return sysMap;
                    }
                }
                paraMap.put("parentMenuId",parentMenuId);
                Map<String,Object> temp = sysMenuService.getMenuOneSyncList(menuId,appCode);
                if(temp != null){
                    sysMenuService.syncEditMenu(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","编辑菜单成功");
                }else{
                    sysMenuService.syncAddMenu(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","新增菜单成功");
                }
            }
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增或编辑菜单失败");
            logger.error("新增菜单异常：" + e.getMessage());
        }
        return sysMap;
    }


    /**
     * 获取菜单表数据
     * @param appCode   应用编码
     * @param createDate 创建日期
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getMenuSyncList")
    @ApiOperation("获取菜单表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "String")

    })
    public List<Map<String,Object>> getMenuSyncList(String appCode,String createDate) throws Exception {
        List<Map<String, Object>> MenuSyncList = null;
        try {
            MenuSyncList = sysMenuService.getMenuSyncList(appCode,createDate);
        } catch (Exception e) {
            logger.error("获取菜单表数据异常：" +e.getMessage());
        }
        return MenuSyncList;
    }

    /**
     * 获取单个菜单表数据
     * @param appCode   应用编码
     * @param menuName  菜单名称
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getMenuSyncOne")
    @ApiOperation("获取单个菜单表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String"),
            @ApiImplicitParam(name = "menuName", value = "menuName", required = true, paramType = "String")
    })
    public Map<String,Object> getMenuSyncOne(String appCode,String menuName) throws Exception {
        Map<String, Object> MenuOneSyncMap = null;
        try {
            MenuOneSyncMap = sysMenuService.getMenuOneSyncList(appCode,menuName);
        } catch (Exception e) {
            logger.error("获取菜单表数据异常：" +e.getMessage());
        }
        return MenuOneSyncMap;
    }


    /**
     * 新增菜单信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/menuSyncAdd")
    @ApiOperation("新增菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> menuSyncAdd(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        SysMenu SysMenuEntity = new SysMenu();
        try {
            SysMenuEntity.setAppCode(paramsMap.getString("appCode"));
            SysMenuEntity.setMenuName(paramsMap.getString("menuName"));
            SysMenuEntity.setMenuId(paramsMap.getString("menuId"));
            SysMenuEntity.setParentMenuId(paramsMap.getString("parentMenuId"));
            SysMenuEntity.setMenuUrl(paramsMap.getString("menuUrl"));
            SysMenuEntity.setMenuSeq(Integer.parseInt(paramsMap.getString("menuSeq")));
            SysMenuEntity.setMenuIcon("");
            SysMenuEntity.setMenuState("1");
            SysMenuEntity.setCreateTime(TimeHelper.getCurrentTime());
            sysMenuService.addMenu(SysMenuEntity);
            sysMap.put("code","1");
            sysMap.put("msg","新增菜单成功");
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增菜单失败");
            logger.error("新增菜单异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 编辑菜单信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/menuSyncEdit")
    @ApiOperation("编辑菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> menuSyncEdit(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String menuName = paramsMap.getString("menuName");
            String menuId = paramsMap.getString("menuId");
            String parentMenuId = paramsMap.getString("parentMenuId");
            String menuUrl = paramsMap.getString("menuUrl");
            SysMenu SysMenuEntity = new SysMenu();
            SysMenuEntity.setAppCode(appCode);
            SysMenuEntity.setMenuName(menuName);
            SysMenuEntity.setMenuId(menuId);
            SysMenuEntity.setParentMenuId(parentMenuId);
            SysMenuEntity.setMenuUrl(menuUrl);
            SysMenuEntity.setMenuIcon("");
            SysMenuEntity.setCreateTime(TimeHelper.getCurrentTime());
            sysMenuService.editMenu(SysMenuEntity);
            sysMap.put("code","1");
            sysMap.put("msg","编辑菜单成功");

        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","编辑菜单失败");
            logger.error("编辑菜单异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 删除菜单信息
     * @param menuId
     * @throws Exception
     * @return
     */
    @PostMapping(value = "/menuSyncDelete", produces = "text/plain;charset=UTF-8")
    @ApiOperation("删除菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "menuId", required = true, paramType = "String")
    })
    public Map<String, Object> menuSyncDelete(@RequestParam(value = "menuId") String menuId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            // 判断此菜单是否有子菜单，如果有子菜单，不能直接删除，做出提示
            List<SysMenu> childrenMenus = sysMenuService.getChildrenMenus(menuId);
            if (!CollectionUtils.isEmpty(childrenMenus)) {
                map.put("code",0);
                map.put("msg","该菜单有子菜单，无法直接删除");
            }else{
                SysMenu sysMenu = sysMenuService.findByMenuId(menuId);
                sysMenuService.deleteMenu(menuId);
                map.put("code",1);
                map.put("msg","删除成功");
            }
        } catch (Exception e) {
            map.put("code",0);
            map.put("msg","删除失败");
            logger.error("删除菜单异常：" + e.getMessage());
        }
        return map;
    }


    @GetMapping("/mechanism/saves")
    public Map<String,Object> saves(){
        List<Map<String,Object>> list = new ArrayList<>();
        Map<String,Object> map = new HashMap<>();
        map.put("menuId", "1212121");
        map.put("parentMenuId", "855");
        map.put("functionId","function01");
        map.put("menuName","name1");
        map.put("menuUrl","url11");
        map.put("menuSeq","11");
        map.put("menuState","1");
        list.add(map);

        com.alibaba.fastjson.JSONObject json = new com.alibaba.fastjson.JSONObject();
        json.put("appCode","AM1424667320286056448");
        json.put("createDate",TimeHelper.getCurrentTime());
        json.put("dataList",list);

        return batchInsertOrUpdateMenu(json);
    }
}
