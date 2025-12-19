package com.zdww.agro.fileCenter.service;

import com.zdww.agro.fileCenter.dto.*;
import com.zdww.agro.fileCenter.entity.FileStudyLog;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 15:53
 */
public interface IFileStudyLogService {


    FileStudyLogDTO getStudyInfoByUser(String userId,String themeId);

    int getByUserIdAndFileId(String userId,String fileId);

    int saveStudyLog(FileStudyLog fileStudyLog);

    void updateStudyLog(FileStudyLog fileStudyLog);

    FileStudyLog getById(int id);

    FileStudyLog selectLastLogByUserAndFileId(String fileId,String userId);

    VideoTypeStatisticDTO getVideoTypeStatistic();

    List<ThemeStudyStatisticDTO> getThemeStudyTopStatistic(int topNum);

    LastDaysStudyStatisticDTO getLastDaysStatistic();

    List<StudyLogTableDTO> getStudyList(int start,int pageSize,String fileName);

    Integer countStudyList(String fileName);

    List<FileStudyDetailDTO> getStudyLog(String fileName);
}
