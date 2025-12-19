package com.zdww.agro.exam;

import com.zdww.agro.exam.ability.upload.controller.UploadController;
import com.zdww.agro.exam.ability.upload.dto.UploadReqDTO;
import com.zdww.agro.exam.ability.upload.dto.UploadRespDTO;
import com.zdww.agro.exam.ability.upload.service.UploadService;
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

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;

@RunWith(SpringRunner.class)
@WebMvcTest(UploadController.class)
public class UploadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UploadService mockUploadService;

    @Test
    public void testUpload() throws Exception {
        // Setup
        //when(mockUploadService.upload(new UploadReqDTO())).thenReturn(new UploadRespDTO("url"));

        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(multipart("/common/api/file/upload")
                        .file(new MockMultipartFile("file", "originalFilename", MediaType.APPLICATION_JSON_VALUE,
                                "content".getBytes()))
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
    }

    @Test
    public void testDownload() throws Exception {
        // Setup
        // Run the test
        final MockHttpServletResponse response = mockMvc.perform(get("/**")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // Verify the results
        //assertEquals(HttpStatus.OK.value(), response.getStatus());
        //assertEquals("expectedResponse", response.getContentAsString());
        //verify(mockUploadService).download(any(HttpServletRequest.class), any(HttpServletResponse.class));
    }
}
