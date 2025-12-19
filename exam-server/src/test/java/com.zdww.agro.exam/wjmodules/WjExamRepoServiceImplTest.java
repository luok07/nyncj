package com.zdww.agro.exam.wjmodules;

import com.zdww.agro.exam.wjmodules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.wjmodules.exam.service.impl.WjExamRepoServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class WjExamRepoServiceImplTest {

    private WjExamRepoServiceImpl wjExamRepoServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjExamRepoServiceImplUnderTest = new WjExamRepoServiceImpl();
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
        wjExamRepoServiceImplUnderTest.saveAll("examId", list);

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
        final List<ExamRepoExtDTO> result = wjExamRepoServiceImplUnderTest.listByExam("examId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testClear() {
        // Setup
        // Run the test
        wjExamRepoServiceImplUnderTest.clear("examId");

        // Verify the results
    }
}
