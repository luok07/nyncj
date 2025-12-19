package com.zdww.agro.exam.modules.statistic;

import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.controller.StatisticController;
import com.zdww.agro.exam.modules.statistic.dto.UserExamDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjQuAnswerDTO;
import com.zdww.agro.exam.modules.statistic.service.ExamStatisticService;
import com.zdww.agro.exam.modules.statistic.service.WjStatisticDetailService;
import com.zdww.agro.exam.modules.statistic.service.WjStatisticService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(StatisticController.class)
public class StatisticControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExamStatisticService mockExamStatisticService;
    @MockBean
    private WjStatisticService mockWjStatisticService;
    @MockBean
    private WjStatisticDetailService mockWjStatisticDetailService;

    @Test
    public void testExamStatisticPaging() throws Exception {
        // Setup
        when(mockExamStatisticService.examStatisticPaging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(
                        post("/exam/api/statistic/statistic/examStatisticPaging")
                                .content("content").contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testWjStatisticPaging() throws Exception {
        // Setup
        when(mockWjStatisticService.wjStatisticPaging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/statistic/statistic/wjStatisticPaging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testWjStatisticDetail() throws Exception {
        // Setup
        // Configure WjStatisticDetailService.getWjStatisticDetail(...).
        final WjDetailDTO wjDetailDTO = new WjDetailDTO();
        wjDetailDTO.setQuId("quId");
        wjDetailDTO.setContent("content");
        wjDetailDTO.setSort(0);
        final WjQuAnswerDTO wjQuAnswerDTO = new WjQuAnswerDTO();
        wjQuAnswerDTO.setAnswerId("answerId");
        wjQuAnswerDTO.setQuId("quId");
        wjQuAnswerDTO.setImage("image");
        wjQuAnswerDTO.setContent("content");
        wjQuAnswerDTO.setCheckNum(0);
        wjDetailDTO.setAnswerDTOList(Arrays.asList(wjQuAnswerDTO));
        final List<WjDetailDTO> wjDetailDTOS = Arrays.asList(wjDetailDTO);
        when(mockWjStatisticDetailService.getWjStatisticDetail("examId")).thenReturn(wjDetailDTOS);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/wjStatisticDetail")
                        .param("examId", "examId")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testWjStatisticDetail_WjStatisticDetailServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.getWjStatisticDetail("examId")).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/wjStatisticDetail")
                        .param("examId", "examId")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testExportExamData() throws Exception {
        // Setup
        // Configure ExamStatisticService.findAll(...).
        final UserExamDetailDTO userExamDetailDTO = new UserExamDetailDTO();
        userExamDetailDTO.setUserName("userName");
        userExamDetailDTO.setTitle("title");
        userExamDetailDTO.setTryCount("tryCount");
        userExamDetailDTO.setMaxScore("maxScore");
        userExamDetailDTO.setPassed("passed");
        userExamDetailDTO.setUpdateTime("updateTime");
        final List<UserExamDetailDTO> userExamDetailDTOS = Arrays.asList(userExamDetailDTO);
        when(mockExamStatisticService.findAll()).thenReturn(userExamDetailDTOS);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/statistic/statistic/exportExamData")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testExportExamData_ExamStatisticServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockExamStatisticService.findAll()).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/statistic/statistic/exportExamData")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTjStatisticYh() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticYh()).thenReturn(Arrays.asList("value"));

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticYh")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTjStatisticYh_WjStatisticDetailServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticYh()).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticYh")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("[]", response.getContentAsString());
    }

    @Test
    public void testTjStatisticYh_WjStatisticDetailServiceThrowsParseException() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticYh()).thenThrow(ParseException.class);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticYh")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTjStatisticKs() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticKs()).thenReturn(Arrays.asList("value"));

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticKs")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTjStatisticKs_WjStatisticDetailServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticKs()).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticKs")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("[]", response.getContentAsString());
    }

    @Test
    public void testTjStatisticWj() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticWj()).thenReturn(Arrays.asList("value"));

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticWj")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTjStatisticWj_WjStatisticDetailServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockWjStatisticDetailService.tjStatisticWj()).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/statistic/statistic/tjStatisticWj")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("[]", response.getContentAsString());
    }
}
