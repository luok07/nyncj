package com.zdww.agro.manager.controller; 

import com.alibaba.fastjson.JSONObject;
import org.junit.Test;
import org.junit.Before; 
import org.junit.After; 
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.util.HashMap;
import java.util.Map;

/** 
* SysUserGroupController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/23/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysUserGroupControllerTest { 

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
* Method: userGroupList(@RequestBody Map<String, Object> map) 
* 
*/ 
@Test
public void testUserGroupList() throws Exception { 
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("page", "0");
     map.put("pageSize", "10");
     map.put("userGroupName", "");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/user/userGroup/userGroupList")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();
}

/** 
* 
* Method: dels(@RequestParam(value = "id") String id) 
* 
*/ 
@Test
public void testDels() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/user/userGroup/dels")
        .param("id","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: insertUserGroup(@RequestBody SysUserGroupEntity sysUserGroupEntity) 
* 
*/ 
@Test
public void testInsertUserGroup() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/user/userGroup/insertUserGroup")
        .param("sysUserGroupEntity","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: updateUserGroup(@RequestBody SysUserGroupEntity sysUserGroupEntity) 
* 
*/ 
@Test
public void testUpdateUserGroup() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/user/userGroup/updateUserGroup")
        .param("sysUserGroupEntity","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getUserGroup() 
* 
*/ 
@Test
public void testGetUserGroup() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/userGroup/getUserGroup")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getDistributionUserGroup(String userAcctId) 
* 
*/ 
@Test
public void testGetDistributionUserGroup() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/user/userGroup/getDistributionUserGroup")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: startUserGroup(@RequestParam(value = "id") String id) 
* 
*/ 
@Test
public void testStartUserGroup() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/user/userGroup/startUserGroup")
        .param("id","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: stopUserGroup(@RequestParam(value = "id") String id) 
* 
*/ 
@Test
public void testStopUserGroup() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/user/userGroup/stopUserGroup")
        .param("id","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 


/***/
} 
