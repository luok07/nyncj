package com.zdww.agro.portal.controller;

import com.zdww.agro.manager.dto.RetEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/**
 * @Author: zhuyd
 * @Date: 2021/10/13 10:12
 * @Description: 写点注释吧！
 */
@RestController
@RequestMapping("/handbook")
public class HandBookDownloadController {

    private Logger log = LoggerFactory.getLogger(HandBookDownloadController.class);

    // 门户手册
    final static String MHSC = "mhsc";
    // 对接文档
    final static String DJWD = "djwd";

    @GetMapping("/downloadUserGuide")
    public RetEntity<String> downloadUserGuide(@RequestParam(value = "type", required = true) String type, HttpServletResponse response) {
        //设置文件路径
        File file = null;
        String fileName;
        URL url;
        String filePath = "";
        if (MHSC.equals(type)) {
            url = getClass().getClassLoader().getResource("综合门户系统用户使用手册.doc");
            try {
                filePath = URLDecoder.decode(url.getFile(), "utf-8");
            } catch (UnsupportedEncodingException e) {
                try {
                    throw new Exception("编码失败");
                } catch (Exception e1) {
                    log.info(e1.getMessage());
                }
            }
            file = new File(filePath);
        } else if (DJWD.equals(type)) {
            url = getClass().getClassLoader().getResource("统一服务接入实施方案-v1.5.docx");
            try {
                filePath = URLDecoder.decode(url.getFile(), "utf-8");
            } catch (UnsupportedEncodingException e) {
                try {
                    throw new Exception("编码失败");
                } catch (Exception e1) {
                    log.info(e1.getMessage());
                }
            }
            file = new File(filePath);
        }

        if (file != null && file.exists()) {
            // 设置强制下载不打开
            response.setContentType("application/force-download");
            fileName = file.getName();
            // 设置文件名
            if (downloadFile(response, file, fileName)) {
                return RetEntity.ok();
            }
        }
        return RetEntity.error("下载失败");
    }



    private boolean downloadFile(HttpServletResponse response, File file, String fileName) {
        //设置文件名
        try {
            response.addHeader("Content-Disposition", "attachment;fileName=" + URLEncoder.encode(fileName, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            log.info("下载文件报错：不支持的编码类型！");
        }
        byte[] buffer = new byte[1024];
        FileInputStream fis = null;
        BufferedInputStream bis = null;
        try {
            fis = new FileInputStream(file);
            bis = new BufferedInputStream(fis);
            OutputStream os = response.getOutputStream();
            int i = bis.read(buffer);
            while (i != -1) {
                os.write(buffer, 0, i);
                i = bis.read(buffer);
            }
            return true;
        } catch (Exception e) {
            log.info(e.getMessage());
        } finally {
            // 做关闭操作
            if (bis != null) {
                try {
                    bis.close();
                } catch (IOException e) {
                    log.info(e.getMessage());
                }
            }
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    log.info(e.getMessage());
                }
            }
        }
        return false;
    }
}
