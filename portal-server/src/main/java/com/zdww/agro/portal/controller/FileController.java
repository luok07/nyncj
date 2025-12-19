/*
package com.zdww.agro.portal.controller;


import com.zdww.agro.manager.client.FileUploadClient;
import com.zdww.agro.portal.service.PortalService;
import com.zdww.agro.utils.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sun.misc.BASE64Decoder;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

*/
/**
 * @author fqc
 * @date 2021/8/3 11:03
 **//*

@RestController
@RequestMapping("/file")
public class FileController {
    private static Logger logger = LoggerFactory.getLogger(FileController.class);

//    @Value("${uploadFilePath}")
    String uploadUrl;

    @Resource(name = "portalServiceImpl")
    private PortalService portalService;
    @Autowired
    private FileUploadClient fileUploadClient;

    */
/**
     * 头像上传
     *
     * @param file
     * @return
     *//*

    @PostMapping(value="/uploadFile")
    public AjaxResult uploadFile(@RequestParam("pic-file") MultipartFile file, HttpServletRequest request) {
        AjaxResult ajaxResult = null;
        request.setAttribute("appCode","AM1424666648660545536");
        request.setAttribute("appName","云平台门户系统");
        try {
            ajaxResult = fileUploadClient.upLoad(file,request);
        } catch (Exception e) {
            logger.error("发送POST请求出现异常！", e);
        }
        return ajaxResult;
    }

    */
/**
     * 删除文件工具方法
     *
     * @param files
     *//*

    private void deleteFile(File... files) {
        try {
            for (File file : files) {
                if (file.exists()) {
                    boolean delete = file.delete();
                    if (delete) {
                        logger.info("文件删除成功");
                    } else {
                        logger.info("文件删除失败");
                    }
                }
            }
        } catch (Exception e) {
            logger.error("删除文件异常: {}", e);
        }
    }

    */
/**
     * 文件流转换文件对象工具方法
     *
     * @param base64
     * @return
     *//*

    public static MultipartFile base64ToMultipart(String base64) {
        try {
            String[] baseStrs = base64.split(",");
            BASE64Decoder decoder = new BASE64Decoder();
            byte[] b = decoder.decodeBuffer(baseStrs[1]);
            for (int i = 0; i < b.length; ++i) {
                if (b[i] < 0) {
                    b[i] += 256;
                }
            }
            return new BASE64DecodedMultipartFile(b, baseStrs[0]);
        } catch (IOException e) {
            logger.error("base64转MultipartFile异常: {}", e);
            return null;
        }
    }

    */
/**
     * 更新用户头像后获取用户信息
     *
     * @param userAcctId 用户ID
     * @param avatarId   用户头像ID
     * @return
     *//*

    @GetMapping("/editAvatar")
    public void editAvatar(@RequestParam("userAcctId") String userAcctId, @RequestParam("avatarId") String avatarId) {
        try {
            if (StringHelper.isNotBlack(userAcctId) && StringHelper.isNotBlack(avatarId)) {
                portalService.updateAvatarId(userAcctId,avatarId);

            }
        } catch (Exception e) {
            logger.info("更新用户头像异常" + e.getMessage());
        }
    }

}
*/
