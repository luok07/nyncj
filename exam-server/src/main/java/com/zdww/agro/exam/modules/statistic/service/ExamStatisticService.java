package com.zdww.agro.exam.modules.statistic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.exam.entity.Exam;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.UserExamDetailDTO;

import java.util.List;

/**
* <p>
* 通用配置业务类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
public interface ExamStatisticService extends IService<Exam> {

    IPage<ExamStatisticDTO> examStatisticPaging(PagingReqDTO<ExamStatisticDTO> reqDTO);


    List<UserExamDetailDTO> findAll();
    List<UserExamDetailDTO> findByExamId(String examId);
}
