package com.zdww.agro.exam.modules.exam;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.BaseIdReqDTO;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.exam.controller.ExamController;
import com.zdww.agro.exam.modules.exam.dto.ExamDTO;
import com.zdww.agro.exam.modules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.modules.exam.dto.request.ExamSaveReqDTO;
import com.zdww.agro.exam.modules.exam.entity.Exam;
import com.zdww.agro.exam.modules.exam.service.ExamService;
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

import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(ExamController.class)
public class ExamControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExamService mockBaseService;

    @Test
    public void testSave() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).save(new ExamSaveReqDTO());
    }

    @Test
    public void testEdit() throws Exception {
        // Setup
        when(mockBaseService.removeByIds(Arrays.asList("value"))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/delete")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).removeByIds(Arrays.asList("value"));
    }

    @Test
    public void testFind() throws Exception {
        // Setup
        // Configure ExamService.findDetail(...).
        final ExamSaveReqDTO examSaveReqDTO = new ExamSaveReqDTO();
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        examRepoExtDTO.setTotalBlank(0);
        examRepoExtDTO.setTotalBlankFill(0);
        examRepoExtDTO.setTotalSaq(0);
        examSaveReqDTO.setRepoList(Arrays.asList(examRepoExtDTO));
        examSaveReqDTO.setDepartIds(Arrays.asList("value"));

        when(mockBaseService.findDetail("1591002505007964162")).thenReturn(examSaveReqDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/detail")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testState() throws Exception {
        // Setup
        when(mockBaseService.update(eq(new Exam()), any(QueryWrapper.class))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/state")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).update(eq(new Exam()), any(QueryWrapper.class));
    }

    @Test
    public void testMyPaging() throws Exception {
        // Setup
        when(mockBaseService.onlinePaging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/online-paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        when(mockBaseService.paging(new PagingReqDTO<>())).thenReturn(null);
        PagingReqDTO<ExamDTO> pagingReqDTO = new PagingReqDTO<>();
        pagingReqDTO.setCurrent(0);
        pagingReqDTO.setSize(10);
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/paging")
                        .content(String.valueOf(pagingReqDTO)).contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testReviewPaging() throws Exception {
        // Setup
        when(mockBaseService.reviewPaging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/exam/exam/review-paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
