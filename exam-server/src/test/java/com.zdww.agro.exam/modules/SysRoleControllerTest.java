package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.sys.user.controller.SysRoleController;
import com.zdww.agro.exam.modules.sys.user.entity.SysRole;
import com.zdww.agro.exam.modules.sys.user.service.SysRoleService;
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
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(SysRoleController.class)
public class SysRoleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SysRoleService mockBaseService;

    @Test
    public void testPaging() throws Exception {
        // Setup
        when(mockBaseService.paging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/role/paging")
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
        // Configure SysRoleService.list(...).
        final SysRole sysRole = new SysRole();
        sysRole.setId("id");
        sysRole.setRoleName("roleName");
        final List<SysRole> sysRoles = Arrays.asList(sysRole);
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(sysRoles);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/role/list")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testList_SysRoleServiceReturnsNoItems() throws Exception {
        // Setup
        when(mockBaseService.list(any(QueryWrapper.class))).thenReturn(Collections.emptyList());

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/role/list")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
