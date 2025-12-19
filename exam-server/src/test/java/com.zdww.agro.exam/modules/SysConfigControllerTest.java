package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.modules.sys.config.controller.SysConfigController;
import com.zdww.agro.exam.modules.sys.config.dto.SysConfigDTO;
import com.zdww.agro.exam.modules.sys.config.entity.SysConfig;
import com.zdww.agro.exam.modules.sys.config.service.SysConfigService;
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

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@RunWith(SpringRunner.class)
@WebMvcTest(SysConfigController.class)
public class SysConfigControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SysConfigService mockBaseService;

    @Test
    public void testSave() throws Exception {
        // Setup
        when(mockBaseService.saveOrUpdate(new SysConfig())).thenReturn(false);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/config/save")
                        .content("content").contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockBaseService).saveOrUpdate(new SysConfig());
    }

    @Test
    public void testFind() throws Exception {
        // Setup
        // Configure SysConfigService.find(...).
        final SysConfigDTO sysConfigDTO = new SysConfigDTO();
        sysConfigDTO.setId("id");
        sysConfigDTO.setSiteName("siteName");
        sysConfigDTO.setFrontLogo("frontLogo");
        sysConfigDTO.setBackLogo("backLogo");
        sysConfigDTO.setCopyRight("copyRight");
        when(mockBaseService.find()).thenReturn(sysConfigDTO);

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(post("/exam/api/sys/config/detail")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }
}
