package com.zdww.agro.exam.modules.statistic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjQuAnswerDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.wjmodules.exam.entity.Exam;

import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
* <p>
* 通用配置业务类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
public interface WjStatisticDetailService extends IService<WjQuAnswerDTO> {


    List<WjDetailDTO> getWjStatisticDetail(String examId);

    List<Object> tjStatisticYh() throws ParseException;

    List<Object> tjStatisticKs();

    List<Object> tjStatisticWj();


}
