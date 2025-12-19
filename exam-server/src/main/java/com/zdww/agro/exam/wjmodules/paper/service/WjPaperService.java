package com.zdww.agro.exam.wjmodules.paper.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperAnswerDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperCreateReqNewDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperListReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamDetailRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.PaperListRespDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.UserPageRespDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.Paper;

import java.util.List;

/**
* <p>
* 试卷业务类
* </p>
*
* @author lsp
* @since 2022-09-30 16:33
*/
public interface WjPaperService extends IService<Paper> {

    /**
     * 创建试卷
     * @param userId
     * @param examId
     * @return
     */
    String createPaper(String userId, String examId);
    String createPaperNew(String userId, PaperCreateReqNewDTO reqDTO);


    /**
     * 查找详情
     * @param paperId
     * @return
     */
    ExamDetailRespDTO paperDetail(String paperId);

    /**
     * 考试结果
     * @param paperId
     * @return
     */
    ExamResultRespDTO paperResult(String paperId);

    /**
     * 查找题目详情
     * @param paperId
     * @param quId
     * @return
     */
    PaperQuDetailDTO findQuDetail(String paperId, String quId);

    /**
     * 填充答案
     * @param reqDTO
     */
    void fillAnswer(PaperAnswerDTO reqDTO);

    /**
     * 交卷操作
     * @param paperId
     * @return
     */
    void handExam(String paperId);

    /**
     * 试卷列表响应类
     * @param reqDTO
     * @return
     */
    IPage<PaperListRespDTO> paging(PagingReqDTO<PaperListReqDTO> reqDTO);


    IPage<Paper> myPaging(PagingReqDTO<UserExamReqDTO> reqDTO);

    /**
     * 检测是否有进行中的考试
     * @param userId
     * @return
     */
    PaperDTO checkProcess(String userId);

    /**
     * 保存问卷
     * @param userPageRespDTO
     */
    void handPageSave(UserPageRespDTO userPageRespDTO);

    List<Paper> queryPaperByExamId(String examId);
}
