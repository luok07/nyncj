package com.zdww.agro.fileCenter.service.impl;

import com.zdww.agro.fileCenter.dto.FileVideoThemeDTO;
import com.zdww.agro.fileCenter.entity.FileVideoTheme;
import com.zdww.agro.fileCenter.mapper.FileVideoThemeDTOMapper;
import com.zdww.agro.fileCenter.mapper.FileVideoThemeMapper;
import com.zdww.agro.fileCenter.service.IFileVideoThemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/15 22:59
 */
@Service
public class FileVideoThemeServiceImpl implements IFileVideoThemeService {

    @Autowired
    private FileVideoThemeMapper fileVideoThemeMapper;
    @Autowired
    private FileVideoThemeDTOMapper fileVideoThemeDTOMapper;

    @Override
    public List<FileVideoThemeDTO> getThemeList(String themeName, String paraId,String createDate,Integer pageStart, Integer pageSize) {
        return fileVideoThemeDTOMapper.getVideoThemes(themeName,paraId,createDate,pageStart,pageSize);
    }

    @Override
    public int saveTheme(FileVideoTheme theme) {
        return fileVideoThemeMapper.saveTheme(theme);
    }

    @Override
    public int updateTheme(FileVideoTheme theme) {
        return fileVideoThemeMapper.updateTheme(theme);
    }

    @Override
    public int deleteTheme(String themeId) {
        return fileVideoThemeMapper.deleteTheme(themeId);
    }

    @Override
    public int validateThemeIsUsed(String themeId) {
        return fileVideoThemeMapper.validateThemeIsUsed(themeId);
    }

    @Override
    public int isThemeNameRepeat(String themeId, String themeName) {
        return fileVideoThemeMapper.isThemeNameRepeat(themeId,themeName);
    }

    @Override
    public List<FileVideoTheme> getFileTheme() {
        return fileVideoThemeMapper.getFileTheme();
    }
}
