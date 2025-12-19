package com.zdww.agro.exam.modules.statistic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.wjmodules.exam.entity.Exam;

/**
* <p>
* 通用配置业务类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
public interface WjStatisticService extends IService<Exam> {

    IPage<WjStatisticDTO> wjStatisticPaging(PagingReqDTO<WjStatisticDTO> reqDTO);


}
