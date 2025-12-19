package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.modules.sys.config.dto.SysConfigDTO;
import com.zdww.agro.exam.modules.sys.config.service.impl.SysConfigServiceImpl;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SysConfigServiceImplTest {

    private SysConfigServiceImpl sysConfigServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        sysConfigServiceImplUnderTest = new SysConfigServiceImpl();
    }

    @Test
    public void testFind() {
        // Setup
        final SysConfigDTO expectedResult = new SysConfigDTO();
        expectedResult.setId("id");
        expectedResult.setSiteName("siteName");
        expectedResult.setFrontLogo("frontLogo");
        expectedResult.setBackLogo("backLogo");
        expectedResult.setCopyRight("copyRight");

        // Run the test
        final SysConfigDTO result = sysConfigServiceImplUnderTest.find();

        // Verify the results
        //assertEquals(expectedResult, result);
    }
}
