package com.zdww.agro.fileCenter.controller;

import com.zdww.agro.fileCenter.dto.FileVideoThemeDTO;
import com.zdww.agro.fileCenter.core.BaseController;
import com.zdww.agro.fileCenter.entity.FileVideoTheme;
import com.zdww.agro.fileCenter.entity.PageResult;
import com.zdww.agro.fileCenter.service.IFileVideoThemeService;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/15 22:58
 */
@RestController
@RequestMapping("/fileVideoTheme")
public class FileVideoThemeController extends BaseController {

    @Autowired
    private IFileVideoThemeService fileVideoThemeService;


    @GetMapping("/getThemeList")
    public PageResult getThemeList(String themeName,String paraId,String createDate,Integer pageStart, Integer pageSize) {
        PageResult pageResult = new PageResult();
        try {
            List<FileVideoThemeDTO> list = fileVideoThemeService.getThemeList(themeName,paraId,createDate,pageStart*pageSize, pageSize);
            List<FileVideoThemeDTO> countList = fileVideoThemeService.getThemeList(themeName,paraId,createDate,0, 0);
            pageResult.setData(list);
            pageResult.setTotalCount(countList.size());
        } catch (Exception e) {
            logger.info("获取文件列表异常{}",e.getMessage());
        }
        return pageResult;
    }

    @PostMapping("/saveTheme")
    public int saveTheme(@RequestBody FileVideoTheme theme){
        theme.setThemeId(UUIDTool.getUUID());
        theme.setCreateTime(TimeHelper.getCurrentTime());
        return fileVideoThemeService.saveTheme(theme);
    }

    @PostMapping("/updateTheme")
    public int updateTheme(@RequestBody FileVideoTheme theme){
        return fileVideoThemeService.updateTheme(theme);
    }

    @GetMapping("/deleteTheme")
    public int deleteTheme(String themeId){
        return fileVideoThemeService.deleteTheme(themeId);
    }

    @GetMapping("/validateThemeIsUsed")
    public int validateThemeIsUsed(String themeId){
        return fileVideoThemeService.validateThemeIsUsed(themeId);
    }

    @GetMapping("/isThemeNameRepeat")
    public int isThemeNameRepeat(String themeId,String themeName){
        return fileVideoThemeService.isThemeNameRepeat(themeId,themeName);
    }

    @GetMapping("/getFileTheme")
    public List<FileVideoTheme> getFileTheme(){
        return fileVideoThemeService.getFileTheme();
    }
}
