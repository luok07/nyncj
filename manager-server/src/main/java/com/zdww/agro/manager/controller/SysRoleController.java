package com.zdww.agro.manager.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysMenu;
import com.zdww.agro.manager.model.SysRole;
import com.zdww.agro.manager.model.SysRoleAcctRel;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.NoticeService;
import com.zdww.agro.manager.service.SysRoleAcctRelService;
import com.zdww.agro.manager.service.SysRoleService;
import com.zdww.agro.manager.utils.JsonUtil;
import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.sql.Time;
import java.util.*;
import java.util.stream.Collectors;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * 数据资源管理 - 系统管理 - 角色管理
 *
 * @author lixr
 */
@RestController
public class SysRoleController {
    private Logger logger = LoggerFactory.getLogger(SysRoleController.class);

    @Resource(name = "sysRoleServiceImpl")
    private SysRoleService sysRoleService;

    @Resource(name = "sysRoleAcctRelServiceImpl")
    private SysRoleAcctRelService sysRoleAcctRelService;

    @Resource(name = "dataSyncService")
    private DataSyncService dataSyncService;
    @Autowired
    private NoticeService noticeService;

    /**
     * 分页查询角色表数据
     * @param appName 应用名称
     * @param appCode 应用编码
     * @param roleState 角色状态
     * @param createTime 创建时间
     * @param pageSize 每页显示的数据条数
     * @param page     页码
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/role/getRoleList")
    @ApiOperation("分页查询角色表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appName", value = "appName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "roleName", value = "roleName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "roleState", value = "roleState", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createTime", value = "createTime", required = true, paramType = "string"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int")
    })
    public PageResult getRoleList(String appName,String roleName,String appCode, String roleState, String createTime,int pageSize, int page) throws Exception {
        PageResult pageResult = new PageResult();
        try {
             pageResult.setData(sysRoleService.roleList(appName,roleName,appCode, roleState ,createTime, pageSize, page * pageSize));
            List<SysRole> totalCount = sysRoleService.roleList(appName,roleName,appCode, roleState,createTime, 0, 0);
            pageResult.setTotalCount(totalCount.size());
        } catch (Exception e) {
            logger.error("分页查询role表数据异常" + e.getMessage());
        }
        return pageResult;
    }

    /**
     * 查询单个角色信息
     *
     * @param roleId 角色主键
     * @param roleName 角色名称
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/role/getRoleOne")
    @ApiOperation("查询单个角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "roleId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "roleName", value = "roleName", required = true, paramType = "string")
    })
    public List<Map<String,Object>> getRoleOne(String roleId, String roleName) throws Exception {
        List<Map<String,Object>> RoleOne = null;
        try {
            RoleOne = sysRoleService.getRoleOne(roleId, roleName);
        } catch (Exception e) {
            logger.error("分页查询role表数据异常" + e.getMessage());
        }
        return RoleOne;
    }
    /**
     * 生成角色编码
     *
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/role/getRoleCode")
    public String getRoleCode(String roleId, String roleName) throws Exception {
        String totalCount = sysRoleService.getRoleCount();
        int code = Integer.parseInt(totalCount.substring(4));
        code = code + 1;
        String roleCode = null;
        if(code < 10){
            roleCode = "ROLE"+"00"+code;
        }else if(code > 9 && code < 100){
            roleCode = "ROLE"+"0"+code;
        }else if(code > 99){
            roleCode = "ROLE"+code;
        }
        return roleCode;
    }



    /**
     * 新增角色信息
     *
     * @param SysRoleEntity
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/role/insertRole")
    @ApiOperation("新增角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysRoleEntity", value = "SysRoleEntity", required = true, paramType = "SysRoleEntity")
    })
    public SysRole insertRole(@RequestBody SysRole SysRoleEntity) throws Exception {
        try {
            SysRoleEntity.setRoleId(getUUID());
            //SysRoleEntity.setInitRoleId(SysRoleEntity.getRoleId());
            SysRoleEntity.setRoleState("1");
            SysRoleEntity.setRole("ADMIN");
            SysRoleEntity.setCreateTime(TimeHelper.getCurrentTime());
//            String roleName = SysRoleEntity.getRoleName();
//            SysRoleEntity.setRoleName(roleName);
//            String roleDescription = SysRoleEntity.getRoleDescription();
//            SysRoleEntity.setRoleDescription(roleDescription);
//            int totalCount = sysRoleService.roleCount();
//            totalCount = totalCount + 1;
//            if(totalCount < 10){
//                SysRoleEntity.setRoleCode("ROLE"+"00"+totalCount);
//            }else if(totalCount > 9 && totalCount < 100){
//                SysRoleEntity.setRoleCode("ROLE"+"0"+totalCount);
//            }else if(totalCount > 99){
//                SysRoleEntity.setRoleCode("ROLE"+totalCount);
//            }
            sysRoleService.addRole(SysRoleEntity);
            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("SysRoleEntity",SysRoleEntity);
            dataSyncService.addOrUpdateRoleBatch(paraMap);
            //通知消息
            List<String> appCodeList = new ArrayList<>();
            appCodeList.add(SysRoleEntity.getAppCode());
            List<String> paraList = new ArrayList<>();
            paraList.add("roleInfo");
            noticeService.noticeUser(appCodeList,paraList);
        } catch (Exception e) {
            logger.error("新增角色信息异常：" + e.getMessage());
        }
        return SysRoleEntity;
    }

    /**
     * 编辑角色信息
     *
     * @param SysRoleEntity
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/role/updateRole")
    @ApiOperation("编辑角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysRoleEntity", value = "SysRoleEntity", required = true, paramType = "SysRoleEntity")
    })
    public SysRole updateRole(@RequestBody SysRole SysRoleEntity) throws Exception {
        try {
            SysRoleEntity.setCreateTime(TimeHelper.getCurrentTime());
            sysRoleService.editRole(SysRoleEntity);

            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("SysRoleEntity",SysRoleEntity);
            dataSyncService.addOrUpdateRoleBatch(paraMap);
            //通知消息
            List<String> appCodeList = new ArrayList<>();
            appCodeList.add(SysRoleEntity.getAppCode());
            List<String> paraList = new ArrayList<>();
            paraList.add("roleInfo");
            noticeService.noticeUser(appCodeList,paraList);
        } catch (Exception e) {
            logger.error("编辑角色信息异常：" + e.getMessage());
        }
        return SysRoleEntity;
    }

//    /**
//     * 删除角色业务校验
//     *
//     * @param roleIds
//     * @return
//     * @throws Exception
//     */
//    @PostMapping(value = "/role/roleDeleteCheck")
//    @ApiOperation("删除角色业务校验")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "roleIds", value = "roleIds", required = true, paramType = "List<String>")
//    })
//    public Map<String,Object> roleDeleteCheck(@RequestBody List<String> roleIds)  {
//        Map<String, Object> result = new HashMap<>(16);
//        try {
//            if (roleIds.size() > 0) {
//                for (int i = 0; i < roleIds.size(); i++) {
//                    SysRole sysRole = sysRoleService.findByRoleId(roleIds.get(i).trim());
//                    List<SysRoleAcctRel> sysRoleAcctRelList =  sysRoleAcctRelService.findByRoleId(sysRole.getRoleId());
//                    if(!sysRoleAcctRelList.isEmpty() && sysRoleAcctRelList != null){
//                        result.put("msg",  "请先删除该角色下的用户信息！");
//                        result.put("state",  "1");
//                    }else{
//                        result.put("state",  "0");
//                    }
//                }
//            }
//        } catch (Exception e) {
//            logger.error("删除角色业务校验异常：" + e.getMessage());
//        }
//        return result;
//    }

    /**
     * 删除角色信息
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/role/deleteRoles")
    @ApiOperation("删除角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "roleId", required = true, paramType = "String")
    })
    public Map<String,Object> deleteRoles(@RequestParam String roleId)  {
        Map<String, Object> result = new HashMap<>(16);
        try {
            int flag = sysRoleService.findRole(roleId);
            if(flag > 0){
//                result.put("code","0");
                result.put("msg",  "该角色已授权菜单无法删除！");
            }else{
                SysRole sysRole = sysRoleService.findByRoleId(roleId);
                sysRoleService.deleteRole(roleId);
//                result.put("code","1");
                result.put("msg",  "删除角色成功！");
                //同步删除
                dataSyncService.deleteRoleByRoleCode(sysRole.getRoleCode());

            }
        } catch (Exception e) {
            logger.error("删除角色异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 给角色授权
     *
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/role/authorizationByRoleId")
    @ApiOperation("给角色授权")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "param", value = "param", required = true, paramType = "String")
    })
    public Map<String, Object> authorizationByRoleId(@RequestBody String param) throws Exception {
        Map<String, Object> result = new HashMap<>(16);
        JSONObject jsonObject = JSONObject.parseObject(param);
        String roleId = jsonObject.getString("roleId");
        String platSelected = jsonObject.getString("platSelected");
        List<String> menuSelected = JsonUtil.readJsonList(jsonObject.getString("menuSelected"));
        //Map json = (Map) JSONObject.parse(param);
        //String roleId = json.get("roleId").toString();
        //String platSelected = (String) json.get("platSelected");
        //JSONArray menuSelected = json.get("menuSelected")
        sysRoleService.deleteMenusByRoleId(roleId);
        sysRoleService.deletePlatsByRoleId(roleId);
        int num = 0;
        for (int i = 0, len = menuSelected.size(); i < len; i++) {
            num += sysRoleService.insertPlatsByRoleId(getUUID(), platSelected, roleId,menuSelected.get(i).toString(), TimeHelper.getCurrentTime());
        }
        if (num > 0) {
            result.put("msg", "授权成功");
        } else {
            result.put("msg", "授权失败");
        }
        //通知消息
        List<String> appCodeList = new ArrayList<>();
        appCodeList.add(platSelected);
        List<String> paraList = new ArrayList<>();
        paraList.add("authorizationInfo");
        noticeService.noticeUser(appCodeList,paraList);
        return result;
    }

    /**
     * 获取角色已授权的菜单id和平台id
     *
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/role/getAuthorizationByRoleId")
    @ApiOperation("获取角色已授权的菜单id和平台id")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "roleId", required = true, paramType = "String")
    })
    public List<Map<String, Object>> getAuthorizationByRoleId(@RequestParam(value = "roleId") String roleId) throws Exception {
        return sysRoleService.getAuthorizationByRoleId(roleId);
    }

    /**
     * 获取授权树的数据
     *
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/role/getAuthorizeResources")
    @ApiOperation("获取授权树的数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String")
    })
    public List<Map<String, Object>> getAuthorizeResources(@RequestParam(value = "appCode") String appCode) throws Exception {
        List<Map<String, Object>> appOfTree = sysRoleService.getAppOfTree(appCode);
        List<Map<String, Object>> menusOfTree = sysRoleService.getMenusOfTree(appCode);
        for (Map<String, Object> map : appOfTree) {
            map.put("parentId", "");
        }
        for (Map<String, Object> map : menusOfTree) {
            if(map.get("parentId").equals("")||map.get("parentId") == null || map.get("parentId").equals("0")){
                map.put("parentId",appCode);
            }
            map.put("itemType", "menu");
        }
        appOfTree.addAll(menusOfTree);
        return appOfTree;
    }

    /**
     * 验证角色名是否重复
     * @param roleId
     * @param roleName
     * @return
     */
    @GetMapping("/role/checkRoleName")
    @ApiOperation("验证角色名是否重复")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "roleId", required = true, paramType = "String"),
            @ApiImplicitParam(name = "roleName", value = "roleName", required = true, paramType = "String")
    })
    public String checkRoleName(@RequestParam(value = "roleId") String roleId,@RequestParam(value = "roleName") String roleName) {
        String flag = "";
        String message = "";
        try {
            flag = sysRoleService.checkRoleName(roleId,roleName);
            if(StringHelper.isNotBlack(flag)){
                message = "该角色名称已重复！";
            }
        } catch (Exception e) {
            logger.error("验证角色名是否重复异常：" + e.getMessage());
        }
        return message;
    }

    /**
     * 根据用户主键获取用户角色
     * @param userId
     * @return
     */
    @GetMapping("/role/getUserRole")
    @ApiOperation("根据用户主键获取用户角色")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "userId", required = true, paramType = "String")
    })
    public List<String> getUserRole(String userId){
        List<SysRoleAcctRel> roleList = sysRoleAcctRelService.findByUserAcctId(userId);
        List<String> list=new ArrayList<>();
        for (SysRoleAcctRel sysRoleAcctRel:roleList) {
            list.add(sysRoleAcctRel.getRoleId());
        }
        return list;
    }


    @GetMapping("/role/getUserRoles")
    @ApiOperation("根据用户编码获取获取角色")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "userId", required = true, paramType = "String")
    })
    public List<String> getUserRoles(@RequestParam("userId")String userId){
        List<String> roleList = new ArrayList<>();
        try{
            roleList = sysRoleService.getRolesByUserId(userId);
        }catch (Exception ex){
            logger.error("根据用户编码获取获取角色异常：" + ex.getMessage());
        }
        return roleList;
    }

    @GetMapping("/role/getRoleByUserId")
    @ApiOperation("通过用户Id获取用户角色")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String")
    })
    public List<Map<String,Object>> getRoleByUserId(@RequestParam("userAcctId")String userAcctId){
        List<Map<String,Object>> retList = null;
        try{
            retList = sysRoleService.getRoleByUserId(userAcctId);
        }catch (Exception ex){
            logger.error("通过用户Id获取用户角色异常：" + ex.getMessage());
        }
        return retList;
    }
    /**
     * 获取角色树
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/role/getUserRoleTree")
    @ApiOperation("获取角色树")
    public Map<String, List<Map<String, Object>>> getUserRoleTree(String appCode) throws Exception {
        List<Map<String, Object>> userRoleTree = new ArrayList<>();
        Map<String, Object> result = new HashMap<>(16);
        try {
            String[] appCodes = {};
            if(appCode != null && appCode != ""){
                appCodes = appCode.split(",");
            }
            userRoleTree = sysRoleService.getUserRoleTree(appCodes);
        } catch (Exception e) {
            logger.error("获取角色树数据异常" + e.getMessage());
        }
        if (!CollectionUtils.isEmpty(userRoleTree)){
            Iterator<Map<String, Object>> iterator = userRoleTree.iterator();
            while (iterator.hasNext()){
                Map<String, Object> next = iterator.next();
                if (null == next.get("name")){
                    iterator.remove();
                }
            }
            /*for (Map<String, Object> map : userRoleTree){
                if (null == map.get("name")){
                    userRoleTree.remove(map);
                }
            }*/
        }
        Map<String, List<Map<String, Object>>> groupMap = userRoleTree.stream().collect(Collectors.groupingBy(x->x.get("name").toString()));
        return groupMap;
    }

    @GetMapping("/role/getRoleAreaName")
    @ApiOperation("获取角色所属地区名称")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "角色id", required = true, paramType = "String")
    })
    public String getRoleAreaName(@RequestParam("roleId")String roleId){
        String areaName = "";
        try{
            areaName = sysRoleService.getRoleAreaName(roleId);
        }catch (Exception ex){
            logger.error("获取角色所属地区名称异常：" + ex.getMessage());
        }
        return areaName;
    }
}
