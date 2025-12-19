package com.zdww.agro.message.service;

import com.zdww.agro.message.entity.MessageCenter;

import java.util.List;
import java.util.Map;


/**
 * 消息中心管理Service接口
 * 
 * @author tiancy
 * @date 2021-07-23
 */
public interface IMessageCenterService 
{
    /**
     * 查询消息中心管理
     * 
     * @param messageId 消息中心管理ID
     * @return 消息中心管理
     */
    public MessageCenter selectMessageCenterById(Long messageId);

    /**
     * 查询消息中心管理列表
     * 
     * @param messageCenter 消息中心管理
     * @return 消息中心管理集合
     */
    public List<MessageCenter> selectMessageCenterList(MessageCenter messageCenter);

    /**
     * 新增消息中心管理
     * 
     * @param messageCenter 消息中心管理
     * @return 结果
     */
    public int insertMessageCenter(MessageCenter messageCenter);

    /**
     * 修改消息中心管理
     * 
     * @param messageCenter 消息中心管理
     * @return 结果
     */
    public int updateMessageCenter(MessageCenter messageCenter);

    /**
     * 批量删除消息中心管理
     * 
     * @param messageIds 需要删除的消息中心管理ID
     * @return 结果
     */
    public int deleteMessageCenterByIds(Long[] messageIds);

    /**
     * 删除消息中心管理信息
     * 
     * @param messageId 消息中心管理ID
     * @return 结果
     */
    public int deleteMessageCenterById(Long messageId);

    Integer selectMessageCenterEmailAddress(String emailAddress,String file_name);

    List<MessageCenter> selectMessageByIdList(String sql);

    int bachUpdateMessageCenter(Long[] messageIds, String sendState);

    Map<String, Object> getMouthDataEm(String year,String type);

    List<Map<String, Object>> getAppDataList();
}
