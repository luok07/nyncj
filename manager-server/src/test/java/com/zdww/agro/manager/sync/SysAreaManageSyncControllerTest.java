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
* SysAreaManageSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysAreaManageSyncControllerTest {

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
* Method: areaManageOperate(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdateArea() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("appCode","1");
     map.put("createDate","1");
     map.put("areaId","1");
     map.put("areaCode","1");
     map.put("areaCode","1");
     map.put("parentAreaCode","1");
     map.put("areaName","1");
     map.put("grade","1");
     map.put("appCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/area/batchInsertOrUpdateArea")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getSyncAreaList(String appCode, String createDate)
*
*/
@Test
public void testGetSyncAreaList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/area/getSyncAreaList")
        .param("appCode","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getSyncAreaOne(String appCode, String areaCode)
*
*/
@Test
public void testGetSyncAreaOne() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/area/getSyncAreaOne")
        .param("appCode","")
        .param("areaCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertSyncArea(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testInsertSyncArea() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("areaId","1");
     map.put("appCode","1");
     map.put("areaCode","1");
     map.put("parentAreaCode","1");
     map.put("areaName","1");
     map.put("grade","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/area/insertSyncArea")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateSyncArea(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testUpdateSyncArea() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("areaId","1");
     map.put("appCode","1");
     map.put("areaCode","1");
     map.put("parentAreaCode","1");
     map.put("areaName","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/area/updateSyncArea")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteSyncArea(@RequestParam("areaId") String areaId)
*
*/
@Test
public void testDeleteSyncArea() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/area/deleteSyncArea")
        .param("areaId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
