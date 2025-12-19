package com.zdww.agro.governanceserver.controller;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.governanceserver.entity.SspProblemType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



/**
 * @author liushubo
 * @date 2022/9/14
 */
@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
class SspProblemTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @DisplayName("问题类型列表")
    @Test
    void getList() throws Exception {
        MvcResult mvcResult =
                mockMvc
                        .perform(
                                MockMvcRequestBuilders.get("/sspProblemType/getList")
                                        .contentType(MediaType.APPLICATION_JSON_UTF8)
                        )
                        .andExpect(status().isOk())
                        .andReturn();
        System.err.println("执行后的mvcResult:------" + mvcResult.getResponse().getContentAsString());

    }

    @DisplayName("根据id获取类型")
    @Test
    public void getById() throws Exception {
        MvcResult status =
                mockMvc
                        .perform(
                                (get("/sspProblemType/getById")
                                        .param("id", "001")
                                ))
                        .andExpect(status().isOk())
                        .andReturn();
        System.err.println(status.getResponse().getContentAsString());
    }

    @DisplayName("删除类型")
    @Test
    void remove() throws Exception {

        MvcResult status =
                mockMvc
                        .perform(
                                (post("/sspProblemType/remove")
                                        .param("id", "001")
                                ))
                        .andExpect(status().isOk())
                        .andReturn();
        System.err.println(status.getResponse().getContentAsString());
    }

    @DisplayName("新增类型")
    @Test
    void save() throws Exception {

        SspProblemType sspProblemType = new SspProblemType();
        sspProblemType.setId("001");
        sspProblemType.setCode("001");
        sspProblemType.setName("河道和污水类");
        sspProblemType.setTimeLimit(3);
        sspProblemType.setCreateBy(null);
        sspProblemType.setCreateTime(null);
        sspProblemType.setUpdateBy(null);
        sspProblemType.setUpdateTime(null);
        sspProblemType.setStatus("1");
        String requestJson = JSONObject.toJSONString(sspProblemType);
        MvcResult status =
                mockMvc
                        .perform(
                                (post("/sspProblemType/save")
                                        .contentType(MediaType.APPLICATION_JSON)
                                        .content(requestJson))
                        )
                        .andExpect(status().isOk())
                        .andReturn();
        System.err.println(status.getResponse().getContentAsString());
    }
}