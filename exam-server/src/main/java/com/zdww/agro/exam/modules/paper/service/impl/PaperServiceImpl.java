package com.zdww.agro.exam.modules.paper.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.ApiError;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.exam.dto.ExamDTO;
import com.zdww.agro.exam.modules.exam.dto.ExamRepoDTO;
import com.zdww.agro.exam.modules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.modules.exam.service.ExamDepartService;
import com.zdww.agro.exam.modules.exam.service.ExamRepoService;
import com.zdww.agro.exam.modules.exam.service.ExamService;
import com.zdww.agro.exam.modules.paper.dto.PaperDTO;
import com.zdww.agro.exam.modules.paper.dto.PaperQuDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuAnswerExtDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.modules.paper.dto.request.PaperAnswerDTO;
import com.zdww.agro.exam.modules.paper.dto.request.PaperCreateReqNewDTO;
import com.zdww.agro.exam.modules.paper.dto.request.PaperListReqDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamDetailRespDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.modules.paper.dto.response.PaperListRespDTO;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import com.zdww.agro.exam.modules.paper.entity.PaperQu;
import com.zdww.agro.exam.modules.paper.entity.PaperQuAnswer;
import com.zdww.agro.exam.modules.paper.enums.ExamState;
import com.zdww.agro.exam.modules.paper.enums.PaperState;
import com.zdww.agro.exam.modules.paper.mapper.PaperMapper;
import com.zdww.agro.exam.modules.paper.service.PaperQuAnswerService;
import com.zdww.agro.exam.modules.paper.service.PaperQuService;
import com.zdww.agro.exam.modules.paper.service.PaperService;
import com.zdww.agro.exam.modules.qu.entity.Qu;
import com.zdww.agro.exam.modules.qu.entity.QuAnswer;
import com.zdww.agro.exam.modules.qu.enums.QuType;
import com.zdww.agro.exam.modules.qu.service.QuAnswerService;
import com.zdww.agro.exam.modules.qu.service.QuService;
import com.zdww.agro.exam.modules.sys.user.entity.SysUser;
import com.zdww.agro.exam.modules.sys.user.service.SysUserService;
import com.zdww.agro.exam.modules.user.book.service.UserBookService;
import com.zdww.agro.exam.modules.user.exam.entity.UserExam;
import com.zdww.agro.exam.modules.user.exam.service.UserExamService;
import com.zdww.agro.manager.client.SysAccountClient;
import com.zdww.agro.utils.UUIDTool;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 * 语言设置 服务实现类
 * </p>
 *
 * @author ww
 * @since 2020-05-25 16:33
 */
@Service
public class PaperServiceImpl extends ServiceImpl<PaperMapper, Paper> implements PaperService {

    @Resource
    private SysAccountClient sysAccountClient;

    @Resource
    private PaperMapper paperMapper;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private ExamService examService;

    @Autowired
    private QuService quService;

    @Autowired
    private QuAnswerService quAnswerService;

    @Autowired
    private PaperService paperService;

    @Autowired
    private PaperQuService paperQuService;

    @Autowired
    private PaperQuAnswerService paperQuAnswerService;

    @Autowired
    private UserBookService userBookService;

    @Autowired
    private ExamRepoService examRepoService;

    @Autowired
    private UserExamService userExamService;

    @Autowired
    private ExamDepartService examDepartService;

    /**
     * 展示的选项，ABC这样
     */
    private static List<String> ABC = Arrays.asList(new String[]{
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X"
            , "Y", "Z"
    });


    @Override
    public String createPaper(String userId, String examId) {

        // 校验是否有正在考试的试卷
        QueryWrapper<Paper> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(Paper::getUserId, userId)
                .eq(Paper::getState, PaperState.ING);
        Paper pp = this.getOne(wrapper, false);


        if (pp != null) {
            throw new ServiceException(ApiError.ERROR_20010002);
        }

        // 查找考试
        ExamDTO exam = examService.findById(examId);

        if (exam == null) {
            throw new ServiceException(1, "考试不存在！");
        }

        if (!ExamState.ENABLE.equals(exam.getState())) {
            throw new ServiceException(1, "考试状态不正确！");
        }

        // 考试题目列表
        List<PaperQu> quList = this.generateByRepo(examId, exam.getLevel());

        if (CollectionUtils.isEmpty(quList)) {
            throw new ServiceException(1, "规则不正确，无对应的考题！");
        }

        //保存试卷内容
        String paperId = this.savePaper(userId, exam, quList);

        return paperId;
    }

    @Override
    @Transactional
    public String createPaperNew(String userId, PaperCreateReqNewDTO reqDTO) {
        String userName = reqDTO.getUserName();
        String userMobilePhone = reqDTO.getUserMobilePhone();
        String answerType = reqDTO.getAnswerType();
        // 分享链接答题，用户id为空
        if("2".equals(answerType)){
            userId = "";
        }
        String examId = reqDTO.getExamId();
        // 查找考试
        ExamDTO exam = examService.findById(examId);

        if (exam == null) {
            throw new ServiceException(1, "考试不存在！");
        }

        if (ExamState.DISABLED.equals(exam.getState())) {
            throw new ServiceException(1, "该考试已禁用，无法答题！");
        }else if(ExamState.READY_START.equals(exam.getState())){
            throw new ServiceException(1, "考试未开始，无法答题！");
        }else if(ExamState.OVERDUE.equals(exam.getState())){
            throw new ServiceException(1, "考试已结束，无法答题！");
        }
        if(exam.getTimeLimit() != null && exam.getTimeLimit()){
            if(System.currentTimeMillis() < exam.getStartTime().getTime() ){
                throw new ServiceException(1, "考试未开始，无法答题！");
            }

            if(System.currentTimeMillis() > exam.getEndTime().getTime()){
                throw new ServiceException(1, "考试已结束，无法答题！");
            }
        }

        SysUser user = new SysUser();
        user.setRealName(userName);
        user.setUserName(userName);
        user.setMobilePhone(userMobilePhone);
        // 校验是否有正在考试的试卷
        if(StringUtils.isBlank(userId)){
            // 手机端答题用户
            // 根据用户名和手机号查询是否有考试
            QueryWrapper<Paper> wrapper = new QueryWrapper<>();
            wrapper.lambda()
                    .eq(Paper::getUserName, reqDTO.getUserName())
                    .eq(Paper::getUserMobilePhone, reqDTO.getUserMobilePhone())
                    .eq(Paper::getState, PaperState.ING);
            Paper pp = this.getOne(wrapper, false);

            if (pp != null) {
                if((reqDTO.getExamId()).equals(pp.getExamId())){
                    return pp.getId();
                }else{
                    throw new ServiceException(ApiError.ERROR_20010002);
                }
            }
            SysUser info = sysUserService.getInfo(user);
            // 查询是否为Manager系统内用户, 系统内用户userSource为0，系统外为1
            Map<String, Object> managerUser = sysAccountClient.getUserInfoByNameAndPhone(userName, userMobilePhone);
            if(managerUser != null && !managerUser.isEmpty()) {
                if(managerUser.containsKey("userAcctId")){
                    user.setId(managerUser.get("userAcctId").toString());
                    user.setUserSource(0);
                }
            }else{
                user.setUserSource(1);
            }
            if(info == null){
                sysUserService.saveNew(user);
            }else{
                user.setId(info.getId());
            }
        }else{
            // 校验是否有正在考试的试卷
            QueryWrapper<Paper> wrapper = new QueryWrapper<>();
            wrapper.lambda()
                    .eq(Paper::getUserId, userId)
                    .eq(Paper::getState, PaperState.ING);
            Paper pp = this.getOne(wrapper, false);

            if (pp != null) {
                throw new ServiceException(ApiError.ERROR_20010002);
            }
            user.setId(userId);
            SysUser info = sysUserService.getInfo(user);
            if(info == null){
                user.setUserSource(0);
                sysUserService.saveNew(user);
            }
        }
        // 指定部门: 根据examId查询exam_depart表中的部门
        if(exam.getOpenType() != null && exam.getOpenType() == 2){
            List<String> departIds = examDepartService.listByExam(examId);
            if(departIds != null && !departIds.isEmpty()) {
                // 根据当前用户的userId查找其所在部门
                List<Map<String, String>> accountMechanismRel = sysAccountClient.getAccountMechanismRel(user.getId(), "");
                if(accountMechanismRel != null && !accountMechanismRel.isEmpty()) {
                    for (Map<String, String> map : accountMechanismRel) {
                        if(!departIds.contains(map.get("mechanismId"))){
                            throw new ServiceException(1, "该考试只限指定部门成员参与，请输入系统内登记的部门成员姓名和手机号！");
                        }
                    }
                }else{
                    // 系统外用户提示
                    throw new ServiceException(1, "该考试只限指定部门成员参与，请输入系统内登记的部门成员姓名和手机号！");
                }
            }
        }
        QueryWrapper<UserExam> wrapperUserExam = new QueryWrapper<>();
        wrapperUserExam.lambda()
                .eq(UserExam::getUserId, user.getId())
                .eq(UserExam::getExamId, examId);
        UserExam ue = userExamService.getOne(wrapperUserExam, false);

        if(ue != null){
            int tryCount = ue.getTryCount().intValue();
            int countLimit = exam.getCountLimit().intValue();
            if(tryCount < countLimit){
                // 已经答题的次数小于试题限制次数，则继续答题
            }else{
                // 已经答题次数等于或大于试题限制次数，则提示
                throw new ServiceException(1, "该考试同一用户最多只允许参加"+countLimit+"次，您的考试次数已达上限！");
            }
        }




        // 考试题目列表
        List<PaperQu> quList = this.generateByRepo(examId, exam.getLevel());

        if (CollectionUtils.isEmpty(quList)) {
            throw new ServiceException(1, "规则不正确，无对应的考题！");
        }

        //保存试卷内容
        String paperId = this.savePaperNew(reqDTO, user, exam, quList);

        return paperId;
    }

    @Override
    public ExamDetailRespDTO paperDetail(String paperId) {


        ExamDetailRespDTO respDTO = new ExamDetailRespDTO();

        // 试题基本信息
        Paper paper = paperService.getById(paperId);
        BeanMapper.copy(paper, respDTO);

        // 查找题目列表
        List<PaperQuDTO> list = paperQuService.listByPaper(paperId);

        List<PaperQuDTO> radioList = new ArrayList<>();
        List<PaperQuDTO> multiList = new ArrayList<>();
        List<PaperQuDTO> judgeList = new ArrayList<>();
        List<PaperQuDTO> blankList = new ArrayList<>();
        List<PaperQuDTO> saqList = new ArrayList<>();
        for (PaperQuDTO item : list) {
            if (QuType.RADIO.equals(item.getQuType())) {
                radioList.add(item);
            }
            if (QuType.MULTI.equals(item.getQuType())) {
                multiList.add(item);
            }
            if (QuType.JUDGE.equals(item.getQuType())) {
                judgeList.add(item);
            }
            if (QuType.BLANK.equals(item.getQuType())) {
                blankList.add(item);
            }
            if (QuType.SAQ.equals(item.getQuType())) {
                saqList.add(item);
            }
        }

        respDTO.setRadioList(radioList);
        respDTO.setMultiList(multiList);
        respDTO.setJudgeList(judgeList);
        respDTO.setBlankList(blankList);
        respDTO.setSaqList(saqList);
        return respDTO;
    }

    @Override
    public ExamResultRespDTO paperResult(String paperId) {

        ExamResultRespDTO respDTO = new ExamResultRespDTO();

        // 试题基本信息
        Paper paper = paperService.getById(paperId);
        BeanMapper.copy(paper, respDTO);

        List<PaperQuDetailDTO> quList = paperQuService.listForPaperResult(paperId);
        respDTO.setQuList(quList);

        return respDTO;
    }

    @Override
    public PaperQuDetailDTO findQuDetail(String paperId, String quId) {

        PaperQuDetailDTO respDTO = new PaperQuDetailDTO();
        // 问题
        Qu qu = quService.getById(quId);

        // 基本信息
        PaperQu paperQu = paperQuService.findByKey(paperId, quId);
        BeanMapper.copy(paperQu, respDTO);
        respDTO.setContent(qu.getContent());
        respDTO.setImage(qu.getImage());

        // 答案列表
        List<PaperQuAnswerExtDTO> list = paperQuAnswerService.listForExam(paperId, quId);
        respDTO.setAnswerList(list);

        return respDTO;
    }


    /**
     * 题库组题方式产生题目列表
     *
     * @param examId
     * @return
     */
    private List<PaperQu> generateByRepo(String examId, Integer level) {

        // 查找规则指定的题库
        List<ExamRepoExtDTO> list = examRepoService.listByExam(examId);

        //最终的题目列表
        List<PaperQu> quList = new ArrayList<>();

        //排除ID，避免题目重复
        List<String> excludes = new ArrayList<>();
        excludes.add("none");

        if (!CollectionUtils.isEmpty(list)) {
            for (ExamRepoExtDTO item : list) {

                // 单选题
                if (item.getRadioCount() > 0) {
                    List<Qu> radioList = quService.listByRandom(item.getRepoId(), QuType.RADIO, level, excludes, item.getRadioCount());
                    for (Qu qu : radioList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                //多选题
                if (item.getMultiCount() > 0) {
                    List<Qu> multiList = quService.listByRandom(item.getRepoId(), QuType.MULTI, level, excludes,
                            item.getMultiCount());
                    for (Qu qu : multiList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                // 判断题
                if (item.getJudgeCount() > 0) {
                    List<Qu> judgeList = quService.listByRandom(item.getRepoId(), QuType.JUDGE, level, excludes,
                            item.getJudgeCount());
                    for (Qu qu : judgeList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                // 填空题
                    if (item.getBlankCount() > 0) {
                    List<Qu> blankList = quService.listByRandom(item.getRepoId(), QuType.BLANK, level, excludes,
                            item.getBlankCount());
                    for (Qu qu : blankList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                // 简答题
                if (item.getSaqCount() > 0) {
                    List<Qu> saqList = quService.listByRandom(item.getRepoId(), QuType.SAQ, level, excludes,
                            item.getSaqCount());
                    for (Qu qu : saqList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }
            }
        }
        return quList;
    }


    /**
     * 填充试题题目信息
     *
     * @param repo
     * @param qu
     * @return
     */
    private PaperQu processPaperQu(ExamRepoDTO repo, Qu qu) {

        //保存试题信息
        PaperQu paperQu = new PaperQu();
        paperQu.setQuId(qu.getId());
        paperQu.setAnswered(false);
        paperQu.setIsRight(false);
        paperQu.setQuType(qu.getQuType());

        if (QuType.RADIO.equals(qu.getQuType())) {
            paperQu.setScore(repo.getRadioScore());
            paperQu.setActualScore(repo.getRadioScore());
        }

        if (QuType.MULTI.equals(qu.getQuType())) {
            paperQu.setScore(repo.getMultiScore());
            paperQu.setActualScore(repo.getMultiScore());
        }

        if (QuType.JUDGE.equals(qu.getQuType())) {
            paperQu.setScore(repo.getJudgeScore());
            paperQu.setActualScore(repo.getJudgeScore());
        }

        if (QuType.BLANK.equals(qu.getQuType())) {
            Integer quAnswerCount = quAnswerService.queryQuAnswerCount(qu.getId());
            paperQu.setScore(repo.getBlankScore() * quAnswerCount);
        }

        if (QuType.SAQ.equals(qu.getQuType())) {
            paperQu.setScore(repo.getSaqScore());
        }

        return paperQu;
    }


    /**
     * 保存试卷
     *
     * @param userId
     * @param exam
     * @param quList
     * @return
     */
    private String savePaper(String userId, ExamDTO exam, List<PaperQu> quList) {
        SysUser user = new SysUser();
        if(StringUtils.isBlank(userId)){
            // userId为空，则为手机端分享考试用户
            userId = "mobile_exam_user_"+ UUIDTool.getUUID();
            user.setId(userId);
            user.setRealName("手机端分享考试用户");
            user.setUserName("mobile_exam_user");
            user.setDepartId("");
        }else{
            Map<String, Object> sysAccount = sysAccountClient.getSysAccount(userId);
            if (sysAccount != null && !sysAccount.isEmpty()) {
                String loginAccount = (String) sysAccount.get("loginAccount");
                String userName = (String) sysAccount.get("userName");
                user.setId(userId);
                user.setRealName(userName);
                user.setUserName(loginAccount);
                user.setDepartId("");
            }
        }
        // 查找用户
//        SysUser user = sysUserService.getById(userId);

        //保存试卷基本信息
        Paper paper = new Paper();
        paper.setDepartId(user.getDepartId());
        paper.setExamId(exam.getId());
        paper.setTitle(exam.getTitle());
        paper.setTotalScore(exam.getTotalScore());
        paper.setTotalTime(exam.getTotalTime());
        paper.setUserScore(0);
        paper.setUserId(userId);
        paper.setCreateTime(new Date());
        paper.setUpdateTime(new Date());
        paper.setQualifyScore(exam.getQualifyScore());
        paper.setState(PaperState.ING);
        boolean hasSaq = false;
        for(PaperQu quListSub : quList){
            if(5 == quListSub.getQuType()){//简答题
                hasSaq = true;
            }
        }
        paper.setHasSaq(hasSaq);
        // 截止时间
        Calendar cl = Calendar.getInstance();
        cl.setTimeInMillis(System.currentTimeMillis());
        cl.add(Calendar.MINUTE, exam.getTotalTime());
        paper.setLimitTime(cl.getTime());

        paperService.save(paper);

        if (!CollectionUtils.isEmpty(quList)) {
            this.savePaperQu(paper.getId(), quList);
        }

        return paper.getId();
    }

    private String savePaperNew(PaperCreateReqNewDTO reqDTO, SysUser user, ExamDTO exam, List<PaperQu> quList) {
        // 查找用户
//        SysUser user = sysUserService.getById(userId);

        //保存试卷基本信息
        Paper paper = new Paper();
        paper.setDepartId(user.getDepartId());
        paper.setExamId(exam.getId());
        paper.setTitle(exam.getTitle());
        paper.setTotalScore(exam.getTotalScore());
        paper.setTotalTime(exam.getTotalTime());
        paper.setUserScore(0);
        paper.setUserId(user.getId());
        paper.setCreateTime(new Date());
        paper.setUpdateTime(new Date());
        paper.setQualifyScore(exam.getQualifyScore());
        paper.setState(PaperState.ING);
        boolean hasSaq = false;
        for(PaperQu quListSub : quList){
            if(5 == quListSub.getQuType()){//简答题
                hasSaq = true;
            }
        }
        paper.setHasSaq(hasSaq);
        // TODO: MJL
        paper.setUserName(reqDTO.getUserName());
        paper.setUserMobilePhone(reqDTO.getUserMobilePhone());
        paper.setAnswerType(reqDTO.getAnswerType());
        paper.setShowAnswer(exam.getShowAnswer());
        paper.setSwitchLimit(exam.getSwitchLimit());

        // 截止时间
        Calendar cl = Calendar.getInstance();
        cl.setTimeInMillis(System.currentTimeMillis());
        cl.add(Calendar.MINUTE, exam.getTotalTime());
        paper.setLimitTime(cl.getTime());

        paperService.save(paper);

        if (!CollectionUtils.isEmpty(quList)) {
            this.savePaperQu(paper.getId(), quList);
        }

        return paper.getId();
    }


    /**
     * 保存试卷试题列表
     *
     * @param paperId
     * @param quList
     */
    private void savePaperQu(String paperId, List<PaperQu> quList) {

        List<PaperQu> batchQuList = new ArrayList<>();
        List<PaperQuAnswer> batchAnswerList = new ArrayList<>();

        int sort = 0;
        for (PaperQu item : quList) {

            item.setPaperId(paperId);
            item.setSort(sort);
            item.setId(IdWorker.getIdStr());

            //回答列表
            List<QuAnswer> answerList = quAnswerService.listAnswerByRandom(item.getQuId(), item.getQuType());

            if (!CollectionUtils.isEmpty(answerList)) {

                int ii = 0;
                for (QuAnswer answer : answerList) {
                    PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
                    paperQuAnswer.setId(UUID.randomUUID().toString());
                    paperQuAnswer.setPaperId(paperId);
                    paperQuAnswer.setQuId(answer.getQuId());
                    paperQuAnswer.setAnswerId(answer.getId());
                    paperQuAnswer.setChecked(false);
                    paperQuAnswer.setAnswerObject("");
                    if (item.getQuType() == 4) {
                        paperQuAnswer.setSort(answer.getAnswerSort() -1);
                    } else if (item.getQuType() == 5){
                        paperQuAnswer.setSort(ii);
                        paperQuAnswer.setAbc(ABC.get(ii));
                        ii++;
                    } else {
                        paperQuAnswer.setSort(ii);
                        if(ii > ABC.size()-1){
                            throw new ServiceException(1, "最多支持26个选项！");
                        }
                        paperQuAnswer.setAbc(ABC.get(ii));
                        paperQuAnswer.setIsRight(answer.getIsRight());
                        ii++;
                    }
                    batchAnswerList.add(paperQuAnswer);
                }
            }

            batchQuList.add(item);
            sort++;
        }

        //添加问题
        paperQuService.saveBatch(batchQuList);

        //批量添加问题答案
        paperQuAnswerService.saveBatch(batchAnswerList);
    }

    @Override
    public void fillAnswer(PaperAnswerDTO reqDTO) {


        // 未作答
        if (CollectionUtils.isEmpty(reqDTO.getAnswers())
                && StringUtils.isBlank(reqDTO.getAnswer())) {
            return;
        }

        //查找答案列表
        List<PaperQuAnswer> list = paperQuAnswerService.listForFill(reqDTO.getPaperId(), reqDTO.getQuId());
        List<QuAnswer> answerList = new ArrayList<>();
        int blankScore = 0;
        String isOrder = null;
        if(reqDTO.getQuType() == 4) {
            Qu qu = quService.getById(reqDTO.getQuId());
            isOrder = qu.getIsOrder();
            answerList = quAnswerService.listAnswerByRandom(reqDTO.getQuId(), reqDTO.getQuType());
            String examId = paperMapper.queryExamIdByPaperId(reqDTO.getPaperId());
            // 题库
            List<ExamRepoExtDTO> repos = examRepoService.listByExam(examId);
            blankScore = repos.get(0).getBlankScore();
        }

        //是否正确
        boolean right = true;
        Integer quAnswerCount = quAnswerService.queryQuAnswerCount(reqDTO.getQuId());
        Integer rightCount = 0;
        //更新正确答案
        for (PaperQuAnswer item : list) {
            if (reqDTO.getQuType() == 4) {
                if (isOrder.equals("1")) {
                    if ((reqDTO.getAnswers().get(item.getSort())).equals(answerList.get(item.getSort()).getContent())) {
                        rightCount++;
                        item.setIsRight(true);
                    } else {
                        item.setIsRight(false);
                    }
                    item.setAnswerObject(reqDTO.getAnswers().get(item.getSort()));
                    item.setChecked(true);
                } else if (isOrder.equals("0")) {
                    int rightCountSub = 0;
                    for (QuAnswer quAnswer : answerList) {
                        if (quAnswer.getContent().equals(reqDTO.getAnswers().get(item.getSort()))) {
                            rightCountSub++;
                            rightCount++;
                            item.setIsRight(true);
                            item.setAnswerObject(reqDTO.getAnswers().get(item.getSort()));
                            item.setChecked(true);
                        }
                    }
                    if (rightCountSub == 0) {
                        item.setIsRight(false);
                    }
                }

            } else if (reqDTO.getQuType() == 5) {
                item.setAnswerObject(reqDTO.getAnswers().get(item.getSort()));
                item.setChecked(true);
            } else {
                if (reqDTO.getAnswers().contains(item.getId())) {
                    item.setChecked(true);
                } else {
                    item.setChecked(false);
                }

                //有一个对不上就是错的
                if (item.getIsRight() != null && !item.getIsRight().equals(item.getChecked())) {
                    right = false;
                }
            }
            paperQuAnswerService.updateById(item);
        }
        if (reqDTO.getQuType() == 4 && rightCount != quAnswerCount) {
            right = false;
        }

        //修改为已回答
        PaperQu qu = new PaperQu();
        qu.setQuId(reqDTO.getQuId());
        qu.setPaperId(reqDTO.getPaperId());
        qu.setIsRight(right);
        qu.setAnswer(reqDTO.getAnswer());
        qu.setAnswered(true);
        if(reqDTO.getQuType() == 4) {
            qu.setActualScore(rightCount * blankScore);
        }
        paperQuService.updateByKey(qu);

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void handExam(String paperId) {

        //获取试卷信息
        Paper paper = paperService.getById(paperId);

        //如果不是正常的，抛出异常
        if (!PaperState.ING.equals(paper.getState())) {
            throw new ServiceException(1, "试卷状态不正确！");
        }

        // 客观分
        int objScore = paperQuService.sumObjective(paperId);
        int subScore = paperQuService.sumSubjective(paperId);
        paper.setObjScore(objScore);
        paper.setSubjScore(subScore);
        int sumScore = objScore + subScore;
        paper.setUserScore(sumScore);

        // 主观分，因为要阅卷，所以给0
        //paper.setSubjScore(0);

        // 待阅卷
        if (paper.getHasSaq()) {
            paper.setState(PaperState.WAIT_OPT);
            userExamService.joinResult(paper.getUserId(), paper.getExamId(), sumScore, sumScore >= paper.getQualifyScore());
        } else {

            // 同步保存考试成绩
            userExamService.joinResult(paper.getUserId(), paper.getExamId(), sumScore, sumScore >= paper.getQualifyScore());

            paper.setState(PaperState.FINISHED);
        }
        paper.setUpdateTime(new Date());

        //计算考试时长
        Calendar cl = Calendar.getInstance();
        cl.setTimeInMillis(System.currentTimeMillis());
        int userTime = (int) ((System.currentTimeMillis() - paper.getCreateTime().getTime()) / 1000 / 60);
        if (userTime == 0) {
            userTime = 1;
        }
        paper.setUserTime(userTime);

        //更新试卷
        paperService.updateById(paper);

        //把打错的问题加入错题本：错题本功能不需要，放开需解决用户Id的问题
//        List<PaperQuDTO> list = paperQuService.listByPaper(paperId);
//        for (PaperQuDTO qu : list) {
//            // 主观题和对的都不加入错题库
//            if (qu.getIsRight()) {
//                continue;
//            }
//            //加入错题本
//            userBookService.addBook(paper.getExamId(), qu.getQuId());
//        }
    }

    @Override
    public IPage<PaperListRespDTO> paging(PagingReqDTO<PaperListReqDTO> reqDTO) {
        return baseMapper.paging(reqDTO.toPage(), reqDTO.getParams());
    }


    @Override
    public PaperDTO checkProcess(String userId) {

        QueryWrapper<Paper> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(Paper::getUserId, userId)
                .eq(Paper::getState, PaperState.ING);

        Paper paper = this.getOne(wrapper, false);

        if (paper != null) {
            return BeanMapper.map(paper, PaperDTO.class);
        }

        return null;
    }

    @Override
    @Transactional
    public PaperDTO updateUserSwitchNum(String paperId) {
        baseMapper.updateUserSwitchNum(paperId);

        QueryWrapper<Paper> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(Paper::getId, paperId);

        Paper paper = this.getOne(wrapper, false);

        if (paper != null) {
            return BeanMapper.map(paper, PaperDTO.class);
        }

        return null;
    }
}
