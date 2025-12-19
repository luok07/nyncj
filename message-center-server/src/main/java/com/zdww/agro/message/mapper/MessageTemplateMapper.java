package com.zdww.agro.message.mapper;

import com.zdww.agro.message.entity.MessageTemplate;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 消息模板Mapper接口
 * 
 * @author wumh
 * @date 2021-08-07
 */
@Mapper
public interface MessageTemplateMapper 
{
    /**
     * 查询消息模板
     * 
     * @param id 消息模板ID
     * @return 消息模板
     */
    public MessageTemplate selectMessageTemplateById(Long id);

    /**
     * 查询消息模板列表
     * 
     * @param messageTemplate 消息模板
     * @return 消息模板集合
     */
    public List<MessageTemplate> selectMessageTemplateList(MessageTemplate messageTemplate);

    /**
     * 新增消息模板
     * 
     * @param messageTemplate 消息模板
     * @return 结果
     */
    public int insertMessageTemplate(MessageTemplate messageTemplate);

    /**
     * 修改消息模板
     * 
     * @param messageTemplate 消息模板
     * @return 结果
     */
    public int updateMessageTemplate(MessageTemplate messageTemplate);

    /**
     * 删除消息模板
     * 
     * @param id 消息模板ID
     * @return 结果
     */
    public int deleteMessageTemplateById(Long id);

    /**
     * 批量删除消息模板
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteMessageTemplateByIds(String[] ids);
}
