package com.zdww.agro.fileCenter.entity;


import java.util.List;

/**
 * 文件中心管理对象 dfm_file_center
 *
 * @author tiancy
 * @date 2021-07-20
 */
public class FileCenter
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private String fileId;

    /** 文件名称 */
    private String fileName;

    /** 视频主题 */
    private String fileThemeId;

    /** 文件所属类型 */
    private String fileBelongType;

    /** 文件地址 */
    private String fileAddress;

    /** 文件组名*/
    private String fileGroupId;

    /** 文件类型 */
    private String fileType;

    /** 文件描述 */
    private String fileDescribe;

    /** 文件大小 */
    private String fileSize;

    /** 应用名称 */
    private String appName;

    /** 应用ID */
    private String appId;

    /** 上传时间 */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String uploadDate;

    private String isVideo;

    private long videoTime;

    private String m3u8Path;

    private List<FileUserRel> fileUserRelList;

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    public String getFileName()
    {
        return fileName;
    }
    public void setFileAddress(String fileAddress)
    {
        this.fileAddress = fileAddress;
    }

    public String getFileAddress()
    {
        return fileAddress;
    }
    public void setFileType(String fileType)
    {
        this.fileType = fileType;
    }

    public String getFileType()
    {
        return fileType;
    }
    public void setFileDescribe(String fileDescribe)
    {
        this.fileDescribe = fileDescribe;
    }

    public String getFileDescribe()
    {
        return fileDescribe;
    }
    public void setFileSize(String fileSize)
    {
        this.fileSize = fileSize;
    }

    public String getFileSize()
    {
        return fileSize;
    }
    public void setAppName(String appName)
    {
        this.appName = appName;
    }

    public String getAppName()
    {
        return appName;
    }
    public void setAppId(String appId)
    {
        this.appId = appId;
    }

    public String getAppId()
    {
        return appId;
    }

    public void setFileGroupId(String fileGroupId)
    {
        this.fileGroupId = fileGroupId;
    }

    public String getFileGroupId()
    {
        return fileGroupId;
    }

    public String getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }

    public String getFileBelongType() {
        return fileBelongType;
    }

    public void setFileBelongType(String fileBelongType) {
        this.fileBelongType = fileBelongType;
    }

    public List<FileUserRel> getFileUserRelList() {
        return fileUserRelList;
    }

    public void setFileUserRelList(List<FileUserRel> fileUserRelList) {
        this.fileUserRelList = fileUserRelList;
    }

    public String getFileThemeId() {
        return fileThemeId;
    }

    public void setFileThemeId(String fileThemeId) {
        this.fileThemeId = fileThemeId;
    }

    public String getIsVideo() {
        return isVideo;
    }

    public void setIsVideo(String isVideo) {
        this.isVideo = isVideo;
    }



    public long getVideoTime() {
        return videoTime;
    }

    public void setVideoTime(long videoTime) {
        this.videoTime = videoTime;
    }

    public String getM3u8Path() {
        return m3u8Path;
    }

    public void setM3u8Path(String m3u8Path) {
        this.m3u8Path = m3u8Path;
    }

    @Override
    public String toString() {
        return "FileCenter{" +
                "fileId='" + fileId + '\'' +
                ", fileName='" + fileName + '\'' +
                ", fileThemeId='" + fileThemeId + '\'' +
                ", fileBelongType='" + fileBelongType + '\'' +
                ", fileAddress='" + fileAddress + '\'' +
                ", fileGroupId='" + fileGroupId + '\'' +
                ", fileType='" + fileType + '\'' +
                ", fileDescribe='" + fileDescribe + '\'' +
                ", fileSize='" + fileSize + '\'' +
                ", appName='" + appName + '\'' +
                ", appId='" + appId + '\'' +
                ", uploadDate='" + uploadDate + '\'' +
                ", isVideo='" + isVideo + '\'' +
                ", videoTime=" + videoTime +
                ", m3u8Path='" + m3u8Path + '\'' +
                ", fileUserRelList=" + fileUserRelList +
                '}';
    }
}
