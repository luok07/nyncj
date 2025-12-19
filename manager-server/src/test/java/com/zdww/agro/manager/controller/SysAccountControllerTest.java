package com.zdww.agro.manager.controller; 

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.utils.TimeHelper;
import org.junit.Test;
import org.junit.Before; 
import org.junit.After; 
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.util.*;

/** 
* SysAccountController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/23/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysAccountControllerTest { 

@Autowired
private WebApplicationContext wac;

private MockMvc mockMvc;

@Before
public void before() throws Exception { 
 this.mockMvc = webAppContextSetup(this.wac).build();
} 

@After
public void after() throws Exception { 
} 

/** 
* 
* Method: accountList(@RequestBody Map<String, Object> map) 
* 
*/ 
@Test
public void testAccountList() throws Exception { 
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("loginAccount", "1");
     map.put("page", "0");
     map.put("pageSize", "10");
     map.put("mechanismId", "");
     map.put("roleId", "");
     map.put("roleId", "");
     map.put("userState", "");
     map.put("appCode", "");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/account/accountList")
             .contentType(MediaType.APPLICATION_JSON)
//        .accept(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMiddleAccount(@RequestBody Map<String, Object> map) 
* 
*/ 
@Test
public void testGetMiddleAccount() throws Exception { 
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("loginAccount", "1");
     map.put("page", "0");
     map.put("pageSize", "10");
     map.put("mechanismId", "");
     map.put("roleId", "");
     map.put("roleId", "");
     map.put("userState", "");
     map.put("appCode", "");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/account/getMiddleAccount")
             .contentType(MediaType.APPLICATION_JSON)
//        .accept(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();
}
/**
* 
* Method: getAccountList(@RequestParam(value = "appCode") String appCode, @RequestParam(value = "mechanismId") String mechanismId, @RequestParam(value = "roleId") String roleId, @RequestParam(value = "createDate") String createDate) 
* 
*/ 
@Test
public void testGetAccountList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getAccountList")
        .param("appCode","")
        .param("mechanismId","")
        .param("roleId","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: authrizeApplication(@RequestBody List<String> appCodes, @RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testAuthrizeApplication() throws Exception { 
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     list.add("");
     String requestJson = JSONObject.toJSONString(list);
     mockMvc.perform((post("/account/authrizeApplication")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
             .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAppInfoByAppName(@RequestParam(value = "appName") String appName) 
* 
*/ 
@Test
public void testGetAppInfoByAppName() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getAppInfoByAppName")
        .param("appName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAuthrizeApplication(@RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testGetAuthrizeApplication() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getAuthrizeApplication")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: distributeUserGroup(@RequestBody List<String> userGroupCodes, @RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testDistributeUserGroup() throws Exception { 
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     list.add("");
     String requestJson = JSONObject.toJSONString(list);
     mockMvc.perform((post("/account/distributeUserGroup")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: bindAccount(@RequestParam("middleAcctId") String middleAcctId, @RequestParam("newAcctId") String newAcctId) 
* 
*/ 
@Test
public void testBindAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/bindAccount")
        .param("middleAcctId","")
        .param("newAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getApplicationInfoList() 
* 
*/ 
@Test
public void testGetApplicationInfoList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getApplicationInfoList")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAccountByloginAccount(@RequestParam("loginAccount") String loginAccount) 
* 
*/ 
@Test
public void testGetAccountByloginAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getAccountByloginAccount")
        .param("loginAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAccountOne(@RequestParam("loginAccount") String loginAccount, @RequestParam("userAcctId") String userAcctId, @RequestParam("userName") String userName) 
* 
*/ 
@Test
public void testGetAccountOne() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getAccountOne")
        .param("loginAccount","")
        .param("userAcctId","")
        .param("userName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getPicId() 
* 
*/ 
@Test
public void testGetPicId() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getPicId")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: passwordEdit(@RequestParam("newPassword") String newPassword, @RequestParam("userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testPasswordEdit() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/passwordEdit")
        .param("newPassword","")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: findAccountByPhone(@RequestParam(value = "phone") String phone) 
* 
*/ 
@Test
public void testFindAccountByPhone() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/findAccountByPhone")
        .param("phone","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: findAccountByEmail(@RequestParam(value = "email") String email) 
* 
*/ 
@Test
public void testFindAccountByEmail() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/findAccountByEmail")
        .param("email","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: resetPassword(@RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testResetPassword() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/resetPassword")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: accountStart(@RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testAccountStart() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/accountStart")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: accountStop(@RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testAccountStop() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/accountStop")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: deleteAccount(@RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testDeleteAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/deleteAccount")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getApplicationAcct() 
* 
*/ 
@Test
public void testGetApplicationAcct() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getApplicationAcct")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: roleList() 
* 
*/ 
@Test
public void testRoleList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/roleList")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: accountAdd(@RequestBody SysAccount sysAccount, @RequestParam(value = "roleId") String roleId, @RequestParam(value = "mechanismId") String mechanismId) 
* 
*/ 
@Test
public void testAccountAdd() throws Exception { 
    //TODO: Test goes here...
     SysAccount sysAccount = new SysAccount();
     sysAccount.setUserState("0");
     sysAccount.setDelState("0");
     sysAccount.setLoginPassword("");
     sysAccount.setUserSex("2");
     sysAccount.setUserAcctId("");
     sysAccount.setUserAcctId("");
     // 先保存用户
     sysAccount.setCreateTime(TimeHelper.getCurrentTime());
     sysAccount.setUpdateTime(TimeHelper.getCurrentTime());
     String requestJson = JSONObject.toJSONString(sysAccount);
     mockMvc.perform((post("/account/insertAccount")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
             .param("roleId","")
             .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: accountUpdate(@RequestBody SysAccount sysAccount, @RequestParam(value = "roleId") String roleId, @RequestParam(value = "mechanismId") String mechanismId) 
* 
*/ 
@Test
public void testAccountUpdate() throws Exception { 
    //TODO: Test goes here...
     SysAccount sysAccount = new SysAccount();
     sysAccount.setLoginPassword("");
     sysAccount.setUpdateTime(TimeHelper.getCurrentTime());
     sysAccount.setUserAcctId("");
     String requestJson = JSONObject.toJSONString(sysAccount);
     mockMvc.perform((post("/account/updateAccount")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
             .param("sysAccount","")
             .param("roleId","")
             .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: checkPassword(@RequestParam(value = "userAcctId") String userAcctId, @RequestParam(value = "oldPassword") String oldPassword) 
* 
*/ 
@Test
public void testCheckPassword() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/checkPassword")
        .param("userAcctId","")
        .param("oldPassword","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAuth(String loginAccount, String platId) 
* 
*/ 
@Test
public void testGetAuth() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/user/getAuth")
        .param("loginAccount","")
        .param("platId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getSysAccount(@RequestParam("userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testGetSysAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getSysAccount")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getUserCode(String code) 
* 
*/ 
@Test
public void testGetUserCode() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/getUserCode")
        .param("code","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: checkLoginAccount(String loginAccount) 
* 
*/ 
@Test
public void testCheckLoginAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/checkLoginAccount")
        .param("loginAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: parameterGet() 
* 
*/ 
@Test
public void testParameterGet() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/parameterGet")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: accountPush() 
* 
*/ 
@Test
public void testAccountPush() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/accountPush")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: accountObtain(@RequestParam(value = "clientId") String clientId) 
* 
*/ 
@Test
public void testAccountObtain() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/account/accountObtain")
        .param("clientId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: sysAccountMiddleSynData() 
* 
*/ 


/** 
* 
* Method: getMechanismMerge() 
* 
*/ 
/*@Test
public void testGetMechanismMerge() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getMechanismMerge")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */

/** 
* 
* Method: updateAccountMiddle() 
* 
*/ 


/** 
* 
* Method: setLoginAccount(String loginAccount) 
* 
*/ 
@Test
public void testSetLoginAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/setLoginAccount")
        .param("loginAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: eCharsGetForEmploy() 
* 
*/ 
@Test
public void testECharsGetForEmploy() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/eCharsGetForEmploy")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: eCharsGetForDegree() 
* 
*/ 
@Test
public void testECharsGetForDegree() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/eCharsGetForDegree")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: eCharsGetForTechniclLevel() 
* 
*/ 
@Test
public void testECharsGetForTechniclLevel() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/eCharsGetForTechniclLevel")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: eCharsGetForTeachJob() 
* 
*/ 
@Test
public void testECharsGetForTeachJob() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/eCharsGetForTeachJob")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: eCharsGetForParty() 
* 
*/ 
@Test
public void testECharsGetForParty() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/eCharsGetForParty")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: eCharsGetForAge() 
* 
*/ 
@Test
public void testECharsGetForAge() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/eCharsGetForAge")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: peopleMany() 
* 
*/ 
@Test
public void testPeopleMany() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/peopleMany")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: peopleManyChange() 
* 
*/ 
@Test
public void testPeopleManyChange() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/peopleManyChange")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: allPeopleMany() 
* 
*/ 
@Test
public void testAllPeopleMany() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/allPeopleMany")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getUserLogonStatus(String loginName) 
* 
*/ 
@Test
public void testGetUserLogonStatus() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getUserLogonStatus")
        .param("loginName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: updateLogonStatus(String status, String loginName) 
* 
*/ 
@Test
public void testUpdateLogonStatus() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/updateLogonStatus")
        .param("status","")
        .param("loginName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getThridAccountInfo(String loginAccout, String thirdUrl) 
* 
*/ 
@Test
public void testGetThridAccountInfo() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getThridAccountInfo")
        .param("loginAccout","")
        .param("thirdUrl","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: userGet(@PathVariable String loginName, HttpServletRequest request) 
* 
*/ 
@Test
public void testUserGet() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/loginName")
        .param("loginName","")
        .param("request","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: loginOut(HttpServletRequest request) 
* 
*/ 
@Test
public void testLoginOut() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/loginOut")
        .param("request","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: singleClose(String accountId) 
* 
*/ 
@Test
public void testSingleClose() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/singleClose")
        .param("accountId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: findByloginAccount(String loginAccount, String phone, String emailAddress) 
* 
*/ 
@Test
public void testFindByloginAccount() throws Exception {
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/findByloginAccount")
        .param("loginAccount","")
        .param("phone","")
        .param("emailAddress","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getNeedNotfiy(String appCode) 
* 
*/ 
/*@Test
public void testGetNeedNotfiy() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/account/getNeedNotfiy")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */


/**
*
* Method: findByloginAccount(SysAccount sysAccount)
*
*/
@Test
public void testupdatePersonal() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/account/updatePersonal")
        .param("sysAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
} 
