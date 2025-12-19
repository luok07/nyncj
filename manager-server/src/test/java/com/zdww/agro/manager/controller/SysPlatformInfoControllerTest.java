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
* SysPlatformInfoController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysPlatformInfoControllerTest {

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
* Method: platformInfoList(int pageSize, int page)
*
*/
@Test
public void testPlatformInfoList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/list")
        .param("pageSize","10")
        .param("page","0")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getPlatformAreaByCode(String code)
*
*/
@Test
public void testGetPlatformAreaByCode() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/getPlatformAreaByCode")
        .param("code","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getPlatformById(String id)
*
*/
@Test
public void testGetPlatformById() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/getPlatformById")
        .param("id","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getChildren(String parentId)
*
*/
@Test
public void testGetChildren() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/getChildren")
        .param("parentId","0")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getAreaChildren(String parentId)
*
*/
@Test
public void testGetAreaChildren() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/getAreaChildren")
        .param("parentId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: update(@RequestBody SysPlatformInfo sysPlatformInfo)
*
*/
@Test
public void testUpdate() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("platformId", "1");
     map.put("platformName", "1");
     map.put("platformUrl", "1");
     map.put("parentId", "1");
     map.put("platformIcon", "1");
     map.put("platformDes", "1");
     map.put("platformPrice", "1");
     map.put("platformScore", "1");
     map.put("platformEnglishName", "1");
     map.put("platformFullName", "1");
     map.put("orderNum", "1");
     map.put("state", "1");
     map.put("platformDesKey", "1");
     map.put("platformType", "1");
     map.put("platformCategory", "1");
     map.put("platformDockState", "1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/platform/update")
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
* Method: insert(@RequestBody SysPlatformInfo sysPlatformInfo)
*
*/
@Test
public void testInsert() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("platformId", "1");
     map.put("platformName", "1");
     map.put("platformUrl", "1");
     map.put("parentId", "1");
     map.put("platformIcon", "1");
     map.put("platformDes", "1");
     map.put("platformPrice", "1");
     map.put("platformScore", "1");
     map.put("platformEnglishName", "1");
     map.put("platformFullName", "1");
     map.put("orderNum", "1");
     map.put("state", "1");
     map.put("platformDesKey", "1");
     map.put("platformType", "1");
     map.put("platformCategory", "1");
     map.put("platformDockState", "1");

     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/platform/insert")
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
* Method: delete(String id)
*
*/
@Test
public void testDelete() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/delete")
        .param("id","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getTree(String category)
*
*/
@Test
public void testGetTree() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/getTree")
        .param("category","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getAreaTree()
*
*/
@Test
public void testGetAreaTree() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/getAreaTree")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: hasRelate(String platId)
*
*/
@Test
public void testHasRelate() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/platform/hasRelate")
        .param("platId","0")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: isUnique(@RequestBody SysPlatformInfo sysPlatformInfo)
*
*/
@Test
public void testIsUnique() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("platformId", "1");
     map.put("platformName", "0");
     map.put("parentId", "10");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/platform/isUnique")
             .contentType(MediaType.APPLICATION_JSON)
//        .accept(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
