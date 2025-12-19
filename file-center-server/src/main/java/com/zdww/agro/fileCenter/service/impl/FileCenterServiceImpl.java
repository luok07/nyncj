package com.zdww.agro.fileCenter.service.impl;

import java.io.*;
import java.util.List;
import java.util.Map;

import com.github.tobato.fastdfs.domain.proto.storage.DownloadByteArray;
import com.github.tobato.fastdfs.service.FastFileStorageClient;
import com.zdww.agro.fileCenter.dto.FileVideoDTO;
import com.zdww.agro.fileCenter.config.RedisUtil;
import com.zdww.agro.fileCenter.core.utils.StringUtils;
import com.zdww.agro.fileCenter.entity.FileCenter;
import com.zdww.agro.fileCenter.entity.FileM3u8Log;
import com.zdww.agro.fileCenter.entity.FileUserRel;
import com.zdww.agro.fileCenter.mapper.FileCenterMapper;
import com.zdww.agro.fileCenter.mapper.FileM3u8LogMapper;
import com.zdww.agro.fileCenter.mapper.FileVideoDTOMapper;
import com.zdww.agro.fileCenter.service.IFileCenterService;
import com.zdww.agro.utils.TimeHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 文件中心管理Service业务层处理
 *
 * @author tiancy
 * @date 2021-07-20
 */
@Service
public class FileCenterServiceImpl implements IFileCenterService {
    protected final Logger logger = LoggerFactory.getLogger(FileCenterServiceImpl.class);

    @Value("${m3u8FilePath}")
    private String m3u8FilePath;
    @Autowired
    private FileCenterMapper fileCenterMapper;
    @Autowired
    private FileVideoDTOMapper fileVideoDTOMapper;
    @Autowired
    private FastFileStorageClient fastFileStorageClient;
    @Autowired
    private FileM3u8LogMapper fileM3u8LogMapper;
    @Resource
    private RedisUtil redisUtil;

    /**
     * 查询文件中心管理
     *
     * @param fileId 文件中心管理ID
     * @return 文件中心管理
     */
    @Override
    public FileCenter selectFileCenterById(String fileId) {
        return fileCenterMapper.selectFileCenterById(fileId);
    }

    /**
     * 查询文件中心管理列表
     *
     * @param fileCenter 文件中心管理
     * @return 文件中心管理
     */
    @Override
    public List<FileCenter> selectFileCenterList(FileCenter fileCenter) {
        return fileCenterMapper.selectFileCenterList(fileCenter);
    }

    /**
     * 新增文件中心管理
     *
     * @param fileCenter 文件中心管理
     * @return 结果
     */
    @Override
    public int insertFileCenter(FileCenter fileCenter) {
        return fileCenterMapper.insertFileCenter(fileCenter);
    }

    /**
     * 修改文件中心管理
     *
     * @param fileCenter 文件中心管理
     * @return 结果
     */
    @Override
    public int updateFileCenter(FileCenter fileCenter) {
        return fileCenterMapper.updateFileCenter(fileCenter);
    }

    /**
     * 批量删除文件中心管理
     *
     * @param fileIds 需要删除的文件中心管理ID
     * @return 结果
     */
    @Override
    public int deleteFileCenterByIds(Long[] fileIds) {
        return fileCenterMapper.deleteFileCenterByIds(fileIds);
    }

    /**
     * 删除文件中心管理信息
     *
     * @param fileId 文件中心管理ID
     * @return 结果
     */
    @Override
    public int deleteFileCenterById(String fileId) {
        return fileCenterMapper.deleteFileCenterById(fileId);
    }

    @Override
    public Map<String, Object> getUpLoadStatistics(String year) {
        return fileCenterMapper.getUpLoadStatistics(year);
    }

    @Override
    public List<Map<String, Object>> getAppDataList() {
        return fileCenterMapper.getAppDataList();
    }

    @Override
    public List<FileCenter> getFileList(String fileName, String fileType, String uploadDate, String fileBelongType,String mechanismId,Integer pageStart, Integer pageSize,String fileSign) {
        return fileCenterMapper.getFileList(fileName,fileType,uploadDate,fileBelongType,mechanismId,pageStart,pageSize,fileSign);
    }

    @Override
    public int getTotal(String fileName, String fileType, String uploadDate,String fileBelongType,String mechanismId, String fileSign) {
        return fileCenterMapper.getTotal(fileName,fileType,uploadDate,fileBelongType,mechanismId,fileSign);
    }

    @Override
    public int getYouthFileTotal(String fileName, String fileType, String uploadDate, String fileBelongType) {
        return fileCenterMapper.getYouthFileTotal(fileName,fileType,uploadDate,fileBelongType);
    }

    @Override
    public List<FileCenter> fileYouthList(String fileName, String fileType, String uploadDate, String fileBelongType, Integer pageStart, Integer pageSize) {
        return fileCenterMapper.fileYouthList(fileName,fileType,uploadDate,fileBelongType,pageStart,pageSize);
    }

    @Override
    public List<FileUserRel> getFileUserRelList(String fileId) {
        return fileCenterMapper.getFileUserRelList(fileId);
    }

    @Override
    public List<Map<String, Object>> getFileTypeList() {
        return fileCenterMapper.getFileTypeList();
    }

    @Override
    public List<String> getMechanismId(String userId) {
        return fileCenterMapper.getMechanismId(userId);
    }

    @Override
    public void insertFileUserRel(List<FileUserRel> relList) {
        fileCenterMapper.insertFileUserRel(relList);
    }

    @Override
    public void deleteFileUserRel(String fileId) {
        fileCenterMapper.deleteFileUserRel(fileId);
    }

    @Override
    public List<FileVideoDTO> getVideoList(String fileName, String paraId, Integer pageStart, Integer pageSize) {
        return fileVideoDTOMapper.getVideoList(fileName,paraId,pageStart,pageSize);
    }

    @Override
    public int getVideoTotal(String fileName, String paraId) {
        return fileVideoDTOMapper.getVideoTotal(fileName,paraId);
    }

    @Override
    public void updateVideoTimeById(String fileId, long videoTime) {
        fileCenterMapper.updateVideoTimeById(fileId,videoTime);
    }

    @Override
    public FileCenter selectByFileName(String fileName) {
        return fileCenterMapper.selectByFileName(fileName);
    }


    @Override
    @Async
    public void convertVideoToM3u8(String groupId, String path, String fileId) {
        logger.info("开始进入转码了====================");
        DownloadByteArray callback = new DownloadByteArray();
        byte[] fileByte = fastFileStorageClient.downloadFile(groupId, path,callback);
        InputStream byteArrayInputStream = new ByteArrayInputStream(fileByte);
        String fix = com.zdww.agro.fileCenter.core.utils.StringUtils.substringAfterLast(path,"/");
        String fileName = StringUtils.substringBefore(fix,".");
        File file = new File(m3u8FilePath + fileName);
        if(!file.exists()){
            file.mkdir();//创建文件夹
        }
        String m3u8Url = m3u8FilePath + fileName + "/" + fileName + ".m3u8";//.m3u8文件路径
        String infoUrl = "";//加密用
        String fixPath = m3u8FilePath + fileName + "/" + fileName + "-%d.ts";//.ts文件路径
        FileM3u8Log FileM3u8Log = new FileM3u8Log();
        FileM3u8Log.setFileId(fileId);
        FileM3u8Log.setStartTime(TimeHelper.getCurrentTime());
        fileM3u8LogMapper.insertM3u8Log(FileM3u8Log);
        logger.info("转码目录生成正常====================");
        try{
            //FFmpegProcessor.convertMediaToM3u8ByHttp(byteArrayInputStream, m3u8Url, fixPath,infoUrl);
            RecordVideoThread recordVideoThread = new RecordVideoThread(byteArrayInputStream,m3u8Url,fixPath);
            recordVideoThread.run();
            logger.info("转码完成====================");
            FileCenter fileCenter = fileCenterMapper.selectFileCenterById(fileId);
            fileCenter.setM3u8Path(m3u8FilePath + fileName + "/" + fileName + ".m3u8");
            fileCenterMapper.updateFileCenter(fileCenter);
            updateM3u8Log(fileId,"1");
        }catch(Exception e){
            logger.error("视频文件转为m3u8格式文件异常{}",e.getMessage());
            updateM3u8Log(fileId,"0");
        }

    }

    @Override
    @Async
    public void copyToFileServer(String groupId, String path,String fileId) {
        logger.info("开始进入复制文件了===================="+fileId);
        FileCopyThread fileCopyThread = new FileCopyThread();
        fileCopyThread.setFastFileStorageClient(fastFileStorageClient);
        fileCopyThread.setFileCenterMapper(fileCenterMapper);
        fileCopyThread.setFileM3u8LogMapper(fileM3u8LogMapper);
        fileCopyThread.setBasicPath(m3u8FilePath);
        fileCopyThread.setFastPath(path);
        fileCopyThread.setGroupId(groupId);
        fileCopyThread.setFileId(fileId);
        fileCopyThread.run();
    }


    private void updateM3u8Log(String fileId,String isSuccess){
        FileM3u8Log FileM3u8LogOld = fileM3u8LogMapper.selectM3u8LogByFileId(fileId);
        FileM3u8LogOld.setEndTime(TimeHelper.getCurrentTime());
        FileM3u8LogOld.setIsSuccess(isSuccess);
        fileM3u8LogMapper.updateM3u8Log(FileM3u8LogOld);
    }


}
