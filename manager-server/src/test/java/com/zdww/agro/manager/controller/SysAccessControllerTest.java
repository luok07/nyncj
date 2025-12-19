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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.util.HashMap;
import java.util.Map;

/**
* SysAccessController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysAccessControllerTest {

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
* Method: accessList(String appCode, int pageSize, int page)
*
*/
@Test
public void testAccessList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/access/accessList")
        .param("appCode","")
        .param("pageSize","10")
        .param("page","0")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: accessAdd(@RequestBody SysAccess sysAccess)
*
*/
@Test
public void testAccessAdd() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("state", "1");
     map.put("createTime", "0");
     map.put("autoapprove", "10");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/access/accessAdd")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteSysAccess(@RequestBody List<String> groupId)
*
*/
@Test
public void testDeleteSysAccess() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/access/deleteSysAccess")
        .param("groupId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateSysAccess(@RequestBody SysAccess sysAccess, @PathVariable String clientId)
*
*/
@Test
public void testUpdateSysAccess() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("createTime", "0");
     map.put("autoapprove", "10");
     map.put("clientId", "10");

     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/access/updateSysAccess")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: generationCoding()
*
*/
@Test
public void testGenerationCoding() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/access/generationCoding")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: checkPlatformId(String platformName, String clientId)
*
*/
@Test
public void testCheckPlatformId() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/access/checkPlatformId")
        .param("platformName","")
        .param("clientId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getClientInfo(String clientId)
*
*/
@Test
public void testGetClientInfo() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/access/getClientInfo")
        .param("clientId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}



}
