package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.entity.FileEvaluate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/23 22:31
 */
@Mapper
public interface FileEvaluateMapper {

    int saveEvaluation(FileEvaluate fileEvaluate);

    FileEvaluate getEvaluationByUserIdAndThemeId(@Param("userId") String userId, @Param("themeId") String themeId);
}
