package com.zdww.agro.exam.wjmodules.paper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.paper.controller.WjPaperController;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperQuDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperAnswerDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperCreateReqNewDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamDetailRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.UserPageRespDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.Paper;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperService;
import com.zdww.agro.exam.wjmodules.paper.service.WjUserExamService;
import com.zdww.agro.exam.wjmodules.qu.entity.QuAnswer;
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
import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(WjPaperController.class)
public class WjPaperControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WjPaperService mockBaseService;
    @MockBean
    private WjUserExamService mockWjUserExamService;

    @Test
    public void testSave1() throws Exception {
        // Setup
        when(mockBaseService.saveOrUpdate(new Paper())).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).saveOrUpdate(new Paper());
    }

    @Test
    public void testEdit() throws Exception {
        // Setup
        when(mockBaseService.removeByIds(Arrays.asList("value"))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/delete")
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
        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("id");
        paper.setUserId("userId");
        paper.setDepartId("departId");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("userName");
        paper.setUserMobilePhone("userMobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockBaseService.getById("id")).thenReturn(paper);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/detail")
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

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testSave2() throws Exception {
        // Setup
        when(mockBaseService.createPaper("userId", "examId")).thenReturn("id");

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/create-paper")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testSaveNew() throws Exception {
        // Setup
        when(mockBaseService.createPaperNew("userId", new PaperCreateReqNewDTO())).thenReturn("id");

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/create-paper-new")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testPaperDetail() throws Exception {
        // Setup
        // Configure WjPaperService.paperDetail(...).
        final ExamDetailRespDTO examDetailRespDTO = new ExamDetailRespDTO();
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setId("id");
        paperQuDTO.setPaperId("paperId");
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("quContent");
        paperQuDTO.setQuType(0);
        paperQuDTO.setSort(0);
        paperQuDTO.setAnswered(false);
        paperQuDTO.setQuIds("quIds");
        paperQuDTO.setQuNames("quNames");
        paperQuDTO.setAnswerIds("answerIds");
        paperQuDTO.setAnswerNames("answerNames");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("id");
        quAnswer.setQuId("quId");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        examDetailRespDTO.setPaperQuList(Arrays.asList(paperQuDTO));
        when(mockBaseService.paperDetail("id")).thenReturn(examDetailRespDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/paper-detail")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testFillAnswer() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/fill-answer")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).fillAnswer(new PaperAnswerDTO());
    }

    @Test
    public void testHandleExam() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/hand-exam")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).handExam("id");
    }

    @Test
    public void testPaperResult() throws Exception {
        // Setup
        // Configure WjPaperService.paperResult(...).
        final ExamResultRespDTO examResultRespDTO = new ExamResultRespDTO();
        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
        paperQuDetailDTO.setImage("image");
        paperQuDetailDTO.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
        examResultRespDTO.setQuList(Arrays.asList(paperQuDetailDTO));
        when(mockBaseService.paperResult("id")).thenReturn(examResultRespDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/paper-result")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testCheckProcess() throws Exception {
        // Setup
        // Configure WjPaperService.checkProcess(...).
        final PaperDTO paperDTO = new PaperDTO();
        paperDTO.setId("id");
        paperDTO.setUserId("userId");
        paperDTO.setDepartId("departId");
        paperDTO.setExamId("examId");
        paperDTO.setTitle("title");
        paperDTO.setTotalTime(0);
        paperDTO.setUserTime(0);
        paperDTO.setTotalScore(0);
        paperDTO.setQualifyScore(0);
        paperDTO.setObjScore(0);
        paperDTO.setSubjScore(0);
        paperDTO.setUserScore(0);
        paperDTO.setHasSaq(false);
        paperDTO.setState(0);
        paperDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockBaseService.checkProcess("userId")).thenReturn(paperDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/check-process")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testUsepaging() throws Exception {
        // Setup
        when(mockWjUserExamService.paging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/usepaging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testQuDetail() throws Exception {
        // Setup
        // Configure WjPaperService.findQuDetail(...).
        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
        paperQuDetailDTO.setImage("image");
        paperQuDetailDTO.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
        when(mockBaseService.findQuDetail("paperId", "quId")).thenReturn(paperQuDetailDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/qu-detail")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testHandPageSave() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/handPageSave")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).handPageSave(new UserPageRespDTO());
    }

    @Test
    public void testMyPaging() throws Exception {
        // Setup
        when(mockBaseService.myPaging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/paper/paper/my-paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testCheckIsIssue() throws Exception {
        // Setup
        when(mockWjUserExamService.count(any(QueryWrapper.class))).thenReturn(0);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/wj/api/paper/paper/checkIsIssue")
                        .param("examId", "examId")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
