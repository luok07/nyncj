package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.api.serverce.AppApi;
import com.zdww.agro.manager.api.serverce.UserApi;
import com.zdww.agro.manager.dto.JsonResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月09日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@RestController
@Slf4j
@RequestMapping("/user")
@Api(value = "用户信息", tags = {"用户信息"})
public class UserController {
    @Resource
    private UserApi userApi;

//    @ApiOperation(value = "应用下所有用户", notes = "应用下所有用户")
//    @GetMapping("/users")
//    public JsonResponse<List<Map<String, Object>>> users(String appCode){
//        return JsonResponse.ok(userApi.getSyncUserList(appCode));
//    }

//    @ApiOperation(value = "获取角色例表", notes = "获取角色例表")
//    @GetMapping("/roles")
//    public JsonResponse<Map<String, Object>> roles(String appCode){
//        Map<String, Object> role = userApi.getRole(appCode,getToken());
//        return JsonResponse.ok(role);
//    }

    @ApiOperation(value = "获取所有应用", notes = "获取所有应用")
    @GetMapping("/appsByUserId")
    public JsonResponse<List<Map<String,Object>>> apps(String userId){
        if(StringUtils.isBlank(userId)){
            return JsonResponse.error("参数错误");
        }
        List<Map<String,Object>> authorizeAppList = userApi.getAuthorizeAppList(userId);
        ArrayList<Map<String, Object>> result = new ArrayList<>();
        for(Map<String, Object> map:authorizeAppList){
            if(map==null){
                continue;
            }
            if(map.get("appCode")!=null&&!"".equals(map.get("appCode"))){
                map.put("id",map.get("appCode"));
                map.put("name",map.get("appName"));
                result.add(map);
            }
        }
        return new JsonResponse<>(result);
    }

    @ApiOperation(value = "获取所有应用", notes = "获取所有应用")
    @GetMapping("/appsByUserId1")
    public JsonResponse<List<Map<String,Object>>> appsByUserId(){
        ArrayList<Map<String, Object>> result = new ArrayList<>();
        Map<String, Object> user1 = new HashMap<>();
        user1.put("id","1");
        user1.put("name","appa");
        result.add(user1);
        Map<String, Object> user2 = new HashMap<>();
        user2.put("id","2");
        user2.put("name","appb");
        result.add(user2);
        Map<String, Object> user3 = new HashMap<>();
        user3.put("id","3");
        user3.put("name","appc");
        result.add(user3);
        return new JsonResponse<>(result);
    }


    /**
     * 获取token
     * @return token
     */
//    private String getToken(){
//        return "";
//    }

    @GetMapping("/users/{appId}")
    public JsonResponse<List<Map<String, Object>>> users(@PathVariable("appId") String appId){
        List<Map<String, Object>> result = userApi.getSyncUserList(appId);
        for(Map<String, Object> map:result){
                map.put("value",map.get("userName"));
                map.put("key",map.get("userAcctId"));
        }
        return JsonResponse.ok(result);
    }

    @GetMapping("/roles/{appId}")
    public JsonResponse<List<Map<String, Object>>> roles(@PathVariable("appId") String appId){
        List<Map<String, Object>> result = userApi.getRoleSyncList(appId);
        for(Map<String, Object> map:result){
            map.put("value",map.get("roleName"));
            map.put("key",map.get("roleCode"));
        }
        return JsonResponse.ok(result);
    }

    @GetMapping("/roles1")
    public JsonResponse<ArrayList<Map<String, String>>> roles1(){
        ArrayList<Map<String, String>> result = new ArrayList<>();
        Map<String, String> role1 = new HashMap<>();
        role1.put("key","aaaaa");
        role1.put("value","管理员");
        result.add(role1);
        Map<String, String> role2 = new HashMap<>();
        role2.put("key","bbbbbb");
        role2.put("value","员工");
        result.add(role2);
        Map<String, String> role3 = new HashMap<>();
        role3.put("key","cccccc");
        role3.put("value","经理");
        result.add(role3);
        Map<String, String> role4 = new HashMap<>();
        role4.put("key","dddddd");
        role4.put("value","外勤");
        result.add(role4);
        Map<String, String> role5 = new HashMap<>();
        role5.put("key","eeeeee");
        role5.put("value","业务");
        result.add(role5);
        return JsonResponse.ok(result);
    }

    @GetMapping("/users1")
    public JsonResponse<ArrayList<Map<String, String>>> users1(){
        ArrayList<Map<String, String>> result = new ArrayList<>();
        Map<String, String> user1 = new HashMap<>();
        user1.put("value","user1");
        user1.put("key","0000001");
        result.add(user1);
        Map<String, String> user2 = new HashMap<>();
        user2.put("value","user2");
        user2.put("key","0000002");
        result.add(user2);
        Map<String, String> user3 = new HashMap<>();
        user3.put("value","user3");
        user3.put("key","0000003");
        result.add(user3);
        Map<String, String> user4 = new HashMap<>();
        user4.put("value","user4");
        user4.put("key","0000001");
        result.add(user4);
        return JsonResponse.ok(result);
    }
}
