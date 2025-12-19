package com.zdww.agro.manager.sync;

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
* SysMenuSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysMenuSyncControllerTest {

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
* Method: batchInsertOrUpdateMenu(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdateMenu() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("menuName","1");
     map.put("menuId","1");
     map.put("parentMenuId","1");
     map.put("menuUrl","1");
     map.put("menuName","1");
     map.put("appCode","1");
     map.put("createTime","1");
     map.put("menuSeq","1");
     map.put("menuIcon","1");
     map.put("menuState","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/menu/batchInsertOrUpdateMenu")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getMenuSyncList(String appCode, String createDate)
*
*/
@Test
public void testGetMenuSyncList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/menu/getMenuSyncList")
        .param("appCode","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getMenuSyncOne(String appCode, String menuName)
*
*/
@Test
public void testGetMenuSyncOne() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/menu/getMenuSyncOne")
        .param("appCode","")
        .param("menuName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: menuSyncAdd(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testMenuSyncAdd() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("appCode","1");
     map.put("menuName","1");
     map.put("menuId","1");
     map.put("parentMenuId","1");
     map.put("menuUrl","1");
     map.put("menuSeq","1");
     map.put("menuIcon","1");
     map.put("menuState","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/menu/menuSyncAdd")
        .contentType(MediaType.APPLICATION_JSON).content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: menuSyncEdit(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testMenuSyncEdit() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("appCode","1");
     map.put("menuName","1");
     map.put("menuId","1");
     map.put("parentMenuId","1");
     map.put("menuUrl","1");
     map.put("createTime","1");

     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/menu/menuSyncEdit")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: menuSyncDelete(@RequestParam(value = "menuId") String menuId)
*
*/
@Test
public void testMenuSyncDelete() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/menu/menuSyncDelete")
        .accept(MediaType.ALL)
        .param("menuId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

}
