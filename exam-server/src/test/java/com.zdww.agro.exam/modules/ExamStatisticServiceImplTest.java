package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.UserExamDetailDTO;
import com.zdww.agro.exam.modules.statistic.service.impl.ExamStatisticServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ExamStatisticServiceImplTest {

    private ExamStatisticServiceImpl examStatisticServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        examStatisticServiceImplUnderTest = new ExamStatisticServiceImpl();
    }

    @Test
    public void testExamStatisticPaging() {
        // Setup
        final PagingReqDTO<ExamStatisticDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final ExamStatisticDTO examStatisticDTO = new ExamStatisticDTO();
        examStatisticDTO.setTitle("title");
        examStatisticDTO.setExamPersonTime(0);
        examStatisticDTO.setExamPersonNum(0);
        examStatisticDTO.setPassPersonNum(0);
        examStatisticDTO.setPassRate(0.0);
        reqDTO.setParams(examStatisticDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<ExamStatisticDTO> result = examStatisticServiceImplUnderTest.examStatisticPaging(reqDTO);

        // Verify the results
    }

    @Test
    public void testFindAll() {
        // Setup
        final UserExamDetailDTO userExamDetailDTO = new UserExamDetailDTO();
        userExamDetailDTO.setUserName("userName");
        userExamDetailDTO.setTitle("title");
        userExamDetailDTO.setTryCount("tryCount");
        userExamDetailDTO.setMaxScore("maxScore");
        userExamDetailDTO.setPassed("passed");
        userExamDetailDTO.setUpdateTime("updateTime");
        final List<UserExamDetailDTO> expectedResult = Arrays.asList(userExamDetailDTO);

        // Run the test
        final List<UserExamDetailDTO> result = examStatisticServiceImplUnderTest.findAll();

        // Verify the results
        //assertEquals(expectedResult, result);
    }
}
