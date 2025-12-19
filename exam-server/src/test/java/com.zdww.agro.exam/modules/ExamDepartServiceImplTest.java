package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.modules.exam.service.impl.ExamDepartServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;

public class ExamDepartServiceImplTest {

    private ExamDepartServiceImpl examDepartServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        examDepartServiceImplUnderTest = new ExamDepartServiceImpl();
    }

    @Test
    public void testSaveAll() {
        // Setup
        // Run the test
        examDepartServiceImplUnderTest.saveAll("examId", Arrays.asList("value"));

        // Verify the results
    }

    @Test
    public void testListByExam() {
        //assertEquals(Arrays.asList("value"), examDepartServiceImplUnderTest.listByExam("examId"));
        //assertEquals(Collections.emptyList(), examDepartServiceImplUnderTest.listByExam("examId"));
    }
}
