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
* SysRoleSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysRoleSyncControllerTest {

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
* Method: batchInsertOrUpdateRole(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdateRole() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("role","1");
     map.put("roleName","1");
     map.put("roleDescription","1");
     map.put("appCode","1");
     map.put("roleState","1");
     map.put("roleCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/batchInsertOrUpdateRole")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getRoleSyncList(String appCode, String createDate)
*
*/
@Test
public void testGetRoleSyncList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/getRoleSyncList")
        .param("appCode","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getRoleOneSyncList(String appCode, String roleName)
*
*/
@Test
public void testGetRoleOneSyncList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/getRoleOneSyncList")
        .param("appCode","")
        .param("roleName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertSyncRole(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testInsertSyncRole() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("roleId","1");
     map.put("roleName","1");
     map.put("roleDescription","1");
     map.put("roleCode","1");
     map.put("appCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);
     mockMvc.perform((post("/insertSyncRole")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateSyncRole(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testUpdateSyncRole() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("roleId","1");
     map.put("roleName","1");
     map.put("roleDescription","1");
     map.put("roleCode","1");
     map.put("appCode","1");
     map.put("createTime","1");
     String requestJson = JSONObject.toJSONString(map);


     mockMvc.perform((post("/updateSyncRole")
             .contentType(MediaType.APPLICATION_JSON).content(requestJson)

     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteSyncRole(@RequestParam(value = "roleId") String roleId)
*
*/
@Test
public void testDeleteSyncRole() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/role/deleteSyncRole")
        .param("roleId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
