package com.zdww.agro.exam.modules.statistic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.modules.exam.entity.Exam;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.UserExamDetailDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* <p>
* 考试Mapper
* </p>
*
* @author ww
* @since 2020-07-25 16:18
*/
public interface ExamStatisticMapper extends BaseMapper<Exam> {

    IPage<ExamStatisticDTO> examStatisticPaging(Page page, @Param("query") ExamStatisticDTO query);

    List<UserExamDetailDTO> findAll();
    List<UserExamDetailDTO> findByExamId(String examId);
}
