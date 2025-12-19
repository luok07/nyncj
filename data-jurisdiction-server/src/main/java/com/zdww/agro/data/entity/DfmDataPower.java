package com.zdww.agro.data.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;

/**
 * 数据权限对象 dfm_data_power
 * 
 * @author
 * @date 2021-07-24
 */
public class DfmDataPower implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 规则字段 */
    private String ruleField;

    /** 规则条件 */
    private String ruleCondition;

    /** 规则值 */
    private String ruleValue;

    /** 条件描述 */
    private String conditionDescribe;

    /** 状态 */
    private String state;

    /** 环境标识 */
    private String environmentIdentify;

    /** 接口ID */
    private Long interfaceId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setRuleField(String ruleField) 
    {
        this.ruleField = ruleField;
    }

    public String getRuleField() 
    {
        return ruleField;
    }
    public void setRuleCondition(String ruleCondition) 
    {
        this.ruleCondition = ruleCondition;
    }

    public String getRuleCondition() 
    {
        return ruleCondition;
    }
    public void setRuleValue(String ruleValue) 
    {
        this.ruleValue = ruleValue;
    }

    public String getRuleValue() 
    {
        return ruleValue;
    }
    public void setConditionDescribe(String conditionDescribe) 
    {
        this.conditionDescribe = conditionDescribe;
    }

    public String getConditionDescribe() 
    {
        return conditionDescribe;
    }
    public void setState(String state) 
    {
        this.state = state;
    }

    public String getState() 
    {
        return state;
    }
    public void setEnvironmentIdentify(String environmentIdentify) 
    {
        this.environmentIdentify = environmentIdentify;
    }

    public String getEnvironmentIdentify() 
    {
        return environmentIdentify;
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
            .append("ruleField", getRuleField())
            .append("ruleCondition", getRuleCondition())
            .append("ruleValue", getRuleValue())
            .append("conditionDescribe", getConditionDescribe())
            .append("state", getState())
            .append("environmentIdentify", getEnvironmentIdentify())
            .append("interfaceId", getInterfaceId())
            .toString();
    }
}
