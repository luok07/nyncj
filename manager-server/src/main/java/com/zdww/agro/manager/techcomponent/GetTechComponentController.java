package com.zdww.agro.manager.techcomponent;

import com.zdww.agro.manager.service.GetTechComponentService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;

/**
 * @author fqc
 * @date 2021/8/4 9:59
 **/
@RestController
@RequestMapping("/tech")
public class GetTechComponentController {
    private Logger logger = LoggerFactory.getLogger(GetTechComponentController.class);

    @Resource(name = "getTechComponentImpl")
    private GetTechComponentService getTechComponentService;



    /**
     *通过用户主键查询用户信息
     *
     * @param userAcctId 用户主键
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getUserInfo")
    @ApiOperation("通过用户主键查询用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户主键", required = true, paramType = "String"),
    })
    public Map<String,Object> getSyncUser(@RequestParam String userAcctId) throws Exception{
        Map<String,Object> userMap = new HashMap<>();
        try{
            userMap = getTechComponentService.getAccountMap(userAcctId);
        }catch (Exception e){
            logger.error(e.getMessage());

        }
        return userMap;
    }

    /**
     * 通过用户Id查询给用户已授权的应用
     * @param userAcctId
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getAuthorizeAppList")
    @ApiOperation("通过用户Id查询给用户已授权的应用")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户Id", required = true, paramType = "string"),
    })
    public List<Map<String,Object>> getAuthorizeAppList(@RequestParam String userAcctId) throws Exception{
        List<Map<String,Object>> appList = new ArrayList<>();
        try{
            appList = getTechComponentService.getAuthorizeAppList(userAcctId);
        }catch (Exception e){
            logger.error(e.getMessage());
        }
        return appList;
    }

    /**
     * 通过用户主键查询给用户授权的角色信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getRole")
    @ApiOperation("通过用户主键查询给用户授权的角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户主键", required = true, paramType = "String"),
    })
    public List<Map<String,Object>> getRole(@RequestParam String userAcctId) throws Exception{
        List<Map<String,Object>> roleList = new ArrayList<>();
        try{
            roleList = getTechComponentService.getAccountRole(userAcctId);
        }catch (Exception e){
            logger.error(e.getMessage());

        }
        return roleList;
    }



    /**
     * 获取应用下所有角色
     *
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getAppRole")
    @ApiOperation("获取应用下所有角色")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "string"),
    })
    public List<Map<String,Object>> getAppRole(@RequestParam String appCode) throws Exception{
        List<Map<String,Object>> appRoleList = new ArrayList<>();
        try{
            appRoleList = getTechComponentService.getAppRoleList(appCode);
        }catch(Exception e){
            logger.error(e.getMessage());
        }
        return appRoleList;
    }

    /**
     * 获取应用下所有人员
     *
     * @param appCode 应用编码
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getAppAccount")
    @ApiOperation("获取应用下所有人员")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "string"),
    })
    public List<Map<String,Object>> getAppAccount(@RequestParam String appCode) throws Exception{
        List<Map<String,Object>> appAccountList = new ArrayList<>();
        try{
            appAccountList = getTechComponentService.getAppAccountList(appCode);
        }catch (Exception e){
            logger.error(e.getMessage());
        }
        return appAccountList;
    }

    /**
     * 查询角色下所有人员
     *
     * @param appCode 应用编码
     * @param roleId 角色id
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getRoleAccountList")
    @ApiOperation("查询角色下所有人员")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "string"),
            @ApiImplicitParam(name = "roleId", value = "角色id", required = true, paramType = "string")
    })
    public List<Map<String,Object>> getRoleAccountList(@RequestParam String appCode,String roleId) throws Exception{
        List<Map<String,Object>> roleAccountList = new ArrayList<>();
        try{
            roleAccountList = getTechComponentService.getRoleAccountList(appCode,roleId);
        }catch (Exception e){
            logger.error(e.getMessage());
        }
        return roleAccountList;
    }


    @GetMapping(value = "/getBusinessManager")
    @ApiOperation("通过用户主键查询用户所属应用的业务管理员用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "用户主键", required = true, paramType = "String"),
    })
    public List<Map<String,Object>> getBusinessManager(@RequestParam String userAcctId) throws Exception{
        List<Map<String,Object>> list = null;
        try{
            list = getTechComponentService.getBusinessManager(userAcctId);
        }catch (Exception e){
            logger.error(e.getMessage());

        }
        return list;
    }

}
