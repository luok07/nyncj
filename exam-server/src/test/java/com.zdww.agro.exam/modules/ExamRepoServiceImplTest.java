package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.modules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.modules.exam.service.impl.ExamRepoServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ExamRepoServiceImplTest {

    private ExamRepoServiceImpl examRepoServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        examRepoServiceImplUnderTest = new ExamRepoServiceImpl();
    }

    @Test
    public void testSaveAll() {
        // Setup
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> list = Arrays.asList(examRepoExtDTO);

        // Run the test
        examRepoServiceImplUnderTest.saveAll("examId", list);

        // Verify the results
    }

    @Test
    public void testListByExam() {
        // Setup
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> expectedResult = Arrays.asList(examRepoExtDTO);

        // Run the test
        final List<ExamRepoExtDTO> result = examRepoServiceImplUnderTest.listByExam("examId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testClear() {
        // Setup
        // Run the test
        examRepoServiceImplUnderTest.clear("examId");

        // Verify the results
    }
}
