package com.zdww.agro.exam.modules.user.mark.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import com.zdww.agro.exam.modules.user.mark.dto.request.UserMarkReqDTO;
import com.zdww.agro.exam.modules.user.mark.dto.response.UserMarkRespDTO;
import com.zdww.agro.exam.modules.user.mark.entity.UserMark;

/**
* <p>
* 考试记录业务类
* </p>
*
* @author lkw
* @since 2023-04-21 11:00
*/
public interface UserMarkService extends IService<UserMark> {

    /**
     * 分页查询数据
     * @param reqDTO
     * @return
     */
    IPage<UserMarkRespDTO> myPaging(PagingReqDTO<UserMarkReqDTO> reqDTO);

    /**
     * 分页查询数据
     * @param reqDTO
     * @return
     */
    IPage<Paper> markList(PagingReqDTO<Paper> reqDTO);

    /**
     * 保存问卷
     * @param examResultRespDTO
     */
    void handMarkSave(ExamResultRespDTO examResultRespDTO);
}
