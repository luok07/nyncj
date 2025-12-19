package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.paper.dto.PaperQuDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.modules.paper.entity.PaperQu;
import com.zdww.agro.exam.modules.paper.service.impl.PaperQuServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class PaperQuServiceImplTest {

    private PaperQuServiceImpl paperQuServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        paperQuServiceImplUnderTest = new PaperQuServiceImpl();
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<PaperQuDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setId("id");
        paperQuDTO.setPaperId("paperId");
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswered(false);
        paperQuDTO.setAnswer("answer");
        paperQuDTO.setSort(0);
        paperQuDTO.setScore(0);
        paperQuDTO.setActualScore(0);
        paperQuDTO.setIsRight(false);
        reqDTO.setParams(paperQuDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");

        // Run the test
        final IPage<PaperQuDTO> result = paperQuServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testListByPaper() {
        // Setup
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setId("id");
        paperQuDTO.setPaperId("paperId");
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswered(false);
        paperQuDTO.setAnswer("answer");
        paperQuDTO.setSort(0);
        paperQuDTO.setScore(0);
        paperQuDTO.setActualScore(0);
        paperQuDTO.setIsRight(false);
        final List<PaperQuDTO> expectedResult = Arrays.asList(paperQuDTO);

        // Run the test
        final List<PaperQuDTO> result = paperQuServiceImplUnderTest.listByPaper("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindByKey() {
        // Setup
        final PaperQu expectedResult = new PaperQu();
        expectedResult.setId("id");
        expectedResult.setPaperId("paperId");
        expectedResult.setQuId("quId");
        expectedResult.setQuType(0);
        expectedResult.setAnswered(false);
        expectedResult.setAnswer("answer");
        expectedResult.setSort(0);
        expectedResult.setScore(0);
        expectedResult.setActualScore(0);
        expectedResult.setIsRight(false);

        // Run the test
        final PaperQu result = paperQuServiceImplUnderTest.findByKey("paperId", "quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testUpdateByKey() {
        // Setup
        final PaperQu qu = new PaperQu();
        qu.setId("id");
        qu.setPaperId("paperId");
        qu.setQuId("quId");
        qu.setQuType(0);
        qu.setAnswered(false);
        qu.setAnswer("answer");
        qu.setSort(0);
        qu.setScore(0);
        qu.setActualScore(0);
        qu.setIsRight(false);

        // Run the test
        paperQuServiceImplUnderTest.updateByKey(qu);

        // Verify the results
    }

    @Test
    public void testSumObjective() {
        // Setup
        // Run the test
        final int result = paperQuServiceImplUnderTest.sumObjective("paperId");

        // Verify the results
        //assertEquals(0, result);
    }

    @Test
    public void testSumSubjective() {
        // Setup
        // Run the test
        final int result = paperQuServiceImplUnderTest.sumSubjective("paperId");

        // Verify the results
        //assertEquals(0, result);
    }

    @Test
    public void testListForPaperResult() {
        // Setup
        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
        paperQuDetailDTO.setImage("image");
        paperQuDetailDTO.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
        final List<PaperQuDetailDTO> expectedResult = Arrays.asList(paperQuDetailDTO);

        // Run the test
        final List<PaperQuDetailDTO> result = paperQuServiceImplUnderTest.listForPaperResult("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }
}
