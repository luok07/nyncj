package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.QuAnswerDTO;
import com.zdww.agro.exam.wjmodules.qu.entity.QuAnswer;
import com.zdww.agro.exam.wjmodules.qu.service.impl.WjQuAnswerServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class WjQuAnswerServiceImplTest {

    private WjQuAnswerServiceImpl wjQuAnswerServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjQuAnswerServiceImplUnderTest = new WjQuAnswerServiceImpl();
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<QuAnswerDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("id");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("content");
        quAnswerDTO.setAnalysis("analysis");
        reqDTO.setParams(quAnswerDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<QuAnswerDTO> result = wjQuAnswerServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testListAnswerByRandom() {
        // Setup
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("id");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> expectedResult = Arrays.asList(quAnswer);

        // Run the test
        final List<QuAnswer> result = wjQuAnswerServiceImplUnderTest.listAnswerByRandom("quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testListByQu() {
        // Setup
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("id");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("content");
        quAnswerDTO.setAnalysis("analysis");
        final List<QuAnswerDTO> expectedResult = Arrays.asList(quAnswerDTO);

        // Run the test
        final List<QuAnswerDTO> result = wjQuAnswerServiceImplUnderTest.listByQu("quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindExistsList() {
        //assertEquals(Arrays.asList("value"), wjQuAnswerServiceImplUnderTest.findExistsList("quId"));
        //assertEquals(Collections.emptyList(), wjQuAnswerServiceImplUnderTest.findExistsList("quId"));
    }

    @Test
    public void testSaveAll() {
        // Setup
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("id");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("content");
        quAnswerDTO.setAnalysis("analysis");
        final List<QuAnswerDTO> list = Arrays.asList(quAnswerDTO);

        // Run the test
        wjQuAnswerServiceImplUnderTest.saveAll("quId", list);

        // Verify the results
    }
}
