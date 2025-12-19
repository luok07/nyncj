package com.zdww.agro.message.entity;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 消息中心管理对象 dfm_message_center
 * 
 * @author tiancy
 * @date 2021-07-23
 */
public class MessageCenter
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long messageId;

    /** 消息标题 */
    private String messageTitle;

    /** 消息内容 */
    private String messageContent;

    /** 消息类型 */
    private String messageType;

    /** 接收人 */
    private String receiver;

    /** 电话号码 */
    private String phone;

    /** 邮箱地址 */
    private String emailAddress;

    /** 发送次数 */
    private Long sendNum;

    /** 发送时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendDate;

    /** 发送状态 */
    private String sendState;

    /** 发送方式 */
    private String sendMethod;

    /** 应用名称 */
    private String appName;

    /** 应用ID */
    private String appId;

    public void setMessageId(Long messageId) 
    {
        this.messageId = messageId;
    }

    public Long getMessageId() 
    {
        return messageId;
    }
    public void setMessageTitle(String messageTitle) 
    {
        this.messageTitle = messageTitle;
    }

    public String getMessageTitle() 
    {
        return messageTitle;
    }
    public void setMessageContent(String messageContent) 
    {
        this.messageContent = messageContent;
    }

    public String getMessageContent() 
    {
        return messageContent;
    }
    public void setMessageType(String messageType) 
    {
        this.messageType = messageType;
    }

    public String getMessageType() 
    {
        return messageType;
    }
    public void setReceiver(String receiver) 
    {
        this.receiver = receiver;
    }

    public String getReceiver() 
    {
        return receiver;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setEmailAddress(String emailAddress) 
    {
        this.emailAddress = emailAddress;
    }

    public String getEmailAddress() 
    {
        return emailAddress;
    }
    public void setSendNum(Long sendNum) 
    {
        this.sendNum = sendNum;
    }

    public Long getSendNum() 
    {
        return sendNum;
    }
    public void setSendDate(Date sendDate) 
    {
        this.sendDate = sendDate;
    }

    public Date getSendDate() 
    {
        return sendDate;
    }
    public void setSendState(String sendState) 
    {
        this.sendState = sendState;
    }

    public String getSendState() 
    {
        return sendState;
    }
    public void setSendMethod(String sendMethod) 
    {
        this.sendMethod = sendMethod;
    }

    public String getSendMethod() 
    {
        return sendMethod;
    }
    public void setAppName(String appName) 
    {
        this.appName = appName;
    }

    public String getAppName() 
    {
        return appName;
    }
    public void setAppId(String appId) 
    {
        this.appId = appId;
    }

    public String getAppId() 
    {
        return appId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("messageId", getMessageId())
            .append("messageTitle", getMessageTitle())
            .append("messageContent", getMessageContent())
            .append("messageType", getMessageType())
            .append("receiver", getReceiver())
            .append("phone", getPhone())
            .append("emailAddress", getEmailAddress())
            .append("sendNum", getSendNum())
            .append("sendDate", getSendDate())
            .append("sendState", getSendState())
            .append("sendMethod", getSendMethod())
            .append("appName", getAppName())
            .append("appId", getAppId())
            .toString();
    }
}
