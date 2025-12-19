package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.model.SysAccountMiddle;
import com.zdww.agro.manager.service.NoticeService;
import com.zdww.agro.manager.service.SysAccountMiddleService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import com.zdww.agro.manager.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

@RestController
@RequestMapping("/accountMiddle")
public class SysAccountMiddleController {

    private Logger logger = LoggerFactory.getLogger(SysAccountController.class);

    @Autowired
    private SysAccountMiddleService sysAccountMiddleService;
    @Autowired
    private SysAccountService sysAccountService;
    @Autowired
    private NoticeService noticeService;

    @PostMapping(value = "/insertMiddleAccount")
    @ApiOperation("新增账户信息（编外用户）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sysAccount", value = "用户账号管理对象", required = true, paramType = "sysAccount"),
            @ApiImplicitParam(name = "roleId", value = "角色id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismId", value = "机构id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaId", value = "区划id", required = true, paramType = "string")
    })
    public SysAccountMiddle accountAdd(@RequestBody SysAccountMiddle sysAccountMiddle, @RequestParam(value = "roleId") String roleId, @RequestParam(value = "mechanismId") String mechanismId, @RequestParam(value = "areaId") String areaId) throws Exception {
        try {
            Map<String,Object> newMap = new HashMap<>();
            newMap.put("appCode",sysAccountMiddle.getAppCode());
            newMap.put("createDate", com.zdww.agro.utils.TimeHelper.getCurrentTime());
            newMap.put("userId", UUIDTool.getUUID());
            newMap.put("loginPassword","{bcrypt}" + new BCryptPasswordEncoder().encode("szsn@123"));
            newMap.put("loginAccount",sysAccountMiddle.getSyncLoginAccount());
            newMap.put("userName",sysAccountMiddle.getSyncUserName());
            newMap.put("userSex",sysAccountMiddle.getSyncUserSex());
            newMap.put("userTel",sysAccountMiddle.getSyncUserTele());
            newMap.put("isSuzhoudao","1");
            // 先保存用户
            /**********************************新增用户信息************************************/
            sysAccountService.insertAccountMiddle(newMap);

            /**********************************保存用户角色关系表**********************************/
            List<String> roleList = new ArrayList<>();
            List<String> mechanismList = new ArrayList<>();
            if (StringHelper.isNotBlack(roleId)) {
                String[] roles = roleId.split(",");
                for (String roleID : roles) {
                    roleList.add(roleID);
                    sysAccountService.saveUserRole(getUUID(), newMap.get("userId").toString(), roleID);
                }
            }
            //保存用户机构关系表
            if(StringHelper.isNotBlack(mechanismId)){
                String[] mechanismIds = mechanismId.split(",");
                for (String mechanismID : mechanismIds) {
                    mechanismList.add(mechanismID);
                    sysAccountService.saveUserMechanism(getUUID(), newMap.get("userId").toString(), mechanismID);
                }
            }
            //保存用户行政区划关系
            if(areaId != null && !"".equals(areaId)){
                sysAccountService.saveUserAreaRel(getUUID(), newMap.get("userId").toString(),areaId);
            }
            //通知消息
            List<String> appCodes = new ArrayList<>();
            List<String> paraList = new ArrayList<>();
            appCodes.add(sysAccountMiddle.getAppCode());
            paraList.add("accountInfo");
            noticeService.noticeUser(appCodes,paraList);
        } catch (Exception e) {
            logger.error("新增账户信息异常：" + e.getMessage());
        }
        return sysAccountMiddle;
    }


    @GetMapping("/getMiddleAccountInfo")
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
            SysAccountMiddle sysAccountMiddle = sysAccountService.getAccountMiddle(userAcctId);
            retMap.put("mechanismName",mechanismName);
            retMap.put("areaName",areaName);
            retMap.put("areaId",areaId);
            retMap.put("sysAccountMiddle",sysAccountMiddle);
        }catch (Exception e){
            logger.error("查询用户信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping(value = "/updateMiddleAccount")
    @ApiOperation("更新账户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sysAccount", value = "用户账号管理对象", required = true, paramType = "sysAccount"),
            @ApiImplicitParam(name = "roleId", value = "角色id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismId", value = "机构id", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaId", value = "区划id", required = true, paramType = "string")
    })
    public SysAccountMiddle accountUpdate(@RequestBody SysAccountMiddle sysAccountMiddle, @RequestParam(value = "roleId") String roleId,@RequestParam(value = "mechanismId") String mechanismId,@RequestParam(value = "areaId") String areaId) throws Exception {
        try {
            sysAccountMiddle.setUpdateTime(TimeHelper.getCurrentTime());
            /************************************更新账户信息************************************/
            sysAccountMiddleService.updateAccount(sysAccountMiddle);
            /************************************ 更新用户角色关系表***************************/
            // 先删除用户角色中间表数据
            sysAccountService.deleteAccountRole(sysAccountMiddle.getSyncUserAcctId());
            List<String> roleList = new ArrayList<>();
            List<String> mechanismList = new ArrayList<>();
            // 保存用户角色关系表
            if (StringHelper.isNotBlack(roleId)) {
                String[] roles = roleId.split(",");
                for (String roleID : roles) {
                    roleList.add(roleID);
                    sysAccountService.saveUserRole(getUUID(), sysAccountMiddle.getSyncUserAcctId(), roleID);
                }
            }
            //删除用户机构关系表
            sysAccountService.deleteAcctMechanism(sysAccountMiddle.getSyncUserAcctId());
            //保存用户机构关系
            if(StringHelper.isNotBlack(mechanismId)){
                String[] mechanismIds = mechanismId.split(",");
                for (String mechanismID : mechanismIds) {
                    mechanismList.add(mechanismID);
                    sysAccountService.saveUserMechanism(getUUID(), sysAccountMiddle.getSyncUserAcctId(), mechanismID);
                }
            }
            //删除用户区划关系
            sysAccountService.deleteUserAreaRel(sysAccountMiddle.getSyncUserAcctId());
            //保存用户区划关系
            if(areaId != null && !"".equals(areaId)){
                sysAccountService.saveUserAreaRel(getUUID(), sysAccountMiddle.getSyncUserAcctId(),areaId);
            }
            //通知消息
            List<String> appCodes = new ArrayList<>();
            List<String> paraList = new ArrayList<>();
            appCodes.add(sysAccountMiddle.getAppCode());
            paraList.add("accountInfo");
            noticeService.noticeUser(appCodes,paraList);
        } catch (Exception e) {
            logger.error("更新账户信息异常：" + e.getMessage());
        }
        return sysAccountMiddle;
    }

    @GetMapping("/getAccountRepeat")
    @ApiOperation("校验用户账号是否存在")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "登陆账户", required = true, paramType = "string"),
            @ApiImplicitParam(name = "userAcctId", value = "用户id", required = true, paramType = "string"),
    })
    public SysAccountMiddle getAccountRepeat(@RequestParam("loginAccount") String loginAccount, @RequestParam("userAcctId") String userAcctId) {
        SysAccountMiddle sysAccountMiddle = null;
        try {
            if(StringUtils.isEmpty(userAcctId)){
                sysAccountMiddle = sysAccountMiddleService.getMiddleAccountByLoginAccount(loginAccount);
            }
        } catch (Exception e) {
            logger.error("校验用户账号是否存在异常：" + e.getMessage());
        }
        return sysAccountMiddle;
    }
}
