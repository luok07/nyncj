package com.zdww.agro.fileCenter.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 文件配额管理对象 dfm_file_quota
 * 
 * @author tiancy
 * @date 2021-07-23
 */
public class FileQuota
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 应用ID */
    private String appId;

    /** 应用名称 */
    private String appName;

    /** 总容量 */
    private Long totalCapacity;

    /** 已使用量 */
    private Long usedQuantity;

    /** 剩余量 */
    private Long surplus;

    /** 容量单位 */
    private String capacityUnit;

    /** 预警联系人姓名 */
    private String alertContact;

    /** 联系人电话 */
    private String contactTel;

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
    public void setTotalCapacity(Long totalCapacity) 
    {
        this.totalCapacity = totalCapacity;
    }

    public Long getTotalCapacity() 
    {
        return totalCapacity;
    }
    public void setUsedQuantity(Long usedQuantity) 
    {
        this.usedQuantity = usedQuantity;
    }

    public Long getUsedQuantity() 
    {
        return usedQuantity;
    }
    public void setSurplus(Long surplus) 
    {
        this.surplus = surplus;
    }

    public Long getSurplus() 
    {
        return surplus;
    }
    public void setCapacityUnit(String capacityUnit) 
    {
        this.capacityUnit = capacityUnit;
    }

    public String getCapacityUnit() 
    {
        return capacityUnit;
    }
    public void setAlertContact(String alertContact) 
    {
        this.alertContact = alertContact;
    }

    public String getAlertContact() 
    {
        return alertContact;
    }
    public void setContactTel(String contactTel) 
    {
        this.contactTel = contactTel;
    }

    public String getContactTel() 
    {
        return contactTel;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("appId", getAppId())
            .append("appName", getAppName())
            .append("totalCapacity", getTotalCapacity())
            .append("usedQuantity", getUsedQuantity())
            .append("surplus", getSurplus())
            .append("capacityUnit", getCapacityUnit())
            .append("alertContact", getAlertContact())
            .append("contactTel", getContactTel())
            .toString();
    }
}
