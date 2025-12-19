package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.entity.FileVideoTheme;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/15 23:00
 */
@Mapper
public interface FileVideoThemeMapper {

    List<FileVideoTheme>  getThemeList(@Param("themeName")String themeName, @Param("pageStart")Integer pageStart, @Param("pageSize")Integer pageSize);


    int saveTheme(FileVideoTheme theme);

    int updateTheme(FileVideoTheme theme);

    int deleteTheme(String themeId);

    int validateThemeIsUsed(String themeId);

    int isThemeNameRepeat(@Param("themeId")String themeId, @Param("themeName")String themeName);

    List<FileVideoTheme> getFileTheme();


}
