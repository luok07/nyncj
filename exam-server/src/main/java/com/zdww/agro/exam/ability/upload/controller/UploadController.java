package com.zdww.agro.exam.ability.upload.controller;


import com.zdww.agro.exam.ability.Constant;
import com.zdww.agro.exam.ability.upload.dto.UploadReqDTO;
import com.zdww.agro.exam.ability.upload.dto.UploadRespDTO;
import com.zdww.agro.exam.ability.upload.service.UploadService;
import com.zdww.agro.exam.ability.upload.utils.MimeTypeUtils;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 本地文件上传下载请求类
 * @author bool
 */
@Log4j2
@Api(tags = {"文件上传"})
@RestController
public class UploadController extends BaseController {

    @Autowired
    private UploadService uploadService;

    /**
     * 文件上传
     * @param reqDTO
     * @return
     */
    @PostMapping("/common/api/file/upload")
    @ApiOperation(value = "文件上传", notes = "此接口较为特殊，参数都通过表单方式提交，而非JSON")
    public ApiRest<UploadRespDTO> upload(@ModelAttribute UploadReqDTO reqDTO,HttpServletRequest request) {
        MultipartFile file = reqDTO.getFile();
        int fileNameLength = file.getOriginalFilename().length();
        if (fileNameLength > 100) {
            return super.failure("文件名长度不能超过100个字符");
        }
        String extension = getExtension(file);
        String[] allowedExtension = {"jpeg", "jpg", "png"};
        if (allowedExtension != null && !isAllowedExtension(extension, allowedExtension)) {
            return super.failure("图片文件仅支持"+StringUtils.join(allowedExtension, ",")+"格式");
        }
        long size = file.getSize();
        if (size > 3L * 1024L * 1024L) {
            return super.failure("图片文件最大不能超过3MB");
        }
        // 上传并返回URL
        UploadRespDTO respDTO = uploadService.upload(reqDTO,request);
        return super.success(respDTO);
    }

    /**
     * 独立文件下载
     * @param request
     * @param response
     */
    @GetMapping(Constant.FILE_PREFIX+"**")
    @ApiOperation(value = "文件下载", notes = "文件下载")
    public void download(HttpServletRequest request, HttpServletResponse response) {
        uploadService.download(request, response);
    }

    private String getExtension(MultipartFile file) {
        String extension = FilenameUtils.getExtension(file.getOriginalFilename());
        if (StringUtils.isEmpty(extension)) {
            extension = MimeTypeUtils.getExtension(file.getContentType());
        }
        return extension;
    }

    private boolean isAllowedExtension(String extension, String[] allowedExtension) {
        for (String str : allowedExtension) {
            if (str.equalsIgnoreCase(extension)) {
                return true;
            }
        }
        return false;
    }
}
