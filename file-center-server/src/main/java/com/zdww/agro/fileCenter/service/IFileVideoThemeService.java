package com.zdww.agro.fileCenter.service;

import com.zdww.agro.fileCenter.dto.FileVideoThemeDTO;
import com.zdww.agro.fileCenter.entity.FileVideoTheme;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/15 22:59
 */
public interface IFileVideoThemeService {

    List<FileVideoThemeDTO>  getThemeList(String themeName, String paraId,String createDate,Integer pageStart, Integer pageSize);

    int saveTheme(FileVideoTheme theme);

    int updateTheme(FileVideoTheme theme);

    int deleteTheme(String themeId);

    int validateThemeIsUsed(String themeId);

    int isThemeNameRepeat(String themeId,String themeName);

    List<FileVideoTheme> getFileTheme();
}
