package com.zdww.agro.data.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * 字段脱敏规则对象 dfm_replace_sensitive
 * 
 * @author
 * @date 2021-07-24
 */
public class DfmReplaceSensitive implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 描述 */
    private String describename;

    /** 开始替换字符下标 */
    private Long startReplaceIndex;

    /** 结束替换字符下标 */
    private Long endReplaceIndex;

    /** 替换值 */
    private String replaceValue;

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
    public void setDescribename(String describename)
    {
        this.describename = describename;
    }

    public String getDescribename()
    {
        return describename;
    }
    public void setStartReplaceIndex(Long startReplaceIndex) 
    {
        this.startReplaceIndex = startReplaceIndex;
    }

    public Long getStartReplaceIndex() 
    {
        return startReplaceIndex;
    }
    public void setEndReplaceIndex(Long endReplaceIndex) 
    {
        this.endReplaceIndex = endReplaceIndex;
    }

    public Long getEndReplaceIndex() 
    {
        return endReplaceIndex;
    }
    public void setReplaceValue(String replaceValue) 
    {
        this.replaceValue = replaceValue;
    }

    public String getReplaceValue() 
    {
        return replaceValue;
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
            .append("describe", getDescribename())
            .append("startReplaceIndex", getStartReplaceIndex())
            .append("endReplaceIndex", getEndReplaceIndex())
            .append("replaceValue", getReplaceValue())
            .append("fid", getFid())
            .toString();
    }
}
