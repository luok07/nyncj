package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.ability.upload.utils.FileUtils;
import org.junit.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.junit.Assert.assertEquals;

public class FileUtilsTest {

    @Test
    public void testWriteRange() throws Exception {
        // Setup
        final HttpServletRequest request = new MockHttpServletRequest();
        final HttpServletResponse response = new MockHttpServletResponse();

        // Run the test
        FileUtils.writeRange(request, response, "filePath");

        // Verify the results
    }

    @Test(expected = IOException.class)
    public void testWriteRange_ThrowsIOException() throws Exception {
        // Setup
        final HttpServletRequest request = new MockHttpServletRequest();
        final HttpServletResponse response = new MockHttpServletResponse();

        // Run the test
        FileUtils.writeRange(request, response, "filePath");
    }

    @Test
    public void testRenameFile() {
        assertEquals("fileName", FileUtils.renameFile("fileName"));
    }

    @Test
    public void testProcessPath1() {
        // Setup
        final MultipartFile file = null;

        // Run the test
        final String result = FileUtils.processPath(file);

        // Verify the results
        //assertEquals("result", result);
    }

    @Test
    public void testProcessPath2() {
        assertEquals("result", FileUtils.processPath("fileName"));
    }

    @Test
    public void testCheckDir() {
        // Setup
        // Run the test
        FileUtils.checkDir("fileName");

        // Verify the results
    }
}
