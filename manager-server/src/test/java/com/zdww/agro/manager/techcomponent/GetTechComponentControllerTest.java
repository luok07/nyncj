package com.zdww.agro.manager.techcomponent; 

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
* GetTechComponentController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/23/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class GetTechComponentControllerTest { 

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
* Method: getSyncUser(@RequestParam String userAcctId) 
* 
*/ 
@Test
public void testGetSyncUser() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/tech/getUserInfo")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAuthorizeAppList(@RequestParam String userAcctId) 
* 
*/ 
@Test
public void testGetAuthorizeAppList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/tech/getAuthorizeAppList")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getRole(@RequestParam String userAcctId) 
* 
*/ 
@Test
public void testGetRole() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/tech/getRole")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAppRole(@RequestParam String appCode) 
* 
*/ 
@Test
public void testGetAppRole() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/tech/getAppRole")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAppAccount(@RequestParam String appCode) 
* 
*/ 
@Test
public void testGetAppAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/tech/getAppAccount")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getRoleAccountList(@RequestParam String appCode, String roleId) 
* 
*/ 
@Test
public void testGetRoleAccountList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/tech/getRoleAccountList")
        .param("appCode","")
        .param("roleId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 


/***/
} 
