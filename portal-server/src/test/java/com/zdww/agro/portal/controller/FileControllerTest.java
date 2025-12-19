package com.zdww.agro.portal.controller;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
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
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/**
* FileController Tester.
*
* @author <gaoyangang>
* @since <pre>08/26/2021</pre>
* @version 1.0
*/


@RunWith(SpringRunner.class)
@SpringBootTest
public class FileControllerTest {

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
* Method: uploadFile(@RequestParam("pic-file") MultipartFile file, HttpServletRequest request)
*
*/
/*@Test
public void testUploadFile() throws Exception {
    //TODO: Test goes here...
    InputStream contentStream = new FileInputStream(new File(""));
    String name = "123";
    MultipartFile file = new MockMultipartFile(name,contentStream);
     mockMvc.perform((get("/file/uploadFile")
        .param("file","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

} */

/**
*
* Method: editAvatar(@RequestParam("userAcctId") String userAcctId, @RequestParam("avatarId") String avatarId)
*
*/
@Test
public void testEditAvatar() throws Exception {
    //TODO: Test goes here...
     mockMvc.perform((get("/file/editAvatar")
        .param("userAcctId","")
        .param("avatarId","")
     ))
    .andExpect(status().isOk())
    .andDo(MockMvcResultHandlers.print())
    .andReturn();

}
}
