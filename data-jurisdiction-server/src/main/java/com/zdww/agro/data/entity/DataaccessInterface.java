package com.zdww.agro.data.entity;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;


/**
 * 数据访问接口对象 dfm_dataaccess_interface
 * 
 * @author
 * @date 2021-07-23
 */
public class DataaccessInterface implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 接口ID */
    private Long interfaceId;

    /** 接口描述 */

    private String interfaceDescribe;

    /** 接口地址 */

    private String interfaceAddress;

    /** 返回数据格式 */

    private String rnturnDataFormat;

    /** 请求方式 */

    private String requestMethod;

    /** 接口有效开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date effStartDate;

    /** 接口有效结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date effEndDate;

    /** 数据源ID */

    private String dataSourceId;

    /** 数据源名称 */

    private String dataSourceName;

    /** 数据表名称 */

    private String dataTableName;

    /** 数据表描述 */

    private String dataTableDescribe;

    /** 状态 */

    private String state;

    /** 是否永久有效 */
    private String isValid;

    public void setInterfaceId(Long interfaceId) 
    {
        this.interfaceId = interfaceId;
    }

    public Long getInterfaceId() 
    {
        return interfaceId;
    }
    public void setInterfaceDescribe(String interfaceDescribe) 
    {
        this.interfaceDescribe = interfaceDescribe;
    }

    public String getInterfaceDescribe() 
    {
        return interfaceDescribe;
    }
    public void setInterfaceAddress(String interfaceAddress) 
    {
        this.interfaceAddress = interfaceAddress;
    }

    public String getInterfaceAddress() 
    {
        return interfaceAddress;
    }
    public void setRnturnDataFormat(String rnturnDataFormat) 
    {
        this.rnturnDataFormat = rnturnDataFormat;
    }

    public String getRnturnDataFormat() 
    {
        return rnturnDataFormat;
    }
    public void setRequestMethod(String requestMethod) 
    {
        this.requestMethod = requestMethod;
    }

    public String getRequestMethod() 
    {
        return requestMethod;
    }
    public void setEffStartDate(Date effStartDate) 
    {
        this.effStartDate = effStartDate;
    }

    public Date getEffStartDate() 
    {
        return effStartDate;
    }
    public void setEffEndDate(Date effEndDate) 
    {
        this.effEndDate = effEndDate;
    }

    public Date getEffEndDate() 
    {
        return effEndDate;
    }
    public void setDataSourceId(String dataSourceId) 
    {
        this.dataSourceId = dataSourceId;
    }

    public String getDataSourceId() 
    {
        return dataSourceId;
    }
    public void setDataSourceName(String dataSourceName) 
    {
        this.dataSourceName = dataSourceName;
    }

    public String getDataSourceName() 
    {
        return dataSourceName;
    }
    public void setDataTableName(String dataTableName) 
    {
        this.dataTableName = dataTableName;
    }

    public String getDataTableName() 
    {
        return dataTableName;
    }
    public void setDataTableDescribe(String dataTableDescribe) 
    {
        this.dataTableDescribe = dataTableDescribe;
    }

    public String getDataTableDescribe() 
    {
        return dataTableDescribe;
    }
    public void setState(String state) 
    {
        this.state = state;
    }

    public String getState() 
    {
        return state;
    }
    public void setIsValid(String isValid)
    {
        this.isValid = isValid;
    }

    public String getIsValid()
    {
        return isValid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("interfaceId", getInterfaceId())
            .append("interfaceDescribe", getInterfaceDescribe())
            .append("interfaceAddress", getInterfaceAddress())
            .append("rnturnDataFormat", getRnturnDataFormat())
            .append("requestMethod", getRequestMethod())
            .append("effStartDate", getEffStartDate())
            .append("effEndDate", getEffEndDate())
            .append("dataSourceId", getDataSourceId())
            .append("dataSourceName", getDataSourceName())
            .append("dataTableName", getDataTableName())
            .append("dataTableDescribe", getDataTableDescribe())
            .append("state", getState())
                .append("isValid", getIsValid())
            .toString();
    }
}
