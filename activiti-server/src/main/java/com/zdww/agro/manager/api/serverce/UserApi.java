package com.zdww.agro.manager.api.serverce;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年08月02日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@FeignClient(name = "manager-server")
public interface UserApi {
    /**
     * 获取用户的所有应用
     * @param userAcctId 用户全局ID
     * @return 所有应用
     */
    @GetMapping(value = "/tech/getAuthorizeAppList")
    List<Map<String,Object>> getAuthorizeAppList(@RequestParam("userAcctId") String userAcctId);

    /**
     * 获取用户的所有角色
     * @param userAcctId 用户全局ID
     * @return 所有应用
     */
    @GetMapping(value = "/tech/getRole")
    Map<String,Object> getRole(@RequestParam("userAcctId") String userAcctId);

    /**
     * 获取用户信息
     * @param userAcctId 用户全局ID
     * @return 所有应用
     */
    @GetMapping(value = "/tech/getUserInfo")
    Map<String,Object> getUserInfo(@RequestParam("userAcctId") String userAcctId);


//    @GetMapping(value = "/tech/getSyncUser")
//    List<Map<String,Object>> getSyncUser(@RequestBody List<String> ids);

    /**
     * 查询角色表数据
     * @return s
     */
    @GetMapping(value = "/role/getRoleSyncList")
    List<Map<String,Object>> getRoleSyncList(@RequestParam(value = "appCode",required = false) String appCode);

    /**
     * 外部应用通过应用编码获取该应用所有用户信息
     * @return s
     */
    @GetMapping(value = "/user/getSyncUserList")
    List<Map<String,Object>> getSyncUserList(@RequestParam(value = "appCode",required = false) String appCode);

    /**
     * 根据用户id查询用户信息
     * @return s
     */
    @GetMapping(value = "/account/getSysAccount")
    String getSysAccount(@RequestParam("userAcctId") String userAcctId);
}
