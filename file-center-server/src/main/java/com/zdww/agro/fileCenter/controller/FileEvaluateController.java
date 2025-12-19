package com.zdww.agro.fileCenter.controller;

import com.zdww.agro.fileCenter.core.utils.AjaxResult;
import com.zdww.agro.fileCenter.core.utils.Constants;
import com.zdww.agro.fileCenter.entity.FileEvaluate;
import com.zdww.agro.fileCenter.entity.FileStudyLog;
import com.zdww.agro.fileCenter.service.IFileEvaluateService;
import com.zdww.agro.utils.TimeHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 16:16
 */
@RestController
@RequestMapping("/fileEvaluate")
public class FileEvaluateController {

    @Autowired
    private IFileEvaluateService fileEvaluateService;

    /**
     * 用户评价保存
     * @param fileEvaluate
     * @return
     */
    @PostMapping("/saveEvaluation")
    public AjaxResult saveEvaluation(@RequestBody FileEvaluate fileEvaluate){
        fileEvaluate.setEvaluateTime(TimeHelper.getCurrentTime());
        return new AjaxResult(200,"保存成功",fileEvaluateService.saveEvaluation(fileEvaluate));
    }

    /**
     * 通过用户Id与主题id获取用户评价信息
     * @param userId
     * @param themeId
     * @return
     */
    @GetMapping("/getEvaluation")
    public AjaxResult getEvaluation(String userId,String themeId){
        return new AjaxResult(200,"保存成功",fileEvaluateService.getEvaluationByUserIdAndThemeId(userId,themeId));
    }
}
