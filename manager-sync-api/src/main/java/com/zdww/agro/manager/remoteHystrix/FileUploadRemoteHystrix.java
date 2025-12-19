package com.zdww.agro.manager.remoteHystrix;

import com.zdww.agro.manager.client.FileUploadClient;
import com.zdww.agro.utils.AjaxResult;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

public class FileUploadRemoteHystrix implements FileUploadClient {

    @Override
    public AjaxResult upLoad(MultipartFile file,HttpServletRequest request) {
        return null;
    }
}
