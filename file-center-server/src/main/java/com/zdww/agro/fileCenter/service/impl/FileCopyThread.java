package com.zdww.agro.fileCenter.service.impl;

import com.github.tobato.fastdfs.domain.proto.storage.DownloadByteArray;
import com.github.tobato.fastdfs.service.FastFileStorageClient;
import com.zdww.agro.fileCenter.core.utils.StringUtils;
import com.zdww.agro.fileCenter.entity.FileCenter;
import com.zdww.agro.fileCenter.entity.FileM3u8Log;
import com.zdww.agro.fileCenter.mapper.FileCenterMapper;
import com.zdww.agro.fileCenter.mapper.FileM3u8LogMapper;
import com.zdww.agro.utils.TimeHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/9/4 20:59
 */
public class FileCopyThread extends Thread{
    protected final Logger logger = LoggerFactory.getLogger(FileCopyThread.class);

    private FastFileStorageClient fastFileStorageClient;

    private FileCenterMapper fileCenterMapper;

    private FileM3u8LogMapper fileM3u8LogMapper;

    private String groupId;

    private String fastPath;

    private String fileId;

    private String basicPath;



    public void setFastFileStorageClient(FastFileStorageClient fastFileStorageClient) {
        this.fastFileStorageClient = fastFileStorageClient;
    }

    public void setFileCenterMapper(FileCenterMapper fileCenterMapper) {
        this.fileCenterMapper = fileCenterMapper;
    }

    public void setFileM3u8LogMapper(FileM3u8LogMapper fileM3u8LogMapper) {
        this.fileM3u8LogMapper = fileM3u8LogMapper;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setFastPath(String fastPath) {
        this.fastPath = fastPath;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public void setBasicPath(String basicPath) {
        this.basicPath = basicPath;
    }

    @Override
    public void run() {
        FileM3u8Log FileM3u8Log = new FileM3u8Log();
        FileM3u8Log.setFileId(this.fileId);
        FileM3u8Log.setStartTime(TimeHelper.getCurrentTime());
        this.fileM3u8LogMapper.insertM3u8Log(FileM3u8Log);
        DownloadByteArray callback = new DownloadByteArray();
        byte[] fileByte = this.fastFileStorageClient.downloadFile(this.groupId, this.fastPath,callback);
        String fix = com.zdww.agro.fileCenter.core.utils.StringUtils.substringAfterLast(this.fastPath,"/");
        String fileName = StringUtils.substringBefore(fix,".");
        File file = new File(this.basicPath + fileName + ".mp4");
        OutputStream out = null;
        try{
            out = new FileOutputStream(file);
            out.write(fileByte);
            out.close();
            logger.info("文件复制完成===================="+this.fileId);
            FileCenter fileCenter = this.fileCenterMapper.selectFileCenterById(this.fileId);
            fileCenter.setM3u8Path(this.basicPath + fileName + ".mp4");
            this.fileCenterMapper.updateFileCenter(fileCenter);
            updateM3u8Log(this.fileId,"1");
        }catch(Exception e){
            updateM3u8Log(this.fileId,"0");
            logger.error("文件写入异常{}",e.getMessage());
        }finally{
            if(out != null ){
                try{
                    out.close();
                }catch(IOException ex){
                    logger.error("文件流关闭异常{}",ex.getMessage());
                }

            }

        }
    }

    private void updateM3u8Log(String fileId,String isSuccess){
        FileM3u8Log FileM3u8LogOld = this.fileM3u8LogMapper.selectM3u8LogByFileId(fileId);
        FileM3u8LogOld.setEndTime(TimeHelper.getCurrentTime());
        FileM3u8LogOld.setIsSuccess(isSuccess);
        this.fileM3u8LogMapper.updateM3u8Log(FileM3u8LogOld);
    }
}
