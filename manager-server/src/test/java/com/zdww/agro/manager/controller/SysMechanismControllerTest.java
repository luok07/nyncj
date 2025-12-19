package com.zdww.agro.manager.controller; 

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysMechanismEntity;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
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

/** 
* SysMechanismController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/23/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysMechanismControllerTest { 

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
* Method: getMechanismList(@RequestParam("appCode") String appCode) 
* 
*/ 
@Test
public void testGetMechanismList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getMechanismList")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMechanismOne(@RequestParam("userName") String userName, @RequestParam("mechanismCode") String mechanismCode) 
* 
*/ 
@Test
public void testGetMechanismOne() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getMechanismOne")
        .param("userName","")
        .param("mechanismCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getChildrenList(@RequestParam("parentMechanismCode") String parentMechanismCode) 
* 
*/ 
@Test
public void testGetChildrenList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getChildrenList")
        .param("parentMechanismCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: insertMechanism(@RequestBody SysMechanismEntity mechanismEntity) 
* 
*/ 
@Test
public void testInsertMechanism() throws Exception { 
    //TODO: Test goes here...
     SysMechanismEntity mechanismEntity = new SysMechanismEntity();
     mechanismEntity.setMechanismCode("");
     mechanismEntity.setMechanismId("");
     mechanismEntity.setMechanismState("1");
     mechanismEntity.setSyncSign("0");
     mechanismEntity.setCreateTime(TimeHelper.getCurrentTime());
     String requestJson = JSONObject.toJSONString(mechanismEntity);
     mockMvc.perform((post("/mechanism/insertMechanism")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMechanismById(@RequestParam("mechanismId") String mechanismId) 
* 
*/ 
@Test
public void testGetMechanismById() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getMechanismById")
        .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/**
* 
* Method: deleteMechanism(@RequestParam("mechanismId") String mechanismId) 
* 
*/ 
@Test
public void testDeleteMechanism() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/deleteMechanism")
        .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: updateMechanism(@RequestBody SysMechanismEntity mechanismEntity) 
* 
*/ 
@Test
public void testUpdateMechanism() throws Exception { 
    //TODO: Test goes here...
     SysMechanismEntity mechanismEntity = new SysMechanismEntity();
     mechanismEntity.setSyncSign("0");
     String requestJson = JSONObject.toJSONString(mechanismEntity);
     mockMvc.perform((post("/mechanism/updateMechanism")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getTreeByType(@RequestParam("userName") String userName) 
* 
*/ 
@Test
public void testGetTreeByType() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getTreeByType")
        .param("userName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getTree(String appCode) 
* 
*/ 
@Test
public void testGetTree() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getTree")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAppOfMechanism() 
* 
*/ 
@Test
public void testGetAppOfMechanism() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getAppOfMechanism")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: loadMechanismTreeData(String parentMechanismCode, String appCode) 
* 
*/ 
@Test
public void testLoadMechanismTreeData() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/loadMechanismTreeData")
        .param("parentMechanismCode","")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAppMechanismTree(@RequestParam("appCode") String appCode) 
* 
*/ 
@Test
public void testGetAppMechanismTree() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getAppMechanismTree")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMechanismChild(String mechanismId) 
* 
*/ 
@Test
public void testGetMechanismChild() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getMechanismChild")
        .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMechanismNameChild(String mechanismId) 
* 
*/ 
@Test
public void testGetMechanismNameChild() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getMechanismNameChild")
        .param("mechanismId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getParentMechanism(String mechanismCode) 
* 
*/ 
@Test
public void testGetParentMechanism() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/getParentMechanism")
        .param("mechanismCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: mechanismObtain() 
* 
*/ 
@Test
public void testMechanismObtain() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/mechanism/mechanismObtain")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: mechanismSync() 
* 
*/ 
@Test
public void testMechanismSync() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/mechanism/mechanismSync")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: mechanismPush() 
* 
*/ 
@Test
public void testMechanismPush() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((post("/mechanism/mechanismPush")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 


/** 
* 
* Method: insertSysMechanismEntity(Map<String, Object> map) 
* 
*/ 
/*@Test
public void testInsertSysMechanismEntity() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/insertSysMechanismEntity")
        .param("map","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */

/** 
* 
* Method: mechanismMiddleEntitySynData() 
* 
*/ 
/*@Test
public void testMechanismMiddleEntitySynData() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/mechanismMiddleEntitySynData")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */

/** 
* 
* Method: synchronizationMechanism() 
* 
*/ 
/*@Test
public void testSynchronizationMechanism() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/synchronizationMechanism")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */

/** 
* 
* Method: updateMechanismMiddle() 
* 
*/ 
/*@Test
public void testUpdateMechanismMiddle() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/mechanism/updateMechanismMiddle")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */


/***/
} 
