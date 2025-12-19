package com.zdww.agro.manager.controller; 

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysAreaEntity;
import com.zdww.agro.manager.utils.UUIDTool;
import com.zdww.agro.utils.TimeHelper;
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
* SysAreaManageController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/23/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysAreaManageControllerTest { 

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
* Method: insertAreaData() 
* 
*/ 
@Test
public void testInsertAreaData() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/insertAreaData")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAreaList(@RequestParam(value = "parentAreaCode") String parentAreaCode, @RequestParam(value = "areaCode") String areaCode, @RequestParam(value = "state") String state) 
* 
*/ 
@Test
public void testGetAreaList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/getAreaList")
        .param("parentAreaCode","")
        .param("areaCode","")
        .param("state","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAreaTree(@RequestParam(value = "parentAreaCode") String parentAreaCode, @RequestParam(value = "appCode") String appCode) 
* 
*/ 
@Test
public void testGetAreaTree() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/getAreaTree")
        .param("parentAreaCode","")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAppOfArea() 
* 
*/ 
@Test
public void testGetAppOfArea() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/getAppOfArea")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getPartAreaTree(@RequestBody Map<String,Object> reqMap) 
* 
*/ 
@Test
public void testGetPartAreaTree() throws Exception { 
    //TODO: Test goes here...
     boolean isHistory = true;
     Map<String, Object> map = new HashMap<>();
     map.put("areaCode", "");
     map.put("areaId", "");
     map.put("regionLevel", "");
     map.put("isHistory", isHistory);
     map.put("appCode", "");
     map.put("version", "");
     map.put("recordYear", "");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/area/getPartAreaTree")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getAreaInfoByAreaId(@RequestParam("areaId") String areaId, @RequestParam("areaCode") String areaCode) 
* 
*/ 
@Test
public void testGetAreaInfoByAreaId() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/getAreaOne")
        .param("areaId","")
        .param("areaCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getHistoryArea(@RequestParam("historyId") String historyId) 
* 
*/ 
@Test
public void testGetHistoryArea() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/getHistoryArea")
        .param("historyId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getHistoryVersion(@RequestParam("areaId") String areaId) 
* 
*/ 
@Test
public void testGetHistoryVersion() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/getHistoryVersion")
        .param("areaId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: insertArea(@RequestBody SysAreaEntity areaEntity) 
* 
*/ 
@Test
public void testInsertArea() throws Exception { 
    //TODO: Test goes here...
     SysAreaEntity areaEntity = new SysAreaEntity();
     areaEntity.setAreaId("");
     areaEntity.setState("1");
     areaEntity.setOperateState("1");
     areaEntity.setCreateTime(TimeHelper.getCurrentTime());
     String requestJson = JSONObject.toJSONString(areaEntity);
     mockMvc.perform((post("/area/insertArea")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: updateArea(@RequestBody SysAreaEntity areaEntity) 
* 
*/ 
@Test
public void testUpdateArea() throws Exception { 
    //TODO: Test goes here...
     SysAreaEntity areaEntity = new SysAreaEntity();
     areaEntity.setAppCode("");
     areaEntity.setParentAreaCode("");
     areaEntity.setAreaCode("");
     areaEntity.setAreaName("");
     areaEntity.setAreaCancel("");
     String requestJson = JSONObject.toJSONString(areaEntity);
     mockMvc.perform((post("/area/updateArea")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: deleteArea(@RequestParam("areaId") String areaId) 
* 
*/ 
@Test
public void testDeleteArea() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/area/deleteArea")
        .param("areaId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 


/***/
} 
