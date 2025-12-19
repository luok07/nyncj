package com.zdww.agro.portal.mapper;

import com.zdww.agro.portal.model.SysMessage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@Mapper
public interface SysMessageMapper {

    void save(SysMessage sysMessage);

    /**
     * 根据messageId查询消息实体
     *
     * @param messageId
     * @return
     * @throws Exception
     */
    SysMessage getUserMsg(@Param("messageId") String messageId);

    /**
     * 根据消息实体修改状态
     *
     * @param sysMessage
     * @return
     * @throws Exception
     */
    void updateUserMsgStatus(@Param("sysMessage") SysMessage sysMessage);

    /**
     * 查询消息列表
     *
     * @param userAcctId
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    List<SysMessage> getMessageList(@Param("loginAccount") String loginAccount, @Param("userAcctId") String userAcctId, @Param("agencyType") String agencyType, @Param("status") String status, @Param("pageSize") int pageSize, @Param("start") int start);


    List<SysMessage> getMessageByUserId(@Param("userAcctId") String userAcctId, @Param("loginAccount") String loginAccount);


    int getByInitMessageId(@Param("initMessageId") String initMessageId);


    void updateStatusByInitMessageId(@Param("initMessageId") String initMessageId);


    List<SysMessage> getUnhandleList(@Param("loginAccount") String loginAccount, @Param("start") int start, @Param("pageSize") int pageSize);


    List<SysMessage> getUnReadList(@Param("loginAccount") String loginAccount, @Param("start") int start, @Param("pageSize") int pageSize);


    int isUserExist(@Param("loginAccount") String loginAccount);

    void updateMessageTotal(@Param("loginAccount") String loginAccount, @Param("unhandleTotal") int unhandleTotal, @Param("handleTotal") int handleTotal, @Param("unreadTotal") int unreadTotal);


    void insetMessageTotal(@Param("loginAccount") String loginAccount, @Param("unhandleTotal") int unhandleTotal, @Param("handleTotal") int handleTotal, @Param("unreadTotal") int unreadTotal);

    void updateMailTotal(@Param("loginAccount") String loginAccount, @Param("unreadMailTotal") int unreadMailTotal);

    void updateTodayHandleNum(@Param("loginAccount") String loginAccount,@Param("todayHandleTotal") int todayHandleTotal);

    String getLoginAccountById(@Param("userId") String userId);

    Map<String, Object> getLabelMessageTotal(@Param("loginAccount") String loginAccount);
}
