package com.zdww.agro.governanceserver.service.impl;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.github.tobato.fastdfs.domain.fdfs.StorePath;
import com.github.tobato.fastdfs.service.FastFileStorageClient;
import com.zdww.agro.governanceserver.entity.SspFileInfo;
import com.zdww.agro.governanceserver.entity.UserInfo;
import com.zdww.agro.governanceserver.mapper.SspFileInfoMapper;
import com.zdww.agro.governanceserver.service.ISspFileInfoService;
import com.zdww.agro.governanceserver.utils.UserManageUtil;
import com.zdww.agro.utils.UUIDTool;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.management.Query;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
public class SspFileInfoServiceImpl extends ServiceImpl<SspFileInfoMapper, SspFileInfo> implements ISspFileInfoService {


    /**
     * 域名或本机访问地址
     */
    @Value("${fdfs.domain}")
    public String domain;

    @Autowired
    private SspFileInfoMapper sspFileInfoMapper;

    @Autowired
    private FastFileStorageClient fastFileStorageClient;

    @Override
    public List<SspFileInfo> upload(List<MultipartFile> files, HttpServletRequest request) {
        List<SspFileInfo> list = new ArrayList<>();
        for (MultipartFile file : files) {
            // 上传 fastDfs
            try {
                String extension = FilenameUtils.getExtension(file.getOriginalFilename());
                StorePath path = fastFileStorageClient.uploadFile(file.getInputStream(), file.getSize(), extension, null);

                //存文件表
                SspFileInfo sspFileInfo = new SspFileInfo();
                sspFileInfo.setId(UUIDTool.getUUID());
                sspFileInfo.setFileUrl("/" + path.getFullPath());
                sspFileInfo.setFileName(file.getOriginalFilename());
                sspFileInfo.setFileSize(String.valueOf(file.getSize()));
                sspFileInfo.setFileMine(extension);
                sspFileInfo.setBizId(null);
                sspFileInfo.setStatus("1");
                sspFileInfo.setCreateTime(new DateTime());
                sspFileInfo.setCreateBy(null);
                sspFileInfo.setType(file.getContentType());
                sspFileInfoMapper.save(sspFileInfo);
                sspFileInfo.setFileUrl(domain + "/" + path.getFullPath());
                list.add(sspFileInfo);
            } catch (IOException e) {
                log.info("上传文件出现异常："+ e);
            }
        }

        return list;
    }

    @Override
    public List<SspFileInfo> listByBizId(String bizId) {
        List<SspFileInfo> list = this.lambdaQuery()
                .eq(SspFileInfo::getBizId, bizId)
                .eq(SspFileInfo::getStatus, "1")
                .list();
        for (SspFileInfo sspFileInfo : list) {
            sspFileInfo.setFileUrl(domain+sspFileInfo.getFileUrl());
        }
        return list;
    }


    @Override
    public void deleteFile(String fileId){
        SspFileInfo fileInfo = this.getById(fileId);
        if (fileInfo == null) return;
        fastFileStorageClient.deleteFile(fileInfo.getFileUrl());
        this.removeById(fileId);
    }

    public static void main(String[] args) {

        DateTime dateTime = new DateTime();
        System.err.println(dateTime);
    }

}