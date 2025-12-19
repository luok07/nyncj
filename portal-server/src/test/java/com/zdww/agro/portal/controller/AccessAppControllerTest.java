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
* AccessAppController Tester. 
* 
* @author <gaoyangang>
* @since <pre>08/26/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class AccessAppControllerTest { 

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
* Method: portalAppShow(@RequestParam(value = "userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testPortalAppShow() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/accessApp/portalAppShow")
             .param("userAcctId","1")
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
     mockMvc.perform((get("/accessApp/account/getAuthrizeApplication")
        .param("userAcctId","1")
     ))
        .andExpect(status().isOk())
        .andDo(MockMvcResultHandlers.print())
        .andReturn();

} 

/** 
* 
* Method: getAppByAccount(@RequestParam("userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testGetAppByAccount() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/accessApp/getAppByAccount")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: editAccessAppState(@RequestParam("appCode") String appCode, @RequestParam("state") String state) 
* 
*/ 
@Test
public void testEditAccessAppState() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/accessApp/editAccessAppState")
        .param("appCode","1")
        .param("state","1")
     ))
        .andExpect(status().isOk())
        .andDo(MockMvcResultHandlers.print())
        .andReturn();

} 

/** 
* 
* Method: reSort(@RequestBody JSONObject jsonObject) 
* 
*/ 
@Test
public void testReSort() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/accessApp/reSort")
        .param("jsonObject","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMenuByAppCode(@RequestParam("appCode") String appCode, @RequestParam("statePortal") String statePortal) 
* 
*/ 
@Test
public void testGetMenuByAppCode() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/accessApp/getMenuByAppCode")
        .param("appCode","1")
        .param("statePortal","1")
     ))
        .andExpect(status().isOk())
        .andDo(MockMvcResultHandlers.print())
        .andReturn();

} 

/** 
* 
* Method: editMenuPortalState(@RequestParam("menuId") String menuId, @RequestParam("statePortal") String statePortal) 
* 
*/ 
@Test
public void testEditMenuPortalState() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/accessApp/editMenuPortalState")
        .param("menuId","1")
        .param("statePortal","1")
     ))
        .andExpect(status().isOk())
        .andDo(MockMvcResultHandlers.print())
        .andReturn();

} 


/***/
} 
