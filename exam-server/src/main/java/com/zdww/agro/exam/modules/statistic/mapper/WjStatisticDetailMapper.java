package com.zdww.agro.exam.modules.statistic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.modules.statistic.dto.WjDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjQuAnswerDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.wjmodules.exam.entity.Exam;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
* <p>
* 考试Mapper
* </p>
*
* @author ww
* @since 2020-07-25 16:18
*/
public interface WjStatisticDetailMapper extends BaseMapper<WjQuAnswerDTO> {

   List<WjQuAnswerDTO> getWjStatisticDetail(@Param("examId") String examId);

   List<WjDetailDTO> findQuByExamId(@Param("examId") String examId);

   Integer tjStatisticYh0(@Param("day") String day);
   Integer tjStatisticYh1(@Param("day") String day);

   Integer tjStatisticKs0(@Param("day") String day);
   Integer tjStatisticKs1(@Param("day") String day);

   Integer tjStatisticWj0(@Param("day") String day);
   Integer tjStatisticWj1(@Param("day") String day);
}
