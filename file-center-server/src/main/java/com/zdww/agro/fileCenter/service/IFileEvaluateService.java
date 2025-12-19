package com.zdww.agro.fileCenter.service;

import com.zdww.agro.fileCenter.entity.FileEvaluate;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 16:11
 */
public interface IFileEvaluateService {

    int saveEvaluation(FileEvaluate fileEvaluate);

    FileEvaluate getEvaluationByUserIdAndThemeId(String userId,String themeId);
}
