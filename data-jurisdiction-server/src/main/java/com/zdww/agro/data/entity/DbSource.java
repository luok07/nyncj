package com.zdww.agro.data.entity;

import java.io.Serializable;

/**
 * 多数据源管理对象 db_source
 * 
 * @author wumh
 * @date 2021-07-21
 */
public class DbSource implements Serializable
{

    /** ID */
    private Long id;

    /** 数据源编码 */
    private String dataSourceCode;

    /** 数据源名称 */
    private String dataSourceName;

    /** 数据库类型 */
    private String databaseType;

    /** 驱动类 */
    private String driveClass;

    /** 数据源地址 */
    private String dataSourceUrl;

    /** 数据库名称 */
    private String databaseName;

    /** 数据库用户名 */
    private String databaseUserName;

    /** 数据库密码 */
    private String databasePassword;

    /** 备注 */
    private String remarks;

    /** IP */
    private String databaseIp;

    /** 端口 */
    private String databasePort;

    /** 服务名 */
    private String serviceName;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setDataSourceCode(String dataSourceCode)
    {
        this.dataSourceCode = dataSourceCode;
    }

    public String getDataSourceCode()
    {
        return dataSourceCode;
    }
    public void setDataSourceName(String dataSourceName)
    {
        this.dataSourceName = dataSourceName;
    }

    public String getDataSourceName()
    {
        return dataSourceName;
    }
    public void setDatabaseType(String databaseType)
    {
        this.databaseType = databaseType;
    }

    public String getDatabaseType()
    {
        return databaseType;
    }
    public void setDriveClass(String driveClass)
    {
        this.driveClass = driveClass;
    }

    public String getDriveClass()
    {
        return driveClass;
    }
    public void setDataSourceUrl(String dataSourceUrl)
    {
        this.dataSourceUrl = dataSourceUrl;
    }

    public String getDataSourceUrl()
    {
        return dataSourceUrl;
    }
    public void setDatabaseName(String databaseName)
    {
        this.databaseName = databaseName;
    }

    public String getDatabaseName()
    {
        return databaseName;
    }
    public void setDatabaseUserName(String databaseUserName)
    {
        this.databaseUserName = databaseUserName;
    }

    public String getDatabaseUserName()
    {
        return databaseUserName;
    }
    public void setDatabasePassword(String databasePassword)
    {
        this.databasePassword = databasePassword;
    }

    public String getDatabasePassword()
    {
        return databasePassword;
    }
    public void setRemarks(String remarks)
    {
        this.remarks = remarks;
    }

    public String getRemarks()
    {
        return remarks;
    }

    public String getDatabasePort() {
        return databasePort;
    }

    public void setDatabasePort(String databasePort) {
        this.databasePort = databasePort;
    }

    public String getDatabaseIp() {
        return databaseIp;
    }

    public void setDatabaseIp(String databaseIp) {
        this.databaseIp = databaseIp;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }


}
