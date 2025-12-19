package com.zdww.agro.exam.modules;

import com.github.tobato.fastdfs.domain.fdfs.MetaData;
import com.github.tobato.fastdfs.domain.fdfs.StorePath;
import com.github.tobato.fastdfs.service.FastFileStorageClient;
import com.zdww.agro.exam.ability.upload.config.UploadConfig;
import com.zdww.agro.exam.ability.upload.dto.UploadReqDTO;
import com.zdww.agro.exam.ability.upload.dto.UploadRespDTO;
import com.zdww.agro.exam.ability.upload.service.impl.UploadServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class UploadServiceImplTest {

    @Mock
    private UploadConfig mockConf;
    @Mock
    private FastFileStorageClient mockFastFileStorageClient;

    @InjectMocks
    private UploadServiceImpl uploadServiceImplUnderTest;

    @Test
    public void testUpload() {
        // Setup
        final UploadReqDTO reqDTO = new UploadReqDTO();
        reqDTO.setFile(null);

        final UploadRespDTO expectedResult = new UploadRespDTO("url");
        when(mockFastFileStorageClient.uploadFile(any(InputStream.class), eq(0L), eq("fileExtName"),
                eq(new HashSet<>(Arrays.asList(new MetaData("name", "value"))))))
                .thenReturn(new StorePath("group", "path"));
        when(mockConf.getDomain()).thenReturn("result");

        // Run the test
        //final UploadRespDTO result = uploadServiceImplUnderTest.upload(reqDTO);

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testDownload() {
        // Setup
        final HttpServletRequest request = new MockHttpServletRequest();
        final HttpServletResponse response = new MockHttpServletResponse();

        // Run the test
        uploadServiceImplUnderTest.download(request, response);

        // Verify the results
    }
}
