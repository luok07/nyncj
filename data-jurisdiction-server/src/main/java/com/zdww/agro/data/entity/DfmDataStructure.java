package com.zdww.agro.data.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * 数据访问>数据结构配置对象 dfm_data_structure
 * 
 * @author
 * @date 2021-07-24
 */
public class DfmDataStructure implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 字段 */
    private String field;

    /** 字段备注 */
    private String fieldRemarks;

    /** 是否显示 */
    private String isVisible;

    /** 数据格式 */
    private String dataFormat;

    /** 是否脱敏 */
    private String isReplaceSensitive;

    /** 脱敏规则 */
    private String replaceSensitiveRules;

    /** 脱敏ID */
    private Long replaceSensitiveId;

    /** 自定义替换ID */
    private Long customTransitionId;

    /** 自定义转换 */
    private String customTransitionDescribe;

    /** 数据访问接口ID */
    private Long interfaceId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setField(String field) 
    {
        this.field = field;
    }

    public String getField() 
    {
        return field;
    }
    public void setFieldRemarks(String fieldRemarks) 
    {
        this.fieldRemarks = fieldRemarks;
    }

    public String getFieldRemarks() 
    {
        return fieldRemarks;
    }
    public void setIsVisible(String isVisible) 
    {
        this.isVisible = isVisible;
    }

    public String getIsVisible() 
    {
        return isVisible;
    }
    public void setDataFormat(String dataFormat) 
    {
        this.dataFormat = dataFormat;
    }

    public String getDataFormat() 
    {
        return dataFormat;
    }
    public void setIsReplaceSensitive(String isReplaceSensitive) 
    {
        this.isReplaceSensitive = isReplaceSensitive;
    }

    public String getIsReplaceSensitive() 
    {
        return isReplaceSensitive;
    }
    public void setReplaceSensitiveRules(String replaceSensitiveRules) 
    {
        this.replaceSensitiveRules = replaceSensitiveRules;
    }

    public String getReplaceSensitiveRules() 
    {
        return replaceSensitiveRules;
    }
    public void setReplaceSensitiveId(Long replaceSensitiveId) 
    {
        this.replaceSensitiveId = replaceSensitiveId;
    }

    public Long getReplaceSensitiveId() 
    {
        return replaceSensitiveId;
    }
    public void setCustomTransitionId(Long customTransitionId) 
    {
        this.customTransitionId = customTransitionId;
    }

    public Long getCustomTransitionId() 
    {
        return customTransitionId;
    }
    public void setCustomTransitionDescribe(String customTransitionDescribe) 
    {
        this.customTransitionDescribe = customTransitionDescribe;
    }

    public String getCustomTransitionDescribe() 
    {
        return customTransitionDescribe;
    }
    public void setInterfaceId(Long interfaceId) 
    {
        this.interfaceId = interfaceId;
    }

    public Long getInterfaceId() 
    {
        return interfaceId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("field", getField())
            .append("fieldRemarks", getFieldRemarks())
            .append("isVisible", getIsVisible())
            .append("dataFormat", getDataFormat())
            .append("isReplaceSensitive", getIsReplaceSensitive())
            .append("replaceSensitiveRules", getReplaceSensitiveRules())
            .append("replaceSensitiveId", getReplaceSensitiveId())
            .append("customTransitionId", getCustomTransitionId())
            .append("customTransitionDescribe", getCustomTransitionDescribe())
            .append("interfaceId", getInterfaceId())
            .toString();
    }
}
