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

import javax.servlet.http.HttpServletRequest;

/** 
* GatewayAuthController Tester. 
* 
* @author <gaoyangang>
* @since <pre>08/26/2021</pre> 
* @version 1.0 
*/ 


@RunWith(SpringRunner.class)
@SpringBootTest
public class GatewayAuthControllerTest { 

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
* Method: getAppByAccount(HttpServletRequest request, HttpServletResponse response) 
* 
*/ 
@Test
public void testGetAppByAccount() throws Exception { 
    //TODO: Test goes here...

     mockMvc.perform((get("/gateway/getTest")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} 


/***/
} 
