package com.zdww.agro.exam.modules.user.mark.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import com.zdww.agro.exam.modules.paper.entity.PaperQu;
import com.zdww.agro.exam.modules.paper.enums.PaperState;
import com.zdww.agro.exam.modules.paper.service.PaperQuService;
import com.zdww.agro.exam.modules.paper.service.PaperService;
import com.zdww.agro.exam.modules.user.UserUtils;
import com.zdww.agro.exam.modules.user.exam.service.UserExamService;
import com.zdww.agro.exam.modules.user.mark.dto.request.UserMarkReqDTO;
import com.zdww.agro.exam.modules.user.mark.dto.response.UserMarkRespDTO;
import com.zdww.agro.exam.modules.user.mark.entity.UserMark;
import com.zdww.agro.exam.modules.user.mark.mapper.UserMarkMapper;
import com.zdww.agro.exam.modules.user.mark.service.UserMarkService;
import com.zdww.agro.manager.client.SysAccountClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

/**
* <p>
* 考试记录业务实现类
* </p>
*
* @author lkw
* @since 2023-04-21 11:00
*/
@Service
public class UserMarkServiceImpl extends ServiceImpl<UserMarkMapper, UserMark> implements UserMarkService {

    @Autowired
    private PaperQuService paperQuService;

    @Autowired
    private PaperService paperService;

    @Autowired
    private UserExamService userExamService;

    @Resource
    private SysAccountClient sysAccountClient;

    @Override
    public IPage<UserMarkRespDTO> myPaging(PagingReqDTO<UserMarkReqDTO> reqDTO) {

        UserMarkReqDTO params = reqDTO.getParams();


        if(params==null){
            params = new UserMarkReqDTO();
        }

        params.setUserId(UserUtils.getUserId());

        Page page = reqDTO.toPage();
        page.addOrder(OrderItem.desc("create_time"));
        //转换结果
        IPage<UserMarkRespDTO> pageData = baseMapper.paging(page, params);
        return pageData;
    }

    @Override
    public IPage<Paper> markList(PagingReqDTO<Paper> reqDTO) {
        Paper params = reqDTO.getParams();
        if(params==null){
            params = new Paper();
        }

        params.setUserId(UserUtils.getUserId());

        Page page = reqDTO.toPage();
        page.addOrder(OrderItem.desc("create_time"));
        //转换结果
        IPage<Paper> pageData = baseMapper.markList(page, params);
        return pageData;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void handMarkSave(ExamResultRespDTO examResultRespDTO) {
        List<PaperQuDetailDTO> quList =  examResultRespDTO.getQuList();
        if(!CollectionUtils.isEmpty(quList)){
            for(PaperQuDetailDTO quListSub : quList){
                if(5 == quListSub.getQuType()){//简答题
                    PaperQu qu = new PaperQu();
                    qu.setQuId(quListSub.getQuId());
                    qu.setPaperId(quListSub.getPaperId());
                    qu.setActualScore(quListSub.getActualScore());
                    paperQuService.updateByKey(qu);
                }
            }
            //获取试卷信息
            String paperId = examResultRespDTO.getId();
            Paper paper = paperService.getById(paperId);
            int objScore = paperQuService.sumObjective(paperId);
            int subScore = paperQuService.sumSubjective(paperId);
            paper.setSubjScore(subScore);
            int sumScore = objScore + subScore;
            paper.setUserScore(sumScore);
            paper.setUpdateTime(new Date());
            // 同步保存考试成绩
            userExamService.joinResult(paper.getUserId(), paper.getExamId(), sumScore, sumScore >= paper.getQualifyScore());
            paper.setState(PaperState.FINISHED);
            paperService.updateById(paper);
        }
    }
}
