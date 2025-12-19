package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.exam.dto.ExamDTO;
import com.zdww.agro.exam.modules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.modules.exam.dto.request.ExamSaveReqDTO;
import com.zdww.agro.exam.modules.exam.dto.response.ExamOnlineRespDTO;
import com.zdww.agro.exam.modules.exam.dto.response.ExamReviewRespDTO;
import com.zdww.agro.exam.modules.exam.service.ExamDepartService;
import com.zdww.agro.exam.modules.exam.service.ExamRepoService;
import com.zdww.agro.exam.modules.exam.service.impl.ExamServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class ExamServiceImplTest {

    @Mock
    private ExamRepoService mockExamRepoService;
    @Mock
    private ExamDepartService mockExamDepartService;

    @InjectMocks
    private ExamServiceImpl examServiceImplUnderTest;

    @Test
    public void testSave() {
        // Setup
        final ExamSaveReqDTO reqDTO = new ExamSaveReqDTO();
        reqDTO.setId("id");
        reqDTO.setOpenType(0);
        reqDTO.setJoinType(0);
        reqDTO.setTotalScore(0);
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setRadioScore(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setMultiScore(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setJudgeScore(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        reqDTO.setRepoList(Arrays.asList(examRepoExtDTO));
        reqDTO.setDepartIds(Arrays.asList("value"));

        when(mockExamDepartService.remove(any(QueryWrapper.class))).thenReturn(false);

        // Run the test
        examServiceImplUnderTest.save(reqDTO);

        // Verify the results
        //verify(mockExamRepoService).saveAll("id", Arrays.asList(new ExamRepoExtDTO()));
        //verify(mockExamDepartService).saveAll("id", Arrays.asList("value"));
        //verify(mockExamDepartService).remove(any(QueryWrapper.class));
    }

    @Test
    public void testFindDetail() {
        // Setup
        final ExamSaveReqDTO expectedResult = new ExamSaveReqDTO();
        expectedResult.setId("id");
        expectedResult.setOpenType(0);
        expectedResult.setJoinType(0);
        expectedResult.setTotalScore(0);
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setRadioScore(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setMultiScore(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setJudgeScore(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        expectedResult.setRepoList(Arrays.asList(examRepoExtDTO));
        expectedResult.setDepartIds(Arrays.asList("value"));

        when(mockExamDepartService.listByExam("id")).thenReturn(Arrays.asList("value"));

        // Configure ExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO1 = new ExamRepoExtDTO();
        examRepoExtDTO1.setRadioCount(0);
        examRepoExtDTO1.setRadioScore(0);
        examRepoExtDTO1.setMultiCount(0);
        examRepoExtDTO1.setMultiScore(0);
        examRepoExtDTO1.setJudgeCount(0);
        examRepoExtDTO1.setJudgeScore(0);
        examRepoExtDTO1.setTotalRadio(0);
        examRepoExtDTO1.setTotalMulti(0);
        examRepoExtDTO1.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO1);
        when(mockExamRepoService.listByExam("id")).thenReturn(examRepoExtDTOS);

        // Run the test
        final ExamSaveReqDTO result = examServiceImplUnderTest.findDetail("id");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindDetail_ExamDepartServiceReturnsNoItems() {
        // Setup
        final ExamSaveReqDTO expectedResult = new ExamSaveReqDTO();
        expectedResult.setId("id");
        expectedResult.setOpenType(0);
        expectedResult.setJoinType(0);
        expectedResult.setTotalScore(0);
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setRadioScore(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setMultiScore(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setJudgeScore(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        expectedResult.setRepoList(Arrays.asList(examRepoExtDTO));
        expectedResult.setDepartIds(Arrays.asList("value"));

        when(mockExamDepartService.listByExam("id")).thenReturn(Collections.emptyList());

        // Configure ExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO1 = new ExamRepoExtDTO();
        examRepoExtDTO1.setRadioCount(0);
        examRepoExtDTO1.setRadioScore(0);
        examRepoExtDTO1.setMultiCount(0);
        examRepoExtDTO1.setMultiScore(0);
        examRepoExtDTO1.setJudgeCount(0);
        examRepoExtDTO1.setJudgeScore(0);
        examRepoExtDTO1.setTotalRadio(0);
        examRepoExtDTO1.setTotalMulti(0);
        examRepoExtDTO1.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO1);
        when(mockExamRepoService.listByExam("id")).thenReturn(examRepoExtDTOS);

        // Run the test
        final ExamSaveReqDTO result = examServiceImplUnderTest.findDetail("id");

        // Verify the results
        ///assertEquals(expectedResult, result);
    }

    @Test
    public void testFindDetail_ExamRepoServiceReturnsNoItems() {
        // Setup
        final ExamSaveReqDTO expectedResult = new ExamSaveReqDTO();
        expectedResult.setId("id");
        expectedResult.setOpenType(0);
        expectedResult.setJoinType(0);
        expectedResult.setTotalScore(0);
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setRadioScore(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setMultiScore(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setJudgeScore(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        expectedResult.setRepoList(Arrays.asList(examRepoExtDTO));
        expectedResult.setDepartIds(Arrays.asList("value"));

        when(mockExamDepartService.listByExam("id")).thenReturn(Arrays.asList("value"));
        when(mockExamRepoService.listByExam("id")).thenReturn(Collections.emptyList());

        // Run the test
        final ExamSaveReqDTO result = examServiceImplUnderTest.findDetail("id");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindById() {
        // Setup
        final ExamDTO expectedResult = new ExamDTO();
        expectedResult.setId("id");
        expectedResult.setTitle("title");
        expectedResult.setContent("content");
        expectedResult.setOpenType(0);
        expectedResult.setJoinType(0);
        expectedResult.setLevel(0);
        expectedResult.setState(0);
        expectedResult.setTimeLimit(false);
        expectedResult.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setTotalScore(0);
        expectedResult.setTotalTime(0);
        expectedResult.setQualifyScore(0);

        // Run the test
        final ExamDTO result = examServiceImplUnderTest.findById("id");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testPaging() {
        // Setup
        final PagingReqDTO<ExamDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("id");
        examDTO.setTitle("title");
        examDTO.setContent("content");
        examDTO.setOpenType(0);
        examDTO.setJoinType(0);
        examDTO.setLevel(0);
        examDTO.setState(0);
        examDTO.setTimeLimit(false);
        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        reqDTO.setParams(examDTO);

        // Run the test
        final IPage<ExamDTO> result = examServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testOnlinePaging() {
        // Setup
        final PagingReqDTO<ExamDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("id");
        examDTO.setTitle("title");
        examDTO.setContent("content");
        examDTO.setOpenType(0);
        examDTO.setJoinType(0);
        examDTO.setLevel(0);
        examDTO.setState(0);
        examDTO.setTimeLimit(false);
        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        reqDTO.setParams(examDTO);

        // Run the test
        final IPage<ExamOnlineRespDTO> result = examServiceImplUnderTest.onlinePaging(reqDTO);

        // Verify the results
    }

    @Test
    public void testReviewPaging() {
        // Setup
        final PagingReqDTO<ExamDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("id");
        examDTO.setTitle("title");
        examDTO.setContent("content");
        examDTO.setOpenType(0);
        examDTO.setJoinType(0);
        examDTO.setLevel(0);
        examDTO.setState(0);
        examDTO.setTimeLimit(false);
        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        reqDTO.setParams(examDTO);

        // Run the test
        final IPage<ExamReviewRespDTO> result = examServiceImplUnderTest.reviewPaging(reqDTO);

        // Verify the results
    }
}
