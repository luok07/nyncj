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
* DataSyncController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class DataSyncControllerTest {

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
* Method: accountSync()
*
*/
@Test
public void testAccountSync() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/dataSync/accountSync")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: accountAdd()
*
*/
@Test
public void testAccountAdd() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/dataSync/accountAdd")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: addOrUpdateUserToken(@RequestBody AuthTokenDto authTokenDto, @RequestParam(value = "userName")String userName)
*
*/
@Test
public void testAddOrUpdateUserToken() throws Exception {
    //TODO: Test goes here...
     Map<String, Object> map = new HashMap<>();
     map.put("userToken", "1");
     map.put("userName", "0");
     map.put("userId", "10");
     map.put("groupId", "");
     map.put("groupName", "");
     map.put("expireSeconds", "");
     String requestJson = JSONObject.toJSONString(map);

     mockMvc.perform((post("/dataSync/addOrUpdateUserToken")
             .contentType(MediaType.APPLICATION_JSON)
             .content(requestJson)
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteUserToken(@RequestParam(value = "userName") String userName)
*
*/
@Test
public void testDeleteUserToken() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/dataSync/deleteUserToken")
        .param("userName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
