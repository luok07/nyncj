package com.zdww.agro.governanceserver;

import com.alibaba.fastjson.JSON;
import com.zdww.agro.governanceserver.entity.SspHandleRecord;
import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.mapper.SspProblemMapper;
import com.zdww.agro.governanceserver.qo.ProblemCheckQO;
import com.zdww.agro.governanceserver.qo.ProblemItemQO;
import com.zdww.agro.governanceserver.qo.ProblemSubmitQO;
import com.zdww.agro.governanceserver.service.ISspHandleRecordService;
import org.codehaus.jackson.map.ObjectMapper;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SspProblemControllerTest {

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

    @Test
    public void createProblemsTest() throws Exception {

        ProblemSubmitQO problemSubmitQO = new ProblemSubmitQO()
//                .setAddress("南街1号")
                .setCountyCode("320506000000")
                .setCountyName("吴中区")
                .setTownCode("320506107000")
                .setTownName("东山镇")
                .setVillageCode("320506107203")
                .setVillageName("潦里村")
                .setUserKey("18913509032");
        ProblemItemQO problemItemQO1 = new ProblemItemQO()
                .setAddress("苏州市吴中区东山镇潦里村南街3号")
                .setFileIds("47325a2018714435b12c17d07637ffca,e8a40580e46c4b8b986d58c84aa1ece8")
                .setTypeId("003")
                .setInfo("未倒垃圾");
        ProblemItemQO problemItemQO2 = new ProblemItemQO()
                .setAddress("苏州市吴中区东山镇潦里村南街4号")
                .setFileIds("e96e5594d59944ddad6c48ed4f1cdf2d")
                .setTypeId("003")
                .setInfo("未倒垃圾");

        List<ProblemItemQO> list = new ArrayList<>();
        list.add(problemItemQO1);
        list.add(problemItemQO2);
        problemSubmitQO.setProblemList(list);

        mockMvc.perform((post("/sspProblem/createProblems")
                        .content(asJsonString(problemSubmitQO))
                        .contentType(MediaType.APPLICATION_JSON_UTF8)
                        .accept(MediaType.APPLICATION_JSON)
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /**
     * 市农业农村局审核下发
     * @throws Exception
     */
    @Test
    public void checkProblem1Test() throws Exception {
        ProblemCheckQO problemCheckQO = new ProblemCheckQO()
                .setProblemIds("1e0516c4ae8b457e82fc3e01bf96f8a2")
                .setCheckState("1")
                .setUserKey("snyncj2");
        mockMvc.perform((post("/sspProblem/check")
                        .content(asJsonString(problemCheckQO))
                        .contentType(MediaType.APPLICATION_JSON_UTF8)
                        .accept(MediaType.APPLICATION_JSON)
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /**
     * 镇审核
     * @throws Exception
     */
    @Test
    public void checkProblem2Test() throws Exception {
        ProblemCheckQO problemCheckQO = new ProblemCheckQO()
                .setProblemIds("1e0516c4ae8b457e82fc3e01bf96f8a2")
                .setCheckState("1")
                .setUserKey("15850127967");
        mockMvc.perform((post("/sspProblem/check")
                        .content(asJsonString(problemCheckQO))
                        .contentType(MediaType.APPLICATION_JSON_UTF8)
                        .accept(MediaType.APPLICATION_JSON)
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /**
     * 县审核
     * @throws Exception
     */
    @Test
    public void checkProblem3Test() throws Exception {
        ProblemCheckQO problemCheckQO = new ProblemCheckQO()
                .setProblemIds("1e0516c4ae8b457e82fc3e01bf96f8a2")
                .setCheckState("1")
                .setUserKey("13584802016");
        mockMvc.perform((post("/sspProblem/check")
                        .content(asJsonString(problemCheckQO))
                        .contentType(MediaType.APPLICATION_JSON_UTF8)
                        .accept(MediaType.APPLICATION_JSON)
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /**
     * 农业农村局复核
     * @throws Exception
     */
    @Test
    public void checkProblem4Test() throws Exception {
        ProblemCheckQO problemCheckQO = new ProblemCheckQO()
                .setProblemIds("1e0516c4ae8b457e82fc3e01bf96f8a2")
                .setCheckState("1")
                .setUserKey("snyncj2");
        mockMvc.perform((post("/sspProblem/check")
                        .content(asJsonString(problemCheckQO))
                        .contentType(MediaType.APPLICATION_JSON_UTF8)
                        .accept(MediaType.APPLICATION_JSON)
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /*
    * 查询处理未处理列表
    * */
    @Test
    public void pageHandleProblemTest() throws Exception {
        mockMvc.perform((get("/sspProblem/handle/pageProblem")
                        .param("pageNo","1")
                        .param("pageSize","15")
                        .param("userKey","18913509032")
                        .param("handleState","0")
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /*
     * 查询审核列表
     * */
    @Test
    public void pageCheckProblemTest() throws Exception {
        mockMvc.perform((get("/sspProblem/check/pageProblem")
                        .param("pageNo","1")
                        .param("pageSize","15")
                        .param("userKey","18913509032")
                        .param("checkState","0")
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }

    /*
     * 查询复核列表
     * */
    @Test
    public void pageCheck2ProblemTest() throws Exception {
        mockMvc.perform((get("/sspProblem/check2/pageProblem")
                        .param("pageNo","1")
                        .param("pageSize","15")
                        .param("userKey","snyncj2")
                        .param("state","1")
                ))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();
    }


    public static String asJsonString(final Object obj) {
        try {
            final ObjectMapper mapper = new ObjectMapper();
            final String jsonContent = mapper.writeValueAsString(obj);
            System.out.println(jsonContent);
            return jsonContent;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Autowired
    private ISspHandleRecordService iSspHandleRecordService;
    @Test
    public void test1(){
        boolean update = iSspHandleRecordService.lambdaUpdate()
                .in(SspHandleRecord::getProblemId, "6734137a93fb48af8feeacf8739bcd99")
                .eq(SspHandleRecord::getStatus, "1")
                .set(SspHandleRecord::getStatus, "0")
                .update();
        System.out.println(update);
    }
    @Autowired
    private SspProblemMapper sspProblemMapper;
    @Test
    public void test2(){
        List<SspProblem> sspProblems = sspProblemMapper.getByProblemIds(new String[]{"6734137a93fb48af8feeacf8739bcd99"});
        System.out.println(JSON.toJSONString(sspProblems));
    }

}
