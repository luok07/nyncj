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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
* SysConfigureController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysConfigureControllerTest {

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
* Method: getConfigureList(String platformId, String paraTypeId, String paraId, int pageSize, int page)
*
*/
@Test
public void testGetConfigureList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/configure/configureList")
        .param("platformId","")
        .param("paraTypeId","")
        .param("paraId","")
        .param("pageSize","10")
        .param("page","0")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: addConfigure(@RequestBody SysConfig sysConfig)
*
*/
@Test
public void testAddConfigure() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("state", "1");
     map.put("createTime", "0");
     map.put("paraCode", "10");
     map.put("configId", "10");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/configure/addConfigure")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: configureEdit(@RequestBody SysConfig sysConfig, @PathVariable(value = "configId") String configId)
*
*/
@Test
public void testConfigureEdit() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("createTime", "0");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((get("/configure/configureEdit")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
             .param("configId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: configureStart(@RequestBody List<String> groupId)
*
*/
@Test
public void testConfigureStart() throws Exception {
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     String requestJson = JSONObject.toJSONString(list);
     mockMvc.perform((post("/configure/configureStart")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: configureStop(@RequestBody List<String> groupId)
*
*/
@Test
public void testConfigureStop() throws Exception {
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     String requestJson = JSONObject.toJSONString(list);

     mockMvc.perform((post("/configure/configureStop")
           .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: configureDelete(@RequestBody List<String> groupId)
*
*/
@Test
public void testConfigureDelete() throws Exception {
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     String requestJson = JSONObject.toJSONString(list);
     mockMvc.perform((post("/configure/configureDelete")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: dataRepeatCheck(@RequestParam(value = "configId") String configId, @RequestParam(value = "platformId") String platformId, @RequestParam(value = "paraId") String paraId)
*
*/
@Test
public void testDataRepeatCheck() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/configure/dataRepeatCheck")
        .param("configId","")
        .param("platformId","")
        .param("paraId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getParaCodeByParaId(@RequestParam(value = "paraId") String paraId)
*
*/
@Test
public void testGetParaCodeByParaId() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/configure/getParaCodeByParaId")
        .param("paraId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
