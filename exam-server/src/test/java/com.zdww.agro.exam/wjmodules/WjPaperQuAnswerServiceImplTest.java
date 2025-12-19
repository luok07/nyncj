package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperQuAnswerDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.PaperQuAnswer;
import com.zdww.agro.exam.wjmodules.paper.service.impl.WjPaperQuAnswerServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class WjPaperQuAnswerServiceImplTest {

    private WjPaperQuAnswerServiceImpl wjPaperQuAnswerServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjPaperQuAnswerServiceImplUnderTest = new WjPaperQuAnswerServiceImpl();
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<PaperQuAnswerDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final PaperQuAnswerDTO paperQuAnswerDTO = new PaperQuAnswerDTO();
        paperQuAnswerDTO.setId("id");
        paperQuAnswerDTO.setPaperId("paperId");
        paperQuAnswerDTO.setAnswerId("answerId");
        paperQuAnswerDTO.setQuId("quId");
        paperQuAnswerDTO.setIsRight(false);
        paperQuAnswerDTO.setChecked(false);
        paperQuAnswerDTO.setSort(0);
        paperQuAnswerDTO.setAbc("abc");
        reqDTO.setParams(paperQuAnswerDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<PaperQuAnswerDTO> result = wjPaperQuAnswerServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testListForExam() {
        // Setup
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        final List<PaperQuAnswerExtDTO> expectedResult = Arrays.asList(paperQuAnswerExtDTO);

        // Run the test
        final List<PaperQuAnswerExtDTO> result = wjPaperQuAnswerServiceImplUnderTest.listForExam("paperId", "quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testListForFill() {
        // Setup
        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
        paperQuAnswer.setId("id");
        paperQuAnswer.setPaperId("paperId");
        paperQuAnswer.setAnswerId("answerId");
        paperQuAnswer.setQuId("quId");
        paperQuAnswer.setChecked(false);
        paperQuAnswer.setSort(0);
        paperQuAnswer.setAbc("abc");
        final List<PaperQuAnswer> expectedResult = Arrays.asList(paperQuAnswer);

        // Run the test
        final List<PaperQuAnswer> result = wjPaperQuAnswerServiceImplUnderTest.listForFill("paperId", "quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }
}
