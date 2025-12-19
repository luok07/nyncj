package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.model.SysAcctApplicationRel;
import com.zdww.agro.manager.service.*;
import com.zdww.agro.manager.utils.UUIDTool;
import com.zdww.agro.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.sql.Time;
import java.util.*;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * 数据资源管理 - 系统管理 - 账号管理
 *
 * @author fqc
 * @date 2021/8/4 17:03
 */
@RestController
public class SysAccountSyncController {
    private final static Integer USER_BIRTHDAY_LENGTH = 10;
    @Autowired
    static RestTemplate restTemplate = new RestTemplate();
    @Autowired
    RedisTemplate<Object, Object> redisTemplate;
    private Logger logger = LoggerFactory.getLogger(SysAccountSyncController.class);
    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;
    @Resource(name = "sysRoleAcctRelServiceImpl")
    private SysRoleAcctRelService sysRoleAcctRelService;
    @Resource(name = "sysRoleServiceImpl")
    private SysRoleService sysRoleService;
    @Resource(name = "sysMenuServiceImpl")
    private SysMenuService sysMenuService;
    @Resource(name = "mechanismServiceImpl")
    private SysMechanismService sysMechanismService;
    @Autowired
    private SysAreaManageService sysAreaManageService;
    @Autowired
    private SysAccountMiddleService sysAccountMiddleService;
    @Autowired
    private SysAcctApplicationRelService sysAcctApplicationRelService;
    /*****************************************************外部接口-start***************************************************************/
    @GetMapping("/user/getSyncUserList")
    @ApiOperation("外部应用通过应用编码获取该应用所有用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "string")

    })
    public List<Map<String,Object>> getSyncUserList(String appCode,String createDate) {
        logger.info("外部应用通过应用编码获取该应用所有用户信息appCode====="+appCode);
        logger.info("外部应用通过应用编码获取该应用所有用户信息createDate====="+createDate);
        List<Map<String, Object>> retList = null;
        try {
            String areaCode = "";
            retList = sysAccountService.getSyncAccountList(appCode,createDate);
            logger.info("用户表获取到了======="+retList.size());
            if(CollectionUtils.isEmpty(retList)){
                retList = sysAccountService.getAccountByAppCodeAndCreateDate(appCode,createDate);
                logger.info("同步表获取到了======="+retList.size());
                if(retList != null && !CollectionUtils.isEmpty(retList)){
                    for(Map map : retList){
                        areaCode = sysAccountService.getAreaCodeByUserId(map.get("userAcctId").toString());
                        map.put("areaCode",areaCode);
                    }
                }
            }else{
                for(Map map : retList){
                    areaCode = sysAccountService.getAreaCodeByUserId(map.get("userAcctId").toString());
                    map.put("areaCode",areaCode);
                }
            }
        } catch (Exception e) {
            logger.error("外部应用通过应用编码获取该应用所有用户信息异常：" + e.getMessage());
        }
        return retList;

    }

    @GetMapping("/user/getSyncUserOne")
    @ApiOperation("外部应用通过应用编码与登录账号获取单个用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string")
    })
    public Map<String,Object> getSyncUserOne(String appCode,String loginAccount) {
        Map<String, Object> retMap = null;
        try {
            retMap = sysAccountService.getSyncAccountOne(appCode,loginAccount);
            if(CollectionUtils.isEmpty(retMap)){
                retMap = sysAccountService.getSysAccountByLoginName(loginAccount);
            }
        } catch (Exception e) {
            logger.error("外部应用通过应用编码与登录账号获取单个用户信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping("/user/batchInsertOrUpdateUser")
    @ApiOperation("外部应用批量插入或更新用户数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> batchInsertOrUpdateUser(@RequestBody JSONObject paramsMap) {
        Map<String, Object> retMap = new HashMap<>();
        Map<String, Object> dataMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String createDate = paramsMap.getString("createDate");
            List<Map<String,Object>> userList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for(Map<String,Object> map : userList){
                Map<String,Object> userMap = sysAccountService.getSysAccountByLoginAccount(map.get("loginAccount").toString());
                //Map<String,Object> userMap = sysAccountService.getSyncAccountOne(appCode,map.get("loginAccount").toString());
                if(userMap == null){
                    map.put("appCode",appCode);
                    map.put("createDate",TimeHelper.getCurrentTime());
                    map.put("userId",UUIDTool.getUUID());
                    map.put("userState","1");
                    map.put("delState","0");
                    map.put("userType","3");
                    dataMap = insertUserRoleOrMechanismRelList(map,appCode);
                    if(dataMap != null && (int)dataMap.get("code") != 1){
                        return dataMap;
                    }else{
                        List<Map<String,String>> roleList = (List<Map<String,String>>)dataMap.get("roleList");
                        List<Map<String,String>> mechanismList = (List<Map<String,String>>)dataMap.get("mechanismList");
                        sysRoleAcctRelService.insertRoleAcctRel(roleList);
                        sysRoleAcctRelService.insertMechanismAcctRel(mechanismList);
                        String areaCode = map.get("areaCode") == null ? "" : map.get("areaCode").toString();
                        if(!StringUtils.isEmpty(areaCode)){
                            Map<String,String> areaMap = (Map<String,String>)dataMap.get("area");
                            sysAccountService.saveUserAreaRel(getUUID(), map.get("userId").toString(),areaMap.get("areaId"));
                        }
                    }
                    //map.put("loginPassword","{bcrypt}" + new BCryptPasswordEncoder().encode("szsn@123"));
                    //保存用户信息
                    map.put("isSuzhoudao","0");
                    //sysAccountService.insertAccountMiddle(map);
                    sysAccountService.insertAccount(map);
                    SysAcctApplicationRel sysAcctApplicationRel = new SysAcctApplicationRel();
                    sysAcctApplicationRel.setAcctApplicationId(getUUID());
                    sysAcctApplicationRel.setAppCode(appCode);
                    sysAcctApplicationRel.setUserAcctId(map.get("userId").toString());
                    List<SysAcctApplicationRel> relList = new ArrayList<>();
                    relList.add(sysAcctApplicationRel);
                    logger.trace("appCode---------------trace-----------------"+appCode);
                    logger.info("appCode---------------info-----------------"+appCode);
                    sysAcctApplicationRelService.saveUserApplication(relList);
                }else{
                    map.put("updateTime", TimeHelper.getCurrentTime());
                    map.put("appCode",appCode);
                    map.put("userId",userMap.get("userAcctId"));
                    dataMap = insertUserRoleOrMechanismRelList(map,appCode);
                    if(dataMap != null && (int)dataMap.get("code") != 1){
                        return dataMap;
                    }else{
                        //删除用户角色关系
                        sysRoleAcctRelService.deleteUserRoleRel(userMap.get("userAcctId").toString());
                        //删除用户机构关系
                        sysRoleAcctRelService.deleteUserMechanismRel(userMap.get("userAcctId").toString());
                        //删除用户区划关系
                        sysAccountService.deleteUserAreaRel(userMap.get("userAcctId").toString());
                        List<Map<String,String>> roleList = (List<Map<String,String>>)dataMap.get("roleList");
                        List<Map<String,String>> mechanismList = (List<Map<String,String>>)dataMap.get("mechanismList");
                        String areaCode = map.get("areaCode") == null ? "" : map.get("areaCode").toString();
                        if(!StringUtils.isEmpty(areaCode)){
                            Map<String,String> areaMap = (Map<String,String>)dataMap.get("area");
                            sysAccountService.saveUserAreaRel(getUUID(), map.get("userAcctId").toString(),areaMap.get("areaId"));
                        }
                        sysRoleAcctRelService.insertRoleAcctRel(roleList);
                        sysRoleAcctRelService.insertMechanismAcctRel(mechanismList);
                    }
                    //更新用户信息
                    //sysAccountService.updateMiddleAccount(map);
                    sysAccountService.updateAccountById(map);

                }
            }
            retMap.put("code",1);
            retMap.put("msg","保存成功");
        } catch (Exception e) {
            retMap.put("code",0);
            retMap.put("msg","保存失败");
            logger.error("外部应用插入用户信息异常：" + e.getMessage());
        }
        return retMap;
    }

    private Map<String,Object> insertUserRoleOrMechanismRelList(Map<String,Object> map,String appCode) throws Exception{
        Map<String,Object> retMap = new HashMap<>();
        //保存用户与角色关系
        String roleId = map.get("roleId") == null ? "" : map.get("roleId").toString();
        if(!StringUtils.isEmpty(roleId)){
            List<Map<String,String>> roleList = new ArrayList<>();
            if(roleId.contains(",")){
                String[] roleArr = roleId.split(",");
                int roleLen = roleArr.length;
                for(int i=0;i<roleLen;i++){
                    Map<String,Object> role = sysRoleService.getRoleByInitRoleIdAndAppCode(roleArr[i],appCode);
                    if(role != null){
                        Map<String,String> roleMap = new HashMap<>();
                        roleMap.put("userRoleRelId", UUIDTool.getUUID());
                        roleMap.put("userAcctId",map.get("userId").toString());
                        roleMap.put("roleId",role.get("ROLE_ID").toString());
                        roleList.add(roleMap);
                    }else{
                        retMap.put("code",2);
                        retMap.put("msg","角色为空，请先同步角色信息");
                        return retMap;
                    }
                }
            }else{
                Map<String,Object> role = sysRoleService.getRoleByInitRoleIdAndAppCode(roleId,appCode);
                if(role != null){
                    Map<String,String> roleMap = new HashMap<>();
                    roleMap.put("userRoleRelId", UUIDTool.getUUID());
                    roleMap.put("userAcctId",map.get("userId").toString());
                    roleMap.put("roleId",role.get("ROLE_ID").toString());
                    roleList.add(roleMap);
                }else{
                    retMap.put("code",2);
                    retMap.put("msg","角色为空，请先同步角色信息");
                    return retMap;
                }

            }
            retMap.put("code",1);
            retMap.put("roleList",roleList);
            //sysRoleAcctRelService.insertRoleAcctRel(roleList);

        }else{
            retMap.put("code",2);
            retMap.put("msg","角色为空，请先同步角色信息");
            return retMap;
        }
        //保存用户与机构关系
        String mechanismId = map.get("mechanismId") == null ? "" : map.get("mechanismId").toString();
        if(!StringUtils.isEmpty(mechanismId)){
            List<Map<String,String>> mechanismList = new ArrayList<>();
            if(mechanismId.contains(",")){
                String[] mechanismArr = mechanismId.split(",");
                int mechanismLen = mechanismArr.length;
                for(int i=0;i<mechanismLen;i++){
                    Map<String,Object> deptMap = sysMechanismService.getMechanismByDeptIdAndAppCode(mechanismArr[i],appCode);
                    if(deptMap != null){
                        Map<String,String> mechanismMap = new HashMap<>();
                        mechanismMap.put("userMechanismRelId", UUIDTool.getUUID());
                        mechanismMap.put("userAcctId",map.get("userId").toString());
                        mechanismMap.put("mechanismId",deptMap.get("MECHANISM_ID").toString());
                        mechanismList.add(mechanismMap);
                    }else{
                        retMap.put("code",2);
                        retMap.put("msg","机构为空，请先同步机构信息");
                        return retMap;
                    }

                }
            }else{
                Map<String,Object> deptMap = sysMechanismService.getMechanismByDeptIdAndAppCode(mechanismId,appCode);
                if(deptMap != null){
                    Map<String,String> mechanismMap = new HashMap<>();
                    mechanismMap.put("userMechanismRelId", UUIDTool.getUUID());
                    mechanismMap.put("userAcctId",map.get("userId").toString());
                    mechanismMap.put("mechanismId",deptMap.get("MECHANISM_ID").toString());
                    mechanismList.add(mechanismMap);
                }else{
                    retMap.put("code",2);
                    retMap.put("msg","机构为空，请先同步机构信息");
                    return retMap;
                }

            }
            retMap.put("code",1);
            retMap.put("mechanismList",mechanismList);
            //sysRoleAcctRelService.insertMechanismAcctRel(mechanismList);

        }else{
            retMap.put("code",2);
            retMap.put("msg","机构为空，请先同步机构信息");
            return retMap;
        }
        //用户与行政区关系
        String areaCode = map.get("areaCode") == null ? "" : map.get("areaCode").toString();
        if(!StringUtils.isEmpty(areaCode)){
            Map<String,Object> areaMap = sysAreaManageService.getSyncAreaOne(appCode,areaCode);
            if(areaMap != null){
                Map<String,String> newAreaMap = new HashMap<>();
                newAreaMap.put("areaRelId",UUIDTool.getUUID());
                newAreaMap.put("userAcctId",map.get("userId").toString());
                newAreaMap.put("areaId",areaMap.get("areaId").toString());
                retMap.put("code",1);
                retMap.put("area",newAreaMap);
            }else{
                retMap.put("code",2);
                retMap.put("msg","地区区划编号为空，请先同步地区编号信息");
                return retMap;
            }

        }
        return retMap;
    }

    @PostMapping("/user/deleteUser")
    @ApiOperation("外部应用删除用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string")
    })
    public Map<String,Object> deleteUser(String appCode,String loginAccount) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            sysAccountService.deleteUser(appCode,loginAccount);
            retMap.put("code",1);
            retMap.put("msg","删除成功");
        } catch (Exception e) {
            retMap.put("code",0);
            retMap.put("msg","删除失败");
            logger.error("外部应用插入用户信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @GetMapping("/user/getInfoOfUser")
    @ApiOperation("通过用户账号获取用户、角色、菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string")
    })
    public Map<String,Object> getInfoOfUser(String appCode,String loginAccount) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            Map<String, Object> userMap = sysAccountService.getSyncAccountInfo(appCode,loginAccount);
            if(CollectionUtils.isEmpty(userMap)){
                userMap = sysAccountService.getSysAccountByLoginAccount(loginAccount);
            }
            List<Map<String, Object>> roleList = new ArrayList<>();
            List<Map<String, Object>> deptList = new ArrayList<>();
            if(!CollectionUtils.isEmpty(userMap)){
                roleList = sysRoleService.getSyncRoleByUserId(userMap.get("userAcctId").toString(),appCode);
                deptList = sysMechanismService.getSyncMechanismByUserId(userMap.get("userAcctId").toString(),appCode);
            }
            retMap.put("user",userMap);
            retMap.put("role",roleList);
            retMap.put("dept",deptList);
        } catch (Exception e) {
            logger.error("通过用户账号获取用户及角色、菜单信息异常：" + e.getMessage());
        }
        return retMap;
    }
    @GetMapping("/user/saves")
    public Map<String,Object> saves(){
        List<Map<String,Object>> list = new ArrayList<>();
        Map<String,Object> map = new HashMap<>();
        map.put("userAcctId","343434");
        map.put("loginAccount","AAAAAAA");
        map.put("userName","BBBBBBBB");
        map.put("loginPassword","3r3r43r");
        map.put("roleId","1227603");
        map.put("mechanismId","10014578");
        list.add(map);

        JSONObject json = new JSONObject();
        json.put("appCode","AM1424668036442492928");
        json.put("createDate","cccccccc");
        json.put("dataList",list);

        return batchInsertOrUpdateUser(json);
    }

    /****************************苏周到同步用户**********************************/
//    @PostMapping("/user/insertUsers")
//    @ApiOperation("苏周到同步用户")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
//    })
//    public Map<String,Object> insertUsers(@RequestBody JSONObject paramsMap) {
//        String mobile = paramsMap.getString("mobile");
//        String nickname = paramsMap.getString("nickname");
//        String sex = paramsMap.getString("sex");
//        String name = paramsMap.getString("name");
//        Map<String,Object> retMap = new HashMap<>();
//        try{
//            Map<String,Object> userMap = sysAccountMiddleService.selectMiddleAccountByLoginAccount(mobile, Contants.IS_SUZHOUDAO);
//            Map<String,Object> userMap = sysAccountService.getUserInfoByLoginAccount(mobile);
//            if(userMap != null){
//                retMap.put("code",0);
//                retMap.put("message","该用户已存在");
//                return retMap;
//            }
//            Map<String,Object> newMap = new HashMap<>();
//            newMap.put("appCode","");
//            newMap.put("createDate", TimeHelper.getCurrentTime());
//            newMap.put("userId",UUIDTool.getUUID());
//            newMap.put("loginPassword","{bcrypt}" + new BCryptPasswordEncoder().encode("szsn@123"));
//            newMap.put("loginAccount",mobile);
//            if(name == null || "".equals(name)){
//                name = nickname;
//            }
//            if("0".equals(sex)){
//                sex = "2";
//            }
//            newMap.put("userName",name);
//            newMap.put("userSex",sex);
//            newMap.put("userTel",mobile);
//            newMap.put("isSuzhoudao","1");
//            sysAccountService.insertAccountMiddle(newMap);
//            retMap.put("code",1);
//            retMap.put("message","用户同步成功");
//        }catch (Exception e){
//            logger.error("苏周到同步用户异常：" + e.getMessage());
//            retMap.put("code",0);
//            retMap.put("message","用户同步失败");
//        }
//        return retMap;
//    }

    @PostMapping("/user/insertUsers")
    @ApiOperation("苏周到同步用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> insertUsers(@RequestBody JSONObject paramsMap) {
        String mobile = paramsMap.getString("mobile");
        String nickname = paramsMap.getString("nickname");
        String sex = paramsMap.getString("sex");
        String name = paramsMap.getString("name");
        Map<String,Object> retMap = new HashMap<>();
        try{
            Map<String,Object> userMap = sysAccountService.getUserInfoByLoginAccount(mobile);
            if(userMap != null){
                retMap.put("code",0);
                retMap.put("message","该用户已存在");
                return retMap;
            }
            Map<String,Object> newMap = new HashMap<>();
            newMap.put("createDate", TimeHelper.getCurrentTime());
            newMap.put("userId",UUIDTool.getUUID());
            newMap.put("loginPassword","{bcrypt}" + new BCryptPasswordEncoder().encode("szsn@123"));
            newMap.put("loginAccount",mobile);
            if(name == null || "".equals(name)){
                name = nickname;
            }
            if("0".equals(sex)){
                sex = "2";
            }
            newMap.put("userName",name);
            newMap.put("userSex",sex);
            newMap.put("userTele",mobile);
            newMap.put("userType","3");
            newMap.put("delState","0");
            newMap.put("userState","1");
            newMap.put("isSuzhoudao","1");
            sysAccountService.insertAccount(newMap);
            retMap.put("code",1);
            retMap.put("message","用户同步成功");
        }catch (Exception e){
            logger.error("苏周到同步用户异常：" + e.getMessage());
            retMap.put("code",0);
            retMap.put("message","用户同步失败");
        }
        return retMap;
    }
    @GetMapping("/user/getUserByPhone")
    @ApiOperation("第三方获取用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "phoneNumber", value = "phoneNumber", required = true, paramType = "String"),
    })
    public Map<String,Object> getUserByPhone(String phoneNumber) {
        Map<String,Object> retMap = new HashMap<>();
        try{
            //Map<String,Object> userMap = sysAccountMiddleService.selectMiddleAccountByLoginAccount(phoneNumber, Contants.IS_SUZHOUDAO);
            Map<String,Object> userMap = sysAccountService.getUserInfoByLoginAccount(phoneNumber);
            retMap.put("data",userMap);
            retMap.put("code",1);
            retMap.put("message","获取用户成功");
        }catch (Exception e){
            logger.error("第三方获取用户信息异常：" + e.getMessage());
            retMap.put("code",0);
            retMap.put("message","获取用户失败");
        }
        return retMap;
    }

    @GetMapping("/user/inserUser1")
    public Map<String,Object> inserUser1() {
        Map<String,Object> dataMap = new HashMap<>();
        List<Map<String,Object>> dataList = new ArrayList<>();
        String appCode = "AM1589851652289073152";
        String createData = "2022-11-15";
        dataMap.put("appCode",appCode);
        dataMap.put("createDate",createData);
        Map<String,Object> map = new HashMap<>();
        //map.put("appCode",appCode);
        //map.put("createData",createData);
        map.put("userId",UUIDTool.getUUID());
        map.put("userAcctId","35b519736785433e80bb8fa5ddcee29d");
        map.put("loginAccount","xinxi");
        map.put("userName","信息");
        //map.put("loginPassword","222");
        map.put("roleId","1376781427814723585");
        map.put("mechanismId","1");
        map.put("userSex","0");
        map.put("userTel","13908483746");
        map.put("userEmail","13908483746@qq.com");
        dataList.add(map);
        dataMap.put("dataList",dataList);
        JSONObject jsonObject = new JSONObject(dataMap);
        Map<String,Object> retMap = batchInsertOrUpdateUser(jsonObject);
        return retMap;

    }
}
