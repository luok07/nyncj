package com.zdww.agro.fileCenter.controller;

import com.alibaba.excel.EasyExcel;
import com.zdww.agro.fileCenter.core.BaseController;
import com.zdww.agro.fileCenter.core.utils.AjaxResult;
import com.zdww.agro.fileCenter.core.utils.Constants;
import com.zdww.agro.fileCenter.dto.FileStudyDetailDTO;
import com.zdww.agro.fileCenter.dto.StudyLogTableDTO;
import com.zdww.agro.fileCenter.entity.FileStudyLog;
import com.zdww.agro.fileCenter.entity.PageResult;
import com.zdww.agro.fileCenter.service.IFileStudyLogService;
import com.zdww.agro.utils.TimeHelper;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 16:15
 */
@RestController
@RequestMapping("/fileStudyLog")
public class FileStudyLogController extends BaseController {

    @Autowired
    private IFileStudyLogService fileStudyLogService;

    /**
     * 查询主题信息
     * @param userId
     * @param themeId
     * @return
     */
    @GetMapping("/getStudyInfoByUser")
    public AjaxResult getStudyInfoByUser(String userId, String themeId){
        return new AjaxResult(200,"查询成功",fileStudyLogService.getStudyInfoByUser(userId,themeId));
    }

    /**
     * 视频播放时保存观看记录
     * @param fileStudyLog
     */
    @PostMapping("/saveStudyLog")
    public AjaxResult saveStudyLog(@RequestBody FileStudyLog fileStudyLog){
        int num = fileStudyLogService.getByUserIdAndFileId(fileStudyLog.getUserId(),fileStudyLog.getFileId());
        if(num == 0){
            fileStudyLog.setIsStudyOver(Constants.STUDY_NOT_OVER);
            fileStudyLog.setStartTime(TimeHelper.getCurrentTime());
            int isSave = fileStudyLogService.saveStudyLog(fileStudyLog);
            if(isSave > 0){
                FileStudyLog fileStudyLogOld = fileStudyLogService.selectLastLogByUserAndFileId(fileStudyLog.getFileId(),fileStudyLog.getUserId());
                return new AjaxResult(200,"查询成功",fileStudyLogOld);
            }
        }
        return new AjaxResult(201,"查询成功",num);
    }

    /**
     * 更新观看记录
     * @param fileStudyLog
     */
    @PostMapping("/updateStudyLog")
    public void updateStudyLog(@RequestBody FileStudyLog fileStudyLog){
        logger.info("fileStudyLog==="+fileStudyLog.toString());
        if(fileStudyLog.getIsStudyOver() != null){
            fileStudyLog.setEndTime(TimeHelper.getCurrentTime());
        }
        if(fileStudyLog.getId() != 0){
            fileStudyLogService.updateStudyLog(fileStudyLog);
        }

    }

    /**
     * 查询用户观看时间
     * @param id
     * @return
     */
    @GetMapping("/getPlayTimes")
    public AjaxResult getPlayTimes(int id){
        return new AjaxResult(200,"查询成功",fileStudyLogService.getById(id));
    }

    /**
     * 统计分析获取每个分类下的视频数量
     * @return
     */
    @GetMapping("/getVideoTypeStatistic")
    public AjaxResult getVideoTypeStatistic(){
        return AjaxResult.success("获取数据成功",fileStudyLogService.getVideoTypeStatistic());
    }
    /**
     * 学习人数排名前10的视频主题
     * @return
     */
    @GetMapping("/getThemeStudyTopStatistic")
    public AjaxResult getThemeStudyTopStatistic(int topNum){
        return AjaxResult.success("获取数据成功",fileStudyLogService.getThemeStudyTopStatistic(topNum));
    }

    /**
     * 近7天学习趋势
     * @return
     */
    @GetMapping("/getLastDaysStatistic")
    public AjaxResult getLastDaysStatistic(){
        return AjaxResult.success("获取数据成功",fileStudyLogService.getLastDaysStatistic());
    }

    /**
     * 统计分析查询视频学习列表
     * @param pageSize
     * @param page
     * @param fileName
     * @return
     */
    @GetMapping("/getStudyList")
    public PageResult getStudyList(int pageSize,int page,String fileName){
        PageResult pageResult = new PageResult();
        List<StudyLogTableDTO> dataList = fileStudyLogService.getStudyList(pageSize * page,pageSize,fileName);
        Integer count = fileStudyLogService.countStudyList(fileName);
        pageResult.setData(dataList);
        pageResult.setTotalCount(count);
        return pageResult;
    }

    /**
     * 导出视频学习日志
     * @param fileName
     * @param response
     */
    @GetMapping("/exportStudyLog")
    public void exportStudyLog(String fileName, HttpServletResponse response){
        List<FileStudyDetailDTO> dataList = fileStudyLogService.getStudyLog(fileName);
        String exportFileName = new String("学习日志.xlsx".getBytes(), StandardCharsets.ISO_8859_1);
        try{
            InputStream inputStream = new ClassPathResource("template/template.xlsx").getInputStream();
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf8");
            response.setHeader("Content-disposition", "attachment;filename=" + exportFileName );
            ServletOutputStream outputStream = response.getOutputStream();
            EasyExcel.write(outputStream, FileStudyDetailDTO.class)
                    .needHead(false)
                    .withTemplate(inputStream).sheet()
                    .doWrite(dataList);
        }catch (IOException e){
            logger.info("学习日志导出异常{}",e.getMessage());
        }
    }


}
