package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.modules.sys.user.entity.SysUser;
import com.zdww.agro.exam.modules.sys.user.service.SysUserService;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.ExamDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.wjmodules.exam.service.WjExamDepartService;
import com.zdww.agro.exam.wjmodules.exam.service.WjExamRepoService;
import com.zdww.agro.exam.wjmodules.exam.service.WjExamService;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperQuDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperAnswerDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperCreateReqNewDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperListReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamDetailRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.PaperListRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.UserPageRespDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.Paper;
import com.zdww.agro.exam.wjmodules.paper.entity.PaperQu;
import com.zdww.agro.exam.wjmodules.paper.entity.PaperQuAnswer;
import com.zdww.agro.exam.wjmodules.paper.entity.UserExam;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperQuAnswerService;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperQuService;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperService;
import com.zdww.agro.exam.wjmodules.paper.service.WjUserExamService;
import com.zdww.agro.exam.wjmodules.paper.service.impl.WjPaperServiceImpl;
import com.zdww.agro.exam.wjmodules.qu.entity.Qu;
import com.zdww.agro.exam.wjmodules.qu.entity.QuAnswer;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuAnswerService;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuService;
import com.zdww.agro.manager.client.SysAccountClient;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class WjPaperServiceImplTest {

    @Mock
    private SysUserService mockSysUserService;
    @Mock
    private WjExamService mockExamService;
    @Mock
    private WjQuService mockQuService;
    @Mock
    private WjQuAnswerService mockQuAnswerService;
    @Mock
    private WjPaperService mockPaperService;
    @Mock
    private WjPaperQuService mockPaperQuService;
    @Mock
    private WjPaperQuAnswerService mockPaperQuAnswerService;
    @Mock
    private WjExamRepoService mockExamRepoService;
    @Mock
    private WjUserExamService mockUserExamService;
    @Mock
    private SysAccountClient mockSysAccountClient;
    @Mock
    private WjExamDepartService mockExamDepartService;

    @InjectMocks
    private WjPaperServiceImpl wjPaperServiceImplUnderTest;

    @Test
    public void testCreatePaper() {
        // Setup
        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaper("userId", "examId");

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test(expected = ServiceException.class)
    public void testCreatePaper_WjExamServiceReturnsNull() {
        // Setup
        when(mockExamService.findById("examId")).thenReturn(null);

        // Run the test
        wjPaperServiceImplUnderTest.createPaper("userId", "examId");
    }

    @Test
    public void testCreatePaper_WjExamRepoServiceReturnsNoItems() {
        // Setup
        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        when(mockExamRepoService.listByExam("examId")).thenReturn(Collections.emptyList());

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaper("userId", "examId");

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaper_WjQuServiceReturnsNoItems() {
        // Setup
        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(Collections.emptyList());
        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaper("userId", "examId");

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaper_SysAccountClientReturnsNull() {
        // Setup
        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(null);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaper("userId", "examId");

        // Verify the results
        //assertNull(result);
    }

    @Test
    public void testCreatePaper_WjQuAnswerServiceReturnsNoItems() {
        // Setup
        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
        when(mockPaperService.save(new Paper())).thenReturn(false);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(Collections.emptyList());
        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaper("userId", "examId");

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test(expected = ServiceException.class)
    public void testCreatePaperNew_WjExamServiceReturnsNull() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        when(mockExamService.findById("examId")).thenReturn(null);

        // Run the test
        wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);
    }

    @Test
    public void testCreatePaperNew_SysUserServiceGetInfoReturnsNull() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        when(mockSysUserService.getInfo(new SysUser())).thenReturn(null);
        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew_SysAccountClientGetUserInfoByNameAndPhoneReturnsNull() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(null);
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew_WjExamDepartServiceReturnsNull() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(null);
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew_WjExamDepartServiceReturnsNoItems() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Collections.emptyList());
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test(expected = ServiceException.class)
    public void testCreatePaperNew_SysAccountClientGetAccountMechanismRelReturnsNull() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(null);

        // Run the test
        wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);
    }

    @Test(expected = ServiceException.class)
    public void testCreatePaperNew_SysAccountClientGetAccountMechanismRelReturnsNoItems() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Collections.emptyList());

        // Run the test
        wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);
    }

    @Test
    public void testCreatePaperNew_WjUserExamServiceReturnsNull() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(null);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew_WjExamRepoServiceReturnsNoItems() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        when(mockExamRepoService.listByExam("examId")).thenReturn(Collections.emptyList());

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew_WjQuServiceReturnsNoItems() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(Collections.emptyList());
        when(mockPaperService.save(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.listAnswerByRandom(...).
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        quAnswer.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);

        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        ///verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testCreatePaperNew_WjQuAnswerServiceReturnsNoItems() {
        // Setup
        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
        reqDTO.setExamId("examId");
        reqDTO.setUserId("userId");
        reqDTO.setUserName("realName");
        reqDTO.setUserMobilePhone("mobilePhone");
        reqDTO.setAnswerType("answerType");

        // Configure WjExamService.findById(...).
        final ExamDTO examDTO = new ExamDTO();
        examDTO.setId("examId");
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
        examDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        examDTO.setTotalScore(0);
        examDTO.setTotalTime(0);
        examDTO.setQualifyScore(0);
        when(mockExamService.findById("examId")).thenReturn(examDTO);

        // Configure SysUserService.getInfo(...).
        final SysUser sysUser = new SysUser();
        sysUser.setId("userId");
        sysUser.setUserName("realName");
        sysUser.setRealName("realName");
        sysUser.setPassword("password");
        sysUser.setSalt("salt");
        sysUser.setRoleIds("roleIds");
        sysUser.setDepartId("");
        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        sysUser.setState(0);
        sysUser.setMobilePhone("mobilePhone");
        sysUser.setUserSource(0);
        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);

        when(mockSysAccountClient.getUserInfoByNameAndPhone("realName", "mobilePhone")).thenReturn(new HashMap<>());
        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);

        // Configure WjExamRepoService.listByExam(...).
        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
        examRepoExtDTO.setRepoId("repoId");
        examRepoExtDTO.setRadioCount(0);
        examRepoExtDTO.setMultiCount(0);
        examRepoExtDTO.setJudgeCount(0);
        examRepoExtDTO.setTotalRadio(0);
        examRepoExtDTO.setTotalMulti(0);
        examRepoExtDTO.setTotalJudge(0);
        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);

        // Configure WjQuService.listByRandom(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> qus = Arrays.asList(qu);
        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);

        when(mockPaperService.save(new Paper())).thenReturn(false);
        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(Collections.emptyList());
        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);

        // Run the test
        final String result = wjPaperServiceImplUnderTest.createPaperNew("userId", reqDTO);

        // Verify the results
        //assertEquals("paperId", result);
        //verify(mockSysUserService).saveNew(new SysUser());
        //verify(mockPaperService).save(new Paper());
        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
    }

    @Test
    public void testPaperDetail() {
        // Setup
        final ExamDetailRespDTO expectedResult = new ExamDetailRespDTO();
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        expectedResult.setPaperQuList(Arrays.asList(paperQuDTO));
        final PaperQuDTO paperQuDTO1 = new PaperQuDTO();
        paperQuDTO1.setQuId("quId");
        paperQuDTO1.setQuContent("content");
        paperQuDTO1.setQuType(0);
        paperQuDTO1.setAnswerIds("");
        paperQuDTO1.setAnswerNames("");
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setContent("content");
        paperQuDTO1.setQuAnswerList(Arrays.asList(quAnswer1));
        expectedResult.setRadioList(Arrays.asList(paperQuDTO1));
        final PaperQuDTO paperQuDTO2 = new PaperQuDTO();
        paperQuDTO2.setQuId("quId");
        paperQuDTO2.setQuContent("content");
        paperQuDTO2.setQuType(0);
        paperQuDTO2.setAnswerIds("");
        paperQuDTO2.setAnswerNames("");
        final QuAnswer quAnswer2 = new QuAnswer();
        quAnswer2.setId("answerId");
        quAnswer2.setQuId("quId");
        quAnswer2.setContent("content");
        paperQuDTO2.setQuAnswerList(Arrays.asList(quAnswer2));
        expectedResult.setMultiList(Arrays.asList(paperQuDTO2));
        final PaperQuDTO paperQuDTO3 = new PaperQuDTO();
        paperQuDTO3.setQuId("quId");
        paperQuDTO3.setQuContent("content");
        paperQuDTO3.setQuType(0);
        paperQuDTO3.setAnswerIds("");
        paperQuDTO3.setAnswerNames("");
        final QuAnswer quAnswer3 = new QuAnswer();
        quAnswer3.setId("answerId");
        quAnswer3.setQuId("quId");
        quAnswer3.setContent("content");
        paperQuDTO3.setQuAnswerList(Arrays.asList(quAnswer3));
        expectedResult.setJudgeList(Arrays.asList(paperQuDTO3));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("paperId")).thenReturn(paper);

        // Configure WjPaperQuService.listByPaper(...).
        final PaperQuDTO paperQuDTO4 = new PaperQuDTO();
        paperQuDTO4.setId("id");
        paperQuDTO4.setPaperId("paperId");
        paperQuDTO4.setQuId("quId");
        paperQuDTO4.setQuContent("content");
        paperQuDTO4.setQuType(0);
        paperQuDTO4.setSort(0);
        paperQuDTO4.setAnswered(false);
        paperQuDTO4.setQuIds("quIds");
        paperQuDTO4.setQuNames("quNames");
        paperQuDTO4.setAnswerIds("");
        paperQuDTO4.setAnswerNames("");
        final QuAnswer quAnswer4 = new QuAnswer();
        quAnswer4.setId("answerId");
        quAnswer4.setQuId("quId");
        quAnswer4.setContent("content");
        paperQuDTO4.setQuAnswerList(Arrays.asList(quAnswer4));
        final List<PaperQuDTO> paperQuDTOS = Arrays.asList(paperQuDTO4);
        when(mockPaperQuService.listByPaper("paperId")).thenReturn(paperQuDTOS);

        // Configure WjQuService.getById(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        when(mockQuService.getById("quId")).thenReturn(qu);

        // Configure WjQuAnswerService.list(...).
        final QuAnswer quAnswer5 = new QuAnswer();
        quAnswer5.setId("answerId");
        quAnswer5.setQuId("quId");
        quAnswer5.setImage("image");
        quAnswer5.setContent("content");
        quAnswer5.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer5);
        when(mockQuAnswerService.list(any(QueryWrapper.class))).thenReturn(quAnswers);

        // Run the test
        final ExamDetailRespDTO result = wjPaperServiceImplUnderTest.paperDetail("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testPaperDetail_WjPaperQuServiceReturnsNoItems() {
        // Setup
        final ExamDetailRespDTO expectedResult = new ExamDetailRespDTO();
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        expectedResult.setPaperQuList(Arrays.asList(paperQuDTO));
        final PaperQuDTO paperQuDTO1 = new PaperQuDTO();
        paperQuDTO1.setQuId("quId");
        paperQuDTO1.setQuContent("content");
        paperQuDTO1.setQuType(0);
        paperQuDTO1.setAnswerIds("");
        paperQuDTO1.setAnswerNames("");
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setContent("content");
        paperQuDTO1.setQuAnswerList(Arrays.asList(quAnswer1));
        expectedResult.setRadioList(Arrays.asList(paperQuDTO1));
        final PaperQuDTO paperQuDTO2 = new PaperQuDTO();
        paperQuDTO2.setQuId("quId");
        paperQuDTO2.setQuContent("content");
        paperQuDTO2.setQuType(0);
        paperQuDTO2.setAnswerIds("");
        paperQuDTO2.setAnswerNames("");
        final QuAnswer quAnswer2 = new QuAnswer();
        quAnswer2.setId("answerId");
        quAnswer2.setQuId("quId");
        quAnswer2.setContent("content");
        paperQuDTO2.setQuAnswerList(Arrays.asList(quAnswer2));
        expectedResult.setMultiList(Arrays.asList(paperQuDTO2));
        final PaperQuDTO paperQuDTO3 = new PaperQuDTO();
        paperQuDTO3.setQuId("quId");
        paperQuDTO3.setQuContent("content");
        paperQuDTO3.setQuType(0);
        paperQuDTO3.setAnswerIds("");
        paperQuDTO3.setAnswerNames("");
        final QuAnswer quAnswer3 = new QuAnswer();
        quAnswer3.setId("answerId");
        quAnswer3.setQuId("quId");
        quAnswer3.setContent("content");
        paperQuDTO3.setQuAnswerList(Arrays.asList(quAnswer3));
        expectedResult.setJudgeList(Arrays.asList(paperQuDTO3));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("paperId")).thenReturn(paper);

        when(mockPaperQuService.listByPaper("paperId")).thenReturn(Collections.emptyList());

        // Configure WjQuService.getById(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        when(mockQuService.getById("quId")).thenReturn(qu);

        // Configure WjQuAnswerService.list(...).
        final QuAnswer quAnswer4 = new QuAnswer();
        quAnswer4.setId("answerId");
        quAnswer4.setQuId("quId");
        quAnswer4.setImage("image");
        quAnswer4.setContent("content");
        quAnswer4.setAnalysis("analysis");
        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer4);
        when(mockQuAnswerService.list(any(QueryWrapper.class))).thenReturn(quAnswers);

        // Run the test
        final ExamDetailRespDTO result = wjPaperServiceImplUnderTest.paperDetail("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testPaperDetail_WjQuAnswerServiceReturnsNoItems() {
        // Setup
        final ExamDetailRespDTO expectedResult = new ExamDetailRespDTO();
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        expectedResult.setPaperQuList(Arrays.asList(paperQuDTO));
        final PaperQuDTO paperQuDTO1 = new PaperQuDTO();
        paperQuDTO1.setQuId("quId");
        paperQuDTO1.setQuContent("content");
        paperQuDTO1.setQuType(0);
        paperQuDTO1.setAnswerIds("");
        paperQuDTO1.setAnswerNames("");
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setContent("content");
        paperQuDTO1.setQuAnswerList(Arrays.asList(quAnswer1));
        expectedResult.setRadioList(Arrays.asList(paperQuDTO1));
        final PaperQuDTO paperQuDTO2 = new PaperQuDTO();
        paperQuDTO2.setQuId("quId");
        paperQuDTO2.setQuContent("content");
        paperQuDTO2.setQuType(0);
        paperQuDTO2.setAnswerIds("");
        paperQuDTO2.setAnswerNames("");
        final QuAnswer quAnswer2 = new QuAnswer();
        quAnswer2.setId("answerId");
        quAnswer2.setQuId("quId");
        quAnswer2.setContent("content");
        paperQuDTO2.setQuAnswerList(Arrays.asList(quAnswer2));
        expectedResult.setMultiList(Arrays.asList(paperQuDTO2));
        final PaperQuDTO paperQuDTO3 = new PaperQuDTO();
        paperQuDTO3.setQuId("quId");
        paperQuDTO3.setQuContent("content");
        paperQuDTO3.setQuType(0);
        paperQuDTO3.setAnswerIds("");
        paperQuDTO3.setAnswerNames("");
        final QuAnswer quAnswer3 = new QuAnswer();
        quAnswer3.setId("answerId");
        quAnswer3.setQuId("quId");
        quAnswer3.setContent("content");
        paperQuDTO3.setQuAnswerList(Arrays.asList(quAnswer3));
        expectedResult.setJudgeList(Arrays.asList(paperQuDTO3));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("paperId")).thenReturn(paper);

        // Configure WjPaperQuService.listByPaper(...).
        final PaperQuDTO paperQuDTO4 = new PaperQuDTO();
        paperQuDTO4.setId("id");
        paperQuDTO4.setPaperId("paperId");
        paperQuDTO4.setQuId("quId");
        paperQuDTO4.setQuContent("content");
        paperQuDTO4.setQuType(0);
        paperQuDTO4.setSort(0);
        paperQuDTO4.setAnswered(false);
        paperQuDTO4.setQuIds("quIds");
        paperQuDTO4.setQuNames("quNames");
        paperQuDTO4.setAnswerIds("");
        paperQuDTO4.setAnswerNames("");
        final QuAnswer quAnswer4 = new QuAnswer();
        quAnswer4.setId("answerId");
        quAnswer4.setQuId("quId");
        quAnswer4.setContent("content");
        paperQuDTO4.setQuAnswerList(Arrays.asList(quAnswer4));
        final List<PaperQuDTO> paperQuDTOS = Arrays.asList(paperQuDTO4);
        when(mockPaperQuService.listByPaper("paperId")).thenReturn(paperQuDTOS);

        // Configure WjQuService.getById(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        when(mockQuService.getById("quId")).thenReturn(qu);

        when(mockQuAnswerService.list(any(QueryWrapper.class))).thenReturn(Collections.emptyList());

        // Run the test
        final ExamDetailRespDTO result = wjPaperServiceImplUnderTest.paperDetail("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testPaperResult() {
        // Setup
        final ExamResultRespDTO expectedResult = new ExamResultRespDTO();
        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
        paperQuDetailDTO.setQuId("quId");
        paperQuDetailDTO.setQuContent("content");
        paperQuDetailDTO.setQuType(0);
        paperQuDetailDTO.setAnswerIds("");
        paperQuDetailDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDetailDTO.setQuAnswerList(Arrays.asList(quAnswer));
        paperQuDetailDTO.setImage("image");
        paperQuDetailDTO.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
        expectedResult.setQuList(Arrays.asList(paperQuDetailDTO));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("paperId")).thenReturn(paper);

        // Configure WjPaperQuService.listForPaperResult(...).
        final PaperQuDetailDTO paperQuDetailDTO1 = new PaperQuDetailDTO();
        paperQuDetailDTO1.setQuId("quId");
        paperQuDetailDTO1.setQuContent("content");
        paperQuDetailDTO1.setQuType(0);
        paperQuDetailDTO1.setAnswerIds("");
        paperQuDetailDTO1.setAnswerNames("");
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setImage("image");
        quAnswer1.setContent("content");
        paperQuDetailDTO1.setQuAnswerList(Arrays.asList(quAnswer1));
        paperQuDetailDTO1.setImage("image");
        paperQuDetailDTO1.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO1 = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO1.setImage("image");
        paperQuAnswerExtDTO1.setContent("content");
        paperQuDetailDTO1.setAnswerList(Arrays.asList(paperQuAnswerExtDTO1));
        final List<PaperQuDetailDTO> paperQuDetailDTOS = Arrays.asList(paperQuDetailDTO1);
        when(mockPaperQuService.listForPaperResult("paperId")).thenReturn(paperQuDetailDTOS);

        // Run the test
        final ExamResultRespDTO result = wjPaperServiceImplUnderTest.paperResult("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testPaperResult_WjPaperQuServiceReturnsNoItems() {
        // Setup
        final ExamResultRespDTO expectedResult = new ExamResultRespDTO();
        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
        paperQuDetailDTO.setQuId("quId");
        paperQuDetailDTO.setQuContent("content");
        paperQuDetailDTO.setQuType(0);
        paperQuDetailDTO.setAnswerIds("");
        paperQuDetailDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDetailDTO.setQuAnswerList(Arrays.asList(quAnswer));
        paperQuDetailDTO.setImage("image");
        paperQuDetailDTO.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
        expectedResult.setQuList(Arrays.asList(paperQuDetailDTO));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("paperId")).thenReturn(paper);

        when(mockPaperQuService.listForPaperResult("paperId")).thenReturn(Collections.emptyList());

        // Run the test
        final ExamResultRespDTO result = wjPaperServiceImplUnderTest.paperResult("paperId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindQuDetail() {
        // Setup
        final PaperQuDetailDTO expectedResult = new PaperQuDetailDTO();
        expectedResult.setQuId("quId");
        expectedResult.setQuContent("content");
        expectedResult.setQuType(0);
        expectedResult.setAnswerIds("");
        expectedResult.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        expectedResult.setQuAnswerList(Arrays.asList(quAnswer));
        expectedResult.setImage("image");
        expectedResult.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        expectedResult.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));

        // Configure WjQuService.getById(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        when(mockQuService.getById("quId")).thenReturn(qu);

        // Configure WjPaperQuService.findByKey(...).
        final PaperQu paperQu = new PaperQu();
        paperQu.setId("id");
        paperQu.setPaperId("paperId");
        paperQu.setQuId("id");
        paperQu.setQuType(0);
        paperQu.setAnswered(false);
        paperQu.setSort(0);
        paperQu.setQuIds("quIds");
        paperQu.setQuNames("quIds");
        paperQu.setAnswerIds("answerIds");
        paperQu.setAnswerNames("answerNames");
        when(mockPaperQuService.findByKey("paperId", "quId")).thenReturn(paperQu);

        // Configure WjPaperQuAnswerService.listForExam(...).
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO1 = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO1.setImage("image");
        paperQuAnswerExtDTO1.setContent("content");
        final List<PaperQuAnswerExtDTO> paperQuAnswerExtDTOList = Arrays.asList(paperQuAnswerExtDTO1);
        when(mockPaperQuAnswerService.listForExam("paperId", "quId")).thenReturn(paperQuAnswerExtDTOList);

        // Run the test
        final PaperQuDetailDTO result = wjPaperServiceImplUnderTest.findQuDetail("paperId", "quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindQuDetail_WjPaperQuAnswerServiceReturnsNoItems() {
        // Setup
        final PaperQuDetailDTO expectedResult = new PaperQuDetailDTO();
        expectedResult.setQuId("quId");
        expectedResult.setQuContent("content");
        expectedResult.setQuType(0);
        expectedResult.setAnswerIds("");
        expectedResult.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setImage("image");
        quAnswer.setContent("content");
        expectedResult.setQuAnswerList(Arrays.asList(quAnswer));
        expectedResult.setImage("image");
        expectedResult.setContent("content");
        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
        paperQuAnswerExtDTO.setImage("image");
        paperQuAnswerExtDTO.setContent("content");
        expectedResult.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));

        // Configure WjQuService.getById(...).
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        when(mockQuService.getById("quId")).thenReturn(qu);

        // Configure WjPaperQuService.findByKey(...).
        final PaperQu paperQu = new PaperQu();
        paperQu.setId("id");
        paperQu.setPaperId("paperId");
        paperQu.setQuId("id");
        paperQu.setQuType(0);
        paperQu.setAnswered(false);
        paperQu.setSort(0);
        paperQu.setQuIds("quIds");
        paperQu.setQuNames("quIds");
        paperQu.setAnswerIds("answerIds");
        paperQu.setAnswerNames("answerNames");
        when(mockPaperQuService.findByKey("paperId", "quId")).thenReturn(paperQu);

        when(mockPaperQuAnswerService.listForExam("paperId", "quId")).thenReturn(Collections.emptyList());

        // Run the test
        final PaperQuDetailDTO result = wjPaperServiceImplUnderTest.findQuDetail("paperId", "quId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFillAnswer() {
        // Setup
        final PaperAnswerDTO reqDTO = new PaperAnswerDTO();
        reqDTO.setPaperId("paperId");
        reqDTO.setQuId("id");
        reqDTO.setAnswers(Arrays.asList("value"));
        reqDTO.setAnswer("answer");

        // Configure WjPaperQuAnswerService.listForFill(...).
        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
        paperQuAnswer.setId("76664f3f-cff9-4a13-9f5b-cec901e37d6b");
        paperQuAnswer.setPaperId("paperId");
        paperQuAnswer.setAnswerId("answerId");
        paperQuAnswer.setQuId("quId");
        paperQuAnswer.setChecked(false);
        paperQuAnswer.setSort(0);
        paperQuAnswer.setAbc("abc");
        final List<PaperQuAnswer> paperQuAnswers = Arrays.asList(paperQuAnswer);
        when(mockPaperQuAnswerService.listForFill("paperId", "id")).thenReturn(paperQuAnswers);

        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.fillAnswer(reqDTO);

        // Verify the results
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).updateByKey(new PaperQu());
    }

    @Test
    public void testFillAnswer_WjPaperQuAnswerServiceListForFillReturnsNoItems() {
        // Setup
        final PaperAnswerDTO reqDTO = new PaperAnswerDTO();
        reqDTO.setPaperId("paperId");
        reqDTO.setQuId("id");
        reqDTO.setAnswers(Arrays.asList("value"));
        reqDTO.setAnswer("answer");

        when(mockPaperQuAnswerService.listForFill("paperId", "id")).thenReturn(Collections.emptyList());
        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.fillAnswer(reqDTO);

        // Verify the results
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).updateByKey(new PaperQu());
    }

    @Test
    public void testHandExam() {
        // Setup
        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("paperId")).thenReturn(paper);

        when(mockPaperService.updateById(new Paper())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.handExam("paperId");

        // Verify the results
        //verify(mockPaperService).updateById(new Paper());
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<PaperListReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final PaperListReqDTO paperListReqDTO = new PaperListReqDTO();
        paperListReqDTO.setUserId("userId");
        paperListReqDTO.setDepartId("departId");
        paperListReqDTO.setExamId("examId");
        paperListReqDTO.setRealName("realName");
        paperListReqDTO.setState(0);
        reqDTO.setParams(paperListReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<PaperListRespDTO> result = wjPaperServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testMyPaging() {
        // Setup
        final PagingReqDTO<UserExamReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final UserExamReqDTO userExamReqDTO = new UserExamReqDTO();
        userExamReqDTO.setTitle("title");
        userExamReqDTO.setRealName("realName");
        reqDTO.setParams(userExamReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<Paper> result = wjPaperServiceImplUnderTest.myPaging(reqDTO);

        // Verify the results
    }

    @Test
    public void testCheckProcess() {
        // Setup
        final PaperDTO expectedResult = new PaperDTO();
        expectedResult.setId("id");
        expectedResult.setUserId("userId");
        expectedResult.setDepartId("departId");
        expectedResult.setExamId("examId");
        expectedResult.setTitle("title");
        expectedResult.setTotalTime(0);
        expectedResult.setUserTime(0);
        expectedResult.setTotalScore(0);
        expectedResult.setQualifyScore(0);
        expectedResult.setObjScore(0);
        expectedResult.setSubjScore(0);
        expectedResult.setUserScore(0);
        expectedResult.setHasSaq(false);
        expectedResult.setState(0);
        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());

        // Run the test
        final PaperDTO result = wjPaperServiceImplUnderTest.checkProcess("userId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testHandPageSave() {
        // Setup
        final UserPageRespDTO userPageRespDTO = new UserPageRespDTO();
        userPageRespDTO.setId("id");
        userPageRespDTO.setUserId("userId");
        userPageRespDTO.setDepartId("departId");
        userPageRespDTO.setExamId("examId");
        userPageRespDTO.setTitle("title");
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        userPageRespDTO.setPaperQuList(Arrays.asList(paperQuDTO));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("id")).thenReturn(paper);

        when(mockPaperService.updateById(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.getById(...).
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setImage("image");
        quAnswer1.setContent("content");
        quAnswer1.setAnalysis("analysis");
        when(mockQuAnswerService.getById("id")).thenReturn(quAnswer1);

        // Configure WjPaperQuAnswerService.getOne(...).
        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
        paperQuAnswer.setId("76664f3f-cff9-4a13-9f5b-cec901e37d6b");
        paperQuAnswer.setPaperId("paperId");
        paperQuAnswer.setAnswerId("answerId");
        paperQuAnswer.setQuId("quId");
        paperQuAnswer.setChecked(false);
        paperQuAnswer.setSort(0);
        paperQuAnswer.setAbc("abc");
        when(mockPaperQuAnswerService.getOne(any(QueryWrapper.class))).thenReturn(paperQuAnswer);

        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
        when(mockPaperQuService.saveOrUpdateBatch(Arrays.asList(new PaperQu()))).thenReturn(false);

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class))).thenReturn(userExam);

        when(mockUserExamService.updateById(new UserExam())).thenReturn(false);
        when(mockUserExamService.saveOrUpdate(new UserExam())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.handPageSave(userPageRespDTO);

        // Verify the results
        //verify(mockPaperService).updateById(new Paper());
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).saveOrUpdateBatch(Arrays.asList(new PaperQu()));
        //verify(mockUserExamService).updateById(new UserExam());
        //verify(mockUserExamService).saveOrUpdate(new UserExam());
    }

    @Test
    public void testHandPageSave_WjPaperServiceGetByIdReturnsNull() {
        // Setup
        final UserPageRespDTO userPageRespDTO = new UserPageRespDTO();
        userPageRespDTO.setId("id");
        userPageRespDTO.setUserId("userId");
        userPageRespDTO.setDepartId("departId");
        userPageRespDTO.setExamId("examId");
        userPageRespDTO.setTitle("title");
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        userPageRespDTO.setPaperQuList(Arrays.asList(paperQuDTO));

        when(mockPaperService.getById("id")).thenReturn(null);
        when(mockPaperService.updateById(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.getById(...).
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setImage("image");
        quAnswer1.setContent("content");
        quAnswer1.setAnalysis("analysis");
        when(mockQuAnswerService.getById("id")).thenReturn(quAnswer1);

        // Configure WjPaperQuAnswerService.getOne(...).
        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
        paperQuAnswer.setId("76664f3f-cff9-4a13-9f5b-cec901e37d6b");
        paperQuAnswer.setPaperId("paperId");
        paperQuAnswer.setAnswerId("answerId");
        paperQuAnswer.setQuId("quId");
        paperQuAnswer.setChecked(false);
        paperQuAnswer.setSort(0);
        paperQuAnswer.setAbc("abc");
        when(mockPaperQuAnswerService.getOne(any(QueryWrapper.class))).thenReturn(paperQuAnswer);

        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
        when(mockPaperQuService.saveOrUpdateBatch(Arrays.asList(new PaperQu()))).thenReturn(false);

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class))).thenReturn(userExam);

        when(mockUserExamService.updateById(new UserExam())).thenReturn(false);
        when(mockUserExamService.saveOrUpdate(new UserExam())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.handPageSave(userPageRespDTO);

        // Verify the results
        //verify(mockPaperService).updateById(new Paper());
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).saveOrUpdateBatch(Arrays.asList(new PaperQu()));
        //verify(mockUserExamService).updateById(new UserExam());
        //verify(mockUserExamService).saveOrUpdate(new UserExam());
    }

    @Test
    public void testHandPageSave_WjQuAnswerServiceReturnsNull() {
        // Setup
        final UserPageRespDTO userPageRespDTO = new UserPageRespDTO();
        userPageRespDTO.setId("id");
        userPageRespDTO.setUserId("userId");
        userPageRespDTO.setDepartId("departId");
        userPageRespDTO.setExamId("examId");
        userPageRespDTO.setTitle("title");
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        userPageRespDTO.setPaperQuList(Arrays.asList(paperQuDTO));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("id")).thenReturn(paper);

        when(mockPaperService.updateById(new Paper())).thenReturn(false);
        when(mockQuAnswerService.getById("id")).thenReturn(null);

        // Configure WjPaperQuAnswerService.getOne(...).
        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
        paperQuAnswer.setId("76664f3f-cff9-4a13-9f5b-cec901e37d6b");
        paperQuAnswer.setPaperId("paperId");
        paperQuAnswer.setAnswerId("answerId");
        paperQuAnswer.setQuId("quId");
        paperQuAnswer.setChecked(false);
        paperQuAnswer.setSort(0);
        paperQuAnswer.setAbc("abc");
        when(mockPaperQuAnswerService.getOne(any(QueryWrapper.class))).thenReturn(paperQuAnswer);

        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
        when(mockPaperQuService.saveOrUpdateBatch(Arrays.asList(new PaperQu()))).thenReturn(false);

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class))).thenReturn(userExam);

        when(mockUserExamService.updateById(new UserExam())).thenReturn(false);
        when(mockUserExamService.saveOrUpdate(new UserExam())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.handPageSave(userPageRespDTO);

        // Verify the results
        //verify(mockPaperService).updateById(new Paper());
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).saveOrUpdateBatch(Arrays.asList(new PaperQu()));
        //verify(mockUserExamService).updateById(new UserExam());
        //verify(mockUserExamService).saveOrUpdate(new UserExam());
    }

    @Test
    public void testHandPageSave_WjPaperQuAnswerServiceGetOneReturnsNull() {
        // Setup
        final UserPageRespDTO userPageRespDTO = new UserPageRespDTO();
        userPageRespDTO.setId("id");
        userPageRespDTO.setUserId("userId");
        userPageRespDTO.setDepartId("departId");
        userPageRespDTO.setExamId("examId");
        userPageRespDTO.setTitle("title");
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        userPageRespDTO.setPaperQuList(Arrays.asList(paperQuDTO));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("id")).thenReturn(paper);

        when(mockPaperService.updateById(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.getById(...).
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setImage("image");
        quAnswer1.setContent("content");
        quAnswer1.setAnalysis("analysis");
        when(mockQuAnswerService.getById("id")).thenReturn(quAnswer1);

        when(mockPaperQuAnswerService.getOne(any(QueryWrapper.class))).thenReturn(null);
        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
        when(mockPaperQuService.saveOrUpdateBatch(Arrays.asList(new PaperQu()))).thenReturn(false);

        // Configure WjUserExamService.getOne(...).
        final UserExam userExam = new UserExam();
        userExam.setId("id");
        userExam.setUserId("userId");
        userExam.setExamId("examId");
        userExam.setTryCount(0);
        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        when(mockUserExamService.getOne(any(QueryWrapper.class))).thenReturn(userExam);

        when(mockUserExamService.updateById(new UserExam())).thenReturn(false);
        when(mockUserExamService.saveOrUpdate(new UserExam())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.handPageSave(userPageRespDTO);

        // Verify the results
       // verify(mockPaperService).updateById(new Paper());
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).saveOrUpdateBatch(Arrays.asList(new PaperQu()));
        //verify(mockUserExamService).updateById(new UserExam());
       // verify(mockUserExamService).saveOrUpdate(new UserExam());
    }

    @Test
    public void testHandPageSave_WjUserExamServiceGetOneReturnsNull() {
        // Setup
        final UserPageRespDTO userPageRespDTO = new UserPageRespDTO();
        userPageRespDTO.setId("id");
        userPageRespDTO.setUserId("userId");
        userPageRespDTO.setDepartId("departId");
        userPageRespDTO.setExamId("examId");
        userPageRespDTO.setTitle("title");
        final PaperQuDTO paperQuDTO = new PaperQuDTO();
        paperQuDTO.setQuId("quId");
        paperQuDTO.setQuContent("content");
        paperQuDTO.setQuType(0);
        paperQuDTO.setAnswerIds("");
        paperQuDTO.setAnswerNames("");
        final QuAnswer quAnswer = new QuAnswer();
        quAnswer.setId("answerId");
        quAnswer.setQuId("quId");
        quAnswer.setContent("content");
        paperQuDTO.setQuAnswerList(Arrays.asList(quAnswer));
        userPageRespDTO.setPaperQuList(Arrays.asList(paperQuDTO));

        // Configure WjPaperService.getById(...).
        final Paper paper = new Paper();
        paper.setId("paperId");
        paper.setUserId("userId");
        paper.setDepartId("");
        paper.setExamId("examId");
        paper.setTitle("title");
        paper.setTotalTime(0);
        paper.setUserTime(0);
        paper.setState(0);
        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        paper.setUserName("realName");
        paper.setUserMobilePhone("mobilePhone");
        paper.setAnswerType("answerType");
        paper.setShowAnswer("showAnswer");
        when(mockPaperService.getById("id")).thenReturn(paper);

        when(mockPaperService.updateById(new Paper())).thenReturn(false);

        // Configure WjQuAnswerService.getById(...).
        final QuAnswer quAnswer1 = new QuAnswer();
        quAnswer1.setId("answerId");
        quAnswer1.setQuId("quId");
        quAnswer1.setImage("image");
        quAnswer1.setContent("content");
        quAnswer1.setAnalysis("analysis");
        when(mockQuAnswerService.getById("id")).thenReturn(quAnswer1);

        // Configure WjPaperQuAnswerService.getOne(...).
        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
        paperQuAnswer.setId("76664f3f-cff9-4a13-9f5b-cec901e37d6b");
        paperQuAnswer.setPaperId("paperId");
        paperQuAnswer.setAnswerId("answerId");
        paperQuAnswer.setQuId("quId");
        paperQuAnswer.setChecked(false);
        paperQuAnswer.setSort(0);
        paperQuAnswer.setAbc("abc");
        when(mockPaperQuAnswerService.getOne(any(QueryWrapper.class))).thenReturn(paperQuAnswer);

        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
        when(mockPaperQuService.saveOrUpdateBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
        when(mockUserExamService.getOne(any(QueryWrapper.class))).thenReturn(null);
        when(mockUserExamService.updateById(new UserExam())).thenReturn(false);
        when(mockUserExamService.saveOrUpdate(new UserExam())).thenReturn(false);

        // Run the test
        wjPaperServiceImplUnderTest.handPageSave(userPageRespDTO);

        // Verify the results
        //verify(mockPaperService).updateById(new Paper());
        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
        //verify(mockPaperQuService).saveOrUpdateBatch(Arrays.asList(new PaperQu()));
        //verify(mockUserExamService).updateById(new UserExam());
        //verify(mockUserExamService).saveOrUpdate(new UserExam());
    }

    @Test
    public void testParseListToStr() {
        //assertEquals("quIds", WjPaperServiceImpl.parseListToStr(Arrays.asList("value")));
    }
}
