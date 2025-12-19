package com.zdww.agro.exam.wjmodules.paper.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.ability.Constant;
import com.zdww.agro.exam.core.api.ApiError;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.sys.user.entity.SysUser;
import com.zdww.agro.exam.modules.sys.user.service.SysUserService;
import com.zdww.agro.exam.modules.user.UserUtils;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.ExamDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.ExamRepoDTO;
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
import com.zdww.agro.exam.wjmodules.paper.enums.ExamState;
import com.zdww.agro.exam.wjmodules.paper.enums.PaperState;
import com.zdww.agro.exam.wjmodules.paper.mapper.WjPaperMapper;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperQuAnswerService;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperQuService;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperService;
import com.zdww.agro.exam.wjmodules.paper.service.WjUserExamService;
import com.zdww.agro.exam.wjmodules.qu.entity.Qu;
import com.zdww.agro.exam.wjmodules.qu.entity.QuAnswer;
import com.zdww.agro.exam.wjmodules.qu.enums.QuType;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuAnswerService;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuService;
import com.zdww.agro.manager.client.SysAccountClient;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
* <p>
* 语言设置 服务实现类
* </p>
*
* @author lsp
* @since 2022-09-30 16:33
*/
@Service
public class WjPaperServiceImpl extends ServiceImpl<WjPaperMapper, Paper> implements WjPaperService {


    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private WjExamService examService;

    @Autowired
    private WjQuService quService;

    @Autowired
    private WjQuAnswerService quAnswerService;

    @Autowired
    private WjPaperService paperService;

    @Autowired
    private WjPaperQuService paperQuService;

    @Autowired
    private WjPaperQuAnswerService paperQuAnswerService;

    @Autowired
    private WjExamRepoService examRepoService;

    @Autowired
    private WjUserExamService userExamService;
    @Resource
    private SysAccountClient sysAccountClient;

    @Autowired
    private WjExamDepartService examDepartService;
    /**
     * 展示的选项，ABC这样
     */
    private static List<String> ABC = Arrays.asList(new String[]{
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K","L","M","N","O","P","Q","R","S","T","U","V","W","X"
            ,"Y","Z"
    });





    @Override
    public String createPaper(String userId, String examId) {

        //如果有已生成的问卷还没作答则返回未作答的问卷继续作答
        QueryWrapper<Paper> wrapper1 = new QueryWrapper<>();
        wrapper1.lambda()
                .eq(Paper::getUserId, userId)
                .eq(Paper::getExamId, examId)
                .eq(Paper::getState, PaperState.ING);
        Paper paper1 = this.getOne(wrapper1, false);
        if(paper1 != null){
            return paper1.getId();
        }

        // 校验是否有已作答完成的问卷
        QueryWrapper<Paper> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(Paper::getUserId, userId)
                .eq(Paper::getExamId, examId)
                .eq(Paper::getState, PaperState.FINISHED);
        Paper pp = this.getOne(wrapper, false);


        if (pp!=null) {
            throw new ServiceException(ApiError.ERROR_20010003);
        }


        // 查找考试
        ExamDTO exam = examService.findById(examId);

        if(exam == null){
            throw new ServiceException(1, "问卷不存在！");
        }

        if(!ExamState.ENABLE.equals(exam.getState())){
            throw new ServiceException(1, "问卷状态不正确！");
        }

        // 考试题目列表
        List<PaperQu> quList = this.generateByRepo(examId, exam.getLevel());

        if(CollectionUtils.isEmpty(quList)){
            throw new ServiceException(1, "规则不正确，无对应的考题！");
        }

        //保存试卷内容
        String paperId = this.savePaper(userId, exam, quList);

        return paperId;
    }
    @Override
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

        if(exam == null){
            throw new ServiceException(1, "问卷不存在！");
        }

        if (ExamState.DISABLED.equals(exam.getState())) {
            throw new ServiceException(1, "该问卷已禁用，无法作答！");
        }else if(com.zdww.agro.exam.modules.paper.enums.ExamState.READY_START.equals(exam.getState())){
            throw new ServiceException(1, "问卷未开始，无法作答！");
        }else if(com.zdww.agro.exam.modules.paper.enums.ExamState.OVERDUE.equals(exam.getState())){
            throw new ServiceException(1, "问卷已结束，无法作答！");
        }
        if(exam.getTimeLimit() != null && exam.getTimeLimit()){
            if(System.currentTimeMillis() < exam.getStartTime().getTime() ){
                throw new ServiceException(1, "问卷未开始，无法作答！");
            }

            if(System.currentTimeMillis() > exam.getEndTime().getTime()){
                throw new ServiceException(1, "问卷已结束，无法作答题！");
            }
        }
        SysUser user = new SysUser();
        user.setRealName(userName);
        user.setUserName(userName);
        user.setMobilePhone(userMobilePhone);
        if(StringUtils.isBlank(userId)){
            // 手机端答题用户
            // 根据用户名和手机号查询是否有问卷
            //如果有已生成的问卷还没作答则返回未作答的问卷继续作答
            QueryWrapper<Paper> wrapper1 = new QueryWrapper<>();
            wrapper1.lambda()
                    .eq(Paper::getUserName, reqDTO.getUserName())
                    .eq(Paper::getUserMobilePhone, reqDTO.getUserMobilePhone())
                    .eq(Paper::getState, PaperState.ING);
            Paper paper1 = this.getOne(wrapper1, false);
            if(paper1 != null){
                return paper1.getId();
            }

            // 校验是否有已作答完成的问卷
            QueryWrapper<Paper> wrapper = new QueryWrapper<>();
            wrapper.lambda()
                    .eq(Paper::getUserId, userId)
                    .eq(Paper::getExamId, reqDTO.getExamId())
                    .eq(Paper::getState, PaperState.FINISHED);
            Paper pp = this.getOne(wrapper, false);


            if (pp!=null) {
                throw new ServiceException(ApiError.ERROR_20010003);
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
            //如果有已生成的问卷还没作答则返回未作答的问卷继续作答
            QueryWrapper<Paper> wrapper1 = new QueryWrapper<>();
            wrapper1.lambda()
                    .eq(Paper::getUserId, userId)
                    .eq(Paper::getExamId, reqDTO.getExamId())
                    .eq(Paper::getState, PaperState.ING);
            Paper paper1 = this.getOne(wrapper1, false);
            if(paper1 != null){
                return paper1.getId();
            }
            // 校验是否有已作答完成的问卷
            QueryWrapper<Paper> wrapper = new QueryWrapper<>();
            wrapper.lambda()
                    .eq(Paper::getUserId, userId)
                    .eq(Paper::getExamId, reqDTO.getExamId())
                    .eq(Paper::getState, PaperState.FINISHED);
            Paper pp = this.getOne(wrapper, false);


            if (pp!=null) {
                throw new ServiceException(ApiError.ERROR_20010003);
            }
            user.setId(userId);
            SysUser info = sysUserService.getInfo(user);
            if(info == null){
                user.setUserSource(0);
                sysUserService.saveNew(user);
            }
        }
        if(exam.getOpenType() != null && exam.getOpenType() == 2){
            List<String> departIds = examDepartService.listByExam(examId);
            if(departIds != null && !departIds.isEmpty()) {
                // 根据当前用户的userId查找其所在部门
                List<Map<String, String>> accountMechanismRel = sysAccountClient.getAccountMechanismRel(user.getId(), "");
                if(accountMechanismRel != null && !accountMechanismRel.isEmpty()) {
                    for (Map<String, String> map : accountMechanismRel) {
                        if(!departIds.contains(map.get("mechanismId"))){
                            throw new ServiceException(1, "该问卷只限指定部门成员参与，请输入系统内登记的部门成员姓名和手机号！");
                        }
                    }
                }else{
                    // 系统外用户提示
                    throw new ServiceException(1, "该问卷只限指定部门成员参与，请输入系统内登记的部门成员姓名和手机号！");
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
            if(tryCount >= 1){
                // 已答次数大于或等于限制次数1，则提示
                throw new ServiceException(1, "该问卷同一用户最多只允许参加1次，您的作答次数已达上限！");
            }else{
                // 已经答题的次数小于试题限制次数，则继续答题
            }
        }

        // 考试题目列表
        List<PaperQu> quList = this.generateByRepo(exam.getId(), exam.getLevel());

        if(CollectionUtils.isEmpty(quList)){
            throw new ServiceException(1, "规则不正确，无对应的问题！");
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
        for(PaperQuDTO item: list){
            item.setQuContent(quService.getById(item.getQuId()).getContent());
            item.setQuBlankFillCount(quService.getById(item.getQuId()).getBlankFillCount());
            if (item.getQuType() == 4) {
                List<QuAnswer> quAnswerList  = new ArrayList<QuAnswer>();
                QuAnswer quAnswer = new QuAnswer();
                quAnswer.setQuId("");
                quAnswer.setId("");
                quAnswer.setContent("");
                quAnswer.setImage("");
                quAnswer.setAnalysis("");
                for (int i = 0; i < item.getQuBlankFillCount(); i++) {
                    quAnswerList.add(quAnswer);
                }
                item.setQuAnswerList(quAnswerList);
            } else if (item.getQuType() == 5){
                List<QuAnswer> quAnswerList  = new ArrayList<QuAnswer>();
                QuAnswer quAnswer = new QuAnswer();
                quAnswer.setQuId("");
                quAnswer.setId("");
                quAnswer.setContent("");
                quAnswer.setImage("");
                quAnswer.setAnalysis("");
                quAnswerList.add(quAnswer);
                item.setQuAnswerList(quAnswerList);
            } else {
                QueryWrapper<QuAnswer> wrapper = new QueryWrapper<>();
                wrapper.lambda().eq(QuAnswer::getQuId, item.getQuId());
                item.setQuAnswerList(quAnswerService.list(wrapper));
            }

            item.setAnswerIds("");
            item.setAnswerNames("");
            //item.setQuIdList(Arrays.asList(item.getQuIds().split(",")));
            //item.setQuNameList(Arrays.asList(item.getQuNames().split(",")));
            if(QuType.RADIO.equals(item.getQuType())){
                radioList.add(item);
            }
            if(QuType.MULTI.equals(item.getQuType())){
                multiList.add(item);
            }
            if(QuType.JUDGE.equals(item.getQuType())){
                judgeList.add(item);
            }
            if (QuType.BLANK.equals(item.getQuType())) {
                blankList.add(item);
            }
            if (QuType.SAQ.equals(item.getQuType())) {
                saqList.add(item);
            }
        }
        respDTO.setPaperQuList(list);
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
     * @param examId
     * @return
     */
    private List<PaperQu> generateByRepo(String examId, Integer level){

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
                if(item.getRadioCount() > 0){
                    List<Qu> radioList = quService.listByRandom(item.getRepoId(), QuType.RADIO, level, excludes, item.getRadioCount());
                    for (Qu qu : radioList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                //多选题
                if(item.getMultiCount() > 0) {
                    List<Qu> multiList = quService.listByRandom(item.getRepoId(), QuType.MULTI, level, excludes,
                            item.getMultiCount());
                    for (Qu qu : multiList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                // 判断题
                if(item.getJudgeCount() > 0) {
                    List<Qu> judgeList = quService.listByRandom(item.getRepoId(), QuType.JUDGE, level, excludes,
                            item.getJudgeCount());
                    for (Qu qu : judgeList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                // 填空题
                if(item.getBlankCount() > 0) {
                    List<Qu> blankList = quService.listByRandom(item.getRepoId(), QuType.BLANK, level, excludes,
                            item.getBlankCount());
                    for (Qu qu : blankList) {
                        PaperQu paperQu = this.processPaperQu(item, qu);
                        quList.add(paperQu);
                        excludes.add(qu.getId());
                    }
                }

                // 简答题
                if(item.getSaqCount() > 0) {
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
     * @param repo
     * @param qu
     * @return
     */
    private PaperQu processPaperQu(ExamRepoDTO repo, Qu qu) {

        //保存试题信息
        PaperQu paperQu = new PaperQu();
        paperQu.setQuId(qu.getId());
        paperQu.setAnswered(false);
        paperQu.setQuType(qu.getQuType());


        return paperQu;
    }


    /**
     * 保存试卷
     * @param userId
     * @param exam
     * @param quList
     * @return
     */
    private String savePaper(String userId, ExamDTO exam, List<PaperQu> quList) {


        // 查找用户
        //SysUser user = sysUserService.getById(userId);
        Map<String, Object> sysAccount = sysAccountClient.getSysAccount(userId);
        if (sysAccount != null && !sysAccount.isEmpty()) {
            String userAcctId = (String) sysAccount.get("userAcctId");
            String loginAccount = (String) sysAccount.get("loginAccount");
            String userName = (String) sysAccount.get("userName");
            SysUser user = new SysUser();
            user.setId(userAcctId);
            user.setRealName(userName);
            user.setUserName(loginAccount);
            user.setDepartId("");

        //保存试卷基本信息
        Paper paper = new Paper();
        paper.setDepartId(user.getDepartId());
        paper.setExamId(exam.getId());
        paper.setTitle(exam.getTitle());
        paper.setTotalTime(exam.getTotalTime());
        paper.setUserId(userId);
        paper.setCreateTime(new Date());
        paper.setUpdateTime(new Date());
        paper.setState(PaperState.ING);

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
        return null;
    }

    private String savePaperNew(PaperCreateReqNewDTO reqDTO, SysUser user, ExamDTO exam, List<PaperQu> quList) {
        // 查找用户
//        SysUser user = sysUserService.getById(userId);

        //保存试卷基本信息
        Paper paper = new Paper();
        paper.setDepartId(user.getDepartId());
        paper.setExamId(exam.getId());
        paper.setTitle(exam.getTitle());
        paper.setTotalTime(exam.getTotalTime());
        paper.setUserId(user.getId());
        paper.setCreateTime(new Date());
        paper.setUpdateTime(new Date());
        paper.setState(PaperState.ING);
        // TODO: MJL
        paper.setUserName(reqDTO.getUserName());
        paper.setUserMobilePhone(reqDTO.getUserMobilePhone());
        paper.setAnswerType(reqDTO.getAnswerType());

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
     * @param paperId
     * @param quList
     */
    private void savePaperQu(String paperId, List<PaperQu> quList){

        List<PaperQu> batchQuList = new ArrayList<>();
        List<PaperQuAnswer> batchAnswerList = new ArrayList<>();

        int sort = 0;
        for (PaperQu item : quList) {

            item.setPaperId(paperId);
            item.setSort(sort);
            item.setId(IdWorker.getIdStr());

            //回答列表
            List<QuAnswer> answerList = quAnswerService.listAnswerByRandom(item.getQuId());
            //获取候选项idList
            List<String> idList = new ArrayList<>();
            //获取候选项nameList
            List<String> nameList = new ArrayList<>();


            if (!CollectionUtils.isEmpty(answerList)) {

                int ii = 0;
                for (QuAnswer answer : answerList) {
                    PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
                    paperQuAnswer.setId(UUID.randomUUID().toString());
                    paperQuAnswer.setPaperId(paperId);
                    paperQuAnswer.setQuId(answer.getQuId());
                    paperQuAnswer.setAnswerId(answer.getId());
                    paperQuAnswer.setChecked(false);
                    paperQuAnswer.setAbc(answer.getAnalysis());
                    paperQuAnswer.setSort(ABC.indexOf(answer.getAnalysis()));
                    paperQuAnswer.setAnswerObject("");
                    if(ii > ABC.size()-1){
                        throw new ServiceException(1, "最多支持26个选项！");
                    }
                    idList.add(answer.getId());
                    nameList.add(answer.getContent());
                    ii++;
                    batchAnswerList.add(paperQuAnswer);
                }
            }
            item.setQuIds(parseListToStr(idList));
            item.setQuNames(parseListToStr(nameList));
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
        if(CollectionUtils.isEmpty(reqDTO.getAnswers())
                && StringUtils.isBlank(reqDTO.getAnswer())){
            return;
        }

        //查找答案列表
        List<PaperQuAnswer> list = paperQuAnswerService.listForFill(reqDTO.getPaperId(), reqDTO.getQuId());

        //是否正确
        boolean right = true;

        //更新正确答案
        for (PaperQuAnswer item : list) {

            if (reqDTO.getAnswers().contains(item.getId())) {
                item.setChecked(true);
            } else {
                item.setChecked(false);
            }

            //有一个对不上就是错的
            paperQuAnswerService.updateById(item);
        }

        //修改为已回答
        PaperQu qu = new PaperQu();
        qu.setQuId(reqDTO.getQuId());
        qu.setPaperId(reqDTO.getPaperId());
        qu.setAnswered(true);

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
        //int objScore = paperQuService.sumObjective(paperId);
        //paper.setObjScore(objScore);
        //paper.setUserScore(objScore);

        // 主观分，因为要阅卷，所以给0
        //paper.setSubjScore(0);

        // 待阅卷
//        if (paper.getHasSaq()) {
//            paper.setState(PaperState.WAIT_OPT);
//        } else {
//
//            // 同步保存考试成绩
//            userExamService.joinResult(paper.getUserId(), paper.getExamId(), objScore, objScore >= paper.getQualifyScore());
//
//            paper.setState(PaperState.FINISHED);
//        }
        paper.setState(PaperState.FINISHED);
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

        //把打错的问题加入错题本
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
    public IPage<Paper> myPaging(PagingReqDTO<UserExamReqDTO> reqDTO) {
        QueryWrapper<Paper> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(Paper::getUserId, UserUtils.getUserId())
                .eq(Paper::getState, PaperState.FINISHED);
        if(StringUtils.isNotBlank(reqDTO.getParams().getTitle())){
            wrapper.lambda().like(Paper::getTitle,reqDTO.getParams().getTitle());
        }
        wrapper.lambda().orderByDesc(Paper::getUpdateTime);
        //创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());
        return baseMapper.selectPage(page,wrapper);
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
    @Transactional(rollbackFor = Exception.class)
    public void handPageSave(UserPageRespDTO userPageRespDTO) {
        String pageId = userPageRespDTO.getId();//问卷id
        Paper paper = paperService.getById(pageId);
        if(paper != null){
            paper.setUpdateTime(new Date());
            //计算考试时长
            Calendar cl = Calendar.getInstance();
            cl.setTimeInMillis(System.currentTimeMillis());
            int userTime = (int) ((System.currentTimeMillis() - paper.getCreateTime().getTime()) / 1000 / 60);
            if (userTime == 0) {
                userTime = 1;
            }
            paper.setUserTime(userTime);
            paper.setState(Constant.PAPER_END_STATE);//已完成问卷答题
            paperService.updateById(paper);
        }
        //答卷结果保存
        List<PaperQuDTO> paperQuDtoList =  userPageRespDTO.getPaperQuList();
        List<PaperQu> paperQuList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(paperQuDtoList)){
            for(PaperQuDTO pageQuDto : paperQuDtoList){
                PaperQu paperQu = new PaperQu();
                String answerIdStr = pageQuDto.getAnswerIds();
                if(StringUtils.isNotBlank(answerIdStr)){
                    if(2 == pageQuDto.getQuType()){//多选题
                        //候选项 ids
                        String[] answerIdArr = answerIdStr.split(",");
                        StringBuffer sb = new StringBuffer();
                        for(String str : answerIdArr){
                            QuAnswer quAnswer = quAnswerService.getById(str);
                            sb.append(quAnswer!=null?quAnswer.getContent():"").append(",");
                            PaperQuAnswer paperQuAnswer =paperQuAnswerService.getOne(
                                    new QueryWrapper<PaperQuAnswer>().eq("paper_id",pageId).eq("answer_id",str));
                            if(paperQuAnswer != null){
                                paperQuAnswer.setChecked(true);
                                paperQuAnswerService.updateById(paperQuAnswer);
                            }
                        }
                        pageQuDto.setAnswerNames(sb.deleteCharAt(sb.length() - 1).toString());
                    }else{
                        //候选项 id
                        QuAnswer quAnswer = quAnswerService.getById(answerIdStr);
                        pageQuDto.setAnswerNames(quAnswer!=null?quAnswer.getContent():"");
                        PaperQuAnswer paperQuAnswer =paperQuAnswerService.getOne(
                                new QueryWrapper<PaperQuAnswer>().eq("paper_id",pageId).eq("answer_id",answerIdStr));
                        if(paperQuAnswer != null){
                            paperQuAnswer.setChecked(true);
                            paperQuAnswerService.updateById(paperQuAnswer);
                        }
                    }
                } else {
                    if(4 == pageQuDto.getQuType()){
                        StringBuffer sb = new StringBuffer();
                        for (int i = 0; i < pageQuDto.getQuBlankFillCount(); i++) {
                            PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
                            paperQuAnswer.setId(UUID.randomUUID().toString());
                            paperQuAnswer.setPaperId(pageQuDto.getPaperId());
                            paperQuAnswer.setQuId(pageQuDto.getQuId());
                            paperQuAnswer.setAnswerId("");
                            paperQuAnswer.setChecked(true);
                            paperQuAnswer.setSort(i);
                            paperQuAnswer.setAnswerObject(pageQuDto.getQuAnswerList().get(i).getContent());
                            if (paperQuAnswer.getAnswerObject()!=null && !paperQuAnswer.getAnswerObject().equals("")) {
                                sb.append(paperQuAnswer.getAnswerObject()).append(",");
                            }
                            paperQuAnswerService.save(paperQuAnswer);
                        }
                        pageQuDto.setAnswerNames(sb.deleteCharAt(sb.length() - 1).toString());
                    } else if (5 == pageQuDto.getQuType()) {
                        StringBuffer sb = new StringBuffer();
                        PaperQuAnswer paperQuAnswer = new PaperQuAnswer();
                        paperQuAnswer.setId(UUID.randomUUID().toString());
                        paperQuAnswer.setPaperId(pageQuDto.getPaperId());
                        paperQuAnswer.setQuId(pageQuDto.getQuId());
                        paperQuAnswer.setAnswerId("");
                        paperQuAnswer.setChecked(true);
                        paperQuAnswer.setAnswerObject(pageQuDto.getQuAnswerList().get(0).getContent());
                        sb.append(paperQuAnswer.getAnswerObject()!=null?paperQuAnswer.getAnswerObject():"").append(",");
                        paperQuAnswerService.save(paperQuAnswer);
                        pageQuDto.setAnswerNames(sb.deleteCharAt(sb.length() - 1).toString());
                    }
                }
                BeanMapper.copy(pageQuDto,paperQu);
                paperQuList.add(paperQu);
            }
            paperQuService.saveOrUpdateBatch(paperQuList);

            //保存试卷答题次数记录
            UserExam userExam = userExamService.getOne(
                    new QueryWrapper<UserExam>()
                    .eq("exam_id",paper.getExamId()).eq("user_id",paper.getUserId()));
            if(userExam != null){
                userExam.setTryCount(userExam.getTryCount()+1);
                userExamService.updateById(userExam);
            }else{
                UserExam userExam1 = new UserExam();
                userExam1.setUserId(paper.getUserId());
                userExam1.setExamId(paper.getExamId());
                userExam1.setTryCount(1);
                userExam1.setCreateTime(new Date());
                userExam1.setUpdateTime(new Date());

                userExamService.saveOrUpdate(userExam1);
            }

        }
    }


    /**
     * list 转 逗号拼接的字符串
     * @param list
     * @param <T>
     * @return
     */
    public static <T> String parseListToStr(List<T> list){
        String result = list.stream().map(String::valueOf).collect(Collectors.joining(","));
        return result;
    }

    public List<Paper> queryPaperByExamId(String examId) {
        return baseMapper.queryPaperByExamId(examId);
    }
}
