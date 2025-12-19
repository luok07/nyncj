package com.zdww.agro.manager.controller;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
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
* SysMenuController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysMenuControllerTest {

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
* Method: appList(String appCode, int pageSize, int page)
*
*/
@Test
public void testAppList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/menu/appList")
        .param("appCode","")
        .param("pageSize","10")
        .param("page","0")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getMenuList(String appCode, String parentMenuId, int pageSize, int page)
*
*/
@Test
public void testGetMenuList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/menu/getMenuList")
        .param("appCode","")
        .param("parentMenuId","")
        .param("pageSize","")
        .param("page","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertMenu(@RequestBody SysMenu SysMenuEntity)
*
*/
@Test
public void testInsertMenu() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/menu/insertMenu")
        .param("SysMenuEntity","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateMenu(@RequestBody SysMenu SysMenuEntity)
*
*/
@Test
public void testUpdateMenu() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/menu/updateMenu")
        .param("SysMenuEntity","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteMenu(@RequestParam(value = "menuId") String menuId, @RequestParam(value = "menuName") String menuName)
*
*/
@Test
public void testDeleteMenu() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/menu/deleteMenu")
        .param("menuId","")
        .param("menuName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: menuStart(@RequestParam(value = "menuId") String menuId)
*
*/
@Test
public void testMenuStart() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/menu/menuStart")
        .param("menuId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: menuStop(@RequestParam(value = "menuId") String menuId)
*
*/
@Test
public void testMenuStop() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/menu/menuStop")
        .param("menuId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getMenusByPlatForm(@RequestParam(value = "appCode") String appCode)
*
*/
@Test
public void testGetMenusByPlatForm() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/menu/getMenusByPlatForm")
        .param("appCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
