package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.dto.FileStudyDetailDTO;
import com.zdww.agro.fileCenter.dto.LastDaysStudyStatisticDTO;
import com.zdww.agro.fileCenter.dto.StudyLogTableDTO;
import com.zdww.agro.fileCenter.dto.ThemeStudyStatisticDTO;
import com.zdww.agro.fileCenter.entity.FileStudyLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 15:55
 */
@Mapper
public interface FileStudyLogMapper {

    int selectStudyNum(@Param("userId") String userId, @Param("themeId") String themeId);

    List<Map<String,Object>>  selectStudyTimeByUser(@Param("userId") String userId, @Param("themeId") String themeId);

    String selectNextTask(@Param("userId") String userId, @Param("themeId") String themeId);

    Map<String,Object> selectThemeInfo(@Param("themeId") String themeId);

    List<Map<String,Object>> selectFileInfo(@Param("userId") String userId,@Param("themeId") String themeId);

    FileStudyLog selectLastLogByUserAndFileId(@Param("fileId") String fileId,@Param("userId") String userId);

    int getByUserIdAndFileId(@Param("userId") String userId,@Param("fileId") String fileId);

    int saveStudyLog(FileStudyLog fileStudyLog);

    void updateStudyLog(FileStudyLog fileStudyLog);

    FileStudyLog getById(int id);

    List<Map<String,Integer>> selectVideoTypeNum();

    List<Map<String,Object>> selectFileType();

    List<ThemeStudyStatisticDTO> selectThemeStudyTopStatistic(int topNum);

    List<Map<String,Object>> selectLastDaysStatistic(@Param("startDate") String startDate, @Param("endDate") String endDate);

    List<StudyLogTableDTO> selectTableList(@Param("start") int start,@Param("pageSize") int pageSize,@Param("fileName") String fileName);

    Integer countStudyList(String fileName);

    List<FileStudyDetailDTO> selectStudyLog(String fileName);
}
