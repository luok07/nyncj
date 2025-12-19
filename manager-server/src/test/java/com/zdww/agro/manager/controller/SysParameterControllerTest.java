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
* SysParameterController Tester.
*
* @author <zhuyd>
* @since <pre>08/23/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysParameterControllerTest {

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
* Method: parasList(String paraTypeId, int page, int pageSize)
*
*/
@Test
public void testParasList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paras/parasList")
        .param("paraTypeId","")
        .param("page","0")
        .param("pageSize","10")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: paras(int pageSize, int page, String paraName, String paraTypeId)
*
*/
@Test
public void testParas() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paras")
        .param("pageSize","10")
        .param("page","0")
        .param("paraName","")
        .param("paraTypeId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: insertPara(@RequestBody SysParameter sysParameter)
*
*/
@Test
public void testInsertPara() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paras/insertPara")
        .param("sysParameter","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: updateParameter(@RequestBody SysParameter sysParameter)
*
*/
@Test
public void testUpdateParameter() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paras/updateParameter")
        .param("sysParameter","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteParasCheck(@RequestBody List<String> groupId)
*
*/
@Test
public void testDeleteParasCheck() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paras/deleteParasCheck")
        .param("groupId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: deleteParas(@RequestParam String paraId)
*
*/
@Test
public void testDeleteParas() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((post("/paras/deleteParas")
        .param("paraId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: paraNameRepeatCheck(@RequestParam(value = "paraTypeId") String paraTypeId, @RequestParam(value = "paraId") String paraId, @RequestParam(value = "paraName") String paraName)
*
*/
@Test
public void testParaNameRepeatCheck() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paras/paraNameRepeatCheck")
        .param("paraTypeId","")
        .param("paraId","")
        .param("paraName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getFieldTypeList(String paraTypeName)
*
*/
@Test
public void testGetFieldTypeList() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paras/getFieldTypeList")
        .param("paraTypeName","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}

/**
*
* Method: getParaByTypeAndCode(String paraTypeId, String paraCode)
*
*/
@Test
public void testGetParaByTypeAndCode() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/paras/getParaByTypeAndCode")
        .param("paraTypeId","")
        .param("paraCode","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}


/***/
}
