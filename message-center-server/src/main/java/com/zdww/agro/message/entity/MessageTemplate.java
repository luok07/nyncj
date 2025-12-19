package com.zdww.agro.message.entity;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;


/**
 * 消息模板对象 dfm_message_template
 * 
 * @author wumh
 * @date 2021-08-07
 */
public class MessageTemplate
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 模板编码 */
    private String templateCode;

    /** 模板标题 */
    private String templateName;

    /** 模板内容 */
    private String content;

    /** 模板类型 */
    private String templateType;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTemplateCode(String templateCode) 
    {
        this.templateCode = templateCode;
    }

    public String getTemplateCode() 
    {
        return templateCode;
    }
    public void setTemplateName(String templateName) 
    {
        this.templateName = templateName;
    }

    public String getTemplateName() 
    {
        return templateName;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setTemplateType(String templateType) 
    {
        this.templateType = templateType;
    }

    public String getTemplateType() 
    {
        return templateType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("templateCode", getTemplateCode())
            .append("templateName", getTemplateName())
            .append("content", getContent())
            .append("templateType", getTemplateType())
            .toString();
    }
}
