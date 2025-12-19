package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.sys.depart.controller.SysDepartController;
import com.zdww.agro.exam.modules.sys.depart.dto.SysDepartDTO;
import com.zdww.agro.exam.modules.sys.depart.dto.response.SysDepartTreeDTO;
import com.zdww.agro.exam.modules.sys.depart.entity.SysDepart;
import com.zdww.agro.exam.modules.sys.depart.service.SysDepartService;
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
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(SysDepartController.class)
public class SysDepartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SysDepartService mockBaseService;

    @Test
    public void testSave() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).save(new SysDepartDTO());
    }

    @Test
    public void testEdit() throws Exception {
        // Setup
        when(mockBaseService.removeByIds(Arrays.asList("value"))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/delete")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).removeByIds(Arrays.asList("value"));
    }

    @Test
    public void testFind() throws Exception {
        // Setup
        // Configure SysDepartService.getById(...).
        final SysDepart sysDepart = new SysDepart();
        sysDepart.setId("id");
        sysDepart.setDeptType(0);
        sysDepart.setParentId("parentId");
        sysDepart.setDeptName("deptName");
        sysDepart.setDeptCode("deptCode");
        sysDepart.setSort(0);
        when(mockBaseService.getById("id")).thenReturn(sysDepart);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/detail")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
       // assertEquals(HttpStatus.OK.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        when(mockBaseService.paging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testList() throws Exception {
        // Setup
        // Configure SysDepartService.list(...).
        final SysDepart sysDepart = new SysDepart();
        sysDepart.setId("id");
        sysDepart.setDeptType(0);
        sysDepart.setParentId("parentId");
        sysDepart.setDeptName("deptName");
        sysDepart.setDeptCode("deptCode");
        sysDepart.setSort(0);
        final List<SysDepart> departList = Arrays.asList(sysDepart);
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(departList);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/list")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testList_SysDepartServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/list")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTree() throws Exception {
        // Setup
        // Configure SysDepartService.findDepartmentTree(...).
        final SysDepartTreeDTO sysDepartTreeDTO = new SysDepartTreeDTO();
        sysDepartTreeDTO.setChildren(Arrays.asList(new SysDepartTreeDTO()));
        final List<SysDepartTreeDTO> sysDepartTreeDTOS = Arrays.asList(sysDepartTreeDTO);
        when(mockBaseService.findDepartmentTree("appCode")).thenReturn(sysDepartTreeDTOS);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/sys/depart/tree")
                        .param("appCode", "appCode")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testTree_SysDepartServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockBaseService.findDepartmentTree("appCode")).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/exam/api/sys/depart/tree")
                        .param("appCode", "appCode")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testSort() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/depart/sort")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).sort("id", 0);
    }
}
