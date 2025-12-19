package com.zdww.agro.exam.wjmodules.exam.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.exam.wjmodules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.wjmodules.exam.entity.ExamRepo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* <p>
* 考试题库Mapper
* </p>
*
* @author lsp
* @since 2020-09-05 11:14
*/
public interface WjExamRepoMapper extends BaseMapper<ExamRepo> {

    /**
     * 查找考试题库列表
     * @param examId
     * @return
     */
    List<ExamRepoExtDTO> listByExam(@Param("examId") String examId);
}
