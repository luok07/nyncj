package com.zdww.agro.fileCenter.service.impl;

import com.zdww.agro.fileCenter.entity.FileEvaluate;
import com.zdww.agro.fileCenter.mapper.FileEvaluateMapper;
import com.zdww.agro.fileCenter.service.IFileEvaluateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 16:12
 */
@Service
public class FileEvaluateServiceImpl implements IFileEvaluateService {

    @Autowired
    private FileEvaluateMapper fileEvaluateMapper;

    @Override
    public int saveEvaluation(FileEvaluate fileEvaluate) {
        return fileEvaluateMapper.saveEvaluation(fileEvaluate);
    }

    @Override
    public FileEvaluate getEvaluationByUserIdAndThemeId(String userId, String themeId) {
        return fileEvaluateMapper.getEvaluationByUserIdAndThemeId(userId,themeId);
    }
}
