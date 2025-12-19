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
* SysAccountSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysAccountSyncControllerTest {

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
* Method: getSyncUserList(String appCode, String createDate)
*
*/
@Test
public void testGetSyncUserList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/user/getSyncUserList")
        .param("appCode","")
        .param("createDate","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getSyncUserOne(String appCode, String loginAccount)
*
*/
@Test
public void testGetSyncUserOne() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/user/getSyncUserOne")
        .param("appCode","")
        .param("loginAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: batchInsertOrUpdateUser(@RequestBody JSONObject paramsMap)
*
*/
@Test
public void testBatchInsertOrUpdateUser() throws Exception {
    //TODO: Test goes here...
    Map<String, Object> map = new HashMap<>();
    map.put("appCode","1");
    map.put("createDate","1");
    String requestJson = JSONObject.toJSONString(map);

    mockMvc.perform((post("/user/batchInsertOrUpdateUser")
            .contentType(MediaType.APPLICATION_JSON).content(requestJson)

    ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteUser(String appCode, String loginAccount)
*
*/
@Test
public void testDeleteUser() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/user/deleteUser")
        .param("appCode","")
        .param("loginAccount","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***
*
* Method: insertUserRoleOrMechanismRelList(Map<String,Object> map)
*
*/
@Test
public void testInsertUserRoleOrMechanismRelList() throws Exception {
//TODO: Test goes here...
  mockMvc.perform((get("InsertUserRoleOrMechanismRelList")
        .param("map","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();
}


}
