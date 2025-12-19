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
* SysApplicationController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysApplicationControllerTest {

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
* Method: getApplicationList(@RequestBody Map<String, String> map)
*
*/
@Test
public void testGetApplicationList() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("page", "1");
     map.put("pageSize", "1");
     map.put("applicationName", "1");
     map.put("applicationState", "1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/application/getApplicationList")
        .param("map","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getApplicationOne(@RequestBody Map<String, String> map)
*
*/
@Test
public void testGetApplicationOne() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("applicationName", "1");
     map.put("applicationCode", "1");
     map.put("applicationId", "1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/application/getApplicationOne")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: addApplication(@RequestBody SysApplication sysApplication)
*
*/
@Test
public void testAddApplication() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("applicationId", "1");
     map.put("applicationState", "1");
     map.put("createTime", "1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/application/addApplication")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateApplication(@RequestBody SysApplication sysApplication)
*
*/
@Test
public void testUpdateApplication() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("createTime", "1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/application/updateApplication")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteApplication(@RequestParam String applicationId)
*
*/
@Test
public void testDeleteApplication() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/application/deleteApplication")
        .param("applicationId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
