package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.dto.FileVideoThemeDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/16 9:08
 */
@Mapper
public interface FileVideoThemeDTOMapper {

    List<FileVideoThemeDTO> getVideoThemes(@Param("themeName")String themeName,@Param("paraId")String paraId,@Param("createDate")String createDate,@Param("pageStart")Integer pageStart, @Param("pageSize")Integer pageSize);
}
