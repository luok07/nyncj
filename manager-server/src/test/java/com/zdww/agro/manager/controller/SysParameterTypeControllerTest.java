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
* SysParameterTypeController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysParameterTypeControllerTest {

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
* Method: getParaTypeList(@RequestParam("paraTypeName") String paraTypeName, @RequestParam("appCode") String appCode, @RequestParam("page") int page, @RequestParam("pageSize") int pageSize)
*
*/
@Test
public void testGetParaTypeList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes/getParaTypeList")
        .param("paraTypeName","")
        .param("appCode","")
        .param("page","0")
        .param("pageSize","10")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getParaTypeOne(@RequestParam("paraTypeId") String paraTypeId, @RequestParam("paraTypeName") String paraTypeName)
*
*/
@Test
public void testGetParaTypeOne() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes/getParaTypeOne")
        .param("paraTypeId","")
        .param("paraTypeName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: paraTypes(Integer pageSize, Integer page, String paraTypeName)
*
*/
@Test
public void testParaTypes() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes")
        .param("pageSize","10")
        .param("page","0")
        .param("paraTypeName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertParaType(@RequestBody SysParameterType SysParameterTypeEntity)
*
*/
@Test
public void testInsertParaType() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes/insertParaType")
        .param("SysParameterTypeEntity","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateParameterType(@RequestBody SysParameterType SysParameterTypeEntity)
*
*/
@Test
public void testUpdateParameterType() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraTypes/updateParameterType")
        .param("SysParameterTypeEntity","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteParaTypesCheck(@RequestBody List<String> paraTypeIds)
*
*/
@Test
public void testDeleteParaTypesCheck() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paraType/deleteParaTypesCheck")
        .param("paraTypeIds","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteParaTypes(@RequestParam String paraTypeId)
*
*/
@Test
public void testDeleteParaTypes() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paraType/deleteParaTypes")
        .param("paraTypeId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: checkParaTypeName(String paraTypeId, String paraTypeName)
*
*/
@Test
public void testCheckParaTypeName() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraType/checkParaTypeName")
        .param("paraTypeId","")
        .param("paraTypeName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getTree()
*
*/
@Test
public void testGetTree() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paraType/getTree")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
