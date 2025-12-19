package com.zdww.agro.exam.modules.qu;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.qu.controller.QuController;
import com.zdww.agro.exam.modules.qu.dto.QuAnswerDTO;
import com.zdww.agro.exam.modules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.modules.qu.dto.ext.QuDetailDTO;
import com.zdww.agro.exam.modules.qu.dto.request.QuQueryReqDTO;
import com.zdww.agro.exam.modules.qu.entity.Qu;
import com.zdww.agro.exam.modules.qu.service.QuService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@RunWith(SpringRunner.class)
@WebMvcTest(QuController.class)
public class QuControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private QuService mockBaseService;

    @Test
    public void testSave() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).save(new QuDetailDTO());
    }

    @Test
    public void testEdit() throws Exception {
        // Setup
        when(mockBaseService.removeByIds(Arrays.asList("value"))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/delete")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).removeByIds(Arrays.asList("value"));
    }

    @Test
    public void testDetail() throws Exception {
        // Setup
        // Configure QuService.detail(...).
        final QuDetailDTO quDetailDTO = new QuDetailDTO();
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("id");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("content");
        quAnswerDTO.setAnalysis("analysis");
        quDetailDTO.setAnswerList(Arrays.asList(quAnswerDTO));
        quDetailDTO.setRepoIds(Arrays.asList("value"));
        when(mockBaseService.detail("id")).thenReturn(quDetailDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/detail")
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
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testPagingNew() throws Exception {
        // Setup
        when(mockBaseService.pagingNew(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/paging-new")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testList() throws Exception {
        // Setup
        // Configure QuService.list(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(qus);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/list")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testList_QuServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/qu/qu/list")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testExportFile() throws Exception {
        // Setup
        // Configure QuService.listForExport(...).
        final QuExportDTO quExportDTO = new QuExportDTO();
        quExportDTO.setIndex(0);
        quExportDTO.setQId("qId");
        quExportDTO.setNo("1");
        quExportDTO.setQuType("0");
        quExportDTO.setQContent("");
        quExportDTO.setQAnalysis("");
        quExportDTO.setQImage("");
        quExportDTO.setQVideo("");
        quExportDTO.setRepoList(Arrays.asList("value"));
        quExportDTO.setAIsRight("0");
        quExportDTO.setAContent("候选答案1");
        quExportDTO.setAAnalysis("2除以2=1，对的");
        quExportDTO.setAImage("答案图片，完整URL，只限一个");
        final List<QuExportDTO> quExportDTOS = Arrays.asList(quExportDTO);
        when(mockBaseService.listForExport(new QuQueryReqDTO())).thenReturn(quExportDTOS);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/qu/qu/export")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testExportFile_QuServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockBaseService.listForExport(new QuQueryReqDTO())).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/qu/qu/export")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testImportFile() throws Exception {
        // Setup
        when(mockBaseService.importExcel(Arrays.asList(new QuExportDTO()))).thenReturn(0);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(multipart("/exam/api/qu/qu/import")
                        .file(new MockMultipartFile("file", "originalFilename", MediaType.APPLICATION_JSON_VALUE,
                                "content".getBytes()))
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).importExcel(Arrays.asList(new QuExportDTO()));
    }

    @Test
    public void testImportFileTemplate() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/qu/qu/import/template")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testImportTemplate() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/qu/qu/import/template2")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testImportTemplate_ThrowsIOException() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/qu/qu/import/template2")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testImportData() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(multipart("/exam/api/qu/qu/import2")
                        .file(new MockMultipartFile("file", "originalFilename", MediaType.APPLICATION_JSON_VALUE,
                                "content".getBytes()))
                        .param("repoId", "repoId")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testImportData_ThrowsException() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(multipart("/exam/api/qu/qu/import2")
                        .file(new MockMultipartFile("file", "originalFilename", MediaType.APPLICATION_JSON_VALUE,
                                "content".getBytes()))
                        .param("repoId", "repoId")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
