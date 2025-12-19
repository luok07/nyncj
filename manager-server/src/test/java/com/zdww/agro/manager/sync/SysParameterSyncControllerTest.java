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
* SysParameterSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysParameterSyncControllerTest {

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
* Method: batchInsertOrUpdatePara(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdatePara() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("paraId","1");
     map.put("paraTypeId","1");
     map.put("paraName","1");
     map.put("paraName","1");
     map.put("paraSeq","1");
     map.put("paraTypeId","1");
     map.put("paraCode","1");
     map.put("updateTime","1");
     map.put("paraState","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/batchInsertOrUpdatePara")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: parasSyncList(String paraTypeId, String createDate)
*
*/
@Test
public void testParasSyncList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paras/parasSyncList")
        .param("paraTypeId","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertSyncPara(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testInsertSyncPara() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("paraId","1");
     map.put("paraTypeId","1");
     map.put("paraCode","1");
     map.put("paraName","1");
     map.put("paraSeq","1");
     map.put("updateTime","1");
     map.put("paraState","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/paras/insertSyncPara")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateSyncParameter(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testUpdateSyncParameter() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("paraId","1");
     map.put("paraTypeId","1");
     map.put("paraCode","1");
     map.put("paraName","1");
     map.put("paraSeq","1");
     map.put("updateTime","1");
     map.put("paraState","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/paras/updateSyncParameter")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteSyncPara(@RequestBody String paraId)
*
*/
@Test
public void testDeleteSyncPara() throws Exception {
    //TODO: Test goes here...
     String paraId = "1";
     String requestJson = JSONObject.toJSONString(paraId);

     mockMvc.perform((post("/paras/deleteSyncPara")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
