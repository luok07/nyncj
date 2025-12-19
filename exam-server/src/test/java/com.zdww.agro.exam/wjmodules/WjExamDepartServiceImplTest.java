package com.zdww.agro.exam.wjmodules;

import com.zdww.agro.exam.wjmodules.exam.service.impl.WjExamDepartServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;

public class WjExamDepartServiceImplTest {

    private WjExamDepartServiceImpl wjExamDepartServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjExamDepartServiceImplUnderTest = new WjExamDepartServiceImpl();
    }

    @Test
    public void testSaveAll() {
        // Setup
        // Run the test
        wjExamDepartServiceImplUnderTest.saveAll("examId", Arrays.asList("value"));

        // Verify the results
    }

    @Test
    public void testListByExam() {
        //assertEquals(Arrays.asList("value"), wjExamDepartServiceImplUnderTest.listByExam("examId"));
        //assertEquals(Collections.emptyList(), wjExamDepartServiceImplUnderTest.listByExam("examId"));
    }
}
