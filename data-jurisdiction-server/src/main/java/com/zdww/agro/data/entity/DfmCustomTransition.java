package com.zdww.agro.data.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * 自定义规则对象 dfm_custom_transition
 * 
 * @author
 * @date 2021-07-24
 */
public class DfmCustomTransition implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 转换前的值(数据库值) */
    private String beforeConversionValue;

    /** 转换后的值 */
    private String afterConversionValue;

    /** 描述 */
    private String describename;

    /** FID */
    private Long fid;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBeforeConversionValue(String beforeConversionValue) 
    {
        this.beforeConversionValue = beforeConversionValue;
    }

    public String getBeforeConversionValue() 
    {
        return beforeConversionValue;
    }
    public void setAfterConversionValue(String afterConversionValue) 
    {
        this.afterConversionValue = afterConversionValue;
    }

    public String getAfterConversionValue() 
    {
        return afterConversionValue;
    }
    public void setDescribename(String describename)
    {
        this.describename = describename;
    }

    public String getDescribename()
    {
        return describename;
    }

    public void setFid(Long fid){
        this.fid = fid;
    }
    public Long getFid()
    {
        return fid;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("beforeConversionValue", getBeforeConversionValue())
            .append("afterConversionValue", getAfterConversionValue())
            .append("describe", getDescribename())
            .append("fid", getFid())
            .toString();
    }
}
