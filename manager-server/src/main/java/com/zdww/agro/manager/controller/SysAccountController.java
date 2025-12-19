package com.zdww.agro.manager.controller;

import cn.hutool.core.util.StrUtil;
import com.zdww.agro.manager.model.*;
import com.zdww.agro.manager.service.*;
import com.zdww.agro.manager.utils.*;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.*;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * 数据资源管理 - 系统管理 - 账号管理
 *
 * @author lixr
 */
@RestController
public class SysAccountController {
    private final static Integer USER_BIRTHDAY_LENGTH = 10;
    @Autowired
    static RestTemplate restTemplate = new RestTemplate();
    @Autowired
    RedisTemplate<Object, Object> redisTemplate;
    private Logger logger = LoggerFactory.getLogger(SysAccountController.class);
    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;
    @Resource(name = "sysAccountMiddleService")
    private SysAccountMiddleService sysAccountMiddleService;
    @Resource(name = "sysRoleServiceImpl")
    private SysRoleService sysRoleService;
    @Resource(name = "sysPlatformInfoServiceImpl")
    private SysPlatformInfoService sysPlatformInfoService;
    @Resource(name = "sysParameterServiceImpl")
    private SysParameterService sysParameterService;
    @Resource(name = "mechanismServiceImpl")
    private SysMechanismService mechanismService;
    @Resource(name = "sysAcctApplicationRelServiceImpl")
    private SysAcctApplicationRelService sysAcctApplicationRelService;
    @Resource(name = "dataSyncService")
    private DataSyncService dataSyncService;
    @Resource(name = "sysUserGroupServiceImpl")
    private SysUserGroupService sysUserGroupService;
    @Resource(name = "mechanismServiceImpl")
    private SysMechanismService sysMechanismService;
    @Autowired
    private SyncAcctRelService syncAcctRelService;
    @Autowired
    private NoticeService noticeService;
    /***************************************************用户管理列表操作-start*****************************************************************/

    /**
     * 获取用户账户列表
     *
     * @param map
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/accountList")
    @ApiOperation("查询用户列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "map",//参数名字
                    value = "这是一个添加的对象",//参数的描述
                    required = true,//是否必须传参数，true是
                    paramType = "body")//参数类型 body代表json
    })
    public PageResult accountList(@RequestBody Map<String, Object> map) throws Exception {
        int page = 0;
        int pageSize = 0;
        String loginAccount = "";
        String userState = "";
        String userName = "";
        if(map.containsKey("page")){
            page = Integer.parseInt(map.get("page").toString());
        }
        if(map.containsKey("pageSize")){
            pageSize = Integer.parseInt(map.get("pageSize").toString());
        }
        if(map.containsKey("loginAccount")){
            loginAccount = map.get("loginAccount").toString();
        }
        if(map.containsKey("userName")){
            userName = map.get("userName").toString();
        }

        if(map.containsKey("userState")){
            userState = map.get("userState").toString();
        }

        PageResult pageResult = new PageResult();
        try {
            //查询用户列表
            List<SysAccount> accountList = sysAccountService.accountList(loginAccount, pageSize, page * pageSize, userState,userName);
            if(!CollectionUtils.isEmpty(accountList)){
                for(SysAccount sysAccount : accountList){
                    StringBuilder roleSb = new StringBuilder();
                    StringBuilder syncAccountSb = new StringBuilder();
                    StringBuilder appSb = new StringBuilder();
                    StringBuilder mechanismSb = new StringBuilder();
                    if(!CollectionUtils.isEmpty(sysAccount.getSysRoles())){
                        int a = 0;
                        for(SysRole sysRole : sysAccount.getSysRoles()){
                            a ++;
                            if(a == sysAccount.getSysRoles().size()){
                                roleSb.append(sysRole.getRoleName());
                            }else{
                                roleSb.append(sysRole.getRoleName()).append(",");
                            }

                        }
                    }
                    if(!CollectionUtils.isEmpty(sysAccount.getSysAccountMiddles())){
                        int b = 0;
                        for(SysAccountMiddle sysAccountMiddle : sysAccount.getSysAccountMiddles()){
                            b ++;
                            if(b == sysAccount.getSysAccountMiddles().size()){
                                syncAccountSb.append(sysAccountMiddle.getSyncUserName());
                            }else{
                                syncAccountSb.append(sysAccountMiddle.getSyncUserName()).append(",");
                            }

                        }
                    }
                    if(!CollectionUtils.isEmpty(sysAccount.getApplicationEntities())){
                        int c = 0;
                        for(ApplicationEntity applicationEntity : sysAccount.getApplicationEntities()){
                            c ++;
                            if(c == sysAccount.getApplicationEntities().size()){
                                appSb.append(applicationEntity.getAppName());
                            }else{
                                appSb.append(applicationEntity.getAppName()).append(",");
                            }

                        }
                    }
                    if(!CollectionUtils.isEmpty(sysAccount.getMechanismEntities())){
                        int d = 0;
                        for(SysMechanismEntity sysMechanismEntity : sysAccount.getMechanismEntities()){
                            d ++;
                            if(d == sysAccount.getMechanismEntities().size()){
                                mechanismSb.append(sysMechanismEntity.getMechanismName());
                            }else{
                                mechanismSb.append(sysMechanismEntity.getMechanismName()).append(",");
                            }

                        }
                    }
                    String roleName = "--";
                    if(!"" .equals(roleSb.toString())){
                        roleName = roleSb.toString();
                    }
                    String acctName = "--";
                    if(!"".equals(syncAccountSb.toString())){
                        acctName = syncAccountSb.toString();
                    }
                    String appName = "--";
                    if(!"".equals(appSb.toString())){
                        appName = appSb.toString();
                    }
                    String mechanismName = "--";
                    if(!"".equals(mechanismSb.toString())){
                        mechanismName = mechanismSb.toString();
                    }
                    sysAccount.setRoleNames(roleName);
                    sysAccount.setSyncAccountNames(acctName);
                    sysAccount.setAppNames(appName);
                    sysAccount.setMechanismNames(mechanismName);
                }
            }
            List<SysAccount> countList = sysAccountService.accountList(loginAccount, 0, 0, userState,userName);
            pageResult.setData(accountList);
            pageResult.setTotalCount(countList.size());
        } catch (Exception e) {
            logger.error("获取用户账户列表异常：" + e.getMessage());
        }
        return pageResult;
    }


    /**
     * 查询同步用户列表
     * @param map
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/getMiddleAccount")
    @ApiOperation("查询同步用户列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "map", value = "这是一个map", required = true, paramType = "body")})
    public PageResult getMiddleAccount(@RequestBody Map<String, Object> map) throws Exception {
        int page = 0;
        int pageSize = 0;
        String loginAccount = "";
        String appCode = "";
        if(map.containsKey("page")){
            page = Integer.parseInt(map.get("page").toString());
        }
        if(map.containsKey("pageSize")){
            pageSize = Integer.parseInt(map.get("pageSize").toString());
        }
        if(map.containsKey("loginAccount")){
            loginAccount = map.get("loginAccount").toString();
        }

        if(map.containsKey("appCode")){
            appCode = map.get("appCode").toString();
        }
        PageResult pageResult = new PageResult();
        try{
            List<SysAccountMiddle> dataList = sysAccountService.getMiddleAccount(page*pageSize,pageSize,loginAccount,appCode);
            if(!CollectionUtils.isEmpty(dataList)){
                for(SysAccountMiddle sysAccountMiddle : dataList){
                    StringBuilder roleSb = new StringBuilder();
                    StringBuilder appSb = new StringBuilder();
                    StringBuilder mechanismSb = new StringBuilder();
                    if(!CollectionUtils.isEmpty(sysAccountMiddle.getSysRoles())){
                        int a = 0;
                        for(SysRole sysRole : sysAccountMiddle.getSysRoles()){
                            a ++;
                            if(a == sysAccountMiddle.getSysRoles().size()){
                                roleSb.append(sysRole.getRoleName());
                            }else{
                                roleSb.append(sysRole.getRoleName()).append(",");
                            }

                        }
                    }

                    if(!CollectionUtils.isEmpty(sysAccountMiddle.getMechanismEntities())){
                        int d = 0;
                        for(SysMechanismEntity sysMechanismEntity : sysAccountMiddle.getMechanismEntities()){
                            d ++;
                            if(d == sysAccountMiddle.getMechanismEntities().size()){
                                mechanismSb.append(sysMechanismEntity.getMechanismName());
                            }else{
                                mechanismSb.append(sysMechanismEntity.getMechanismName()).append(",");
                            }

                        }
                    }
                    if(!CollectionUtils.isEmpty(sysAccountMiddle.getApplicationEntities())){
                        int c = 0;
                        for(ApplicationEntity applicationEntity : sysAccountMiddle.getApplicationEntities()){
                            c ++;
                            if(c == sysAccountMiddle.getApplicationEntities().size()){
                                appSb.append(applicationEntity.getAppName());
                            }else{
                                appSb.append(applicationEntity.getAppName()).append(",");
                            }

                        }
                    }
                    String roleName = "--";
                    if(!"" .equals(roleSb.toString())){
                        roleName = roleSb.toString();
                    }
                    String mechanismName = "--";
                    if(!"".equals(mechanismSb.toString())){
                        mechanismName = mechanismSb.toString();
                    }
                    String appName = "--";
                    if(!"".equals(appSb.toString())){
                        appName = appSb.toString();
                    }
                    sysAccountMiddle.setRoleNames(roleName);
                    sysAccountMiddle.setMechanismNames(mechanismName);
                    sysAccountMiddle.setAppNames(appName);
                }
            }
            List<SysAccountMiddle> countList = sysAccountService.getMiddleAccount(0,0,loginAccount,appCode);
            pageResult.setData(dataList);
            pageResult.setTotalCount(countList.size());
        }catch (Exception e){
            logger.error("查询同步用户信息异常：" + e.getMessage());
        }
        return pageResult;
    }

    @GetMapping("/account/getAccountInfo")
    @ApiOperation("编辑查询用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户Id", required = true, paramType = "string"),
    })
    public Map<String,Object> getAccountInfo(@RequestParam(value = "userAcctId") String userAcctId){
        Map<String,Object> retMap = new HashMap<>();
        try{
            String mechanismName = "";
            String areaName = "";
            String areaId = "";
            List<Map<String,Object>> mechanismList = sysAccountService.getMechanismByUserId(userAcctId);
            for(int i=0;i<mechanismList.size();i++){
                if(i != mechanismList.size()-1){
                    mechanismName += mechanismList.get(i).get("MECHANISM_NAME") + ",";
                }else{
                    mechanismName += mechanismList.get(i).get("MECHANISM_NAME");
                }
            }
            Map<String,Object> areaMap = sysAccountService.getAreaByUserId(userAcctId);
            if(areaMap != null && !areaMap.isEmpty()){
                areaName = areaMap.get("area_name").toString();
                areaId = areaMap.get("area_id").toString();
            }
            SysAccount sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            retMap.put("mechanismName",mechanismName);
            retMap.put("areaName",areaName);
            retMap.put("areaId",areaId);
            retMap.put("sysAccount",sysAccount);
        }catch (Exception e){
            logger.error("查询用户信息异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 外部获取用户数据接口
     * @param appCode
     * @param mechanismId
     * @param roleId
     * @return
     */
    @GetMapping("/account/getAccountList")
    @ApiOperation("外部获取用户数据接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismId", value = "机构ID", required = true, paramType = "string"),
            @ApiImplicitParam(name = "roleId", value = "角色ID", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "创建日期", required = true, paramType = "string"),
    })
    public List<Map<String,Object>> getAccountList(@RequestParam(value = "appCode") String appCode,@RequestParam(value = "mechanismId") String mechanismId,@RequestParam(value = "roleId") String roleId,@RequestParam(value = "createDate") String createDate){
        List<Map<String,Object>>  userList = new ArrayList<>();
        try{
            userList = sysAccountService.getAccountList(appCode,mechanismId,roleId,createDate);
        }catch (Exception e){
            logger.error("查询用户信息异常：" + e.getMessage());
        }
        return userList;
    }

    /**
     * 向用户授权应用
     * @param appCodes
     * @param userAcctId
     * @return
     */
    @PostMapping("/account/authrizeApplication")
    @ApiOperation("向用户授权应用")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCodes", value = "app编码", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
            })
    public String authrizeApplication(@RequestBody List<String> appCodes,@RequestParam(value = "userAcctId") String userAcctId){
        String msg = "";
        try{
            List<SysAcctApplicationRel> relList = new ArrayList<>();
            if(!CollectionUtils.isEmpty(appCodes)){
                for(String str : appCodes){
                    SysAcctApplicationRel sysAcctApplicationRel = new SysAcctApplicationRel();
                    sysAcctApplicationRel.setAcctApplicationId(getUUID());
                    sysAcctApplicationRel.setAppCode(str);
                    sysAcctApplicationRel.setUserAcctId(userAcctId);
                    relList.add(sysAcctApplicationRel);
                }
            }
            sysAcctApplicationRelService.deleteByUserId(userAcctId);
            sysAcctApplicationRelService.saveUserApplication(relList);
            msg = "授权成功";
            //同步绑定
            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("codeList",appCodes);
            paraMap.put("userAcctId",userAcctId);
            dataSyncService.bindAppWithUserName(paraMap);

            //通知消息
            List<String> paraList = new ArrayList<>();
            paraList.add("accountInfo");
            noticeService.noticeUser(appCodes,paraList);
        }catch (Exception e){
            msg = "授权失败";
            logger.error("账号授权应用异常：" + e.getMessage());
        }
        return msg;
    }
    @GetMapping("/account/getAppInfoByAppName")
    @ApiOperation("获取云平台的应用信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "appName", value = "应用名称", required = true, paramType = "string")})
    public Map<String,Object> getAppInfoByAppName(@RequestParam(value = "appName") String appName){
        Map<String,Object>  appMap = new HashMap<>();
        try{
            appMap = sysAccountService.getAppInfoByAppName(appName);
        }catch (Exception e){
            logger.error("获取云平台的应用信息异常：" + e.getMessage());
        }
        return appMap;
    }

    /**
     * 获取用户已授权的应用
     * @param userAcctId
     * @return
     */
    @GetMapping("/account/getAuthrizeApplication")
    @ApiOperation("获取用户已授权的应用")
    @ApiImplicitParams({@ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")})
    public List<String> getAuthrizeApplication(@RequestParam(value = "userAcctId") String userAcctId){
        List<String>  appCodes = new ArrayList<>();
        try{
            appCodes = sysAcctApplicationRelService.getAuthrizeApplication(userAcctId);
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return appCodes;
    }

    /**
     * 给用户分配用户组保存
     * @param userGroupCodes
     * @param userAcctId
     * @return
     */
    @PostMapping("/account/distributeUserGroup")
    @ApiOperation("给用户分配用户组保存")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userGroupCodes", value = "用户组编码", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public String distributeUserGroup(@RequestBody List<String> userGroupCodes,@RequestParam(value = "userAcctId") String userAcctId){
        String msg = "";
        try{
            List<Map<String,Object>> relList = new ArrayList<>();
            if(!CollectionUtils.isEmpty(userGroupCodes)){
                for(String str : userGroupCodes){
                    Map<String,Object> userGroupMap = new HashMap<>();
                    userGroupMap.put("userGroupCode",str);
                    userGroupMap.put("userAcctId",userAcctId);
                    userGroupMap.put("createTime",TimeHelper.getCurrentTime());
                    userGroupMap.put("updateTime",TimeHelper.getCurrentTime());
                    relList.add(userGroupMap);
                }
            }
            sysUserGroupService.deleteByUserId(userAcctId);
            sysUserGroupService.saveUserGroupBinding(relList);
            msg = "分配用户组成功";
            //同步绑定用户组
            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("sysAccount",new SysAccount());
            paraMap.put("roleList",new ArrayList<>());
            paraMap.put("mechanismList",new ArrayList<>());
            paraMap.put("userAcctId",userAcctId);
            paraMap.put("distributeUserGroup",true);
            dataSyncService.accountSync(paraMap);
        }catch (Exception e){
            msg = "分配用户组失败";
            logger.error("账号分配用户组异常：" + e.getMessage());
        }
        return msg;
    }
    /**
     * 绑定标准账号与同步账号
     * @param middleAcctId
     * @param newAcctId
     */
    @PostMapping("/account/bindAccount")
    @ApiOperation("绑定标准账号与同步账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "middleAcctId", value = "这是一个字符串", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public Map<String,Object> bindAccount(@RequestParam("middleAcctId") String middleAcctId,@RequestParam("newAcctId") String newAcctId){
        Map<String,Object> retMap = new HashMap<>();
        try{
            sysAccountService.saveBindAccount(getUUID(),middleAcctId,newAcctId);
            retMap.put("code",1);
            retMap.put("msg","绑定成功");
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","绑定失败");
            logger.error("绑定标准账号与同步账号异常：" + e.getMessage());
        }
        return retMap;
    }

    /**
     * 获取应用
     * @return
     */
    @GetMapping("/account/getApplicationInfoList")
    @ApiOperation("获取应用")
    public List<Map<String,Object>> getApplicationInfoList() {
        List<Map<String,Object>> applicationList = null;
        try {
            applicationList = sysAccountService.getApplicationInfoList();
        } catch (Exception e) {
            logger.error("查询应用信息异常：" + e.getMessage());
        }
        return applicationList;
    }
    /***
     *
     * @param loginAccount
     * @return
     */
    @GetMapping("/account/getAccountByloginAccount")
    @ApiOperation("查询单个用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "登陆账户", required = true, paramType = "string")})
    public Map<String,Object> getAccountByloginAccount(@RequestParam("loginAccount") String loginAccount) {
        Map<String,Object> sysAccountMap = null;
        try {
            String mechanismName = "";
            String mechanismId = "";
            String mechanismCode = "";
            String areaCode = "";
            sysAccountMap = sysAccountService.getSysAccountByLoginAccount(loginAccount);
            if(sysAccountMap == null){
                sysAccountMap = sysAccountMiddleService.selectMiddleAccountByLoginAccount(loginAccount,Contants.IS_SUZHOUDAO);
                if(sysAccountMap != null){
                    sysAccountMap.put("userType","3");
                }
            }
            if(!CollectionUtils.isEmpty(sysAccountMap)){
                List<SysMechanismEntity> mechanismList = sysMechanismService.getMechanismByUserId(sysAccountMap.get("userAcctId").toString());
                if(!CollectionUtils.isEmpty(mechanismList)){
                    mechanismName = mechanismList.get(0).getMechanismName();
                    mechanismId = mechanismList.get(0).getMechanismId();
                    mechanismCode = mechanismList.get(0).getMechanismCode();
                }
                sysAccountMap.put("mechanismName",mechanismName);
                sysAccountMap.put("mechanismId",mechanismId);
                sysAccountMap.put("mechanismCode",mechanismCode);
            }
            areaCode = (String) sysAccountMap.get("areaCode");
            if (StringUtils.isNotEmpty(areaCode)){
                String fullAreaCode = StrUtil.fillAfter(areaCode, '0', 12);
                sysAccountMap.put("fullAreaCode",fullAreaCode);
            } else {
                sysAccountMap.put("fullAreaCode","");
            }
            // 处理areaCode保持与以前一致
            String areaLevel = (String) sysAccountMap.get("areaLevel");
            if (areaCode!=null && areaCode.length() == 12 && StringUtils.isNotEmpty(areaLevel)){
                switch (areaLevel) {
                    case "2": // 苏州市截取4位
                        areaCode = areaCode.substring(0,4);
                        break;
                    case "3": // 区县截取6位
                        areaCode = areaCode.substring(0,6);
                        break;
                    case "4": // 镇截取9位
                        areaCode = areaCode.substring(0,9);
                        break;
                    default:
                        break;
                }
                sysAccountMap.put("areaCode",areaCode);
            }

        } catch (Exception e) {
            logger.error("查询单个用户信息异常：" + e.getMessage());
        }
        return sysAccountMap;
    }


    /***
     *
     * @param userAcctId
     * @return
     */
    @GetMapping("/account/getAccountByUserAcctId")
    @ApiOperation("查询单个用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "登陆账户", required = true, paramType = "string")})
    public Map<String,Object> getAccountByUserAcctId(@RequestParam("userAcctId") String userAcctId) {
        Map<String,Object> sysAccountMap = null;
        try {
            String mechanismName = "";
            String mechanismId = "";
            String mechanismCode = "";
            String areaCode = "";
            sysAccountMap = sysAccountService.getSysAccountByUserAcctId(userAcctId);
//            sysAccountMap = sysAccountService.getSysAccountByLoginAccount(loginAccount);
            String loginAccount = (String) sysAccountMap.get("loginAccount");
            if(sysAccountMap == null){
                sysAccountMap = sysAccountMiddleService.selectMiddleAccountByLoginAccount(loginAccount,Contants.IS_SUZHOUDAO);
                if(sysAccountMap != null){
                    sysAccountMap.put("userType","3");
                }
            }
            if(!CollectionUtils.isEmpty(sysAccountMap)){
                List<SysMechanismEntity> mechanismList = sysMechanismService.getMechanismByUserId(sysAccountMap.get("userAcctId").toString());
                if(!CollectionUtils.isEmpty(mechanismList)){
                    mechanismName = mechanismList.get(0).getMechanismName();
                    mechanismId = mechanismList.get(0).getMechanismId();
                    mechanismCode = mechanismList.get(0).getMechanismCode();
                }
                sysAccountMap.put("mechanismName",mechanismName);
                sysAccountMap.put("mechanismId",mechanismId);
                sysAccountMap.put("mechanismCode",mechanismCode);
            }

        } catch (Exception e) {
            logger.error("查询单个用户信息异常：" + e.getMessage());
        }
        return sysAccountMap;
    }

    @GetMapping("/account/getAccountByloginAccountAndAppCode")
    @ApiOperation("通过账号及应用编码查询用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "登陆账户", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "string")})
    public Map<String,Object> getAccountByloginAccountAndAppCode(@RequestParam("loginAccount") String loginAccount,@RequestParam("appCode") String appCode) {
        Map<String,Object> sysAccountMap = null;
        try {
            String mechanismName = "";
            sysAccountMap = sysAccountService.getAccountByloginAccountAndAppCode(loginAccount,appCode);
            if(!CollectionUtils.isEmpty(sysAccountMap)){
                List<SysMechanismEntity> mechanismList = sysMechanismService.getMechanismByUserId(sysAccountMap.get("userAcctId").toString());
                if(!CollectionUtils.isEmpty(mechanismList)){
                    mechanismName = mechanismList.get(0).getMechanismName();
                }
            }
            sysAccountMap.put("mechanismName",mechanismName);
        } catch (Exception e) {
            logger.error("查询单个用户信息异常：" + e.getMessage());
        }
        return sysAccountMap;
    }

    @GetMapping("/account/getAccountRepeat")
    @ApiOperation("校验用户账号是否存在")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "登陆账户", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string"),
    })
    public SysAccount getAccountRepeat(@RequestParam("loginAccount") String loginAccount,@RequestParam("userAcctId") String userAcctId) {
        SysAccount sysAccount = null;
        try {
            if(StringUtils.isEmpty(userAcctId)){
                sysAccount = sysAccountService.getAccountOne(loginAccount,"","");
            }
        } catch (Exception e) {
            logger.error("校验用户账号是否存在异常：" + e.getMessage());
        }
        return sysAccount;
    }
    /**
     * 查询单个用户
     * @param loginAccount
     * @param userAcctId
     * @param userName
     * @return
     */
    @GetMapping("/account/getAccountOne")
    @ApiOperation("查询单个用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "登陆账户", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userName", value = "用户名", required = true, paramType = "string")
           })
    public SysAccount getAccountOne(@RequestParam("loginAccount") String loginAccount,@RequestParam("userAcctId") String userAcctId,@RequestParam("userName") String userName) {
        SysAccount sysAccount = null;
        try {
            sysAccount = sysAccountService.getAccountOne(loginAccount,userAcctId,userName);

        } catch (Exception e) {
            logger.error("查询单个用户信息异常：" + e.getMessage());
        }
        return sysAccount;
    }

    /**
     * 获取图片id
     * @param userAcctId
     * @throws Exception
     */
    @GetMapping(value = "/account/getPicId")
    @ApiOperation("获取图片id")
    @ApiImplicitParams({
    })
    public String getPicId(String userAcctId) throws Exception {
        String fileId = "";
        try {
            fileId = sysAccountService.getPicId(userAcctId);
        } catch (Exception e) {
            logger.error("获取图片id异常：" + e.getMessage());
            logger.error("获取图片id异常：" + e.getMessage());
        }
        return fileId;
    }

    /**
     * 用户表存入图片id
     * @param id
     * @param userAcctId
     * @throws Exception
     */
    @GetMapping(value = "/account/putPicId")
    @ApiOperation("用户表存入图片id")
    @ApiImplicitParams({
    })
    public Map<String, Object> putPicId(String id,String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            sysAccountService.putPicId(id,userAcctId);
            map.put("msg","success");
        } catch (Exception e) {
            map.put("msg","failure");
            logger.error("用户表存入图片id异常：" + e.getMessage());
        }
        return map;
    }


    /**
     * 获取同步用户应用
     * @return
     */
    @GetMapping("/account/getAccountOfApplication")
    @ApiOperation("获取同步用户应用")
    public List<Map<String,Object>> getAccountOfApplication(){
        List<Map<String,Object>>  retList = new ArrayList<>();
        try{
            retList = sysAccountService.getAccountOfApplication();
        }catch (Exception e){
            logger.error("获取同步用户应用异常：" + e.getMessage());
        }
        return retList;
    }



    /**
     * 修改密码
     * @param userAcctId
     * @param newPassword
     * @throws Exception
     */
    @GetMapping(value = "/account/passwordEdit")
    @ApiOperation("修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "newPassword", value = "新密码", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public Map<String,Object> passwordEdit(@RequestParam("newPassword") String newPassword, @RequestParam("userAcctId") String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            List<String> userId = new ArrayList<>();
            userId.add(userAcctId);
            //sysAccountService.updateSyncSign("0", userId);
            sysAccountService.editPassword(newPassword, userAcctId);
            map.put("code",1);
            map.put("msg","密码修改成功");

            //同步信息
            List<String> roleIdList = new ArrayList<>();
            List<String> mechanismIdList = new ArrayList<>();
            SysAccount sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            List<Map<String,Object>> roleList = sysRoleService.getRoleByUserId(userAcctId);
            List<SysMechanismEntity> mechanismList = sysMechanismService.getMechanismByUserId(userAcctId);
            for(Map roleMap : roleList){
                roleIdList.add(roleMap.get("roleId").toString());
            }
            for(SysMechanismEntity sysMechanismEntity : mechanismList){
                mechanismIdList.add(sysMechanismEntity.getMechanismId());
            }
            Map<String,Object> paraMap = new HashMap<>();
            paraMap.put("sysAccount",sysAccount);
            paraMap.put("roleList",roleIdList);
            paraMap.put("mechanismList",mechanismIdList);
            paraMap.put("userAcctId",userAcctId);
            paraMap.put("distributeUserGroup",false);
            dataSyncService.accountSync(paraMap);
        } catch (Exception e) {
            map.put("code",0);
            map.put("msg","密码修改失败");
            logger.error("修改密码异常：" + e.getMessage());
        }
        return map;
    }

    @GetMapping(value = "/account/syncPasswordEdit")
    @ApiOperation("修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "newPassword", value = "新密码", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public Map<String,Object> syncPasswordEdit(@RequestParam("newPassword") String newPassword, @RequestParam("userAcctId") String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            List<String> userId = new ArrayList<>();
            userId.add(userAcctId);
            sysAccountService.syncPasswordEdit(newPassword, userAcctId);
            map.put("code",1);
            map.put("msg","密码修改成功");
        } catch (Exception e) {
            map.put("code",0);
            map.put("msg","密码修改失败");
            logger.error("修改密码异常：" + e.getMessage());
        }
        return map;
    }
    /**
     * 根据手机号查看
     * @param phone
     *
     * @throws Exception
     */
    @GetMapping(value = "/account/findAccountByPhone")
    @ApiOperation("根据手机号修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "phone", value = "手机号", required = true, paramType = "string")
    })
    public Map<String, Object> findAccountByPhone(@RequestParam(value = "phone") String phone) throws Exception {
        Map<String, Object> accountMap = null;
        try {
            accountMap = sysAccountService.findAccountByPhone(phone);

        } catch (Exception e) {
            logger.error("修改密码异常：" + e.getMessage());
        }
        return accountMap;
    }

    /**
     * 根据邮箱查找
     *
     * @param email
     * @throws Exception
     */
    @GetMapping(value = "/account/findAccountByEmail")
    @ApiOperation("根据邮箱修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "email", value = "邮箱", required = true, paramType = "string")
    })
    public Map<String, Object> findAccountByEmail(@RequestParam(value = "email") String email) throws Exception {
        List<Map<String, Object>> account = null;
        Map<String, Object> accountMap = null;
        try {
            account = sysAccountService.findAccountByEmail(email);
            if (account!=null && !account.isEmpty()) {
                accountMap = account.get(0);
            }
        } catch (Exception e) {
            logger.error("修改密码异常：" + e.getMessage());
        }
        return accountMap;
    }


    /**
     * 密码重置
     *
     * @param
     * @throws Exception
     */
    @PostMapping(value = "/account/resetPassword", produces = "text/plain;charset=UTF-8")
    @ApiOperation("密码重置")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public String resetPassword(@RequestParam(value = "userAcctId") String userAcctId) {
        String message = "";
        try {
            List<String> userIds = new ArrayList<>();
            userIds.add(userAcctId);
            Map<String, Object> dataMap = new HashMap((int) (2 * 0.75 + 1));
            String newPwd = "{bcrypt}" + new BCryptPasswordEncoder().encode("sz@123");
            dataMap.put("newPwd", newPwd);
            dataMap.put("userAcctIds", userIds);
            // 更新账户
            //sysAccountService.updateSyncSign("0", groupId);
            sysAccountService.resetPassword(dataMap);
            message = "密码重置成功，已经重置为sz@123";
        } catch (Exception e) {
            logger.error("重置密码错误：" + e.getMessage());
            message = "系统异常";
        }
        return message;
    }


    /**
     * 启用账户信息
     *
     * @param userAcctId
     * @return
     */
    @PostMapping(value = "/account/accountStart", produces = "text/plain;charset=UTF-8")
    @ApiOperation("启用账户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public String accountStart(@RequestParam(value = "userAcctId") String userAcctId) throws Exception {
        StringBuffer msg = new StringBuffer();
        try {
            SysAccount sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            if ("1".equals(sysAccount.getUserState())) {
                msg.append("账号为“" + sysAccount.getLoginAccount() + "”的用户已经启用！");
            } else if ("0".equals(sysAccount.getUserState())) {
                sysAccountService.startAccount(userAcctId);
                msg.append("账号为“" + sysAccount.getLoginAccount() + "”的用户启用成功！");

            }

        } catch (Exception e) {
            logger.error("启用账户信息异常：" + e.getMessage());
        }
        return msg.toString();
    }

    /**
     * 停用账户信息
     *
     * @param userAcctId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/accountStop", produces = "text/plain;charset=UTF-8")
    @ApiOperation("停用账户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public String accountStop(@RequestParam(value = "userAcctId") String userAcctId) throws Exception {
        StringBuffer msg = new StringBuffer();
        try {
            SysAccount sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            if ("2".equals(sysAccount.getUserState())) {
                msg.append("账号为“" + sysAccount.getLoginAccount() + "”的用户已经停用！");
            } else if ("1".equals(sysAccount.getUserState())) {
                sysAccountService.stopAccount(userAcctId);
                msg.append("账号为“" + sysAccount.getLoginAccount() + "”的用户停用成功！");
            }
        } catch (Exception e) {
            logger.error("停用账户信息异常：" + e.getMessage());
        }
        return msg.toString();
    }

    /**
     * 删除账户信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/deleteAccount", produces = "text/plain;charset=UTF-8")
    @ApiOperation("删除账户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")
    })
    public String deleteAccount(@RequestParam(value = "userAcctId") String userAcctId) throws Exception {
        String msg = "";
        try {
            boolean flag = false;
            SysAccount sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            if(Contants.MANAGER_NAME.equals(sysAccount.getLoginAccount().trim())){
                flag = false;
            }else {
                sysAccount.setDelState("1");
                sysAccountService.updateAccount(sysAccount);
                flag = true;
            }
            if (flag) {
                msg += "删除成功";
                //同步删除
                dataSyncService.deleteUserByUserName(sysAccount.getLoginAccount());
            } else {
                msg += "删除失败,系统管理员不允许删除";
            }

        } catch (Exception e) {
            msg += "删除账户信息失败！";
            logger.error("删除账户信息异常：" + e.getMessage());
        }
        return msg;
    }

    @GetMapping("/account/getApplicationAcct")
    @ApiOperation("查询应用账号")
    public List<Map<String,Object>> getApplicationAcct() throws Exception {
        List<Map<String,Object>> acctList = null;
        try {
            acctList = sysAccountService.getApplicationAcct();
        } catch (Exception e) {
            logger.error("查询应用账号异常：" + e.getMessage());
        }
        return acctList;
    }

    /**
     * 查询全部角色信息
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/account/roleList")
    @ApiOperation("查询全部角色信息")
    public List<SysRole> roleList() throws Exception {
        List<SysRole> roleList = null;
        try {
            roleList = sysRoleService.getRoleList();
        } catch (Exception e) {
            logger.error("查询全部角色信息异常：" + e.getMessage());
        }
        return roleList;
    }

    /**
     * 新增账户信息（编外用户）
     *
     * @param sysAccount
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/insertAccount")
    @ApiOperation("新增账户信息（编外用户）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sysAccount", value = "用户账号管理对象", required = true, paramType = "sysAccount"),
            @ApiImplicitParam(name = "roleId", value = "角色id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismId", value = "机构id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaId", value = "区划id", required = true, paramType = "string")
    })
    public SysAccount accountAdd(@RequestBody SysAccount sysAccount, @RequestParam(value = "roleId") String roleId,@RequestParam(value = "mechanismId") String mechanismId,@RequestParam(value = "areaId") String areaId) throws Exception {
        try {
            if (sysAccount != null) {
                if (!StringHelper.isNotBlack(sysAccount.getUserState())) {
                    sysAccount.setUserState("1");
                    sysAccount.setDelState("0");
                }
                if (!StringHelper.isNotBlack(sysAccount.getLoginPassword())) {
                    sysAccount.setLoginPassword("{bcrypt}" + new BCryptPasswordEncoder().encode("szsn@123"));
                }
                if (!StringHelper.isNotBlack(sysAccount.getUserSex())) {
                    sysAccount.setUserSex("2");
                }

                String uuid = UUID.randomUUID().toString().replace("-", "");

                sysAccount.setUserAcctId(uuid);

                // 先保存用户
                sysAccount.setCreateTime(TimeHelper.getCurrentTime());
                sysAccount.setUpdateTime(TimeHelper.getCurrentTime());
                /**********************************新增用户信息************************************/
                sysAccountService.addAccount(sysAccount);
                /**********************************删除用户角色中间表数据**********************************/
                sysAccountService.deleteAccountRole(sysAccount.getUserAcctId());
                /**********************************保存映射数据**********************************/

                /**********************************保存用户角色关系表**********************************/
                List<String> roleList = new ArrayList<>();
                List<String> mechanismList = new ArrayList<>();
                List<String> appCodes = null;
                if (StringHelper.isNotBlack(roleId)) {
                    String[] roles = roleId.split(",");
                    for (String roleID : roles) {
                        roleList.add(roleID);
                        sysAccountService.saveUserRole(getUUID(), sysAccount.getUserAcctId(), roleID);
                    }
                }
                //保存用户机构关系表
                if(StringHelper.isNotBlack(mechanismId)){
                    String[] mechanismIds = mechanismId.split(",");
                    for (String mechanismID : mechanismIds) {
                        mechanismList.add(mechanismID);
                        sysAccountService.saveUserMechanism(getUUID(), sysAccount.getUserAcctId(), mechanismID);
                    }
                    appCodes = sysMechanismService.getAppCodeByMechanismId(mechanismIds);
                }
                //保存用户行政区划关系
                if(areaId != null && !"".equals(areaId)){
                    sysAccountService.saveUserAreaRel(getUUID(), sysAccount.getUserAcctId(),areaId);
                }
                //根据用户类型自动授权应用
                List<SysAcctApplicationRel> relList = new ArrayList<>();
                boolean flag = false;
                if(appCodes != null){
                    for (String str : appCodes){
                        if("AM1424666308422799360".equals(str)){
                            flag = true;
                        }
                        SysAcctApplicationRel sysAcctApplicationRel = new SysAcctApplicationRel();
                        sysAcctApplicationRel.setAcctApplicationId(getUUID());
                        sysAcctApplicationRel.setAppCode(str);
                        sysAcctApplicationRel.setUserAcctId(sysAccount.getUserAcctId());
                        relList.add(sysAcctApplicationRel);
                    }
                }

                if("1".equals(sysAccount.getUserType())){
                    //管控系统
                    SysAcctApplicationRel sysAcctApplicationRel1 = new SysAcctApplicationRel();
                    sysAcctApplicationRel1.setAcctApplicationId(getUUID());
                    sysAcctApplicationRel1.setAppCode("AM1424665774336905216");
                    sysAcctApplicationRel1.setUserAcctId(sysAccount.getUserAcctId());
                    relList.add(sysAcctApplicationRel1);
                    //融合系统
                    if(!flag){
                        SysAcctApplicationRel sysAcctApplicationRel2 = new SysAcctApplicationRel();
                        sysAcctApplicationRel2.setAcctApplicationId(getUUID());
                        sysAcctApplicationRel2.setAppCode("AM1424666308422799360");
                        sysAcctApplicationRel2.setUserAcctId(sysAccount.getUserAcctId());
                        relList.add(sysAcctApplicationRel2);
                    }

                }else if("2".equals(sysAccount.getUserType())){
                    if(!flag){
                        SysAcctApplicationRel sysAcctApplicationRel1 = new SysAcctApplicationRel();
                        sysAcctApplicationRel1.setAcctApplicationId(getUUID());
                        sysAcctApplicationRel1.setAppCode("AM1424666308422799360");
                        sysAcctApplicationRel1.setUserAcctId(sysAccount.getUserAcctId());
                        relList.add(sysAcctApplicationRel1);
                    }
                }
                sysAcctApplicationRelService.saveUserApplication(relList);
                //保存用户所属应用关系
                sysAcctApplicationRelService.insertUserInApp(appCodes,sysAccount.getUserAcctId(),TimeHelper.getCurrentTime());
                //同步绑定
                Map<String,Object> paraMap1 = new HashMap<>();
                paraMap1.put("codeList",appCodes);
                paraMap1.put("userAcctId",sysAccount.getUserAcctId());
                dataSyncService.bindAppWithUserName(paraMap1);
                //同步账号
                Map<String,Object> paraMap = new HashMap<>();
                paraMap.put("sysAccount",sysAccount);
                paraMap.put("roleList",roleList);
                paraMap.put("mechanismList",mechanismList);
                paraMap.put("userAcctId",uuid);
                paraMap.put("distributeUserGroup",false);
                dataSyncService.accountSync(paraMap);
                //通知消息
                List<String> paraList = new ArrayList<>();
                paraList.add("accountInfo");
                noticeService.noticeUser(appCodes,paraList);
            }
        } catch (Exception e) {
            logger.error("新增账户信息异常：" + e.getMessage());
        }
        return sysAccount;
    }


    /**
     * 更新账户信息
     *
     * @param sysAccount
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/updateAccount")
    @ApiOperation("更新账户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sysAccount", value = "用户账号管理对象", required = true, paramType = "sysAccount"),
            @ApiImplicitParam(name = "roleId", value = "角色id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismId", value = "机构id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaId", value = "区划id", required = true, paramType = "string")
    })
    public SysAccount accountUpdate(@RequestBody SysAccount sysAccount, @RequestParam(value = "roleId") String roleId,@RequestParam(value = "mechanismId") String mechanismId,@RequestParam(value = "areaId") String areaId) throws Exception {
        try {
            if (sysAccount != null) {
                    //String userAcctId = sysAccount.getUserAcctId();

                    //SysAccount account = sysAccountService.findByUserAcctId(userAcctId);
                    //String userPassword = account.getLoginPassword();
                    //sysAccount.setLoginPassword(userPassword);
                    sysAccount.setUpdateTime(TimeHelper.getCurrentTime());
                    //sysAccount.setCreateTime(TimeHelper.getCurrentTime());
                    /************************************更新账户信息************************************/
                    sysAccountService.updateAccount(sysAccount);
                    /************************************ 更新用户角色关系表***************************/
                    // 先删除用户角色中间表数据
                    sysAccountService.deleteAccountRole(sysAccount.getUserAcctId());
                    List<String> roleList = new ArrayList<>();
                    List<String> mechanismList = new ArrayList<>();
                    List<String> appCodes = null;
                    // 保存用户角色关系表
                    if (StringHelper.isNotBlack(roleId)) {
                        String[] roles = roleId.split(",");
                        for (String roleID : roles) {
                            roleList.add(roleID);
                            sysAccountService.saveUserRole(getUUID(), sysAccount.getUserAcctId(), roleID);
                        }
                    }
                    //删除用户机构关系表
                    sysAccountService.deleteAcctMechanism(sysAccount.getUserAcctId());
                    //保存用户机构关系
                    if(StringHelper.isNotBlack(mechanismId)){
                        String[] mechanismIds = mechanismId.split(",");
                        for (String mechanismID : mechanismIds) {
                            mechanismList.add(mechanismID);
                            sysAccountService.saveUserMechanism(getUUID(), sysAccount.getUserAcctId(), mechanismID);
                        }
                        appCodes = sysMechanismService.getAppCodeByMechanismId(mechanismIds);
                    }
                    //删除用户区划关系
                    sysAccountService.deleteUserAreaRel(sysAccount.getUserAcctId());
                    //保存用户区划关系
                    if(areaId != null && !"".equals(areaId)){
                        sysAccountService.saveUserAreaRel(getUUID(), sysAccount.getUserAcctId(),areaId);
                    }

                //同步绑定
                Map<String,Object> paraMap1 = new HashMap<>();
                paraMap1.put("codeList",appCodes);
                paraMap1.put("userAcctId",sysAccount.getUserAcctId());
                dataSyncService.bindAppWithUserName(paraMap1);
                //同步账号
                Map<String,Object> paraMap = new HashMap<>();
                paraMap.put("sysAccount",sysAccount);
                paraMap.put("roleList",roleList);
                paraMap.put("mechanismList",mechanismList);
                paraMap.put("userAcctId",sysAccount.getUserAcctId());
                paraMap.put("distributeUserGroup",false);
                dataSyncService.accountSync(paraMap);
                //通知消息
                //原版系统管理员不需要同步
//                if((("2".equals(sysAccount.getUserType())) || ("3".equals(sysAccount.getUserType()))) && !flag){
//                    List<String> paraList = new ArrayList<>();
//                    paraList.add("accountInfo");
//                    noticeService.noticeUser(appCodes,paraList);
//                }
                List<String> paraList = new ArrayList<>();
                paraList.add("accountInfo");
                noticeService.noticeUser(appCodes,paraList);

            }
        } catch (Exception e) {
            logger.error("更新账户信息异常：" + e.getMessage());
        }
        return sysAccount;
    }

    /**
     * 与原密码进行比较
     *
     * @param userAcctId
     * @param oldPassword
     * @return
     */
    @GetMapping(value = "/account/checkPassword")
    @ApiOperation("与原密码进行比较")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "oldPassword", value = "oldPassword", required = true, paramType = "string")
    })
    public boolean checkPassword(@RequestParam(value = "userAcctId") String userAcctId, @RequestParam(value = "oldPassword") String oldPassword) throws Exception {
        boolean flag = false;
        try {
            SysAccount sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            String loginPassword = sysAccount.getLoginPassword().substring(8);
            boolean checkpw = BCrypt.checkpw(oldPassword, loginPassword);
            if (checkpw) {
                flag = true;
            }
        } catch (Exception e) {
            flag = false;
            logger.error("与原密码比较异常：" + e.getMessage());
        }
        return flag;
    }

    @GetMapping(value = "/account/checkSyncPassword")
    @ApiOperation("同步账号与原密码进行比较")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "oldPassword", value = "oldPassword", required = true, paramType = "string")
    })
    public boolean checkSyncPassword(@RequestParam(value = "userAcctId") String userAcctId, @RequestParam(value = "oldPassword") String oldPassword) throws Exception {
        boolean flag = false;
        try {
            SysAccountMiddle sysAccountMiddle = sysAccountService.getAccountMiddle(userAcctId);
            String loginPassword = sysAccountMiddle.getSyncLoginPassword().substring(8);
            boolean checkpw = BCrypt.checkpw(oldPassword, loginPassword);
            if (checkpw) {
                flag = true;
            }
        } catch (Exception e) {
            flag = false;
            logger.error("同步账号与原密码进行比较异常：" + e.getMessage());
        }
        return flag;
    }

    @GetMapping(value = "/account/bindPlatRole")
    @ApiOperation("给登录用户绑定能加载标签和图表数据的角色")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string"),
    })
    public void bindPlatRole(@RequestParam(value = "userAcctId") String userAcctId,@RequestParam(value = "appCode") String appCode)  {
        try {
            Map<String,Object> roleMap = sysRoleService.getRoleByAppCodeAndRoleName(appCode,"云平台标签与图表数据");
            if(!CollectionUtils.isEmpty(roleMap)){
                int count = sysRoleService.countAcctRole(userAcctId,roleMap.get("ROLE_ID").toString());
                if(count == 0){
                    sysAccountService.saveUserRole(getUUID(), userAcctId, roleMap.get("ROLE_ID").toString());
                }
            }
        } catch (Exception e) {
            logger.error("给登录用户绑定能加载标签和图表数据的角色异常：" + e.getMessage());
        }
    }


    /**
     * 根据账号获取用户的平台IDcheckPassword
     *
     * @param loginAccount
     * @param platId
     * @return
     */
    @PostMapping("/user/getAuth")
    @ApiOperation("根据账号获取用户的平台ID")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string"),
            @ApiImplicitParam(name = "platId", value = "platId", required = true, paramType = "string")
    })
    public String getAuth(String loginAccount, String platId) {
        String result = "err";
        try {
            List<String> platId1 = sysAccountService.getPlatId(loginAccount, platId);
            for (String plat : platId1) {
                if (plat.equals(platId)) {
                    return "suc";
                }
            }
        } catch (Exception e) {
            logger.error("根据账号获取用户的平台iD异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 根据用户id查询用户信息
     *
     * @param userAcctId
     * @return
     */
    @GetMapping("/account/getSysAccount")
    @ApiOperation("根据用户id查询用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string")
    })
    public Map<String, Object> getSysAccount(@RequestParam("userAcctId") String userAcctId) {
        Map<String, Object> accountMap = new HashMap<>(16);
        SysAccount sysAccount = new SysAccount();
        try {
            sysAccount = sysAccountService.findByUserAcctId(userAcctId);
            if (sysAccount != null) {
                accountMap.put("account", sysAccount.getUserName());
            } else {
                accountMap.put("account", "");
            }
        } catch (Exception e) {
            logger.error("根据用户id查询用户信息异常：" + e.getMessage());
        }
        return accountMap;
    }

    @GetMapping("/account/getUserByAppCode")
    @ApiOperation("根据应用编码查询用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string")
    })
    public List<Map<String, Object>> getUserByAppCode(@RequestParam("appCode") String appCode) {
        List<Map<String, Object>> userList = null;
        try {
            userList = sysAccountService.getUserByAppCode(appCode);

        } catch (Exception e) {
            logger.error("根据应用编码查询用户异常：" + e.getMessage());
        }
        return userList;
    }

    /**
     * 生成用户唯一标识码
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/user/getUserCode")
    @ApiOperation("生成用户唯一标识码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "code", value = "code", required = true, paramType = "string")
    })
    public synchronized String getUserCode(String code) throws Exception {
        String maxUserCode = "";
        if (StringUtils.isNotBlank(code)) {
            maxUserCode = code;
        }
        //从数据库中获取最大的user_code值
        if (!StringUtils.isNotBlank(maxUserCode)) {
            maxUserCode = sysAccountService.getMaxUserCode();
        }
        if (StringUtils.isNotBlank(maxUserCode)) {
            code = String.valueOf(Integer.parseInt(maxUserCode) + 1);
            List<Map<String, Object>> mapList = sysAccountService.getMaxUsersByUserCode(code);
            if (mapList.size() > 0) {
                getUserCode(code);
            }
        } else {
            code = "420000001";
        }
        return code;
    }

    /**
     * 用户账号重复校验
     *
     * @param loginAccount
     * @return
     */
    @GetMapping("/account/checkLoginAccount")
    @ApiOperation("用户账号重复校验")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string")
    })
    public boolean checkLoginAccount(String loginAccount) {
        boolean flag = false;
        try {
            Integer account = sysAccountService.checkLoginAccount(loginAccount);
            if (account > 0) {
                flag = true;
            }
        } catch (Exception e) {
            logger.error("检查用户账号是否重复异常：" + e.getMessage());
        }
        return flag;
    }



    /**
     * 获取下拉数据
     *
     * @return Map<String   ,       List   <   Map   <   String   ,   Object>>>
     * @throws Exception 张鑫周
     */
    @GetMapping("/user/parameterGet")
    @ApiOperation("获取下拉数据")
    public Map<String, List<Map<String, Object>>> parameterGet() throws Exception {
        //民族
        List<Map<String, Object>> Nation = sysParameterService.sysParametersListByIdMap("5cabc43e8c33457ca1563275c93e401d");
        //专业技术职务
        List<Map<String, Object>> TechniclJob = sysParameterService.sysParametersListByIdMap("6bf2c1de40bf40648b7b447c662ce531");
        //职务级别
        List<Map<String, Object>> JobRank = sysParameterService.sysParametersListByIdMap("8212760e18874675a9bcb5d704fbc73b");
        //专技级别
        List<Map<String, Object>> TechniclLevel = sysParameterService.sysParametersListByIdMap("a5c6c400aca849768c99ff15b9dcb016");
        //学位
        List<Map<String, Object>> Degree = sysParameterService.sysParametersListByIdMap("7ab5d63ba60148ad87955dfd1964835c");
        //学历
        List<Map<String, Object>> Education = sysParameterService.sysParametersListByIdMap("c8f9f9df641145d9a94ff45ac8235fbf");
        //政治面貌
        List<Map<String, Object>> Party = sysParameterService.sysParametersListByIdMap("fd729942b22246f48b716029c452075f");
        //现任职务
        List<Map<String, Object>> post = sysParameterService.sysParametersListByIdMap("a404a1ea58da487d86c63382bab5a615");
        //用户状态：无效，有效，停用
        List<Map<String, Object>> userState = sysParameterService.sysParametersListByIdMap("9ff5c1d791a04c90babf9b7011fc1c63");

        Map<String, List<Map<String, Object>>> returnMap = new HashMap<>();
        returnMap.put("Nation", Nation);
        returnMap.put("TechniclJob", TechniclJob);
        returnMap.put("JobRank", JobRank);
        returnMap.put("TechniclLevel", TechniclLevel);
        returnMap.put("Degree", Degree);
        returnMap.put("Education", Education);
        returnMap.put("Party", Party);
        returnMap.put("post", post);
        returnMap.put("userState", userState);
        return returnMap;
    }

    /**
     * 用于修改到期的临时账号的状态
     */
//    @Scheduled(cron = "0 0 0 * * ?   ")
//    public void updateUserExitTime(){
//        try {
//            List<Map<String, Object>> accountList = sysAccountService.getTemporaryAccountList(null,"1");
//            for (Map<String, Object> map:accountList) {
//                sysAccountService.stopAccount(map.get("USER_ACCT_ID").toString());
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }

    /***************************************************用户管理列表操作-end*****************************************************************/



    /**
     * 大平台给已接入的系统（如综合办公系统）进行数据推送操作
     * 将sys_account中的数据插入sys_account_middle_oa/sys_account_middle_yqgx表，并将sys_account中的标识改为1（已推送）
     *
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/account/accountPush")
    @ApiOperation("用于修改到期的临时账号的状态")
    public Map<String, Object> accountPush() throws Exception {
        Long beginTime = new Date().getTime();
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> mapResult = new HashMap<>();
        String msg = "";
        String time = "";
        try {
            //将sys_account中的数据插入sys_account_middle_oa/sys_account_middle_yqgx表，并将sys_account中的标识改为1
            mapResult = sysAccountMiddleSynData();
            String num = mapResult.get("num").toString();
            if ("true".equals(mapResult.get("flag").toString())) {
                msg = "数据推送成功" + num + "条";
                map.put("flag", "true");
                map.put("msg", msg);
                map.put("num", num);
                Long totalConsumedTime = new Date().getTime() - beginTime;
                time = String.valueOf(totalConsumedTime);
                map.put("time", time);
                getMechanismMerge();
            } else {
                msg = "数据推送失败";
                map.put("flag", "false");
                map.put("msg", msg);
            }
        } catch (Exception e) {
            msg = "数据推送异常！";
            map.put("flag", "false");
            map.put("msg", msg);
            logger.error("数据推送异常：" + e.getMessage());
        }
        return map;
    }

    /**
     * 第三方系统（如综合办公系统）获取用户数据接口
     *
     * @param clientId 第三方系统clientId
     * @return
     * @throws Exception
     */
    @PostMapping("/account/accountObtain")
    @ApiOperation("第三方系统（如综合办公系统）获取用户数据接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "clientId", value = "clientId", required = true, paramType = "string")
    })
    public String accountObtain(@RequestParam(value = "clientId") String clientId) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        List<Map<String, Object>> accountMiddleList = new ArrayList<>();
        try {
            if (StringUtils.isNotBlank(clientId) && "mwNeD4".equals(clientId)) {//OA系统
                accountMiddleList = sysAccountService.getAllAccountMiddleOaData();
                if (accountMiddleList != null && accountMiddleList.size() > 0) {
                    resMap.put("code", 200);
                    resMap.put("msg", "数据同步成功");
                    resMap.put("result", accountMiddleList);
                    sysAccountService.deleteAllAccountMiddleOaData();
                }
            } else if (StringUtils.isNotBlank(clientId) && "z6ibcw".equals(clientId)) {//财务系统
                accountMiddleList = sysAccountService.getAllAccountMiddleCwData();
                if (accountMiddleList != null && accountMiddleList.size() > 0) {
                    resMap.put("code", 200);
                    resMap.put("msg", "数据同步成功");
                    resMap.put("result", accountMiddleList);
                    sysAccountService.deleteAllAccountMiddleCwData();
                }
            } else if (StringUtils.isNotBlank(clientId) && "XE5OeW".equals(clientId)) {//仪器共享系统
                accountMiddleList = sysAccountService.getAllAccountMiddleYqgxData();
                if (accountMiddleList != null && accountMiddleList.size() > 0) {
                    resMap.put("code", 200);
                    resMap.put("msg", "数据同步成功");
                    resMap.put("result", accountMiddleList);
                    sysAccountService.deleteAllAccountMiddleYqgxData();
                }
            } else if (StringUtils.isNotBlank(clientId) && "3k2p01".equals(clientId)) {// 武汉油料大数据统一登录平台
                accountMiddleList = sysAccountService.getAllAccountMiddleDsjData();
                if (accountMiddleList != null && accountMiddleList.size() > 0) {
                    resMap.put("code", 200);
                    resMap.put("msg", "数据同步成功");
                    resMap.put("result", accountMiddleList);
                    sysAccountService.deleteAllAccountMiddleDsjData();
                }
            }
        } catch (Exception e) {
            resMap.put("code", 200);
            resMap.put("msg", "数据同步失败");
            resMap.put("result", accountMiddleList);
            logger.error("用户同步接口异常：" + e.getMessage());
        }
        return JsonUtil.writeMapJSON(resMap);
    }





    /**
     * 将sys_account中的数据插入sys_account_middle表，并将sys_account中的标识改为1
     *
     * @return
     */
    public Map<String, Object> sysAccountMiddleSynData() {
        Map<String, Object> mapResult = new HashMap<>();
        String flag = "";
        int num = 0;
        boolean flagResultOa = false;
        boolean flagResultCw = false;
        boolean flagResultYqgx = false;
        boolean flagResultDsj = false;
        try {
            //从源表中获取未同步的数据
            List<Map<String, Object>> accountList = sysAccountService.getAccountBySyncSign();
            if (accountList.size() > 0) {
                for (Map<String, Object> map : accountList) {
                    String loginAccount = map.get("LOGIN_ACCOUNT") == null ? "" : map.get("LOGIN_ACCOUNT").toString();
                    String userAcctIdOa = sysAccountService.getAccountMiddleOaByLoginAccount(loginAccount);
                    String userAcctIdYqgx = sysAccountService.getAccountMiddleYqgxByLoginAccount(loginAccount);
                    String userAcctIdCw = sysAccountService.getAccountMiddleCwByLoginAccount(loginAccount);
                    String userAcctIdDsj = sysAccountService.getAccountMiddleDsjByLoginAccount(loginAccount);
                    if (StringUtils.isNotBlank(userAcctIdOa)) {
                        sysAccountService.deleteAccountMiddleOa(userAcctIdOa);
                    }
                    if (StringUtils.isNotBlank(userAcctIdYqgx)) {
                        sysAccountService.deleteAccountMiddleYqgx(userAcctIdYqgx);
                    }
                    if (StringUtils.isNotBlank(userAcctIdCw)) {
                        sysAccountService.deleteAccountMiddleCw(userAcctIdCw);
                    }
                    if (StringUtils.isNotBlank(userAcctIdDsj)) {
                        sysAccountService.deleteAccountMiddleDsj(userAcctIdDsj);
                    }
                }
                // 将需要推送的数据插入到综合办公系统的中间表
                flagResultOa = sysAccountService.addAccountMiddleOa(accountList);
                // 将需要推送的数据插入到财务系统的中间表
                flagResultCw = sysAccountService.addAccountMiddleCw(accountList);
                // 将需要推送的数据插入到仪器共享系统的中间表
                flagResultYqgx = sysAccountService.addAccountMiddleYqgx(accountList);
                // 将需要推送的数据插入到大数据系统的中间表
                flagResultDsj = sysAccountService.addAccountMiddleDsj(accountList);
                if (flagResultOa && flagResultCw && flagResultYqgx && flagResultDsj) {
                    // 更新源表的同步标识为已同步
                    for (Map<String, Object> map : accountList) {
                        sysAccountService.updateAccountSyncSign(map.get("USER_ACCT_ID") == null ? "" : map.get("USER_ACCT_ID").toString());
                        flag = "true";
                    }
                    num = accountList.size();
                } else {
                    flag = "false";
                    num = 0;
                }
            } else {
                flag = "true";
                num = accountList.size();
            }
            mapResult.put("num", num);
            mapResult.put("flag", flag);
        } catch (Exception e) {
            mapResult.put("num", num);
            mapResult.put("flag", "false");
            logger.info("调用第三方接口获取数据失败" + e.getMessage());
        }
        return mapResult;
    }

    /**
     * @param
     * @return
     * @author yj
     * @modify
     * @date 2020/4/17
     * @description 数据推送中对机构进行合并(暂时只对sys_account_middle_oa表操作)
     */
    public void getMechanismMerge() {
        List<Map<String, Object>> accountList = null;
        try {
            /*获取账号末尾为td的账号集合*/
            accountList = sysAccountService.getRepeatAccount();
            for (int i = 0; i < accountList.size(); i++) {
                String loginAccount = accountList.get(i).get("LOGIN_ACCOUNT").toString();
                /*获取其中一个虚拟账号的机构主键*/
                String repeatMechanismId = sysAccountService.getMechanismIdByFictitiousLoginAccount(loginAccount);
                /*获取其中一个真实账号的机构主键*/
                String realMechanismId = sysAccountService.getMechanismIdByRealLoginAccount(loginAccount);
                /*合并机构主键*/
                sysAccountService.updateMechanismId(repeatMechanismId, realMechanismId, loginAccount);
                /*删除虚拟账号*/
                sysAccountService.deleteFictitiousLoginAccount(loginAccount);
            }
        } catch (Exception e) {
            logger.error("获取用户账户列表异常：" + e.getMessage());
        }
    }



    /**
     * 将sys_account表中数据推送到sys_account_middle_oa/sys_account_middle_yqgx中间表：每天0点执行
     */
    @Scheduled(cron = "0 0 0 * * ?   ")
    public void updateAccountMiddle() {
        try {
            Map<String, Object> map = accountPush();
            if ("true".equals(map.get("flag"))) {
                logger.info("执行数据推送任务成功，定时任务时间: " + LocalDateTime.now());
            } else {
                logger.info("执行数据推送任务失败，定时任务时间: " + LocalDateTime.now());
            }
        } catch (Exception e) {
            logger.error("执行数据推送任务异常：" + e.getMessage());
        }
    }

    /**
     * 用用户姓名全拼在sys_account表中查找是否有重复，如果有进行处理返回
     */
    @GetMapping("/account/setLoginAccount")
    @ApiOperation("用户姓名全拼在sys_account表中查找是否有重复")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string")
    })
    public String setLoginAccount(String loginAccount) {
        try {
            if (!(loginAccount.matches("[a-zA-Z]+"))) {
                loginAccount = PinYinUtil.getFullSpell(loginAccount);
            }
            //查找是否有重复
            List<String> loginAccountRepeat = sysAccountService.findRepeatByLoginAccount(loginAccount);
            //如果有重复，在姓名全拼后加上1，2.3。。。数字，用于区别
            if (loginAccountRepeat.size() == 1) {
//                if(loginAccountRepeat.get(0).equals(loginAccount)){
                loginAccount += "01";
            } else if (loginAccountRepeat.size() > 1) {
                Integer endLoginAccount = Integer.parseInt(loginAccountRepeat.get(0).substring(loginAccount.length()));
                if (endLoginAccount < 9) {
                    loginAccount += "0";
                    loginAccount += endLoginAccount + 1;
                } else {
                    loginAccount += endLoginAccount + 1;
                }
            }

        } catch (Exception e) {
            logger.info("设置账号失败" + e.getMessage());
        }
        return loginAccount;
    }
    /***************************************************用户信息共享-end*****************************************************************/

    /***************************************************决策分析-start*****************************************************************/
    /**
     * 职工所处部门集合
     *
     * @return Map<String ,   List   <   Map   <   String ,   Object>>>
     * @throws Exception 张鑫周
     */
    @GetMapping("/user/eCharsGetForEmploy")
    @ApiOperation("职工所处部门集合")
    public Map<String, List<Object>> eCharsGetForEmploy() throws Exception {

        //职工所处部门集合
        List<Object> departmentEmployList = new ArrayList<>();
        //各部门人数
        List<Object> employDepartmentManyList = new ArrayList<>();
        List<Map<String, Object>> machineInfoList = sysAccountService.selectMachineInfo();
        for (Map map : machineInfoList) {
            departmentEmployList.add((String) map.get("mechanismName"));
            employDepartmentManyList.add(sysAccountService.selectManyByWhere(" MECHANISM_ID='" + map.get("mechanismId").toString().trim() + "'"));
        }
        Map<String, List<Object>> eCharsMap = new HashMap<>();
        eCharsMap.put("departmentEmployList", departmentEmployList);
        eCharsMap.put("employDepartmentManyList", employDepartmentManyList);
        return eCharsMap;
    }


    @GetMapping("/user/eCharsGetForDegree")
    @ApiOperation("eCharsGetForDegree")
    public Map<String, List<Object>> eCharsGetForDegree() throws Exception {
        //职工学历集合
        List<Object> departmentDegreeList = new ArrayList<>();
        //各学历人数集合
        List<Object> degreeDepartmentManyList = new ArrayList<>();
        List<Map<String, Object>> parametersListForDegree = sysParameterService.sysParametersListByIdMapForDegree("c8f9f9df641145d9a94ff45ac8235fbf");
        for (Map map : parametersListForDegree) {
            departmentDegreeList.add((String) map.get("paraName"));
            if (map.get("paraCode").toString().contains(",")) {
                String[] strings = map.get("paraCode").toString().split(",");
                int all = 0;
                for (String s : strings) {
                    all += sysAccountService.selectManyByWhere(" USER_EDUCATION ='" + s + "'");
                }
                degreeDepartmentManyList.add(all);
            } else {
                degreeDepartmentManyList.add(sysAccountService.selectManyByWhere(" USER_EDUCATION ='" + (String) map.get("paraCode") + "'"));
            }


        }
        Map<String, List<Object>> eCharsMap = new HashMap<>();
        eCharsMap.put("departmentDegreeList", departmentDegreeList);
        eCharsMap.put("degreeDepartmentManyList", degreeDepartmentManyList);
        return eCharsMap;
    }

    @GetMapping("/user/eCharsGetForTechniclLevel")
    @ApiOperation("eCharsGetForTechniclLevel")
    public Map<String, Object> eCharsGetForTechniclLevel() throws Exception {
        Map<String, Object> mapList = new HashMap<>();
        //职工专技级别集合（专）
        List<Map<String, Object>> departmentTechniclLevelListForUp = new ArrayList<>();
        //职工专技级别集合（技）
        List<Map<String, Object>> departmentTechniclLevelListForDown = new ArrayList<>();
        List<Object> dataLength = new ArrayList<>();
        List<Map<String, Object>> parametersListForLevel = sysParameterService.sysParametersListByIdMap("a5c6c400aca849768c99ff15b9dcb016");
        for (Map map : parametersListForLevel) {
            Map<String, Object> dateMap = new HashMap<>();
            Integer value = sysAccountService.selectManyByWhere("TECHNICL_LEVEL='" + (String) map.get("paraCode") + "'");
            if (map.get("paraName").toString().contains("专")) {
                if (value > 0) {
                    dateMap.put("value", value);
                    dateMap.put("name", map.get("paraName"));
                    departmentTechniclLevelListForUp.add(dateMap);
                    dataLength.add(map.get("paraName"));
                }
            } else {
                if (value > 0) {
                    dateMap.put("value", value);
                    dateMap.put("name", map.get("paraName"));
                    departmentTechniclLevelListForDown.add(dateMap);
                    dataLength.add(map.get("paraName"));
                }

            }

        }
        mapList.put("data1", departmentTechniclLevelListForUp);
        mapList.put("data2", departmentTechniclLevelListForDown);
        mapList.put("data3", dataLength);
        return mapList;
    }

    @GetMapping("/user/eCharsGetForTeachJob")
    @ApiOperation("eCharsGetForTeachJob")
    public Map<String, List<Object>> eCharsGetForTeachJob() throws Exception {
        //职工专业技术职务
        List<Object> departmentTeachJobList = new ArrayList<>();
        //职工专业技术职务人数
        List<Object> teachJobdepartmentManyList = new ArrayList<>();
        List<Map<String, Object>> parametersListForJob = sysParameterService.sysParametersListByIdMap("6bf2c1de40bf40648b7b447c662ce531");
        for (Map map : parametersListForJob) {
            departmentTeachJobList.add((String) map.get("paraName"));
            teachJobdepartmentManyList.add(sysAccountService.selectManyByWhere("TECHNICL_JOB='" + (String) map.get("paraCode") + "'"));

        }
        Map<String, List<Object>> eCharsMap = new HashMap<>();
        eCharsMap.put("departmentTeachJobList", departmentTeachJobList);
        eCharsMap.put("teachJobdepartmentManyList", teachJobdepartmentManyList);
        return eCharsMap;
    }

    @GetMapping("/user/eCharsGetForParty")
    @ApiOperation("eCharsGetForParty")
    public Map<String, Object> eCharsGetForParty() throws Exception {
        List<Map<String, Object>> mapList = new ArrayList<>();
        List<Object> stringList = new ArrayList<>();
        Map<String, Object> resultMap = new HashMap<>();
        List<Map<String, Object>> parametersListForParty = sysParameterService.sysParametersListByIdMap("fd729942b22246f48b716029c452075f");
        for (Map map : parametersListForParty) {
            Map<String, Object> eCharsMap = new HashMap<>();
            eCharsMap.put("value", sysAccountService.selectManyByWhere("PARTY='" + (String) map.get("paraCode") + "'"));
            eCharsMap.put("name", map.get("paraName"));
            mapList.add(eCharsMap);
            stringList.add(map.get("paraName"));
        }
        resultMap.put("data1", mapList);
        resultMap.put("data2", stringList);
        return resultMap;
    }

    @GetMapping("/user/eCharsGetForAge")
    @ApiOperation("eCharsGetForAge")
    public List<Map<String, Object>> eCharsGetForAge() throws Exception {

        List<Map<String, Object>> ageManyList = new ArrayList<>();
        /*ageManyList.add(new HashMap<String, Object>() {{
            put("value", sysAccountService.selectAge("20", "30"));
            put("name", "20~30");
        }});
        ageManyList.add(new HashMap<String, Object>() {{
            put("value", sysAccountService.selectAge("30", "40"));
            put("name", "30~40");
        }});
        ageManyList.add(new HashMap<String, Object>() {{
            put("value", sysAccountService.selectAge("40", "50"));
            put("name", "40~50");
        }});
        ageManyList.add(new HashMap<String, Object>() {{
            put("value", sysAccountService.selectAge("50", null));
            put("name", "50以上");
        }});*/


        return ageManyList;
    }

    /*
     * 人员分析
     * @param
     * @return java.util.Map<java.lang.String,java.util.List<java.lang.Object>>
     * @author 张鑫周
     * @creed: Talk is cheap,show me the code
     * @date 2019/11/5 15:10
     */
    @GetMapping("/user/peopleMany")
    @ApiOperation("peopleMany")
    public Map<String, List<Object>> peopleMany() throws Exception {
        Map<String, List<Object>> resultMap = new HashMap<>();
        //年份集合
        List<Object> yearList = new ArrayList<>();
        //各年份正式员工人数
        List<Object> manyList = new ArrayList<>();
        //试用
        List<Object> manyList1 = new ArrayList<>();
        //实习
        List<Object> manyList2 = new ArrayList<>();
        //其他
        List<Object> manyList3 = new ArrayList<>();
        Calendar date = Calendar.getInstance();
        String year = String.valueOf(date.get(Calendar.YEAR));
        String minYear = sysAccountService.selectMinYear();
        for (int i = Integer.parseInt(minYear.trim()); i <= Integer.parseInt(year.trim()); i++) {

            yearList.add(i);
            manyList.add(sysAccountService.selectManyByYear(i + ""));
            manyList1.add(0);
            manyList2.add(0);
            manyList3.add(0);
        }
        resultMap.put("yearList", yearList);
        resultMap.put("manyList", manyList);
        resultMap.put("manyList1", manyList1);
        resultMap.put("manyList2", manyList2);
        resultMap.put("manyList3", manyList3);
        return resultMap;
    }

    @GetMapping("/user/peopleManyChange")
    @ApiOperation("peopleManyChange")
    public Map<String, List<Object>> peopleManyChange() throws Exception {
        Map<String, List<Object>> resultMap = new HashMap<>();
        //年份集合
        List<Object> yearList = new ArrayList<>();
        //各年份正式员工人数
        List<Object> manyList = new ArrayList<>();
        //试用
        List<Object> manyList1 = new ArrayList<>();
        //实习
        List<Object> manyList2 = new ArrayList<>();
        //其他
        List<Object> manyList3 = new ArrayList<>();
        Calendar date = Calendar.getInstance();
        String year = String.valueOf(date.get(Calendar.YEAR));
        String minYear = sysAccountService.selectMinYear();
        for (int i = Integer.parseInt(minYear.trim()); i <= Integer.parseInt(year.trim()); i++) {
            yearList.add(i);
            manyList.add(sysAccountService.selectManyByYear(i + "") - sysAccountService.selectManyByYear(i - 1 + ""));
            manyList1.add(0);
            manyList2.add(0);
            manyList3.add(0);
        }
        resultMap.put("yearList", yearList);
        resultMap.put("manyList", manyList);
        resultMap.put("manyList1", manyList1);
        resultMap.put("manyList2", manyList2);
        resultMap.put("manyList3", manyList3);
        return resultMap;
    }

    @GetMapping("/user/allPeopleMany")
    @ApiOperation("allPeopleMany")
    public Map<String, Object> allPeopleMany() throws Exception {
        Map map = new HashMap();
        map.put("allPeopleMany", sysAccountService.selectManyByWhere(null));
        map.put("peopleBy1", sysAccountService.selectManyByWhere("a.USER_CLASSIFY = 1"));
        map.put("peopleBy2", sysAccountService.selectManyByWhere("a.USER_CLASSIFY = 2"));
        map.put("peopleBy3", sysAccountService.selectManyByWhere("a.USER_CLASSIFY = 3"));
        map.put("peopleBy4", sysAccountService.selectManyByWhere("a.USER_CLASSIFY = 4"));
        return map;
    }
    /***************************************************决策分析-end*****************************************************************/

    /***************************************************用户状态管理-start***********************************************************/
    /**
     * 获取用户登陆状态
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/account/getUserLogonStatus")
    @ApiOperation("getUserLogonStatus")
    public String getUserLogonStatus(String loginName) {
        String isLoginOut = "false";
        try {
            String userLogonStatus = sysAccountService.getUserLogonStatus(loginName);
            if (userLogonStatus.equals("1")) {
                isLoginOut = "true";
            }
        } catch (Exception e) {
            logger.error("获取用户登陆状态异常：" + e.getMessage());
        }
        return isLoginOut;
    }

    /**
     * 修改用户登陆状态
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/account/updateLogonStatus")
    @ApiOperation("修改用户登陆状态")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "status", value = "status", required = true, paramType = "string"),
            @ApiImplicitParam(name = "loginName", value = "loginName", required = true, paramType = "string")
    })
    public void updateLogonStatus(String status, String loginName) {
        try {
            String userLoginAccount = sysAccountService.getUserLoginAccount(loginName);
            if (StringHelper.isNotBlack(userLoginAccount)) {
                sysAccountService.updateLogonStatus(status, userLoginAccount);
            } else {
                logger.error("数字科技与信息管理平台无此账号信息,无法修改账号登陆状态");
            }
        } catch (Exception e) {
            logger.error("修用户登陆状态异常：" + e.getMessage());
        }
    }

    /**
     * 获取第三方用户登陆
     *
     * @param loginAccout
     * @param thirdUrl
     * @return
     */
    @GetMapping("/account/getThridAccountInfo")
    @ApiOperation("获取第三方用户登陆")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccout", value = "loginAccout", required = true, paramType = "string"),
            @ApiImplicitParam(name = "thirdUrl", value = "thirdUrl", required = true, paramType = "string")
    })
    public Map<String, Object> getThridAccountInfo(String loginAccout, String thirdUrl) {
        Map<String, Object> result = null;
        try {
            result = sysAccountService.getThridAccountInfo(loginAccout, thirdUrl);
        } catch (Exception e) {
            logger.error("获取第三方用户登陆账号异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 用户登陆并获取权限
     *
     * @param loginName
     * @param request
     * @return
     * @throws Exception
     */
    /*@GetMapping("/user/{loginName}")
    @ApiOperation("用户登陆并获取权限")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginName", value = "loginName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "request", value = "request", required = true, paramType = "string")
    })
    public Map<String, Object> userGet(@PathVariable String loginName, HttpServletRequest request) throws Exception {
        Map<String, Object> sysAccountMap = null;
        try {
            HttpSession session = request.getSession();
            // 登录之前清除 session 中的platIdList对象
            session.removeAttribute("platIdList");
            sysAccountMap = sysAccountService.getSysAccountByLoginName(loginName);
            List<String> platIdList = sysPlatformInfoService.getPlatIdList(sysAccountMap.get("userAcctId").toString());
            session.setAttribute("platIdList", platIdList);
        } catch (Exception e) {
            logger.error("用户登陆并获取权限异常：" + e.getMessage());
        }

        return sysAccountMap;
    }*/

    /**
     * 用户退出，注销
     *
     * @throws Exception
     */
    @GetMapping("/user/loginOut")
    @ApiOperation("注销")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "request", value = "request", required = true, paramType = "string")
    })
    public Map<String, Object> loginOut(HttpServletRequest request) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        try {
            HttpSession session = request.getSession();
            if (session == null) {
                resMap.put("msg", "session为null");
                return resMap;
            }
            // 让session失效
            session.invalidate();
            resMap.put("msg", "session清除");
        } catch (Exception e) {
            logger.error("用户退出异常：" + e.getMessage());
        }
        return resMap;
    }

    //单点注销
    @GetMapping("/user/singleClose")
    @ApiOperation("单点注销")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "accountId", value = "accountId", required = true, paramType = "string")
    })
    public void singleClose(String accountId) throws Exception {
        String oaSingleClose = "";
        // 清除redis中的信息
        SysAccount sysAccount = sysAccountService.findByUserAcctId(accountId);
        redisTemplate.delete(sysAccount.getLoginAccount());
        redisTemplate.delete(sysAccount.getLoginAccount() + "RefreshedToken");
        System.out.println(accountId);
        String oaResult = Http.doGet(oaSingleClose + accountId);
        System.out.println(oaResult);
    }

    //获取用户信息
    @GetMapping("/account/findByloginAccount")
    @ApiOperation("获取用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "账号", required = false, paramType = "string"),
            @ApiImplicitParam(name = "phone", value = "手机号", required = false, paramType = "string"),
            @ApiImplicitParam(name = "emailAddress", value = "邮箱", required = false, paramType = "string")
    })
    public Map<String, Object> findByloginAccount(String loginAccount, String phone, String emailAddress) throws Exception {
        Map<String, Object> map = new HashMap<>();
        map = sysAccountService.getSysAccount(loginAccount, phone, emailAddress);
        return map;
    }
    /*****************************************************用户状态管理-end***************************************************************/
    public int getNeedNotfiy(String appCode) throws Exception {
        return sysAccountService.getNeedNotfiy(appCode);
    }


    public String getNotfiyUrl(String appCode) throws Exception {
        return sysAccountService.getNotfiyUrl(appCode);
    }

    //更改个人中心用户信息
    @GetMapping("/account/updatePersonal")
    @ApiOperation("统一账号更改个人中心用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sysAccount", value = "用户实体",  paramType = "sysAccount")
    })
    public Map<String, Object> findByloginAccount(SysAccount sysAccount) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            sysAccount.setUpdateTime(TimeHelper.getCurrentTime());
            sysAccountService.updateAccount(sysAccount);
            map.put("code","1");
            map.put("msg","更新用户信息成功");
        }catch (Exception e){
            map.put("code","0");
            map.put("msg","更新用户信息失败");
            logger.error("统一账号更改个人中心用户信息异常" + e.getMessage());
        }
        return map;
    }

    @PostMapping("/account/updateSyncPersonal")
    @ApiOperation("同步账号更改个人中心用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sysAccount", value = "用户实体",  paramType = "sysAccount")
    })
    public Map<String, Object> updateSyncPersonal(@RequestBody SysAccountMiddle sysAccountMiddle) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            sysAccountService.updateSyncPersonal(sysAccountMiddle);
            map.put("code","1");
            map.put("msg","更新用户信息成功");
        }catch (Exception e){
            map.put("code","0");
            map.put("msg","更新用户信息失败");
            logger.error("同步账号更改个人中心用户信息异常" + e.getMessage());
        }
        return map;
    }

    //检查弱密码
    @GetMapping("/account/checkIsOriginPwd")
    @ApiOperation("检查是否为初始密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "用户账号",  paramType = "sysAccount")
    })
    public Map<String, Object> checkPwd(String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            String origStr = "szsn@123";
            String str = sysAccountService.checkPwd(userAcctId).substring(8);
            if(new BCryptPasswordEncoder().matches(origStr,str)){
                map.put("flag",true);
            }else{
                map.put("flag",false);
            }
            map.put("code",1);
        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("检查是否为初始密码异常" + e.getMessage());
        }
        return map;
    }


    @GetMapping("/account/checkSyncIsOriginPwd")
    @ApiOperation("检查同步账号是否为初始密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "用户账号",  paramType = "sysAccount")
    })
    public Map<String, Object> checkSyncIsOriginPwd(String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            String origStr = "szsn@123";
            String str = sysAccountService.getSyncAccountPwd(userAcctId).substring(8);
            if(new BCryptPasswordEncoder().matches(origStr,str)){
                map.put("flag",true);
            }else{
                map.put("flag",false);
            }
            map.put("code",1);
        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("检查是否为初始密码异常" + e.getMessage());
        }
        return map;
    }

    // 转换账号
    @RequestMapping(name = "/account/convert",method=RequestMethod.GET)
    @ApiOperation("转换账号, 将业务账号转换为标准账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "用户账号", required = true, paramType = "String"),
            @ApiImplicitParam(name = "appCode", value = "应用code", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userType", value = "用户类型", required = true, paramType = "String"),
            @ApiImplicitParam(name = "loginPassword", value = "业务账号密码", required = true, paramType = "String")
    })
    public Map<String, Object> convert(@RequestParam("loginAccount") String loginAccount,
                                       @RequestParam("appCode") String appCode,
                                       @RequestParam("userType") String userType,
                                       @RequestParam("loginPassword") String loginPassword) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            Map<String, Object> middleAccount = sysAccountService.getByAccountAndCode(loginAccount, appCode);
            if (middleAccount == null) {
                map.put("code", "0");
                map.put("msg", "请输入正确的账号。");
                return map;
            }else {
                // 1、将业务账号信息保存一份在标准账号表中
                String syncUserAcctId = middleAccount.get("SYNC_USER_ACCT_ID")!=null?middleAccount.get("SYNC_USER_ACCT_ID").toString():"";
                String syncUserName = middleAccount.get("SYNC_USER_NAME")!=null?middleAccount.get("SYNC_USER_NAME").toString():loginAccount;
                SysAccount sysAccount = new SysAccount();
                String uuid = UUID.randomUUID().toString().replace("-", "");
                sysAccount.setUserAcctId(uuid);
                sysAccount.setLoginAccount(loginAccount);
                sysAccount.setLoginPassword(loginPassword);
                sysAccount.setUserName(syncUserName);
                sysAccount.setUserType(userType);
                sysAccount.setUserState("1");
                sysAccount.setDelState("0");
                sysAccount.setCreateTime(TimeHelper.getCurrentTime());
                sysAccount.setIsWeakPdChange("0");
                sysAccountService.addAccount(sysAccount);
                // 2、并创建业务账号和标准账号关联关系
//                String relUuid = UUID.randomUUID().toString().replace("-", "");
//                SyncAcctRel syncAcctRel = new SyncAcctRel(relUuid, uuid, syncUserAcctId);
//                syncAcctRelService.addSyncAcctRel(syncAcctRel);
                //转换后分配应用
                SysAcctApplicationRel sysAcctApplicationRel = new SysAcctApplicationRel();
                sysAcctApplicationRel.setAcctApplicationId(getUUID());
                sysAcctApplicationRel.setAppCode(appCode);
                sysAcctApplicationRel.setUserAcctId(uuid);
                List<SysAcctApplicationRel> list = new ArrayList<>();
                list.add(sysAcctApplicationRel);
                sysAcctApplicationRelService.saveUserApplication(list);
                //保存用户与角色关系
                List<String> roleList = sysAccountService.getRoleIdByUserId(syncUserAcctId);
                if(!CollectionUtils.isEmpty(roleList)){
                    for (String roleID : roleList) {
                        sysAccountService.saveUserRole(getUUID(), uuid, roleID);
                    }
                }
                //保存用户与机构关系
                List<String> mechanismList = sysAccountService.getMechanismIdByUserId(syncUserAcctId);
                if(!CollectionUtils.isEmpty(mechanismList)){
                    for (String mechanismID : mechanismList) {
                        sysAccountService.saveUserMechanism(getUUID(), uuid, mechanismID);
                    }
                }
                //改变sysAccountMiddle是否转换状态
                sysAccountService.updateIsCovert(syncUserAcctId);
                map.put("code", "200");
                map.put("msg", "账号转换成功。");
            }

        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("账号转换异常" + e.getMessage());
        }
        return map;
    }

    // 账号绑定
    @GetMapping("/account/bindRel")
    @ApiOperation("将业务账号绑定一个标准账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "标准账号用户ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "syncUserAcctId", value = "业务账号用户ID", required = true, paramType = "String")
    })
    public Map<String, Object> bindRel(@RequestParam("userAcctId") String userAcctId,
                                       @RequestParam("syncUserAcctId") String syncUserAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            // 2、并创建业务账号和标准账号关联关系
            String relUuid = UUID.randomUUID().toString().replace("-", "");
            SyncAcctRel syncAcctRel = new SyncAcctRel(relUuid, userAcctId, syncUserAcctId);
            syncAcctRelService.addSyncAcctRel(syncAcctRel);

            map.put("code", "200");
            map.put("msg", "账号绑定成功。");

        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("账号绑定异常" + e.getMessage());
        }
        return map;
    }

    // 账号解除绑定
    @GetMapping("/account/delBindRel")
    @ApiOperation("将业务账号绑定一个标准账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "标准账号用户ID", required = true, paramType = "String"),
            @ApiImplicitParam(name = "syncUserAcctId", value = "业务账号用户ID", required = true, paramType = "String")
    })
    public Map<String, Object> delBindRel(@RequestParam("userAcctId") String userAcctId,
                                       @RequestParam("syncUserAcctId") String syncUserAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            syncAcctRelService.delBindRel(userAcctId, syncUserAcctId);
            map.put("code", "200");
            map.put("msg", "解除绑定成功。");
        }catch (Exception e){
            map.put("code",0);
            logger.error("解除绑定异常" + e.getMessage());
        }
        return map;
    }

    // 账号绑定
    @GetMapping("/account/findSyncByAppCode")
    @ApiOperation("根据appCode查询业务账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String")
    })
    public Map<String, Object> findSyncByAppCode(@RequestParam("appCode") String appCode) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            List<Map<String, Object>> syncAcctList = sysAccountService.findSyncByAppCode(appCode);
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("syncAcctList", syncAcctList);

        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("查询异常" + e.getMessage());
        }
        return map;
    }

    // 业务账号密码验证
    @GetMapping("/account/checkSyncPwd")
    @ApiOperation("根据appCode查询业务账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "String"),
            @ApiImplicitParam(name = "syncAcct", value = "syncAcct", required = true, paramType = "String"),
            @ApiImplicitParam(name = "password", value = "password", required = true, paramType = "String"),
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String")
    })
    public Map<String, Object> checkSyncPwd(@RequestParam("appCode") String appCode,
                                            @RequestParam("syncAcct") String syncAcct,
                                            @RequestParam("password") String password,
                                            @RequestParam("userAcctId") String userAcctId,
                                            @RequestParam("loginAccount") String loginAccount) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            Map<String, Object> syncAcctMap = sysAccountService.getByAccountAndCode(syncAcct, appCode);
            if (syncAcctMap != null) {
                if(syncAcct.equals(loginAccount) && (syncAcctMap == null || CollectionUtils.isEmpty(syncAcctMap))){
                    map.put("flag",false);
                    map.put("msg", "不能绑定当前登录账号");
                    map.put("code","200");
                    return map;
                }
                Map<String, Object> userMap = sysAccountService.getBindUser(userAcctId,syncAcctMap.get("SYNC_USER_ACCT_ID").toString());
                if(userMap != null && !userMap.isEmpty()){
                    map.put("flag",false);
                    map.put("msg", "当前输入账号已被绑定");
                    map.put("code","200");
                    return map;
                }
                int bindNum = sysAccountService.getBindUserByAppCode(appCode,userAcctId);
                if(bindNum >= 1){
                    map.put("flag",false);
                    map.put("msg", "当前应用中已经有账号被绑定，每个应用只能绑定一个账号");
                    map.put("code","200");
                    return map;
                }
                String str = syncAcctMap.get("SYNC_LOGIN_PASSWORD").toString();
                if (new BCryptPasswordEncoder().matches(password,str.substring(8))){
                    map.put("flag",true);
                    map.put("syncAcctId", syncAcctMap.get("SYNC_USER_ACCT_ID"));
                    map.put("code","200");
                    return map;
                }else{
                    map.put("flag",false);
                    map.put("msg", "密码输入错误");
                    map.put("code","200");
                    return map;
                }
            } else {
                map.put("flag",false);
                map.put("msg", "应用或账号信息错误");
                map.put("code","200");
                return map;
            }
        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("查询异常" + e.getMessage());
        }
        return map;
    }

    // 业务账号密码验证
    @GetMapping("/account/findBindSyncAcct")
    @ApiOperation("根据当前登录账号查询绑定的业务账号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String")
    })
    public Map<String, Object> findBindSyncAcct(@RequestParam("userAcctId") String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try{
            List<Map<String, Object>> syncAcctList = sysAccountService.findBindSyncAcct(userAcctId);
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("syncAcctList", syncAcctList);

        }catch (Exception e){
            map.put("code",0);
            map.put("flag",false);
            logger.error("查询异常" + e.getMessage());
        }
        return map;
    }

    @GetMapping(value = "/account/findSyncAcctById")
    @ApiOperation("同步账号与原密码进行比较")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "syncAcctId", value = "syncAcctId", required = true, paramType = "string")
    })
    public Map<String,Object> findSyncAcctById(@RequestParam(value = "syncAcctId") String syncAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            Map<String,Object> sysAccountMiddle = sysAccountService.getAcctMiddle(syncAcctId);
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("sysAccountMiddle", sysAccountMiddle);
        } catch (Exception e) {
            map.put("code",0);
            logger.error("业务账号查询异常：" + e.getMessage());
        }
        return map;
    }

    @GetMapping(value = "/account/getUserInfoOfBind")
    @ApiOperation("查询被绑定的账号信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string")
    })
    public Map<String,Object> getUserInfoOfBind(@RequestParam(value = "userAcctId") String userAcctId,@RequestParam(value = "appCode") String appCode) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            Map<String,Object> sysAccountMiddleInfo = sysAccountService.getUserInfoOfBind(userAcctId,appCode);
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("data", sysAccountMiddleInfo);
        } catch (Exception e) {
            map.put("code",0);
            logger.error("查询被绑定的账号信息异常：" + e.getMessage());
        }
        return map;
    }

    @GetMapping(value = "/account/isUserExistInApp")
    @ApiOperation("查询账号在应用中是否存在")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string")
    })
    public Map<String,Object> isUserExistInApp(@RequestParam(value = "loginAccount") String loginAccount,@RequestParam(value = "appCode") String appCode) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            Map<String,Object> retMap = new HashMap<>();
            boolean isVisit = true;
            boolean isBind = false;
            //1、查询该用户在同步表里有没有数据
            int num1 = sysAccountService.isUserExistInApp(appCode,loginAccount);
            if(num1 < 1){//如果没有，查询是否绑定
                int num2 = sysAccountService.existInBind(appCode,loginAccount);
                if(num2 < 1){//如果没有绑定，查询是否是老用户
                    int num3 = sysAccountService.isOldUser(loginAccount,"2021");
                    if(num3 >= 1){//如果是老用户
                        isVisit = false;
                    }
                }else{
                    isBind = true;
                }
            }
            retMap.put("isBind",isBind);
            retMap.put("isVist",isVisit);
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("data", retMap);
        } catch (Exception e) {
            map.put("code",0);
            logger.error("查询账号在应用中是否存在异常：" + e.getMessage());
        }
        return map;
    }
    /**
     * 获取用户已授权的应用
     * @return
     */
    @GetMapping("/account/getMiddleApplication")
    @ApiOperation("获取业务账号对应的应用")
    @ApiImplicitParams({@ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string")})
    public Map<String,Object> getMiddleApplication(@RequestParam(value = "userAcctId") String userAcctId){
        Map<String,Object> map = new HashMap<>();
        List<Map<String, Object>> appList = new ArrayList<>();
        List<Map<String, Object>> currentUserAppList = new ArrayList<>();
        try{
            appList = sysAccountService.getMiddleApplication(userAcctId);
//            currentUserAppList = sysAccountService.getAppByUserAcctId(userAcctId);
//            Map<String, Object> userAppsMap = currentUserAppList.stream().collect(
//                    Collectors.toMap(w -> w.get("APP_CODE").toString(),
//                            w -> w));
//            Iterator<Map<String, Object>> it = appList.iterator();
//            while(it.hasNext()){
//                Map<String, Object> appMap = it.next();
//                String appCode = appMap.get("APP_CODE")!=null?appMap.get("APP_CODE").toString():"";
//                String appName = appMap.get("APP_NAME")!=null?appMap.get("APP_NAME").toString():"";
//                if (StringUtils.isBlank(appName) || StringUtils.isBlank(appCode)
//                        || userAppsMap.get(appCode)!=null) {
//                    it.remove();
//                }
//            }
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("appList", appList);
        }catch (Exception e){
            logger.error("查询已授权应用异常：" + e.getMessage());
        }
        return map;
    }

    @GetMapping(value = "/account/resetPwd")
    @ApiOperation("密码初始化")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string")
    })
    public String resetPwd(@RequestParam(value = "userAcctId") String userAcctId){
        Map<String,Object> map = new HashMap<>();
        String code = "";
        try {
            String pwd = "{bcrypt}" + new BCryptPasswordEncoder().encode("szsn@123");
            sysAccountService.resetPwd(userAcctId,pwd);
            code = "1";
        } catch (Exception e) {
            code = "0";
            logger.error("密码初始化异常：" + e.getMessage());
        }
        return code;
    }

    @GetMapping(value = "/account/checkRoleAndMechanismIsSameApp")
    @ApiOperation("校验所选角色与机构是否属于同一个应用")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "roleId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismId", value = "mechanismId", required = true, paramType = "string")
    })
    public boolean checkRoleAndMechanismIsSameApp(@RequestParam(value = "roleId") String roleId,@RequestParam(value = "mechanismId") String mechanismId){
        boolean code = true;
        try {
            List<String> appCodes1 = null;
            List<String> appCodes2 = null;
            List<String> appCodes3 = new ArrayList<>();
            if (StringHelper.isNotBlack(roleId)) {
                String[] roles = roleId.split(",");
                appCodes1 = sysRoleService.getAppCodeByRoleId(roles);
            }
            if(StringHelper.isNotBlack(mechanismId)){
                String[] mechanismIds = mechanismId.split(",");
                appCodes2 = sysMechanismService.getAppCodeByMechanismId(mechanismIds);
            }
            if(appCodes1 != null){
                for(String str1 : appCodes1){
                    if(!"AM1424666648660545536".equals(str1)){
                        appCodes3.add(str1);
                    }
                }
            }

            if(appCodes1 != null && appCodes2 != null){
                if((appCodes2.size() == appCodes3.size() && appCodes2.containsAll(appCodes3)) || (appCodes1.size() == 1 && appCodes1.get(0).equals("AM1424666648660545536"))){
                    code = true;
                }else{
                    code = false;
                }
            }

        } catch (Exception e) {
            logger.error("校验所选角色与机构是否属于同一个应用异常：" + e.getMessage());
        }
        return code;
    }

    @GetMapping(value = "/account/getAppOfMechanism")
    @ApiOperation("查询用户机构对应的应用编码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "string"),
    })
    public Map<String,Object> getAppOfMechanism(@RequestParam(value = "userAcctId") String userAcctId) throws Exception {
        Map<String,Object> map = new HashMap<>();
        try {
            String appCode = sysAccountService.getAppOfMechanism(userAcctId);
            map.put("code", "200");
            map.put("msg", "查询成功。");
            map.put("data", appCode);
        } catch (Exception e) {
            map.put("code",0);
            logger.error("查询用户机构对应的应用编码异常：" + e.getMessage());
        }
        return map;
    }

    @PostMapping("/account/getUserNamesByUserIds")
    public List<Map<String, String>> getUserNamesByUserIds(@RequestBody List<String> userIds){
        return sysAccountService.getUserNamesByUserIds(userIds);
    }

    @GetMapping("/account/getUserInfoByNameAndPhone")
    public Map<String, String> getUserInfoByNameAndPhone(String userName, String phone){
        return sysAccountService.getUserInfoByNameAndPhone(userName, phone);
    }

    @GetMapping("/account/getAccountMechanismRel")
    public List<Map<String, String>> getAccountMechanismRel(String userAcctId, String mechanismId){
        return sysAccountService.getAccountMechanismRel(userAcctId, mechanismId);
    }
}
