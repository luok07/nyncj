package com.zdww.agro.exam.modules.paper;

import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.paper.controller.PaperController;
import com.zdww.agro.exam.modules.paper.dto.PaperDTO;
import com.zdww.agro.exam.modules.paper.dto.PaperQuDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.modules.paper.dto.request.PaperAnswerDTO;
import com.zdww.agro.exam.modules.paper.dto.request.PaperCreateReqNewDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamDetailRespDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import com.zdww.agro.exam.modules.paper.service.PaperService;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(PaperController.class)
public class PaperControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaperService mockBaseService;

    @Test
    public void testSave1() throws Exception {
        // Setup
        when(mockBaseService.saveOrUpdate(new Paper())).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/save")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/delete")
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
        // Configure PaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("id");
        paper.setUserId("userId");
        paper.setDepartId("departId");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setTotalScore(0);
        paper.setQualifyScore(0);
        paper.setObjScore(0);
        paper.setSubjScore(0);
        paper.setUserScore(0);
        paper.setHasSaq(false);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockBaseService.getById("id")).thenReturn(paper);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/detail")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/paging")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/create-paper")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/create-paper-new")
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
        // Configure PaperService.paperDetail(...).
        final ExamDetailRespDTO examDetailRespDTO = new ExamDetailRespDTO();
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setId("id");
        paperQuDTO.setPaperId("paperId");
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswered(false);
        paperQuDTO.setAnswer("answer");
        paperQuDTO.setSort(0);
        paperQuDTO.setScore(0);
        paperQuDTO.setActualScore(0);
        paperQuDTO.setIsRight(false);
        examDetailRespDTO.setRadioList(Arrays.asList(paperQuDTO));
        final PaperQuDTO paperQuDTO1 = new PaperQuDTO();
        paperQuDTO1.setId("id");
        paperQuDTO1.setPaperId("paperId");
        paperQuDTO1.setQuId("quId");
        paperQuDTO1.setQuType(0);
        paperQuDTO1.setAnswered(false);
        paperQuDTO1.setAnswer("answer");
        paperQuDTO1.setSort(0);
        paperQuDTO1.setScore(0);
        paperQuDTO1.setActualScore(0);
        paperQuDTO1.setIsRight(false);
        examDetailRespDTO.setMultiList(Arrays.asList(paperQuDTO1));
        when(mockBaseService.paperDetail("id")).thenReturn(examDetailRespDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/paper-detail")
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
        // Configure PaperService.findQuDetail(...).
        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
        paperQuDetailDTO.setImage("image");
        paperQuDetailDTO.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
        when(mockBaseService.findQuDetail("paperId", "quId")).thenReturn(paperQuDetailDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/qu-detail")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/fill-answer")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/hand-exam")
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
        // Configure PaperService.paperResult(...).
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/paper-result")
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
        // Configure PaperService.checkProcess(...).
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/check-process")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testUpdateUserSwitchNum() throws Exception {
        // Setup
        // Configure PaperService.updateUserSwitchNum(...).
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
        when(mockBaseService.updateUserSwitchNum("id")).thenReturn(paperDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/paper/paper/updateUserSwitchNum")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
