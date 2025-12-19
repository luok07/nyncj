package com.zdww.agro.exam.wjmodules.paper.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.UserExamRespDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.UserExam;

/**
* <p>
* 考试记录业务类
* </p>
*
* @author lsp
* @since 2020-09-21 15:13
*/
public interface WjUserExamService extends IService<UserExam> {

    /**
    * 分页查询数据
    * @param reqDTO
    * @return
    */
    IPage<UserExamRespDTO> paging(PagingReqDTO<UserExamReqDTO> reqDTO);

    /**
     * 分页查询数据
     * @param reqDTO
     * @return
     */
    IPage<UserExamRespDTO> myPaging(PagingReqDTO<UserExamReqDTO> reqDTO);


    /**
     * 考试完成后加入成绩
     * @param userId
     * @param examId
     * @param score
     * @param passed
     */
    void joinResult(String userId, String examId, Integer score, boolean passed);
}
