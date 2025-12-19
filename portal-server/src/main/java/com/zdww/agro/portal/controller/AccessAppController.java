package com.zdww.agro.portal.controller;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.portal.config.JSONUtil;
import com.zdww.agro.portal.model.PortalAccessApp;
import com.zdww.agro.portal.service.PortalAccessAppService;
import com.zdww.agro.portal.service.SysMenuService;
import com.zdww.agro.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author: zhuyd
 * @Date: 2021/8/2 11:31
 * @Description: 门户访问应用控制器
 */

@RestController
@RequestMapping("/accessApp")
public class AccessAppController {

    private Logger logger = LoggerFactory.getLogger(AccessAppController.class);

    @Autowired
    private PortalAccessAppService accessAppService;
    @Autowired
    private SysMenuService sysMenuService;

    // 将获取到的第三方App信息缓存起来
    private static Map<String, Object> remoteApp = new HashMap<>();

    /**
     * 首页默认展示的应用接口
     * @param userAcctId
     * @return
     */
    @GetMapping("/portalAppShow")
    @ApiOperation("首页默认展示的应用接口")
    @ApiImplicitParams({@ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string"),
                        @ApiImplicitParam(name = "appType", value = "应用类型", required = true, paramType = "string")})
    public List<Map<String, Object>> portalAppShow(@RequestParam(value = "userAcctId") String userAcctId,@RequestParam(value = "appType") String appType){
        List<Map<String, Object>> appsInfo = new ArrayList<>();
        try{
            List<Map<String, Object>> allApps = accessAppService.getAuthrizeApplication(userAcctId,appType);
            appsInfo = accessAppService.getAppAllByAccount(userAcctId);
            if (appsInfo==null || appsInfo.isEmpty()) {
                if (allApps.size() > 2) {
                    appsInfo = allApps.subList(0, 3);
                } else {
                    appsInfo = allApps.subList(0, allApps.size());
                }
                for (Map<String, Object> map : appsInfo) {
                    map.put("APP_SORT", 0);
                    map.put("APP_NAME", map.get("name"));
                    map.put("name", map.get("name"));
                }
                accessAppService.addPortalApp(appsInfo);
            }
            // 每次访问首页都刷新APPcode，防止和app管理平台不一致
            Map<String, Object> allAppsMap = allApps.stream().collect(
                    Collectors.toMap(w -> w.get("name").toString(),
                            w -> w));
            appsInfo.stream().map(h -> {
                return refreshAppCode(h, allAppsMap);
            }).collect(Collectors.toList());
            System.out.println(appsInfo);
            accessAppService.updataPortalApp(appsInfo);
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return appsInfo;
    }

    private Map<String, Object> refreshAppCode(Map<String, Object> map, Map<String, Object> map0) {
        map.put("APP_STATE", "0");
        String appName = map.get("APP_NAME").toString();
        Map<String, Object> map0Child = (Map<String, Object>)map0.get(appName);
        if (map0Child != null) {
            map.put("APP_CODE", map0Child.get("APP_CODE"));
            map.put("APP_STATE", "1");
        }
        return map;
    }

    /**
     * 获取用户已授权的应用
     * @param userAcctId
     * @return
     */
    @GetMapping("/account/getAuthrizeApplication")
    @ApiOperation("获取用户已授权的应用")
    @ApiImplicitParams({@ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string"),
                        @ApiImplicitParam(name = "appType", value = "应用类型", required = true, paramType = "string")})
    public List<Map<String, Object>> getAuthrizeApplication(@RequestParam(value = "userAcctId") String userAcctId,@RequestParam(value = "appType") String appType){
        List<Map<String, Object>> appsInfo = new ArrayList<>();
        try{
            appsInfo = accessAppService.getAuthrizeApplication(userAcctId,appType);
            for (Map<String, Object> map : appsInfo) {
                if (map.get("APP_CODE")!=null) {
                    remoteApp.put(map.get("APP_CODE").toString(), map);
                }
            }
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return appsInfo;
    }

    /**
     * 根据用户获取定制的快速访问应用
     * @param userAcctId
     * @throws Exception
     */
    @GetMapping(value = "/getAppByAccount")
    @ApiOperation("根据用户获取定制的快速访问应用")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String"),
    })
    public Map<String, Object> getAppByAccount(@RequestParam("userAcctId") String userAcctId){
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try{
            List<Map<String, Object>> allAPP = accessAppService.getAppAllByAccount(userAcctId);
            resultMap.put("allAPP", allAPP);
            if (allAPP != null && !allAPP.isEmpty()){
                resultMap.put("result", "1");
            }
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return resultMap;
    }

    /**
     * 添加删除一个快速访问应用
     * @param appCode
     * @param state
     * @throws Exception
     */
    @GetMapping(value = "/editAccessAppState")
    @ApiOperation("添加删除一个快速访问应用")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String"),
            @ApiImplicitParam(name = "state", value = "state", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userActId", value = "userActId", required = true, paramType = "String"),
    })
    public Map<String, Object> editAccessAppState(@RequestParam("appCode") String appCode,
                                                  @RequestParam("state") String state,
                                                  @RequestParam("userActId") String userActId){
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try{
            if ("1".equals(state)) {
                Map<String, Object> map = accessAppService.getAppByCode(appCode, userActId);
                if (map==null) {
                    // 将远程获取到的app信息保存在快速访问库中
                    Map<String, Object> addApp = (Map<String, Object>)remoteApp.get(appCode);
                    addApp.put("USER_ACCT_ID",userActId);
                    List<Map<String, Object>> list = new ArrayList<>();
                    list.add(addApp);
                    accessAppService.addPortalApp(list);
                }
            }
            accessAppService.editAccessAppState(appCode, state, userActId);
            resultMap.put("result", "1");
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return resultMap;
    }

    /**
     * 快速访问应用排序
     * @param jsonObject
     * @throws Exception
     */
    @PostMapping(value = "/reSort")
    @ApiOperation("快速访问应用排序")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appList", value = "页面中所有的快速访问应用列表json", required = true, paramType = "String"),
    })
    public Map<String, Object> reSort(@RequestBody JSONObject jsonObject) {
        List<Map<String, Object>> appList = new ArrayList<>();
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try{
            appList = JSONUtil.readJsonListMapObject(jsonObject.get("appList") != null?jsonObject.get("appList").toString():"");
            String userActId = jsonObject.get("userActId") != null?jsonObject.get("userActId").toString():"";
            if (appList!=null && !appList.isEmpty()) {
                for (Map<String, Object > map : appList) {
                    String appCode = map.get("APP_CODE")!=null?map.get("APP_CODE").toString():"";
                    String appSort = map.get("APP_SORT")!=null?map.get("APP_SORT").toString():"";
                    accessAppService.updateSort(appCode, appSort, userActId);
                    resultMap.put("result", "1");
                }
            }
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return resultMap;
    }

    /**
     * 根据AppCode查询对应的菜单
     * @param appCode
     * @param statePortal
     * @throws Exception
     */
    @GetMapping(value = "/getMenuByAppCode")
    @ApiOperation("根据AppCode查询对应的菜单，statePortal为空时查询所有")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用Code", required = true, paramType = "String"),
            @ApiImplicitParam(name = "statePortal", value = "门户快速访问应用中展示的菜单，0：无效，1：有效", required = false, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String"),

    })
    public Map<String, Object> getMenuByAppCode(@RequestParam("appCode") String appCode,
                                                @RequestParam("statePortal") String statePortal,
                                                @RequestParam("userAcctId") String userAcctId) {
        List<Map<String, Object>> menuList = new ArrayList<>();
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try{
            if (StringUtils.isNotBlank(appCode)) {
                menuList = sysMenuService.getMenuSyncList(appCode, statePortal, userAcctId);
                if(menuList == null || CollectionUtils.isEmpty(menuList)){
                    menuList = sysMenuService.getSyncUserMenus(appCode,userAcctId);
                }
                resultMap.put("result", "1");
                resultMap.put("data", menuList);
            }
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return resultMap;
    }

    /**
     * 根据菜单ID修改对应的菜单状态
     * @param menuId
     * @param statePortal
     * @throws Exception
     */
    @GetMapping(value = "/editMenuPortalState")
    @ApiOperation("根据菜单ID修改对应的菜单状态")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "菜单ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "statePortal", value = "门户快速访问应用中展示的菜单，0：有效，1：无效", required = true, paramType = "String")
    })
    public Map<String, Object> editMenuPortalState(@RequestParam("menuId") String menuId,
                                                @RequestParam("statePortal") String statePortal) {
        List<Map<String, Object>> menuList = new ArrayList<>();
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try{
            if (StringUtils.isNotBlank(menuId)) {
                sysMenuService.editMenuPortalState(menuId, statePortal);
                resultMap.put("result", "1");
                resultMap.put("msg", "状态更新成功");
            }
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return resultMap;
    }


    @GetMapping(value = "/customMenu")
    @ApiOperation("定制菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "菜单ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "String")
    })
    public Map<String, Object> customMenu(@RequestParam("menuId") String menuId,
                                          @RequestParam("userAcctId") String userAcctId,
                                          @RequestParam("appCode") String appCode) {
        Map<String, Object> resultMap = new HashMap<>();
        try{
            sysMenuService.customMenu(menuId,userAcctId,appCode);
            resultMap.put("code",1);
            resultMap.put("msg","菜单定制成功");
        }catch (Exception e){
            logger.error("定制菜单异常：" + e.getMessage());
        }
        return resultMap;
    }

    @GetMapping(value = "/customMenuNew")
    @ApiOperation("定制菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuIds", value = "菜单ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "String")
    })
    public Map<String, Object> customMenuNew(@RequestParam("menuIds") String menuIds,
                                          @RequestParam("userAcctId") String userAcctId,
                                          @RequestParam("appCode") String appCode) {
        Map<String, Object> resultMap = new HashMap<>();
        try{
            List<String> menuIdList = new ArrayList<>();
            String[] arr = menuIds.split(",");
            Collections.addAll(menuIdList, arr);
            sysMenuService.deleteByUserIdAndAppCode(userAcctId,appCode);
            sysMenuService.customMenuNew(menuIdList,userAcctId,appCode);
            resultMap.put("code",1);
            resultMap.put("msg","菜单定制成功");
        }catch (Exception e){
            logger.error("定制菜单异常：" + e.getMessage());
        }
        return resultMap;
    }
    @GetMapping(value = "/delCustomMenu")
    @ApiOperation("定制菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "menuId", value = "菜单ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String")
    })
    public Map<String, Object> delCustomMenu(@RequestParam("menuId") String menuId,
                                             @RequestParam("userAcctId") String userAcctId) {
        Map<String, Object> resultMap = new HashMap<>();
        try{
            sysMenuService.delCustomMenu(menuId,userAcctId);
            resultMap.put("code",1);
            resultMap.put("msg","删除已定制菜单成功");
        }catch (Exception e){
            logger.error("删除已定制菜单异常：" + e.getMessage());
        }
        return resultMap;
    }

    @GetMapping(value = "/getCustomMenu")
    @ApiOperation("获取已定制的菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String")
    })
    public Map<String, Object> getCustomMenu(@RequestParam("appCode") String appCode,
                                            @RequestParam("userAcctId") String userAcctId) {
        Map<String, Object> resultMap = new HashMap<>();
        try{
            List<Map<String, Object>> menuList = sysMenuService.getMenuSyncList(appCode, "", userAcctId);
            if(menuList == null || CollectionUtils.isEmpty(menuList)){
                menuList = sysMenuService.getSyncUserMenus(appCode,userAcctId);
            }
            List<Map<String, Object>> customMenuList = sysMenuService.getCustomMenu(appCode,userAcctId);
            for(Map menuMap : menuList){
                for(Map customMap : customMenuList){
                    if(menuMap.get("MENU_ID").equals(customMap.get("menu_id"))){
                        menuMap.put("MENU_STATE_PORTAL",1);
                    }
                }
            }
            resultMap.put("code",1);
            resultMap.put("data",menuList);
        }catch (Exception e){
            logger.error("获取已定制的菜单异常：" + e.getMessage());
        }
        return resultMap;
    }

    @GetMapping(value = "/getCustomNum")
    @ApiOperation("查询已定制的菜单数量")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String")
    })
    public Map<String, Object> getCustomNum(@RequestParam("appCode") String appCode,
                                             @RequestParam("userAcctId") String userAcctId) {
        Map<String, Object> resultMap = new HashMap<>();
        try{
            int num = sysMenuService.getCustomNum(appCode,userAcctId);
            resultMap.put("code",1);
            resultMap.put("data",num);
        }catch (Exception e){
            logger.error("查询已定制的菜单数量异常：" + e.getMessage());
        }
        return resultMap;
    }


    @GetMapping(value = "/getHomeCustomMenu")
    @ApiOperation("查询首页已定制的菜单")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "用户ID", required = true, paramType = "String")
    })
    public Map<String, Object> getHomeCustomMenu(@RequestParam("appCode") String appCode,
                                            @RequestParam("userAcctId") String userAcctId) {
        Map<String, Object> resultMap = new HashMap<>();
        try{
            List<Map<String, Object>> menuList = sysMenuService.getHomeCustomMenu(appCode,userAcctId);
            resultMap.put("code",1);
            resultMap.put("data",menuList);
        }catch (Exception e){
            logger.error("查询首页已定制的菜单异常：" + e.getMessage());
        }
        return resultMap;
    }




}
