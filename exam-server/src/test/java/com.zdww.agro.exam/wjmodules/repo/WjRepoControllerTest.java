package com.zdww.agro.exam.wjmodules.repo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.request.QuRepoBatchReqDTO;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuRepoService;
import com.zdww.agro.exam.wjmodules.repo.controller.WjRepoController;
import com.zdww.agro.exam.wjmodules.repo.dto.RepoDTO;
import com.zdww.agro.exam.wjmodules.repo.entity.Repo;
import com.zdww.agro.exam.wjmodules.repo.service.WjRepoService;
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

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(WjRepoController.class)
public class WjRepoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WjRepoService mockBaseService;
    @MockBean
    private WjQuRepoService mockQuRepoService;

    @Test
    public void testSave() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).save(new RepoDTO());
    }

    @Test
    public void testEdit() throws Exception {
        // Setup
        when(mockBaseService.removeByIds(Arrays.asList("value"))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/delete")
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
        // Configure WjRepoService.getById(...).
        final Repo repo = new Repo();
        repo.setId("id");
        repo.setCode("code");
        repo.setTitle("title");
        repo.setRadioCount(0);
        repo.setMultiCount(0);
        repo.setJudgeCount(0);
        repo.setBlankCount(0);
        repo.setSaqCount(0);
        repo.setRemark("remark");
        repo.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        repo.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockBaseService.getById("id")).thenReturn(repo);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/detail")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testPaging1() throws Exception {
        // Setup
        when(mockBaseService.paging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testPaging2() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/batch-action")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockQuRepoService).batchAction(new QuRepoBatchReqDTO());
    }

    @Test
    public void testList() throws Exception {
        // Setup
        // Configure WjRepoService.list(...).
        final Repo repo = new Repo();
        repo.setId("id");
        repo.setCode("code");
        repo.setTitle("title");
        repo.setRadioCount(0);
        repo.setMultiCount(0);
        repo.setJudgeCount(0);
        repo.setRemark("remark");
        repo.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        repo.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        final List<Repo> repos = Arrays.asList(repo);
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(repos);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/list")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testList_WjRepoServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/wj/api/repo/list")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
