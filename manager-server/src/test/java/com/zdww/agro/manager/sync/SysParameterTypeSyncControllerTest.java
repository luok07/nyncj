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
* SysParameterTypeSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysParameterTypeSyncControllerTest {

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
* Method: batchInsertOrUpdateParaType(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdateParaType() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("paraTypeId","1");
     map.put("paraTypeName","1");
     map.put("paraTypeDesc","1");
     map.put("appCode","1");
     map.put("paraTypeState","1");
     map.put("updateTime","1");
     map.put("appCode","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/batchInsertOrUpdateParaType")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getParaTypeSyncList(@RequestParam("appCode") String appCode, @RequestParam("createDate") String createDate)
*
*/
@Test
public void testGetParaTypeSyncList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes/getParaTypeSyncList")
        .param("appCode","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getParaTypeOneSyncList(@RequestParam("appCode") String appCode, @RequestParam("paraTypeName") String paraTypeName)
*
*/
@Test
public void testGetParaTypeOneSyncList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes/getParaTypeOneSyncList")
        .param("appCode","")
        .param("paraTypeName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertSyncParaType(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testInsertSyncParaType() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("paraTypeId","1");
     map.put("paraTypeName","1");
     map.put("paraTypeDesc","1");
     map.put("paraTypeState","1");
     map.put("updateTime","1");
     map.put("appCode","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/paraTypes/insertSyncParaType")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateSyncParameterType(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testUpdateSyncParameterType() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("paraTypeId","1");
     map.put("paraTypeName","1");
     map.put("paraTypeDesc","1");
     map.put("paraTypeState","1");
     map.put("updateTime","1");
     map.put("appCode","1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/paraTypes/updateSyncParameterType")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteSyncParaType(@RequestParam(value = "paraTypeId") String paraTypeId)
*
*/
@Test
public void testDeleteSyncParaType() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paraType/deleteSyncParaType")
        .param("paraTypeId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
