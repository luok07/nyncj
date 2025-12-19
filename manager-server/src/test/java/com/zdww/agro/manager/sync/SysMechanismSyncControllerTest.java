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
* SysMechanismSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysMechanismSyncControllerTest {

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
* Method: batchInsertOrUpdateMechanism(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdateMechanism() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("appCode","1");
     map.put("mechanismId","1");
     map.put("mechanismName","1");
     map.put("mechanismCode","1");
     map.put("mechanismType","1");
     map.put("areaCode","1");
     map.put("parentMechanismCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/mechanism/batchInsertOrUpdateMechanism")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getSyncMechanismList(String appCode, String createDate)
*
*/
@Test
public void testGetSyncMechanismList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/mechanism/getSyncMechanismList")
        .param("appCode","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getSyncMechanismOne(String appCode, String mechanismCode)
*
*/
@Test
public void testGetSyncMechanismOne() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/mechanism/getSyncMechanismOne")
        .param("appCode","")
        .param("mechanismCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertSyncMechanism(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testInsertSyncMechanism() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("appCode","1");
     map.put("mechanismId","1");
     map.put("mechanismName","1");
     map.put("mechanismCode","1");
     map.put("mechanismType","1");
     map.put("areaCode","1");
     map.put("parentMechanismCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/mechanism/insertSyncMechanism")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateSyncMechanism(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testUpdateSyncMechanism() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("appCode","1");
     map.put("mechanismId","1");
     map.put("mechanismName","1");
     map.put("mechanismCode","1");
     map.put("mechanismType","1");
     map.put("areaCode","1");
     map.put("parentMechanismCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/mechanism/updateSyncMechanism")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteSyncMechanism(String mechanismId)
*
*/
@Test
public void testDeleteSyncMechanism() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/mechanism/deleteSyncMechanism")
        .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
