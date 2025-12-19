package com.zdww.agro.fileCenter.service.impl;

import com.alibaba.excel.EasyExcel;
import com.zdww.agro.fileCenter.dto.*;
import com.zdww.agro.fileCenter.entity.FileStudyLog;
import com.zdww.agro.fileCenter.entity.StudyTask;
import com.zdww.agro.fileCenter.mapper.FileStudyLogMapper;
import com.zdww.agro.fileCenter.service.IFileStudyLogService;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 15:54
 */
@Service
public class FileStudyLogServiceImpl implements IFileStudyLogService {

    @Autowired
    private FileStudyLogMapper fileStudyLogMapper;
    @Value("${m3u8FilePath}")
    private String m3u8FilePath;

    @Override
    public FileStudyLogDTO getStudyInfoByUser(String userId, String themeId) {

        //查询该主题下已经学习了的个数
        int studyNum = fileStudyLogMapper.selectStudyNum(userId, themeId);
        //查询该主题下每个视频已经学习的时长
        //List<Map<String,Object>> studyInfo = fileStudyLogMapper.selectStudyTimeByUser(userId,themeId);
        //查询该用户下一个学习任务
        String nextTask = fileStudyLogMapper.selectNextTask(userId,themeId);
        //查询该主题信息
        Map<String,Object> themeInfo = fileStudyLogMapper.selectThemeInfo(themeId);
        //查询该主题下的视频信息
        List<Map<String,Object>> fileInfo = fileStudyLogMapper.selectFileInfo(userId,themeId);
        FileStudyLogDTO fileStudyLogDTO = new FileStudyLogDTO();
        fileStudyLogDTO.setThemeName(themeInfo.get("theme_name").toString());
        fileStudyLogDTO.setTotalNum(Integer.parseInt(themeInfo.get("file_num").toString()));
        fileStudyLogDTO.setStudyLimitTime(themeInfo.get("study_limit_date").toString());
        fileStudyLogDTO.setThemeDescription(themeInfo.get("theme_description").toString());
        fileStudyLogDTO.setEvaluateNum(Integer.parseInt(themeInfo.get("evaluate_num").toString()));
        fileStudyLogDTO.setEvaluateStar(Integer.parseInt(themeInfo.get("evaluate_star").toString()));
        fileStudyLogDTO.setPersonNum(Integer.parseInt(themeInfo.get("person_num").toString()));
        fileStudyLogDTO.setStudyNum(studyNum);
        fileStudyLogDTO.setNextTask(nextTask == null ? "无" : nextTask.substring(0,nextTask.indexOf(".")));

        List<StudyTask> studyTaskList = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int progress = 0;
        if(!CollectionUtils.isEmpty(fileInfo)){
            int a = 0;
            boolean studyOver = false;
            for(Map<String,Object> map : fileInfo){
                a++;
                FileStudyLog fileStudyLog = fileStudyLogMapper.selectLastLogByUserAndFileId(map.get("file_id").toString(),userId);
                String name = "课时" + a +": "+ map.get("file_name").toString().substring(0,map.get("file_name").toString().indexOf("."));
                //String m3u8Path = map.get("m3u8_path") == null ? "" : StringUtils.substring(map.get("m3u8_path").toString(),m3u8FilePath.length());
                String m3u8Path = map.get("m3u8_path") == null ? "" : map.get("m3u8_path").toString();
                StudyTask studyTask = new StudyTask();
                studyTask.setFileId(map.get("file_id").toString());
                studyTask.setTaskName(name);
                studyTask.setFileGroupId(map.get("file_group_id").toString());
                studyTask.setFileAddress(map.get("file_address").toString());
                studyTask.setM3u8Path(m3u8Path);
                studyTask.setVideoTime(Long.parseLong(map.get("video_time").toString()));
                studyTask.setStudyNum(Integer.parseInt(map.get("study_num").toString()));
                studyTask.setStudyTime(fileStudyLog == null ? 0 : fileStudyLog.getStudyTime());
                studyTask.setIsStudyOver(fileStudyLog == null ? "0" : fileStudyLog.getIsStudyOver());
                studyTask.setLogId(fileStudyLog == null ? 0 : fileStudyLog.getId());
                studyTaskList.add(studyTask);
                if(studyTask.getStudyTime() > 0){
                    studyOver = true;
                }
                if(studyTask.getStudyNum() > 0){
                    list.add(a);
                }
            }
            if(studyOver){
                progress = 1;
            }
            if(list.size() == fileInfo.size()){
                progress = 2;
            }
        }
        fileStudyLogDTO.setStudyProgress(progress);
        fileStudyLogDTO.setTaskList(studyTaskList);
        return fileStudyLogDTO;
    }

    @Override
    public int getByUserIdAndFileId(String userId, String fileId) {
        return fileStudyLogMapper.getByUserIdAndFileId(userId,fileId);
    }

    @Override
    public int saveStudyLog(FileStudyLog fileStudyLog) {
        return fileStudyLogMapper.saveStudyLog(fileStudyLog);
    }

    @Override
    public void updateStudyLog(FileStudyLog fileStudyLog) {
        fileStudyLogMapper.updateStudyLog(fileStudyLog);
    }

    @Override
    public FileStudyLog getById(int id) {
        return fileStudyLogMapper.getById(id);
    }

    @Override
    public FileStudyLog selectLastLogByUserAndFileId(String fileId, String userId) {
        return fileStudyLogMapper.selectLastLogByUserAndFileId(fileId,userId);
    }

    @Override
    public VideoTypeStatisticDTO getVideoTypeStatistic() {
        List<Map<String,Integer>> dataList = fileStudyLogMapper.selectVideoTypeNum();
        List<Map<String,Object>> fileTypeList = fileStudyLogMapper.selectFileType();
        List<String> fileTypes = new ArrayList<>();
        List<Integer> fileNumList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(dataList)){
            fileTypeList = fileTypeList.stream().map(o-> dataList.stream().filter(c-> o.get("paraId").equals(c.get("paraId"))).findFirst()
                    .map(c->{
                        o.put("fileNum",c.get("fileNum"));
                        return o;
                    }).orElse(o)).collect(Collectors.toList());
            for (Map<String, Object> m : fileTypeList) {
                fileTypes.add(m.get("paraName").toString());
                if(!m.containsKey("fileNum")){
                    fileNumList.add(0);
                }else{
                    fileNumList.add(Integer.parseInt(m.get("fileNum").toString()));
                }
            }
        }
        VideoTypeStatisticDTO videoTypeStatisticDTO = new VideoTypeStatisticDTO();
        videoTypeStatisticDTO.setVideoType(fileTypes).setFileNum(fileNumList);
        return videoTypeStatisticDTO;
    }

    @Override
    public List<ThemeStudyStatisticDTO> getThemeStudyTopStatistic(int topNum) {
        return fileStudyLogMapper.selectThemeStudyTopStatistic(topNum);
    }

    @Override
    public LastDaysStudyStatisticDTO getLastDaysStatistic() {
        List<String> dateList = getSevenDate();
        Collections.reverse(dateList);
        String startDate = dateList.get(0);
        String endDate = dateList.get(dateList.size() - 1);
        List<Map<String,Object>> dataList = fileStudyLogMapper.selectLastDaysStatistic(startDate,endDate);
        List<Integer> oneHourList = new ArrayList<>();
        List<Integer> overHourList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(dataList)) {
            for (String s : dateList) {
                boolean flag = false;
                for (Map<String, Object> dataMap : dataList) {
                    if(s.equals(dataMap.get("studyDate").toString())) {
                        flag = true;
                        oneHourList.add(Integer.parseInt(dataMap.get("oneHourNum").toString()));
                        overHourList.add(Integer.parseInt(dataMap.get("overOneHourNum").toString()));
                    }
                }
                if(!flag){
                    oneHourList.add(0);
                    overHourList.add(0);
                }
            }
        }else{
            for(int i = 0; i < dateList.size(); i++){
                oneHourList.add(0);
                overHourList.add(0);
            }
        }
        LastDaysStudyStatisticDTO lastDaysStudyStatisticDTO = new LastDaysStudyStatisticDTO();
        lastDaysStudyStatisticDTO.setDateList(dateList).setOneHour(oneHourList).setOverOneHour(overHourList);
        return lastDaysStudyStatisticDTO;
    }

    @Override
    public List<StudyLogTableDTO> getStudyList(int start, int pageSize, String fileName) {
        return fileStudyLogMapper.selectTableList(start,pageSize,fileName);
    }

    @Override
    public Integer countStudyList(String fileName) {
        return fileStudyLogMapper.countStudyList(fileName);
    }

    @Override
    public List<FileStudyDetailDTO> getStudyLog(String fileName) {
        return fileStudyLogMapper.selectStudyLog(fileName);
    }

    public static List<String> getSevenDate() {
        List<String> dateList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (int i = 0; i < 7; i++) {
            Date date = DateUtils.addDays(new Date(), -i);
            String formatDate = sdf.format(date);
            dateList.add(formatDate);
        }
        return dateList;
    }

}
