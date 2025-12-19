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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
* SysRoleController Tester.
*
* @author <zhuyd>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysRoleControllerTest {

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
      * Method: getRoleList(String appName, String roleName, String appCode, String roleState, String createTime, int pageSize, int page)
      *
      */
     @Test
     public void testGetRoleList() throws Exception {
          //TODO: Test goes here...
          mockMvc.perform((get("/role/getRoleList")
                  .param("appName","")
                  .param("roleName","")
                  .param("appCode","")
                  .param("roleState","")
                  .param("createTime","")
                  .param("pageSize","10")
                  .param("page","0")
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }

/**
*
* Method: getRoleOne(String roleId, String roleName)
*
*/
@Test
public void testGetRoleOne() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/getRoleOne")
        .param("roleId","")
        .param("roleName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


     /**
      *
      * Method: getRoleCode(String roleId, String roleName)
      *
      */
     @Test
     public void testGetRoleCode() throws Exception {
          //TODO: Test goes here...
          mockMvc.perform((get("/role/getRoleCode")
                  .param("roleId","")
                  .param("roleName","")
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }


     /**
      *
      * Method: insertRole(@RequestBody SysRole SysRoleEntity)
      *
      */
     @Test
     public void testInsertRole() throws Exception {
          //TODO: Test goes here...
          Map<String, Object> map = new HashMap<>();
          map.put("roleId", "1");
          map.put("roleState", "0");
          map.put("createTime", "10");
          String requestJson = JSONObject.toJSONString(map);

          mockMvc.perform((post("/role/insertRole")
                  .contentType(MediaType.APPLICATION_JSON)
//        .accept(MediaType.APPLICATION_JSON)
                  .content(requestJson)
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }
     /**
      *
      * Method: updateRole(@RequestBody SysRole SysRoleEntity)
      *
      */
     @Test
     public void testUpdateRole() throws Exception {
          //TODO: Test goes here...
          Map<String, Object> map = new HashMap<>();
          map.put("createTime", "1");
          String requestJson = JSONObject.toJSONString(map);

          mockMvc.perform((post("/role/updateRole")
                  .contentType(MediaType.APPLICATION_JSON)
//        .accept(MediaType.APPLICATION_JSON)
                  .content(requestJson)
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }
     /**
      *
      * Method: deleteRoles(@RequestParam String roleId)
      *
      */
     @Test
     public void testDeleteRoles() throws Exception {
          //TODO: Test goes here...
          mockMvc.perform((post("/role/deleteRoles")
                  .param("roleId","")
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }

     /**
      *
      * Method: authorizationByRoleId(@RequestBody String param)
      *
      */
     @Test
     public void testAuthorizationByRoleId() throws Exception {
          //TODO: Test goes here...
          Map<String, Object> map = new HashMap<>();
          map.put("roleId", "1");
          map.put("platSelected", "1");
          List<String> list = new ArrayList<>();
          list.add("fqc");
          map.put("menuSelected", list);
          String requestJson = JSONObject.toJSONString(map);
          mockMvc.perform((post("/role/authorizationByRoleId")
                  .contentType(MediaType.APPLICATION_JSON)
//        .accept(MediaType.APPLICATION_JSON)
                  .content(requestJson)
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }

     /**
      *
      * Method: getAuthorizationByRoleId(@RequestParam(value = "roleId") String roleId)
      *
      */
     @Test
     public void testGetAuthorizationByRoleId() throws Exception {
          //TODO: Test goes here...
          mockMvc.perform((get("/role/getAuthorizationByRoleId")
                  .param("roleId","")
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }

     /**
      *
      * Method: getAuthorizeResources(@RequestParam(value = "appCode") String appCode)
      *
      */
     @Test
     public void testGetAuthorizeResources() throws Exception {
          //TODO: Test goes here...
          mockMvc.perform((get("/role/getAuthorizeResources")
                  .param("appCode","")
          ))
                  .andExpect(status().isOk())
                  .andDo(MockMvcResultHandlers.print())
                  .andReturn();

     }

/**
*
* Method: checkRoleName(@RequestParam(value = "roleId") String roleId, @RequestParam(value = "roleName") String roleName)
*
*/
@Test
public void testCheckRoleName() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/checkRoleName")
        .param("roleId","")
        .param("roleName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getUserRole(String userId)
*
*/
@Test
public void testGetUserRole() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/getUserRole")
        .param("userId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getUserRoles(@RequestParam("userId")String userId)
*
*/
@Test
public void testGetUserRoles() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/getUserRoles")
        .param("userId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getRoleByUserId(@RequestParam("userAcctId")String userAcctId)
*
*/
@Test
public void testGetRoleByUserId() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/role/getRoleByUserId")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
