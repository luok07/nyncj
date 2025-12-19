//package com.zdww.agro.exam.modules;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
//import com.zdww.agro.exam.core.exception.ServiceException;
//import com.zdww.agro.exam.modules.exam.dto.ExamDTO;
//import com.zdww.agro.exam.modules.exam.dto.ext.ExamRepoExtDTO;
//import com.zdww.agro.exam.modules.exam.service.ExamDepartService;
//import com.zdww.agro.exam.modules.exam.service.ExamRepoService;
//import com.zdww.agro.exam.modules.exam.service.ExamService;
//import com.zdww.agro.exam.modules.paper.dto.PaperDTO;
//import com.zdww.agro.exam.modules.paper.dto.PaperQuDTO;
//import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuAnswerExtDTO;
//import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuDetailDTO;
//import com.zdww.agro.exam.modules.paper.dto.request.PaperAnswerDTO;
//import com.zdww.agro.exam.modules.paper.dto.request.PaperCreateReqNewDTO;
//import com.zdww.agro.exam.modules.paper.dto.request.PaperListReqDTO;
//import com.zdww.agro.exam.modules.paper.dto.response.ExamDetailRespDTO;
//import com.zdww.agro.exam.modules.paper.dto.response.ExamResultRespDTO;
//import com.zdww.agro.exam.modules.paper.dto.response.PaperListRespDTO;
//import com.zdww.agro.exam.modules.paper.entity.Paper;
//import com.zdww.agro.exam.modules.paper.entity.PaperQu;
//import com.zdww.agro.exam.modules.paper.entity.PaperQuAnswer;
//import com.zdww.agro.exam.modules.paper.service.PaperQuAnswerService;
//import com.zdww.agro.exam.modules.paper.service.PaperQuService;
//import com.zdww.agro.exam.modules.paper.service.PaperService;
//import com.zdww.agro.exam.modules.paper.service.impl.PaperServiceImpl;
//import com.zdww.agro.exam.modules.qu.entity.Qu;
//import com.zdww.agro.exam.modules.qu.entity.QuAnswer;
//import com.zdww.agro.exam.modules.qu.service.QuAnswerService;
//import com.zdww.agro.exam.modules.qu.service.QuService;
//import com.zdww.agro.exam.modules.sys.user.entity.SysUser;
//import com.zdww.agro.exam.modules.sys.user.service.SysUserService;
//import com.zdww.agro.exam.modules.user.book.service.UserBookService;
//import com.zdww.agro.exam.modules.user.exam.entity.UserExam;
//import com.zdww.agro.exam.modules.user.exam.service.UserExamService;
//import com.zdww.agro.manager.client.SysAccountClient;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.MockitoJUnitRunner;
//
//import java.util.*;
//
//import static org.junit.Assert.assertEquals;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@RunWith(MockitoJUnitRunner.class)
//public class PaperServiceImplTest {
//
//    @Mock
//    private SysAccountClient mockSysAccountClient;
//    @Mock
//    private SysUserService mockSysUserService;
//    @Mock
//    private ExamService mockExamService;
//    @Mock
//    private QuService mockQuService;
//    @Mock
//    private QuAnswerService mockQuAnswerService;
//    @Mock
//    private PaperService mockPaperService;
//    @Mock
//    private PaperQuService mockPaperQuService;
//    @Mock
//    private PaperQuAnswerService mockPaperQuAnswerService;
//    @Mock
//    private UserBookService mockUserBookService;
//    @Mock
//    private ExamRepoService mockExamRepoService;
//    @Mock
//    private UserExamService mockUserExamService;
//    @Mock
//    private ExamDepartService mockExamDepartService;
//
//    @InjectMocks
//    private PaperServiceImpl paperServiceImplUnderTest;
//
//    @Test
//    public void testCreatePaper() {
//        // Setup
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        //when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        //final String result = paperServiceImplUnderTest.createPaper("userId", "examId");
//
//        // Verify the results
//        //assertEquals("result", result);
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test(expected = ServiceException.class)
//    public void testCreatePaper_ExamServiceReturnsNull() {
//        // Setup
//        when(mockExamService.findById("examId")).thenReturn(null);
//
//        // Run the test
//        paperServiceImplUnderTest.createPaper("userId", "examId");
//    }
//
//    @Test
//    public void testCreatePaper_ExamRepoServiceReturnsNoItems() {
//        // Setup
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        when(mockExamRepoService.listByExam("examId")).thenReturn(Collections.emptyList());
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaper("userId", "examId");
//
//        // Verify the results
//        //assertEquals("result", result);
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaper_QuServiceReturnsNoItems() {
//        // Setup
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(Collections.emptyList());
//        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaper("userId", "examId");
//
//        // Verify the results
//        //assertEquals("result", result);
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaper_SysAccountClientReturnsNull() {
//        // Setup
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(null);
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaper("userId", "examId");
//
//        // Verify the results
//        //assertEquals("result", result);
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaper_QuAnswerServiceReturnsNoItems() {
//        // Setup
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockSysAccountClient.getSysAccount("userId")).thenReturn(new HashMap<>());
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(Collections.emptyList());
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaper("userId", "examId");
//
//        // Verify the results
//        //assertEquals("result", result);
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test(expected = ServiceException.class)
//    public void testCreatePaperNew_ExamServiceReturnsNull() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        when(mockExamService.findById("examId")).thenReturn(null);
//
//        // Run the test
//        paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//    }
//
//    @Test
//    public void testCreatePaperNew_SysUserServiceGetInfoReturnsNull() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(null);
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew_SysAccountClientGetUserInfoByNameAndPhoneReturnsNull() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone")).thenReturn(null);
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew_ExamDepartServiceReturnsNull() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(null);
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew_ExamDepartServiceReturnsNoItems() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Collections.emptyList());
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test(expected = ServiceException.class)
//    public void testCreatePaperNew_SysAccountClientGetAccountMechanismRelReturnsNull() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(null);
//
//        // Run the test
//        paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//    }
//
//    @Test(expected = ServiceException.class)
//    public void testCreatePaperNew_SysAccountClientGetAccountMechanismRelReturnsNoItems() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Collections.emptyList());
//
//        // Run the test
//        paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//    }
//
//    @Test
//    public void testCreatePaperNew_UserExamServiceReturnsNull() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(null);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew_ExamRepoServiceReturnsNoItems() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        when(mockExamRepoService.listByExam("examId")).thenReturn(Collections.emptyList());
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew_QuServiceReturnsNoItems() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(Collections.emptyList());
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//
//        // Configure QuAnswerService.listAnswerByRandom(...).
//        final QuAnswer quAnswer = new QuAnswer();
//        quAnswer.setId("answerId");
//        quAnswer.setQuId("quId");
//        quAnswer.setIsRight(false);
//        quAnswer.setImage("image");
//        quAnswer.setContent("content");
//        quAnswer.setAnalysis("analysis");
//        final List<QuAnswer> quAnswers = Arrays.asList(quAnswer);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(quAnswers);
//
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testCreatePaperNew_QuAnswerServiceReturnsNoItems() {
//        // Setup
//        final PaperCreateReqNewDTO reqDTO = new PaperCreateReqNewDTO();
//        reqDTO.setExamId("examId");
//        reqDTO.setUserId("userId");
//        reqDTO.setUserName("mobile_exam_user");
//        reqDTO.setUserMobilePhone("mobilePhone");
//        reqDTO.setAnswerType("answerType");
//
//        // Configure ExamService.findById(...).
//        final ExamDTO examDTO = new ExamDTO();
//        examDTO.setId("examId");
//        examDTO.setTitle("title");
//        examDTO.setContent("content");
//        examDTO.setOpenType(0);
//        examDTO.setLevel(0);
//        examDTO.setState(0);
//        examDTO.setTimeLimit(false);
//        examDTO.setStartTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setEndTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        examDTO.setTotalScore(0);
//        examDTO.setTotalTime(0);
//        examDTO.setQualifyScore(0);
//        examDTO.setShowAnswer("showAnswer");
//        examDTO.setCountLimit(0);
//        examDTO.setSwitchLimit(0);
//        when(mockExamService.findById("examId")).thenReturn(examDTO);
//
//        // Configure SysUserService.getInfo(...).
//        final SysUser sysUser = new SysUser();
//        sysUser.setId("userId");
//        sysUser.setUserName("mobile_exam_user");
//        sysUser.setRealName("mobile_exam_user");
//        sysUser.setPassword("password");
//        sysUser.setSalt("salt");
//        sysUser.setRoleIds("roleIds");
//        sysUser.setDepartId("");
//        sysUser.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        sysUser.setState(0);
//        sysUser.setMobilePhone("mobilePhone");
//        sysUser.setUserSource(0);
//        when(mockSysUserService.getInfo(new SysUser())).thenReturn(sysUser);
//
//        when(mockSysAccountClient.getUserInfoByNameAndPhone("mobile_exam_user", "mobilePhone"))
//                .thenReturn(new HashMap<>());
//        when(mockExamDepartService.listByExam("examId")).thenReturn(Arrays.asList("value"));
//        when(mockSysAccountClient.getAccountMechanismRel("userId", "")).thenReturn(Arrays.asList(new HashMap<>()));
//
//        // Configure UserExamService.getOne(...).
//        final UserExam userExam = new UserExam();
//        userExam.setId("id");
//        userExam.setUserId("userId");
//        userExam.setExamId("examId");
//        userExam.setTryCount(0);
//        userExam.setMaxScore(0);
//        userExam.setPassed(false);
//        userExam.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        userExam.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        when(mockUserExamService.getOne(any(QueryWrapper.class), eq(false))).thenReturn(userExam);
//
//        // Configure ExamRepoService.listByExam(...).
//        final ExamRepoExtDTO examRepoExtDTO = new ExamRepoExtDTO();
//        examRepoExtDTO.setRepoId("repoId");
//        examRepoExtDTO.setRadioCount(0);
//        examRepoExtDTO.setRadioScore(0);
//        examRepoExtDTO.setMultiCount(0);
//        examRepoExtDTO.setMultiScore(0);
//        examRepoExtDTO.setJudgeCount(0);
//        examRepoExtDTO.setJudgeScore(0);
//        examRepoExtDTO.setTotalRadio(0);
//        examRepoExtDTO.setTotalMulti(0);
//        examRepoExtDTO.setTotalJudge(0);
//        final List<ExamRepoExtDTO> examRepoExtDTOS = Arrays.asList(examRepoExtDTO);
//        when(mockExamRepoService.listByExam("examId")).thenReturn(examRepoExtDTOS);
//
//        // Configure QuService.listByRandom(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        final List<Qu> qus = Arrays.asList(qu);
//        when(mockQuService.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0)).thenReturn(qus);
//
//        when(mockPaperService.save(new Paper())).thenReturn(false);
//        when(mockQuAnswerService.listAnswerByRandom("id")).thenReturn(Collections.emptyList());
//        when(mockPaperQuService.saveBatch(Arrays.asList(new PaperQu()))).thenReturn(false);
//        when(mockPaperQuAnswerService.saveBatch(Arrays.asList(new PaperQuAnswer()))).thenReturn(false);
//
//        // Run the test
//        final String result = paperServiceImplUnderTest.createPaperNew("userId", reqDTO);
//
//        // Verify the results
//        //assertEquals("paperId", result);
//        //verify(mockSysUserService).saveNew(new SysUser());
//        //verify(mockPaperService).save(new Paper());
//        //verify(mockPaperQuService).saveBatch(Arrays.asList(new PaperQu()));
//        //verify(mockPaperQuAnswerService).saveBatch(Arrays.asList(new PaperQuAnswer()));
//    }
//
//    @Test
//    public void testPaperDetail() {
//        // Setup
//        final ExamDetailRespDTO expectedResult = new ExamDetailRespDTO();
//        final PaperQuDTO paperQuDTO = new PaperQuDTO();
//        paperQuDTO.setId("id");
//        paperQuDTO.setPaperId("paperId");
//        paperQuDTO.setQuId("quId");
//        paperQuDTO.setQuType(0);
//        paperQuDTO.setAnswered(false);
//        paperQuDTO.setAnswer("answer");
//        paperQuDTO.setSort(0);
//        paperQuDTO.setScore(0);
//        paperQuDTO.setActualScore(0);
//        paperQuDTO.setIsRight(false);
//        expectedResult.setRadioList(Arrays.asList(paperQuDTO));
//        final PaperQuDTO paperQuDTO1 = new PaperQuDTO();
//        paperQuDTO1.setId("id");
//        paperQuDTO1.setPaperId("paperId");
//        paperQuDTO1.setQuId("quId");
//        paperQuDTO1.setQuType(0);
//        paperQuDTO1.setAnswered(false);
//        paperQuDTO1.setAnswer("answer");
//        paperQuDTO1.setSort(0);
//        paperQuDTO1.setScore(0);
//        paperQuDTO1.setActualScore(0);
//        paperQuDTO1.setIsRight(false);
//        expectedResult.setMultiList(Arrays.asList(paperQuDTO1));
//        final PaperQuDTO paperQuDTO2 = new PaperQuDTO();
//        paperQuDTO2.setId("id");
//        paperQuDTO2.setPaperId("paperId");
//        paperQuDTO2.setQuId("quId");
//        paperQuDTO2.setQuType(0);
//        paperQuDTO2.setAnswered(false);
//        paperQuDTO2.setAnswer("answer");
//        paperQuDTO2.setSort(0);
//        paperQuDTO2.setScore(0);
//        paperQuDTO2.setActualScore(0);
//        paperQuDTO2.setIsRight(false);
//        expectedResult.setJudgeList(Arrays.asList(paperQuDTO2));
//
//        // Configure PaperService.getById(...).
//        final Paper paper = new Paper();
//        paper.setId("paperId");
//        paper.setUserId("userId");
//        paper.setDepartId("");
//        paper.setExamId("examId");
//        paper.setTitle("title");
//        paper.setTotalTime(0);
//        paper.setUserTime(0);
//        paper.setTotalScore(0);
//        paper.setQualifyScore(0);
//        paper.setObjScore(0);
//        paper.setSubjScore(0);
//        paper.setUserScore(0);
//        paper.setHasSaq(false);
//        paper.setState(0);
//        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUserName("mobile_exam_user");
//        paper.setUserMobilePhone("mobilePhone");
//        paper.setAnswerType("answerType");
//        paper.setShowAnswer("showAnswer");
//        paper.setSwitchLimit(0);
//        when(mockPaperService.getById("paperId")).thenReturn(paper);
//
//        // Configure PaperQuService.listByPaper(...).
//        final PaperQuDTO paperQuDTO3 = new PaperQuDTO();
//        paperQuDTO3.setId("id");
//        paperQuDTO3.setPaperId("paperId");
//        paperQuDTO3.setQuId("quId");
//        paperQuDTO3.setQuType(0);
//        paperQuDTO3.setAnswered(false);
//        paperQuDTO3.setAnswer("answer");
//        paperQuDTO3.setSort(0);
//        paperQuDTO3.setScore(0);
//        paperQuDTO3.setActualScore(0);
//        paperQuDTO3.setIsRight(false);
//        final List<PaperQuDTO> paperQuDTOS = Arrays.asList(paperQuDTO3);
//        when(mockPaperQuService.listByPaper("paperId")).thenReturn(paperQuDTOS);
//
//        // Run the test
//        final ExamDetailRespDTO result = paperServiceImplUnderTest.paperDetail("paperId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testPaperDetail_PaperQuServiceReturnsNoItems() {
//        // Setup
//        final ExamDetailRespDTO expectedResult = new ExamDetailRespDTO();
//        final PaperQuDTO paperQuDTO = new PaperQuDTO();
//        paperQuDTO.setId("id");
//        paperQuDTO.setPaperId("paperId");
//        paperQuDTO.setQuId("quId");
//        paperQuDTO.setQuType(0);
//        paperQuDTO.setAnswered(false);
//        paperQuDTO.setAnswer("answer");
//        paperQuDTO.setSort(0);
//        paperQuDTO.setScore(0);
//        paperQuDTO.setActualScore(0);
//        paperQuDTO.setIsRight(false);
//        expectedResult.setRadioList(Arrays.asList(paperQuDTO));
//        final PaperQuDTO paperQuDTO1 = new PaperQuDTO();
//        paperQuDTO1.setId("id");
//        paperQuDTO1.setPaperId("paperId");
//        paperQuDTO1.setQuId("quId");
//        paperQuDTO1.setQuType(0);
//        paperQuDTO1.setAnswered(false);
//        paperQuDTO1.setAnswer("answer");
//        paperQuDTO1.setSort(0);
//        paperQuDTO1.setScore(0);
//        paperQuDTO1.setActualScore(0);
//        paperQuDTO1.setIsRight(false);
//        expectedResult.setMultiList(Arrays.asList(paperQuDTO1));
//        final PaperQuDTO paperQuDTO2 = new PaperQuDTO();
//        paperQuDTO2.setId("id");
//        paperQuDTO2.setPaperId("paperId");
//        paperQuDTO2.setQuId("quId");
//        paperQuDTO2.setQuType(0);
//        paperQuDTO2.setAnswered(false);
//        paperQuDTO2.setAnswer("answer");
//        paperQuDTO2.setSort(0);
//        paperQuDTO2.setScore(0);
//        paperQuDTO2.setActualScore(0);
//        paperQuDTO2.setIsRight(false);
//        expectedResult.setJudgeList(Arrays.asList(paperQuDTO2));
//
//        // Configure PaperService.getById(...).
//        final Paper paper = new Paper();
//        paper.setId("paperId");
//        paper.setUserId("userId");
//        paper.setDepartId("");
//        paper.setExamId("examId");
//        paper.setTitle("title");
//        paper.setTotalTime(0);
//        paper.setUserTime(0);
//        paper.setTotalScore(0);
//        paper.setQualifyScore(0);
//        paper.setObjScore(0);
//        paper.setSubjScore(0);
//        paper.setUserScore(0);
//        paper.setHasSaq(false);
//        paper.setState(0);
//        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUserName("mobile_exam_user");
//        paper.setUserMobilePhone("mobilePhone");
//        paper.setAnswerType("answerType");
//        paper.setShowAnswer("showAnswer");
//        paper.setSwitchLimit(0);
//        when(mockPaperService.getById("paperId")).thenReturn(paper);
//
//        when(mockPaperQuService.listByPaper("paperId")).thenReturn(Collections.emptyList());
//
//        // Run the test
//        final ExamDetailRespDTO result = paperServiceImplUnderTest.paperDetail("paperId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testPaperResult() {
//        // Setup
//        final ExamResultRespDTO expectedResult = new ExamResultRespDTO();
//        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
//        paperQuDetailDTO.setQuType(0);
//        paperQuDetailDTO.setImage("image");
//        paperQuDetailDTO.setContent("content");
//        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
//        paperQuAnswerExtDTO.setImage("image");
//        paperQuAnswerExtDTO.setContent("content");
//        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
//        expectedResult.setQuList(Arrays.asList(paperQuDetailDTO));
//
//        // Configure PaperService.getById(...).
//        final Paper paper = new Paper();
//        paper.setId("paperId");
//        paper.setUserId("userId");
//        paper.setDepartId("");
//        paper.setExamId("examId");
//        paper.setTitle("title");
//        paper.setTotalTime(0);
//        paper.setUserTime(0);
//        paper.setTotalScore(0);
//        paper.setQualifyScore(0);
//        paper.setObjScore(0);
//        paper.setSubjScore(0);
//        paper.setUserScore(0);
//        paper.setHasSaq(false);
//        paper.setState(0);
//        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUserName("mobile_exam_user");
//        paper.setUserMobilePhone("mobilePhone");
//        paper.setAnswerType("answerType");
//        paper.setShowAnswer("showAnswer");
//        paper.setSwitchLimit(0);
//        when(mockPaperService.getById("paperId")).thenReturn(paper);
//
//        // Configure PaperQuService.listForPaperResult(...).
//        final PaperQuDetailDTO paperQuDetailDTO1 = new PaperQuDetailDTO();
//        paperQuDetailDTO1.setQuType(0);
//        paperQuDetailDTO1.setImage("image");
//        paperQuDetailDTO1.setContent("content");
//        final PaperQuAnswerExtDTO paperQuAnswerExtDTO1 = new PaperQuAnswerExtDTO();
//        paperQuAnswerExtDTO1.setImage("image");
//        paperQuAnswerExtDTO1.setContent("content");
//        paperQuDetailDTO1.setAnswerList(Arrays.asList(paperQuAnswerExtDTO1));
//        final List<PaperQuDetailDTO> paperQuDetailDTOS = Arrays.asList(paperQuDetailDTO1);
//        when(mockPaperQuService.listForPaperResult("paperId")).thenReturn(paperQuDetailDTOS);
//
//        // Run the test
//        final ExamResultRespDTO result = paperServiceImplUnderTest.paperResult("paperId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testPaperResult_PaperQuServiceReturnsNoItems() {
//        // Setup
//        final ExamResultRespDTO expectedResult = new ExamResultRespDTO();
//        final PaperQuDetailDTO paperQuDetailDTO = new PaperQuDetailDTO();
//        paperQuDetailDTO.setQuType(0);
//        paperQuDetailDTO.setImage("image");
//        paperQuDetailDTO.setContent("content");
//        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
//        paperQuAnswerExtDTO.setImage("image");
//        paperQuAnswerExtDTO.setContent("content");
//        paperQuDetailDTO.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
//        expectedResult.setQuList(Arrays.asList(paperQuDetailDTO));
//
//        // Configure PaperService.getById(...).
//        final Paper paper = new Paper();
//        paper.setId("paperId");
//        paper.setUserId("userId");
//        paper.setDepartId("");
//        paper.setExamId("examId");
//        paper.setTitle("title");
//        paper.setTotalTime(0);
//        paper.setUserTime(0);
//        paper.setTotalScore(0);
//        paper.setQualifyScore(0);
//        paper.setObjScore(0);
//        paper.setSubjScore(0);
//        paper.setUserScore(0);
//        paper.setHasSaq(false);
//        paper.setState(0);
//        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUserName("mobile_exam_user");
//        paper.setUserMobilePhone("mobilePhone");
//        paper.setAnswerType("answerType");
//        paper.setShowAnswer("showAnswer");
//        paper.setSwitchLimit(0);
//        when(mockPaperService.getById("paperId")).thenReturn(paper);
//
//        when(mockPaperQuService.listForPaperResult("paperId")).thenReturn(Collections.emptyList());
//
//        // Run the test
//        final ExamResultRespDTO result = paperServiceImplUnderTest.paperResult("paperId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testFindQuDetail() {
//        // Setup
//        final PaperQuDetailDTO expectedResult = new PaperQuDetailDTO();
//        expectedResult.setQuType(0);
//        expectedResult.setImage("image");
//        expectedResult.setContent("content");
//        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
//        paperQuAnswerExtDTO.setImage("image");
//        paperQuAnswerExtDTO.setContent("content");
//        expectedResult.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
//
//        // Configure QuService.getById(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        when(mockQuService.getById("quId")).thenReturn(qu);
//
//        // Configure PaperQuService.findByKey(...).
//        final PaperQu paperQu = new PaperQu();
//        paperQu.setId("id");
//        paperQu.setPaperId("paperId");
//        paperQu.setQuId("id");
//        paperQu.setQuType(0);
//        paperQu.setAnswered(false);
//        paperQu.setAnswer("answer");
//        paperQu.setSort(0);
//        paperQu.setScore(0);
//        paperQu.setActualScore(0);
//        paperQu.setIsRight(false);
//        when(mockPaperQuService.findByKey("paperId", "quId")).thenReturn(paperQu);
//
//        // Configure PaperQuAnswerService.listForExam(...).
//        final PaperQuAnswerExtDTO paperQuAnswerExtDTO1 = new PaperQuAnswerExtDTO();
//        paperQuAnswerExtDTO1.setImage("image");
//        paperQuAnswerExtDTO1.setContent("content");
//        final List<PaperQuAnswerExtDTO> paperQuAnswerExtDTOS = Arrays.asList(paperQuAnswerExtDTO1);
//        when(mockPaperQuAnswerService.listForExam("paperId", "quId")).thenReturn(paperQuAnswerExtDTOS);
//
//        // Run the test
//        final PaperQuDetailDTO result = paperServiceImplUnderTest.findQuDetail("paperId", "quId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testFindQuDetail_PaperQuAnswerServiceReturnsNoItems() {
//        // Setup
//        final PaperQuDetailDTO expectedResult = new PaperQuDetailDTO();
//        expectedResult.setQuType(0);
//        expectedResult.setImage("image");
//        expectedResult.setContent("content");
//        final PaperQuAnswerExtDTO paperQuAnswerExtDTO = new PaperQuAnswerExtDTO();
//        paperQuAnswerExtDTO.setImage("image");
//        paperQuAnswerExtDTO.setContent("content");
//        expectedResult.setAnswerList(Arrays.asList(paperQuAnswerExtDTO));
//
//        // Configure QuService.getById(...).
//        final Qu qu = new Qu();
//        qu.setId("id");
//        qu.setQuType(0);
//        qu.setLevel(0);
//        qu.setImage("image");
//        qu.setContent("content");
//        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        qu.setRemark("remark");
//        qu.setAnalysis("analysis");
//        when(mockQuService.getById("quId")).thenReturn(qu);
//
//        // Configure PaperQuService.findByKey(...).
//        final PaperQu paperQu = new PaperQu();
//        paperQu.setId("id");
//        paperQu.setPaperId("paperId");
//        paperQu.setQuId("id");
//        paperQu.setQuType(0);
//        paperQu.setAnswered(false);
//        paperQu.setAnswer("answer");
//        paperQu.setSort(0);
//        paperQu.setScore(0);
//        paperQu.setActualScore(0);
//        paperQu.setIsRight(false);
//        when(mockPaperQuService.findByKey("paperId", "quId")).thenReturn(paperQu);
//
//        when(mockPaperQuAnswerService.listForExam("paperId", "quId")).thenReturn(Collections.emptyList());
//
//        // Run the test
//        final PaperQuDetailDTO result = paperServiceImplUnderTest.findQuDetail("paperId", "quId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testFillAnswer() {
//        // Setup
//        final PaperAnswerDTO reqDTO = new PaperAnswerDTO();
//        reqDTO.setPaperId("paperId");
//        reqDTO.setQuId("id");
//        reqDTO.setAnswers(Arrays.asList("value"));
//        reqDTO.setAnswer("answer");
//
//        // Configure PaperQuAnswerService.listForFill(...).
//        final PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
//        paperQuAnswer.setId("7ac6f031-08b6-4543-84ee-e9ca406844bd");
//        paperQuAnswer.setPaperId("paperId");
//        paperQuAnswer.setAnswerId("answerId");
//        paperQuAnswer.setQuId("quId");
//        paperQuAnswer.setIsRight(false);
//        paperQuAnswer.setChecked(false);
//        paperQuAnswer.setSort(0);
//        paperQuAnswer.setAbc("abc");
//        final List<PaperQuAnswer> paperQuAnswers = Arrays.asList(paperQuAnswer);
//        when(mockPaperQuAnswerService.listForFill("paperId", "id")).thenReturn(paperQuAnswers);
//
//        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
//
//        // Run the test
//        paperServiceImplUnderTest.fillAnswer(reqDTO);
//
//        // Verify the results
//        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
//        //verify(mockPaperQuService).updateByKey(new PaperQu());
//    }
//
//    @Test
//    public void testFillAnswer_PaperQuAnswerServiceListForFillReturnsNoItems() {
//        // Setup
//        final PaperAnswerDTO reqDTO = new PaperAnswerDTO();
//        reqDTO.setPaperId("paperId");
//        reqDTO.setQuId("id");
//        reqDTO.setAnswers(Arrays.asList("value"));
//        reqDTO.setAnswer("answer");
//
//        when(mockPaperQuAnswerService.listForFill("paperId", "id")).thenReturn(Collections.emptyList());
//        when(mockPaperQuAnswerService.updateById(new PaperQuAnswer())).thenReturn(false);
//
//        // Run the test
//        paperServiceImplUnderTest.fillAnswer(reqDTO);
//
//        // Verify the results
//        //verify(mockPaperQuAnswerService).updateById(new PaperQuAnswer());
//        //verify(mockPaperQuService).updateByKey(new PaperQu());
//    }
//
//    @Test
//    public void testHandExam() {
//        // Setup
//        // Configure PaperService.getById(...).
//        final Paper paper = new Paper();
//        paper.setId("paperId");
//        paper.setUserId("userId");
//        paper.setDepartId("");
//        paper.setExamId("examId");
//        paper.setTitle("title");
//        paper.setTotalTime(0);
//        paper.setUserTime(0);
//        paper.setTotalScore(0);
//        paper.setQualifyScore(0);
//        paper.setObjScore(0);
//        paper.setSubjScore(0);
//        paper.setUserScore(0);
//        paper.setHasSaq(false);
//        paper.setState(0);
//        paper.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setLimitTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//        paper.setUserName("mobile_exam_user");
//        paper.setUserMobilePhone("mobilePhone");
//        paper.setAnswerType("answerType");
//        paper.setShowAnswer("showAnswer");
//        paper.setSwitchLimit(0);
//        when(mockPaperService.getById("paperId")).thenReturn(paper);
//
//        when(mockPaperQuService.sumObjective("paperId")).thenReturn(0);
//        when(mockPaperService.updateById(new Paper())).thenReturn(false);
//
//        // Run the test
//        paperServiceImplUnderTest.handExam("paperId");
//
//        // Verify the results
//        //verify(mockUserExamService).joinResult("userId", "examId", 0, false);
//        //verify(mockPaperService).updateById(new Paper());
//    }
//
//    @Test
//    public void testPaging() throws Exception {
//        // Setup
//        final PagingReqDTO<PaperListReqDTO> reqDTO = new PagingReqDTO<>();
//        reqDTO.setCurrent(0);
//        reqDTO.setSize(0);
//        final PaperListReqDTO paperListReqDTO = new PaperListReqDTO();
//        paperListReqDTO.setUserId("userId");
//        paperListReqDTO.setDepartId("departId");
//        paperListReqDTO.setExamId("examId");
//        paperListReqDTO.setRealName("realName");
//        paperListReqDTO.setState(0);
//        reqDTO.setParams(paperListReqDTO);
//        reqDTO.setOrderBy("orderBy");
//        reqDTO.setUserId("userId");
//        reqDTO.setDeptId("deptId");
//
//        // Run the test
//        final IPage<PaperListRespDTO> result = paperServiceImplUnderTest.paging(reqDTO);
//
//        // Verify the results
//    }
//
//    @Test
//    public void testCheckProcess() {
//        // Setup
//        final PaperDTO expectedResult = new PaperDTO();
//        expectedResult.setId("id");
//        expectedResult.setUserId("userId");
//        expectedResult.setDepartId("departId");
//        expectedResult.setExamId("examId");
//        expectedResult.setTitle("title");
//        expectedResult.setTotalTime(0);
//        expectedResult.setUserTime(0);
//        expectedResult.setTotalScore(0);
//        expectedResult.setQualifyScore(0);
//        expectedResult.setObjScore(0);
//        expectedResult.setSubjScore(0);
//        expectedResult.setUserScore(0);
//        expectedResult.setHasSaq(false);
//        expectedResult.setState(0);
//        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//
//        // Run the test
//        final PaperDTO result = paperServiceImplUnderTest.checkProcess("userId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//
//    @Test
//    public void testUpdateUserSwitchNum() {
//        // Setup
//        final PaperDTO expectedResult = new PaperDTO();
//        expectedResult.setId("id");
//        expectedResult.setUserId("userId");
//        expectedResult.setDepartId("departId");
//        expectedResult.setExamId("examId");
//        expectedResult.setTitle("title");
//        expectedResult.setTotalTime(0);
//        expectedResult.setUserTime(0);
//        expectedResult.setTotalScore(0);
//        expectedResult.setQualifyScore(0);
//        expectedResult.setObjScore(0);
//        expectedResult.setSubjScore(0);
//        expectedResult.setUserScore(0);
//        expectedResult.setHasSaq(false);
//        expectedResult.setState(0);
//        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
//
//        // Run the test
//        final PaperDTO result = paperServiceImplUnderTest.updateUserSwitchNum("paperId");
//
//        // Verify the results
//        //assertEquals(expectedResult, result);
//    }
//}
