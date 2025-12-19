package com.zdww.agro.exam.modules.qu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.exam.modules.qu.entity.QuAnswer;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* <p>
* 候选答案Mapper
* </p>
*
* @author ww
* @since 2020-05-25 13:23
*/
public interface QuAnswerMapper extends BaseMapper<QuAnswer> {

    /**
     * 每个填空题的空数
     * @param quId
     * @return
     */
    Integer queryQuAnswerCount(@Param("quId") String quId);

    /**
     * 根据examId查询填空题总空数
     * @param examId
     * @return
     */
    Integer queryBlankCountByExamId(@Param("examId") String examId);

    /**
     * 根据repoId查询填空题总空数
     * @param repoId
     * @return
     */
    Integer queryBlankCountByRepoId(@Param("repoId") String repoId);

    Integer removeByQuIds(List<String> quIds);



}
