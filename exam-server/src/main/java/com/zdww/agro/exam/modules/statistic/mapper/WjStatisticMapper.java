package com.zdww.agro.exam.modules.statistic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.wjmodules.exam.entity.Exam;
import org.apache.ibatis.annotations.Param;

/**
* <p>
* 考试Mapper
* </p>
*
* @author ww
* @since 2020-07-25 16:18
*/
public interface WjStatisticMapper extends BaseMapper<Exam> {

    IPage<WjStatisticDTO> wjStatisticPaging(Page page, @Param("query") WjStatisticDTO query);
}
