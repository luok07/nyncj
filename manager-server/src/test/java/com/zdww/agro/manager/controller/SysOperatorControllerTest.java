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
* SysOperatorController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysOperatorControllerTest {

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
* Method: operatorList(String operatorName, int pageSize, int page, String menuId, String platId)
*
*/
@Test
public void testOperatorList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/operator/operatorList")
        .param("operatorName","")
        .param("pageSize","10")
        .param("page","0")
        .param("menuId","")
        .param("platId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertOperator(@RequestBody SysOperator sysOperator)
*
*/
@Test
public void testInsertOperator() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("updateTime", "1");
     map.put("operatorId", "0");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/operator/insertOperator")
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
* Method: updateOperator(@RequestBody SysOperator sysOperator, @PathVariable String operatorId)
*
*/
@Test
public void testUpdateOperator() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/operator/updateOperator")
        .param("sysOperator","")
        .param("operatorId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: operatorStart(@RequestBody List<String> groupId)
*
*/
@Test
public void testOperatorStart() throws Exception {
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     String requestJson = JSONObject.toJSONString(list);

     mockMvc.perform((post("/operator/operatorStart")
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
* Method: operatorStop(@RequestBody List<String> groupId)
*
*/
@Test
public void testOperatorStop() throws Exception {
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     String requestJson = JSONObject.toJSONString(list);
     mockMvc.perform((post("/operator/operatorStop")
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
* Method: operatorDelete(@RequestBody List<String> groupId)
*
*/
@Test
public void testOperatorDelete() throws Exception {
    //TODO: Test goes here...
     List<String> list = new ArrayList<>();
     String requestJson = JSONObject.toJSONString(list);
     mockMvc.perform((post("/operator/operatorDelete")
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
* Method: queryByIdAndState(String menuId, String operatorState, String operatorType, String userId)
*
*/
@Test
public void testQueryByIdAndState() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/operator/queryByIdAndState")
        .param("menuId","")
        .param("operatorState","")
        .param("operatorType","")
        .param("userId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: checkOperatorName(@RequestParam(value = "operatorId") String operatorId, @RequestParam(value = "menuId") String menuId, @RequestParam(value = "operatorName") String operatorName, @RequestParam(value = "operatorType") String operatorType)
*
*/
@Test
public void testCheckOperatorName() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/operator/checkOperatorName")
        .param("operatorId","")
        .param("menuId","")
        .param("operatorName","")
        .param("operatorType","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getPlatform(String userId)
*
*/
@Test
public void testGetPlatform() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/operator/getPlatform")
        .param("userId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
