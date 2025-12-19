package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.dto.AuthTokenDto;
import com.zdww.agro.manager.dto.DepartmentAddDTO;
import com.zdww.agro.manager.dto.ThirdUserAddDTO;
import com.zdww.agro.manager.dto.ThirdUserTokenAddDTO;
import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.service.SysUserGroupService;
import com.zdww.agro.manager.service.SysMechanismService;
import com.zdww.agro.manager.service.SysUserGroupService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;


@RestController
@RequestMapping("/dataSync")
public class DataSyncController {
    private Logger logger = LoggerFactory.getLogger(DataSyncController.class);

    @Autowired
    private DataSyncService dataSyncService;
    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;
    @Resource(name = "sysUserGroupServiceImpl")
    private SysUserGroupService sysUserGroupService;
    @Autowired
    private SysMechanismService sysMechanismService;

    @ApiOperation("accountSync：账号同步，向管控系统同步用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "", value = "", required = true, paramType = "")
    })
    @PostMapping("/accountSync")
    public Map<String,Object> accountSync(){
        Map<String,Object> retMap = new HashMap<>();
        try{
            //List<Map<String,Object>> OAdeptList = sysUserGroupService.getAllDepts();
            List<Map<String,Object>> userList = sysUserGroupService.getAllUsers();
            List<Map<String,Object>> mechanismList = sysMechanismService.getMechanismList("AM1422177349595697152");
            for(Map userMap : userList){
                for(Map deptMap : mechanismList){
                   if(userMap.get("OUNAME").equals(deptMap.get("mechanismName"))){
                       userMap.put("deptCode",deptMap.get("mechanismCode"));
                   }
                }
            }
            List<DepartmentAddDTO> syncDeptList = new ArrayList<>();
            int a = 0;
            for(Map deptMap : mechanismList){
                a++;
                DepartmentAddDTO departmentAddDTO = new DepartmentAddDTO();
                departmentAddDTO.setName(deptMap.get("mechanismName").toString());
                departmentAddDTO.setCode(deptMap.get("mechanismCode").toString());
                departmentAddDTO.setParentCode(deptMap.get("parentMechanismCode").toString());
                syncDeptList.add(departmentAddDTO);
                logger.info("deptName========"+deptMap.get("mechanismName").toString());
                logger.info("deptNum========"+a);
            }
            //同步机构数据
            Map<String,Object> deptRetMap = dataSyncService.addDepartmentBatch(syncDeptList);
            logger.info("机构同步结果========"+deptRetMap.toString());

            List<ThirdUserAddDTO> syncUserList = new ArrayList<>();
            int b = 0;
            for(Map userMap : userList){
                b++;
                ThirdUserAddDTO thirdUserAddDTO = new ThirdUserAddDTO();
                List<String> deptCodeList = new ArrayList<>();
                List<String> roleCodeList = new ArrayList<>();
                List<String> userGroupCodeList = new ArrayList<>();
                deptCodeList.add(userMap.get("deptCode").toString());
                thirdUserAddDTO.setDeptCodeList(deptCodeList);
                thirdUserAddDTO.setNickName(userMap.get("LOGINID").toString());
                thirdUserAddDTO.setRoleCodeList(roleCodeList);
                thirdUserAddDTO.setUserGroupCodeList(userGroupCodeList);
                thirdUserAddDTO.setUserName(userMap.get("LOGINID").toString());
                thirdUserAddDTO.setUserPassword(userMap.get("PASSWORD").toString());
                syncUserList.add(thirdUserAddDTO);
                logger.info("userName========"+userMap.get("LOGINID").toString());
                logger.info("userNum========"+b);
            }
            //同步用户数据
            Map<String,Object> userRetMap = dataSyncService.addUserBatch(syncUserList);
            logger.info("用户同步结果========"+userRetMap.toString());

        }catch (Exception e){
            logger.error("数据同步异常：" + e.getMessage());
        }
        return retMap;
    }


    @PostMapping("/accountAdd")
    @Transactional(rollbackFor = Exception.class)
    public Map<String,Object> accountAdd(){
        Map<String,Object> retMap = new HashMap<>();
        try{
            //List<Map<String,Object>> OAdeptList = sysUserGroupService.getAllDepts();
            List<Map<String,Object>> userList = sysUserGroupService.getAllUsers();
            List<Map<String,Object>> mechanismList = sysMechanismService.getMechanismList("AM1422177349595697152");
            for(Map userMap : userList){
                for(Map deptMap : mechanismList){
                    if(userMap.get("mechanismName").equals(deptMap.get("mechanismName"))){
                        userMap.put("mechanismId",deptMap.get("mechanismId"));
                    }
                }
            }
            int i=0;
            for(Map map : userList){
                i++;
                SysAccount sysAccount = new SysAccount();
                sysAccount.setUserAcctId(map.get("userAcctId").toString());
                sysAccount.setLoginAccount(map.get("loginAccount").toString());
                sysAccount.setLoginPassword(map.get("loginPassword").toString());
                sysAccount.setUserName(map.get("userName").toString());
                sysAccount.setUserSex(map.get("userSex").toString());
                sysAccount.setUserBirthday("");
                sysAccount.setUserPosition("");
                sysAccount.setUserTele("");
                sysAccount.setUserEmail("");
                sysAccount.setUserState("1");
                sysAccount.setCreateTime(map.get("createTime").toString());
                sysAccount.setUserType("");
                sysAccount.setDelState("0");
//                System.out.println("用户第"+i+"个"+sysAccount.toString());
                sysAccountService.addAccount(sysAccount);
                sysAccountService.saveUserMechanism(getUUID(), sysAccount.getUserAcctId(), map.get("mechanismId").toString());
//                System.out.println("用户机构关系第"+i+"个"+map.get("mechanismName").toString());
            }

        }catch (Exception e){
            logger.error("数据同步异常：" + e.getMessage());
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        }
        return retMap;
    }



    @ApiOperation("addOrUpdateUserToken：同步或更新用户token，向管控系统同步用户token等信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "AuthTokenDto", value = "登录token信息", required = true, paramType = "AuthTokenDto"),
            @ApiImplicitParam(name = "userName", value = "用户名称", required = true, paramType = "string")
    })
    @PostMapping("/addOrUpdateUserToken")
    public Map<String,Object> addOrUpdateUserToken(@RequestBody AuthTokenDto authTokenDto,@RequestParam(value = "userName")String userName){
        Map<String,Object> retMap = new HashMap<>();
        ThirdUserTokenAddDTO thirdUserTokenAddDTO = new ThirdUserTokenAddDTO();
        try{
            Map<String, Object> sysAccount = sysAccountService.getSysAccountByLoginName(userName);
            String userAcctId = sysAccount.get("userAcctId").toString();
            List<Map<String,String>>  userGroupCodeList = sysUserGroupService.getUserGroupByUserId(userAcctId);
            List<String> groupCodeList = new ArrayList<>();
            List<String> groupNameList = new ArrayList<>();
            for(Map<String,String> ugcl : userGroupCodeList){
                groupCodeList.add(ugcl.get("userGroupCode"));
                groupNameList.add(ugcl.get("userGroupName"));
            }
            thirdUserTokenAddDTO.setUserToken(authTokenDto.getToken());
            thirdUserTokenAddDTO.setUserName(userName);
            thirdUserTokenAddDTO.setUserId(userAcctId);
            thirdUserTokenAddDTO.setGroupId(userGroupCodeList.toString());
            thirdUserTokenAddDTO.setGroupName(groupNameList.toString());
            thirdUserTokenAddDTO.setExpireSeconds(String.valueOf(authTokenDto.getExpiresIn()));
            retMap = dataSyncService.addOrUpdateUserToken(thirdUserTokenAddDTO);
            logger.info("同步结束--------"+retMap.toString());
        }catch (Exception e){
            logger.error("用户token异常：" + e.getMessage());
        }
        return retMap;
    }
    @ApiOperation("deleteUserToken：删除用户token，用户token删除信息向管控系统同步")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userName", value = "用户名称", required = true, paramType = "string")
    })
    @PostMapping("/deleteUserToken")
    public Map<String,Object> deleteUserToken(@RequestParam(value = "userName") String userName){
        Map<String,Object> retMap = new HashMap<>();
        try{
            retMap = dataSyncService.deleteUserToken(userName);
            logger.info("同步结束--------"+retMap.toString());
        }catch (Exception e){
            logger.error("用户token删除异常：" + e.getMessage());
        }
        return retMap;
    }




}
