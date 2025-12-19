package com.zdww.agro.portal.controller; 

import org.junit.Test; 
import org.junit.Before; 
import org.junit.After; 
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

/** 
* SysInfoController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/23/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysInfoControllerTest { 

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
* Method: getSmsMessage(@RequestParam(value="phone") String phone, @RequestParam(value="loginAccount", required=false) String loginAccount) 
* 
*/ 
@Test
public void testGetSmsMessage() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/sys/user/getSmsMessage")
        .param("phone","")
        .param("loginAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getEmailMessage(@RequestParam("emailAddress") String emailAddress, @RequestParam(value="loginAccount", required=false) String loginAccount) 
* 
*/ 
@Test
public void testGetEmailMessage() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/sys/user/getEmailMessage")
        .param("emailAddress","809983477@qq.com")
        .param("loginAccount","zhuyd")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: editUserInfo(@RequestParam("newPassword") String newPassword, @RequestParam("loginAccount") String loginAccount, @RequestParam("verificationCode") String verificationCode) 
* 
*/ 
@Test
public void testEditUserInfo() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/sys/editUserInfo")
        .param("newPassword","")
        .param("loginAccount","")
        .param("verificationCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: editPwdByPhone(@RequestParam("newPassword") String newPassword, @RequestParam("phone") String phone, @RequestParam("verificationCode") String verificationCode) 
* 
*/ 
@Test
public void testEditPwdByPhone() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/sys/editPwdByPhone")
        .param("newPassword","")
        .param("phone","")
        .param("verificationCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: editPwdByEmail(@RequestParam("newPassword") String newPassword, @RequestParam("email") String email, @RequestParam("verificationCode") String verificationCode) 
* 
*/ 
@Test
public void testEditPwdByEmail() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/sys/editPwdByEmail")
        .param("newPassword","")
        .param("email","")
        .param("verificationCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: checkAccount(@RequestParam("loginAccount") String loginAccount, @RequestParam(value="phone", required=false) String phone, @RequestParam(value="emailAddress", required=false) String emailAddress) 
* 
*/ 
@Test
public void testCheckAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/sys/checkAccount")
        .param("loginAccount","")
        .param("phone","")
        .param("emailAddress","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 


} 
