package com.zdww.agro.manager.client;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.dto.PageResult;
import com.zdww.agro.manager.dto.SysAccount;
import com.zdww.agro.manager.dto.SysRole;
import com.zdww.agro.manager.remoteHystrix.SysAccountRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/29 11:32
 * 用户组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysAccountRemoteHystrix.class)
public interface SysAccountClient {

    /**
     * 获取用户信息list
     * @param loginAccount 登录账号
     * @param pageSize 页面大小
     * @param page 页码
     * @param mechanismId 机构主键
     * @param roleIds 角色数组
     * @param userState 用户状态
     * @return 返回支持分页查询的用户list
     */
    @GetMapping("/account/accountList")
    PageResult accountList(@RequestParam(value = "loginAccount") String loginAccount, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page, @RequestParam(value = "mechanismId") String mechanismId, @RequestParam(value = "roleIds[]", required = false) List<String> roleIds, @RequestParam(value = "userState") String userState);

    /**
     *修改密码
     * @param newPassword 新密码
     * @param userAcctId 用户账号id
     */
    @PostMapping("/account/passwordEdit")
    String passwordEdit(@RequestParam(value = "newPassword") String newPassword, @RequestParam(value = "userAcctId") String userAcctId);

    /**
     *密码重置
     * @param groupId 目录主键
     * @return  返回重置结果信息String
     */
    @PostMapping(value = "/account/resetPassword", produces = "text/plain;charset=UTF-8")
    String resetPassword(@RequestBody List<String> groupId);

    /**
     *启用账户信息
     * @param groupId 目录主键
     * @return 返回账号启动结果信息String
     */
    @PostMapping(value = "/account/accountStart", produces = "text/plain;charset=UTF-8")
    String accountStart(@RequestBody List<String> groupId);

    /**
     *停用账户信息
     * @param groupId 目录主键
     * @return 返回账号停用结果信息String
     */
    @PostMapping(value = "/account/accountStop", produces = "text/plain;charset=UTF-8")
    String accountStop(@RequestBody List<String> groupId);

    /**
     *删除账户信息
     * @param groupId 目录主键
     * @return 返回删除结果信息String
     */
    @PostMapping(value = "/account/accountDelete", produces = "text/plain;charset=UTF-8")
    String accountDelete(@RequestBody List<String> groupId);

    /**
     *查询全部角色信息
     * @return 返回角色信息list
     */
    @GetMapping("/account/roleList")
    List<SysRole> roleList();

    /**
     *新增账户信息（编外用户）
     * @param sysAccount 账号
     * @param roleId 角色id
     * @return 返回实体sysAccount
     */
    @PostMapping(value = "/account/accountAdd")
    SysAccount accountAdd(@RequestBody SysAccount sysAccount, @RequestParam(value = "roleId") String roleId);

    /**
     *更新账户信息
     * @param sysAccount 账号
     * @param userAcctId 用户账号id
     * @param roleId 角色id
     * @return 返回实体sysAccount
     */
    @PostMapping(value = "/account/accountUpdate/{userAcctId}")
    SysAccount accountUpdate(@RequestBody SysAccount sysAccount, @PathVariable(value = "userAcctId") String userAcctId, @RequestParam(value = "roleId") String roleId);

    /**
     *与原密码进行比较
     * @param userAcctId 用户账号id
     * @param oldPassword 旧密码
     * @return 返回状态boolean
     */
    @GetMapping(value = "/account/checkPassword")
    boolean checkPassword(@RequestParam(value = "userAcctId") String userAcctId, @RequestParam(value = "oldPassword") String oldPassword);

    /**
     *获取账号信息为空的账户列表（用户排查）
     * @param pageSize 页面大小
     * @param page 页码
     * @return pageResult实体
     */
    @GetMapping(value = "/account/troubleshooting")
    PageResult troubleshooting(@RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page);

    /**
     *根据账号获取用户的平台ID
     * @param loginAccount 登录账号
     * @param platId  平台id
     * @return 返回获取用户账号结果信息String
     */
    @PostMapping("/user/getAuth")
    String getAuth(@RequestParam(value = "loginAccount") String loginAccount, @RequestParam(value = "platId") String platId);

    /**
     *根据用户id查询用户信息
     * @param userAcctId 用户账号id
     * @return 用户信息实体Map
     */
    @GetMapping("/account/getSysAccount")
    Map<String, Object> getSysAccount(@RequestParam("userAcctId") String userAcctId);

    /**
     *生成用户唯一标识码
     * @param code 标识码
     * @return 返回标识码String
     */
    @GetMapping("/user/getUserCode")
    String getUserCode(@RequestParam("code") String code);

    /**
     *用户账号重复校验
     * @param loginAccount 登录账号
     * @return 返回校验结果状态boolean
     */
    @GetMapping("/account/checkLoginAccount")
    boolean checkLoginAccount(@RequestParam("loginAccount") String loginAccount);

    /**
     *获取下拉数据
     * @return 返回下拉数据Map
     */
    @GetMapping("/user/parameterGet")
    Map<String, List<Map<String, Object>>> parameterGet();

    /**
     *大平台从人事系统进行数据同步操作，并插入sys_account表中
     * @return 返回数据同步map
     */
    @PostMapping(value = "/account/accountSync")
    Map<String, Object> accountSync();

    /**
     *大平台给已接入的系统（如综合办公系统）进行数据推送操作
     *将sys_account中的数据插入sys_account_middle_oa/sys_account_middle_yqgx表，并将sys_account中的标识改为1（已推送）
     * @return 返回推送数据map
     */
    @PostMapping(value = "/account/accountPush")
    Map<String, Object> accountPush();

    /**
     *第三方系统（如综合办公系统）获取用户数据接口
     * @param clientId 第三方接口id
     * @return 获取数据接口String
     */
    @PostMapping("/account/accountObtain")
    String accountObtain(@RequestParam(value = "clientId") String clientId);

    /**
     *在大平台新增用户信息
     * @param loginAccount 登录账号
     * @return 返回新增状态String
     */
    @GetMapping("/account/setLoginAccount")
    String setLoginAccount(@RequestParam(value = "loginAccount") String loginAccount);

    /**
     *职工所处部门集合
     * @return 返回部门集合Map
     */
    @GetMapping("/user/eCharsGetForEmploy")
    Map<String, List<Object>> eCharsGetForEmploy();

    /**
     *
     * @return 返回职工信息Map
     */
    @GetMapping("/user/eCharsGetForDegree")
    Map<String, List<Object>> eCharsGetForDegree();

    /**
     *
     * @return 返回职工专技职别Map
     */
    @GetMapping("/user/eCharsGetForTechniclLevel")
    Map<String, Object> eCharsGetForTechniclLevel();

    /**
     *
     * @return 职工专业技术职务Map
     */
    @GetMapping("/user/eCharsGetForTeachJob")
    Map<String, List<Object>> eCharsGetForTeachJob();

    /**
     *
     * @return 返回resultMap
     */
    @GetMapping("/user/eCharsGetForParty")
    Map<String, Object> eCharsGetForParty();

    /**
     *
     * @return 返回ageManyList
     */
    @GetMapping("/user/eCharsGetForAge")
    List<Map<String, Object>> eCharsGetForAge();

    /**
     *人员分析
     * @return 返回人员分析Map
     */
    @GetMapping("/user/peopleMany")
    Map<String, List<Object>> peopleMany();

    /**
     *
     * @return 返回人员分析Map
     */
    @GetMapping("/user/peopleManyChange")
    Map<String, List<Object>> peopleManyChange();

    /**
     *
     * @return 返回人员map
     */
    @GetMapping("/user/allPeopleMany")
    Map<String, Object> allPeopleMany();

    /**
     *获取用户登陆状态
     * @param loginName 登录名
     * @return 返回用户登录状态String
     */
    @GetMapping("/account/getUserLogonStatus")
    String getUserLogonStatus(@RequestParam(value = "loginName") String loginName);

    /**
     *修改用户登陆状态
     * @param status 状态
     * @param loginName 登录名
     */
    @GetMapping("/account/updateLogonStatus")
    void updateLogonStatus(@RequestParam(value = "status") String status, @RequestParam(value = "loginName") String loginName);

    /**
     *获取第三方用户登陆
     * @param loginAccout 登录账号
     * @param thirdUrl 第三方url
     * @return 返回第三方登录Map
     */
    @GetMapping("/account/getThridAccountInfo")
    Map<String, Object> getThridAccountInfo(@RequestParam(value = "loginAccout") String loginAccout, @RequestParam(value = "thirdUrl") String thirdUrl);

    /**
     *用户登陆并获取权限
     * @param loginName 登录名
     * @return 返回用户登录信息Map
     */
    @GetMapping("/user/{loginName}")
    Map<String, Object> userGet(@PathVariable("loginName") String loginName);

    /**
     *用户退出，注销
     * @param request http请求
     * @return 返回用户退出注销map
     */
    @GetMapping("/user/loginOut")
    Map<String, Object> loginOut(@RequestBody HttpServletRequest request);

    /**
     *单点注销
     * @param accountId 账号id
     */
    @GetMapping("/user/singleClose")
    void singleClose(@RequestParam(value = "accountId") String accountId);

    /***
     * 根据用户账号，获取用户信息
     * @param loginAccount
     * @return
     */
    @GetMapping("/account/getAccountByloginAccount")
    public Map<String,Object> getAccountByloginAccount(@RequestParam("loginAccount") String loginAccount);


    @GetMapping("/account/getAccountByUserAcctId")
    public Map<String,Object> getAccountByUserAcctId(@RequestParam("userAcctId") String userAcctId);


    /***
     * 根据用户账号，及应用编码获取同步用户信息
     * @param loginAccount
     * @return
     */
    @GetMapping("/account/getAccountByloginAccountAndAppCode")
    public Map<String,Object> getAccountByloginAccountAndAppCode(@RequestParam("loginAccount") String loginAccount,@RequestParam("appCode") String appCode);
    /***
     * 根据登录账户，获取用户信息
     * @param loginAccount
     * @return
     */
    @GetMapping("/findByloginAccount")
    public Map<String,Object> findByloginAccount(@RequestParam("loginAccount") String loginAccount);

    /**
     * 返回所有应用
     * @return
     */
    @GetMapping("/account/getApplicationInfoList")
    List<Map<String,Object>> getApplicationInfoList();

    /**
     * 通过用户ic获取授权的应用
     * @param userAcctId
     * @return
     */
    @GetMapping("/account/getAuthrizeApplication")
    List<String> getAuthrizeApplication(@RequestParam(value = "userAcctId") String userAcctId);

    /**
     * 转换账号, 将业务账号转换为标准账号
     * @param loginAccount
     * @param appCode
     * @param userType
     * @return
     */
    @RequestMapping("/account/convert")
    Map<String, Object> convert(@RequestParam("loginAccount") String loginAccount,
                                        @RequestParam("appCode") String appCode,
                                        @RequestParam("userType") String userType);

    /**
     * 将业务账号绑定一个标准账号
     * @param userAcctId
     * @param syncUserAcctId
     * @return
     */
    @RequestMapping("/account/bindRel")
    Map<String, Object> bindRel(@RequestParam("userAcctId") String userAcctId,
                                @RequestParam("syncUserAcctId") String syncUserAcctId);

    @PostMapping("/account/getUserNamesByUserIds")
    List<Map<String, String>> getUserNamesByUserIds(@RequestBody List<String> userIds);

    @GetMapping("/account/getUserInfoByNameAndPhone")
    Map<String, Object> getUserInfoByNameAndPhone(@RequestParam("userName") String userName,@RequestParam("phone") String phone);
    @GetMapping("/account/getAccountMechanismRel")
    List<Map<String, String>> getAccountMechanismRel(@RequestParam("userAcctId") String userAcctId, @RequestParam("mechanismId") String mechanismId);


    @GetMapping("/user/insertUsers")
    Map<String, Object> insertUsers(@RequestBody JSONObject paramsMap);

}
