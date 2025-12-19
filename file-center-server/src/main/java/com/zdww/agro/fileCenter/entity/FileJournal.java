package com.zdww.agro.fileCenter.entity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 文件日志对象 dfm_file_journal
 * 
 * @author
 * @date 2021-08-06
 */
public class FileJournal
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** APPID */
    private String appId;

    /** APP名称 */
    private String appName;

    /** 上传下载标识 */
    private String udIdentification;

    /** 文件名称 */
    private String fileName;

    /** 上传下载时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date udDate;

    /** 文件大小 */
    private String fileSize;

    /** 单位 */
    private String fileUnit;

    /**  */
    private String groupId;

    /** 地址 */
    private String fielPath;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setAppId(String appId) 
    {
        this.appId = appId;
    }

    public String getAppId() 
    {
        return appId;
    }
    public void setAppName(String appName) 
    {
        this.appName = appName;
    }

    public String getAppName() 
    {
        return appName;
    }
    public void setUdIdentification(String udIdentification) 
    {
        this.udIdentification = udIdentification;
    }

    public String getUdIdentification() 
    {
        return udIdentification;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setUdDate(Date udDate) 
    {
        this.udDate = udDate;
    }

    public Date getUdDate() 
    {
        return udDate;
    }
    public void setFileSize(String fileSize)
    {
        this.fileSize = fileSize;
    }

    public String getFileSize()
    {
        return fileSize;
    }
    public void setFileUnit(String fileUnit) 
    {
        this.fileUnit = fileUnit;
    }

    public String getFileUnit() 
    {
        return fileUnit;
    }
    public void setGroupId(String groupId)
    {
        this.groupId = groupId;
    }

    public String getGroupId()
    {
        return groupId;
    }
    public void setFielPath(String fielPath) 
    {
        this.fielPath = fielPath;
    }

    public String getFielPath() 
    {
        return fielPath;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("appId", getAppId())
            .append("appName", getAppName())
            .append("udIdentification", getUdIdentification())
            .append("fileName", getFileName())
            .append("udDate", getUdDate())
            .append("fileSize", getFileSize())
            .append("fileUnit", getFileUnit())
            .append("groupId", getGroupId())
            .append("fielPath", getFielPath())
            .toString();
    }
}
