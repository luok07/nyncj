package com.zdww.agro.governanceserver.controller;

import cn.hutool.core.util.ImageUtil;
import com.zdww.agro.governanceserver.dto.HttpResult;
import com.zdww.agro.governanceserver.entity.SspFileInfo;
import com.zdww.agro.governanceserver.service.ISspFileInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * 随手拍文件信息表 前端控制器
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:09
 */
@RestController
@RequestMapping(value = "/sspFileInfo" )
@Api(tags = "文件api")
public class SspFileInfoController {

    @Autowired
    private ISspFileInfoService iSspFileInfoService;

    private static final List<String> imageFormats = new ArrayList<>();

    static {
        imageFormats.add(ImageUtil.IMAGE_TYPE_JPEG);
        imageFormats.add(ImageUtil.IMAGE_TYPE_JPG);
        imageFormats.add(ImageUtil.IMAGE_TYPE_PNG);
    }

    /**
     * 上传文件
     */
    @ApiOperation("文件上传")
    @PostMapping(value = "/upLoad")
    @Transactional(rollbackFor={RuntimeException.class, Exception.class})
    public HttpResult<List<SspFileInfo>> upLoad(@RequestBody List<MultipartFile> files, HttpServletRequest request) {
        for (MultipartFile file : files) {
//            String fileName = file.getOriginalFilename();
//            String extension = FilenameUtils.getExtension(fileName);
//            if (!imageFormats.contains(extension)) {
//                return HttpResult.error("请上传jpg,jpeg,png格式的图片！");
//            }
        }
        List<SspFileInfo> sspFileInfos = iSspFileInfoService.upload(files,request);
        return HttpResult.ok(sspFileInfos,"上传成功！");
    }

    /**
     * 文件删除
     */
    @ApiOperation("文件删除")
    @GetMapping(value = "/deleteFile")
    @Transactional(rollbackFor={RuntimeException.class, Exception.class})
    public HttpResult<SspFileInfo> deleteFile(@RequestParam String fileId) {
        iSspFileInfoService.deleteFile(fileId);
        return HttpResult.ok("删除成功！");
    }

}
