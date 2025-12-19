package com.zdww.agro.portal.controller; 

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
* SysMessageController Tester. 
* 
* @author <zhuyd> 
* @since <pre>08/24/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class SysMessageControllerTest { 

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
* Method: getMessageFromMessageCenter(@RequestParam("userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testGetMessageFromMessageCenter() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/msg/getMessageFromMessageCenter")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMessageByUserId(@RequestParam("userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testGetMessageByUserId() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/msg/getMessageByUserId")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: updateSysMsg(@RequestParam("messageId") String messageId) 
* 
*/ 
@Test
public void testUpdateSysMsg() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/msg/updateSysMsg")
        .param("messageId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

/** 
* 
* Method: getMessageList(@RequestParam("page") int page, @RequestParam("pageSize") int pageSize, @RequestParam("userAcctId") String userAcctId) 
* 
*/ 
@Test
public void testGetMessageList() throws Exception { 
    //TODO: Test goes here... 
     mockMvc.perform((get("/msg/getMessageList")
        .param("page","0")
        .param("pageSize","10")
        .param("userAcctId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 

}
