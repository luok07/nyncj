package com.zdww.agro.governanceserver.controller;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;


/**
 * @author liushubo
 * @date 2022/9/14
 */
@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
class SspFileInfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void upLoad() throws Exception {

        String result = mockMvc.perform(

                MockMvcRequestBuilders

                        .fileUpload("/sspFileInfo/upLoad")

                        .file(
                                new MockMultipartFile("file", "11.jpg", ",multipart/form-data", "hello upload".getBytes("UTF-8"))

                        )

        ).andExpect(MockMvcResultMatchers.status().isOk())

                .andReturn().getResponse().getContentAsString();

        System.out.println(result);

    }

}