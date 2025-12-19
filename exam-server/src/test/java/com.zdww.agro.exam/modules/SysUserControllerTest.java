package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.sys.user.controller.SysUserController;
import com.zdww.agro.exam.modules.sys.user.dto.SysUserDTO;
import com.zdww.agro.exam.modules.sys.user.dto.request.SysUserSaveReqDTO;
import com.zdww.agro.exam.modules.sys.user.dto.response.SysUserLoginDTO;
import com.zdww.agro.exam.modules.sys.user.entity.SysUser;
import com.zdww.agro.exam.modules.sys.user.service.SysUserService;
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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(SysUserController.class)
public class SysUserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SysUserService mockBaseService;

    @Test
    public void testLogin() throws Exception {
        // Setup
        // Configure SysUserService.login(...).
        final SysUserLoginDTO sysUserLoginDTO = new SysUserLoginDTO();
        sysUserLoginDTO.setId("id");
        sysUserLoginDTO.setUserName("userName");
        sysUserLoginDTO.setRealName("realName");
        sysUserLoginDTO.setRoleIds("roleIds");
        sysUserLoginDTO.setDepartId("departId");
        sysUserLoginDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setState(0);
        sysUserLoginDTO.setRoles(Arrays.asList("value"));
        sysUserLoginDTO.setToken("token");
        when(mockBaseService.login("username", "password")).thenReturn(sysUserLoginDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/login")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testLogout() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/logout")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).logout("token");
    }

    @Test
    public void testInfo() throws Exception {
        // Setup
        // Configure SysUserService.token(...).
        final SysUserLoginDTO sysUserLoginDTO = new SysUserLoginDTO();
        sysUserLoginDTO.setId("id");
        sysUserLoginDTO.setUserName("userName");
        sysUserLoginDTO.setRealName("realName");
        sysUserLoginDTO.setRoleIds("roleIds");
        sysUserLoginDTO.setDepartId("departId");
        sysUserLoginDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setState(0);
        sysUserLoginDTO.setRoles(Arrays.asList("value"));
        sysUserLoginDTO.setToken("token");
        when(mockBaseService.token("token")).thenReturn(sysUserLoginDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/info")
                        .param("token", "token")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testUpdate() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/update")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
       // assertEquals(HttpStatus.OK.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).update(new SysUserDTO());
    }

    @Test
    public void testSave() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).save(new SysUserSaveReqDTO());
    }

    @Test
    public void testEdit() throws Exception {
        // Setup
        when(mockBaseService.removeByIds(Arrays.asList("value"))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/delete")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).removeByIds(Arrays.asList("value"));
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        when(mockBaseService.paging(new PagingReqDTO<>())).thenReturn(null);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/paging")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testState() throws Exception {
        // Setup
        when(mockBaseService.update(eq(new SysUser()), any(QueryWrapper.class))).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/state")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).update(eq(new SysUser()), any(QueryWrapper.class));
    }

    @Test
    public void testReg() throws Exception {
        // Setup
        // Configure SysUserService.reg(...).
        final SysUserLoginDTO sysUserLoginDTO = new SysUserLoginDTO();
        sysUserLoginDTO.setId("id");
        sysUserLoginDTO.setUserName("userName");
        sysUserLoginDTO.setRealName("realName");
        sysUserLoginDTO.setRoleIds("roleIds");
        sysUserLoginDTO.setDepartId("departId");
        sysUserLoginDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setState(0);
        sysUserLoginDTO.setRoles(Arrays.asList("value"));
        sysUserLoginDTO.setToken("token");
        when(mockBaseService.reg(new SysUserDTO())).thenReturn(sysUserLoginDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/reg")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testQuick() throws Exception {
        // Setup
        // Configure SysUserService.quickReg(...).
        final SysUserLoginDTO sysUserLoginDTO = new SysUserLoginDTO();
        sysUserLoginDTO.setId("id");
        sysUserLoginDTO.setUserName("userName");
        sysUserLoginDTO.setRealName("realName");
        sysUserLoginDTO.setRoleIds("roleIds");
        sysUserLoginDTO.setDepartId("departId");
        sysUserLoginDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUserLoginDTO.setState(0);
        sysUserLoginDTO.setRoles(Arrays.asList("value"));
        sysUserLoginDTO.setToken("token");
        when(mockBaseService.quickReg(new SysUserDTO())).thenReturn(sysUserLoginDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/user/quick-reg")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
       // assertEquals("expectedResponse", response.getContentAsString());
    }
}
