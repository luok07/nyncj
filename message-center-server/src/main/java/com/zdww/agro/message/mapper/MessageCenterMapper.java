package com.zdww.agro.message.mapper;

import com.zdww.agro.message.entity.MessageCenter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 消息中心管理Mapper接口
 * 
 * @author tiancy
 * @date 2021-07-23
 */
@Mapper
public interface MessageCenterMapper 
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
     * 删除消息中心管理
     * 
     * @param messageId 消息中心管理ID
     * @return 结果
     */
    public int deleteMessageCenterById(Long messageId);

    /**
     * 批量删除消息中心管理
     * 
     * @param messageIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteMessageCenterByIds(@Param("messageIds")Long[] messageIds);

    int selectMessageCenterEmailAddress(@Param("emailAddress") String emailAddress,@Param("file_name") String file_name);

    List<MessageCenter> selectMessageByIdList(@Param("sql") String sql);

    int bachUpdateMessageCenter(@Param("messageIds") Long[] messageIds,@Param("sendStatus") String sendStatus);

    Map<String, Object> getMouthDataEm(@Param("year") String year,@Param("type") String type);

    List<Map<String, Object>> getAppDataList();
}
