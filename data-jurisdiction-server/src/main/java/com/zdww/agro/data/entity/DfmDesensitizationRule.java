package com.zdww.agro.data.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 【请填写功能名称】对象 dfm_desensitization_rule
 * 
 * @author
 * @date 2021-07-27
 */
public class DfmDesensitizationRule
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 脱敏规则编码 */
    private String ruleCode;

    /** 脱敏规则内容 */
    private String ruleContent;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setRuleCode(String ruleCode) 
    {
        this.ruleCode = ruleCode;
    }

    public String getRuleCode() 
    {
        return ruleCode;
    }
    public void setRuleContent(String ruleContent) 
    {
        this.ruleContent = ruleContent;
    }

    public String getRuleContent() 
    {
        return ruleContent;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("ruleCode", getRuleCode())
            .append("ruleContent", getRuleContent())
            .toString();
    }
}
