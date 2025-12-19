package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.modules.sys.system.mapper.SysDictMapper;
import com.zdww.agro.exam.modules.sys.system.service.impl.SysDictServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class SysDictServiceImplTest {

    @Mock
    private SysDictMapper mockSysDictMapper;

    @InjectMocks
    private SysDictServiceImpl sysDictServiceImplUnderTest;

    @Test
    public void testFindDict() {
        // Setup
        when(mockSysDictMapper.findDict("table", "text", "key", "value")).thenReturn("result");

        // Run the test
        final String result = sysDictServiceImplUnderTest.findDict("table", "text", "key", "value");

        // Verify the results
        //assertEquals("result", result);
    }
}
