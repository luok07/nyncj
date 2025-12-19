package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperQuDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.PaperQu;
import com.zdww.agro.exam.wjmodules.paper.service.impl.WjPaperQuServiceImpl;
import com.zdww.agro.exam.wjmodules.qu.entity.QuAnswer;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class WjPaperQuServiceImplTest {

    private WjPaperQuServiceImpl wjPaperQuServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjPaperQuServiceImplUnderTest = new WjPaperQuServiceImpl();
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
        paperQuDTO.setQuContent("quContent");
        paperQuDTO.setQuType(0);
        paperQuDTO.setSort(0);
        paperQuDTO.setAnswered(false);
        paperQuDTO.setQuIds("quIds");
        paperQuDTO.setQuNames("quNames");
        paperQuDTO.setAnswerIds("answerIds");
        paperQuDTO.setAnswerNames("answerNames");
        final QuAnswer quAnswer = new QuAnswer();
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        reqDTO.setParams(paperQuDTO);

        // Run the test
        final IPage<PaperQuDTO> result = wjPaperQuServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testListByPaper() {
        // Setup
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setId("id");
        paperQuDTO.setPaperId("paperId");
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("quContent");
        paperQuDTO.setQuType(0);
        paperQuDTO.setSort(0);
        paperQuDTO.setAnswered(false);
        paperQuDTO.setQuIds("quIds");
        paperQuDTO.setQuNames("quNames");
        paperQuDTO.setAnswerIds("answerIds");
        paperQuDTO.setAnswerNames("answerNames");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("id");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        final List<PaperQuDTO> expectedResult = Arrays.asList(paperQuDTO);

        // Run the test
        final List<PaperQuDTO> result = wjPaperQuServiceImplUnderTest.listByPaper("paperId");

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
        expectedResult.setSort(0);
        expectedResult.setQuIds("quIds");
        expectedResult.setQuNames("quNames");
        expectedResult.setAnswerIds("answerIds");
        expectedResult.setAnswerNames("answerNames");

        // Run the test
        final PaperQu result = wjPaperQuServiceImplUnderTest.findByKey("paperId", "quId");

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
        qu.setSort(0);
        qu.setQuIds("quIds");
        qu.setQuNames("quNames");
        qu.setAnswerIds("answerIds");
        qu.setAnswerNames("answerNames");

        // Run the test
        wjPaperQuServiceImplUnderTest.updateByKey(qu);

        // Verify the results
    }

    @Test
    public void testSumObjective() {
        // Setup
        // Run the test
        final int result = wjPaperQuServiceImplUnderTest.sumObjective("paperId");

        // Verify the results
        //assertEquals(0, result);
    }

    @Test
    public void testSumSubjective() {
        // Setup
        // Run the test
        final int result = wjPaperQuServiceImplUnderTest.sumSubjective("paperId");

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
        final List<PaperQuDetailDTO> result = wjPaperQuServiceImplUnderTest.listForPaperResult("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }
}
