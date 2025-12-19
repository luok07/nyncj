package com.zdww.agro.portal.service;

import com.zdww.agro.portal.model.SysMessage;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public interface SysMessageService {
    void save(SysMessage sysMessage);
    SysMessage getUserMsg(String messageId);
    void updateUserMsgStatus(SysMessage sysMessage);
    List<SysMessage> getMessageList(String loginAccount,String userAcctId,String agencyType,String status,int pageSize, int start);
    List<SysMessage> getMessageByUserId(String userAcctId,String loginAccount);
    int getByInitMessageId(String initMessageId);
    void updateStatusByInitMessageId(String initMessageId);
    List<SysMessage> getUnhandleList(String loginAccount,int start,int pageSize);
    List<SysMessage> getUnReadList(String loginAccount,int start,int pageSize);
    void insetOrUpdateMessageTotal(String loginAccount, int unhandleTotal,int handleTotal,int unreadTotal);
    void updateMailTotal(String loginAccount,int unreadMailTotal);
    void updateTodayHandleNum(String loginAccount,int todayHandleTotal);
    String getLoginAccountById(String userId);
    Map<String,Object> getLabelMessageTotal(String loginAccount);
}
