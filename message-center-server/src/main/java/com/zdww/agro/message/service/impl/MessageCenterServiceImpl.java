package com.zdww.agro.message.service.impl;

import java.util.List;
import java.util.Map;

import com.zdww.agro.message.entity.MessageCenter;
import com.zdww.agro.message.mapper.MessageCenterMapper;
import com.zdww.agro.message.service.IMessageCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 消息中心管理Service业务层处理
 * 
 * @author tiancy
 * @date 2021-07-23
 */
@Service
public class MessageCenterServiceImpl implements IMessageCenterService
{
    @Autowired
    private MessageCenterMapper messageCenterMapper;

    /**
     * 查询消息中心管理
     * 
     * @param messageId 消息中心管理ID
     * @return 消息中心管理
     */
    @Override
    public MessageCenter selectMessageCenterById(Long messageId)
    {
        return messageCenterMapper.selectMessageCenterById(messageId);
    }

    /**
     * 查询消息中心管理列表
     * 
     * @param messageCenter 消息中心管理
     * @return 消息中心管理
     */
    @Override
    public List<MessageCenter> selectMessageCenterList(MessageCenter messageCenter)
    {
        return messageCenterMapper.selectMessageCenterList(messageCenter);
    }

    /**
     * 新增消息中心管理
     * 
     * @param messageCenter 消息中心管理
     * @return 结果
     */
    @Override
    public int insertMessageCenter(MessageCenter messageCenter)
    {
        return messageCenterMapper.insertMessageCenter(messageCenter);
    }

    /**
     * 修改消息中心管理
     * 
     * @param messageCenter 消息中心管理
     * @return 结果
     */
    @Override
    public int updateMessageCenter(MessageCenter messageCenter)
    {
        return messageCenterMapper.updateMessageCenter(messageCenter);
    }

    /**
     * 批量删除消息中心管理
     * 
     * @param messageIds 需要删除的消息中心管理ID
     * @return 结果
     */
    @Override
    public int deleteMessageCenterByIds(Long[] messageIds)
    {
        return messageCenterMapper.deleteMessageCenterByIds(messageIds);
    }

    /**
     * 删除消息中心管理信息
     * 
     * @param messageId 消息中心管理ID
     * @return 结果
     */
    @Override
    public int deleteMessageCenterById(Long messageId)
    {
        return messageCenterMapper.deleteMessageCenterById(messageId);
    }

    @Override
    public Integer selectMessageCenterEmailAddress(String emailAddress,String file_name) {
        return messageCenterMapper.selectMessageCenterEmailAddress(emailAddress,file_name);
    }

    @Override
    public List<MessageCenter> selectMessageByIdList(String sql) {
        return messageCenterMapper.selectMessageByIdList(sql);
    }

    @Override
    public int bachUpdateMessageCenter(Long[] messageIds, String sendState) {
        return messageCenterMapper.bachUpdateMessageCenter(messageIds,sendState);
    }

    @Override
    public Map<String, Object> getMouthDataEm(String year,String type) {
        return messageCenterMapper.getMouthDataEm(year,type);
    }

    @Override
    public List<Map<String, Object>> getAppDataList() {
        return messageCenterMapper.getAppDataList();
    }

}
