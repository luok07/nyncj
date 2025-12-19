package com.zdww.agro.message.service.impl;

import java.util.List;

import com.zdww.agro.message.core.utils.Convert;
import com.zdww.agro.message.entity.MessageTemplate;
import com.zdww.agro.message.mapper.MessageTemplateMapper;
import com.zdww.agro.message.service.IMessageTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 消息模板Service业务层处理
 * 
 * @author wumh
 * @date 2021-08-07
 */
@Service
public class MessageTemplateServiceImpl implements IMessageTemplateService
{
    @Autowired
    private MessageTemplateMapper messageTemplateMapper;

    /**
     * 查询消息模板
     * 
     * @param id 消息模板ID
     * @return 消息模板
     */
    @Override
    public MessageTemplate selectMessageTemplateById(Long id)
    {
        return messageTemplateMapper.selectMessageTemplateById(id);
    }

    /**
     * 查询消息模板列表
     * 
     * @param messageTemplate 消息模板
     * @return 消息模板
     */
    @Override
    public List<MessageTemplate> selectMessageTemplateList(MessageTemplate messageTemplate)
    {
        return messageTemplateMapper.selectMessageTemplateList(messageTemplate);
    }

    /**
     * 新增消息模板
     * 
     * @param messageTemplate 消息模板
     * @return 结果
     */
    @Override
    public int insertMessageTemplate(MessageTemplate messageTemplate)
    {
        return messageTemplateMapper.insertMessageTemplate(messageTemplate);
    }

    /**
     * 修改消息模板
     * 
     * @param messageTemplate 消息模板
     * @return 结果
     */
    @Override
    public int updateMessageTemplate(MessageTemplate messageTemplate)
    {
        return messageTemplateMapper.updateMessageTemplate(messageTemplate);
    }

    /**
     * 删除消息模板对象
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteMessageTemplateByIds(String ids)
    {
        return messageTemplateMapper.deleteMessageTemplateByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除消息模板信息
     * 
     * @param id 消息模板ID
     * @return 结果
     */
    @Override
    public int deleteMessageTemplateById(Long id)
    {
        return messageTemplateMapper.deleteMessageTemplateById(id);
    }
}
