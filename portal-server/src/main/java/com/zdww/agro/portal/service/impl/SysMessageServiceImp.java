package com.zdww.agro.portal.service.impl;

import com.zdww.agro.portal.mapper.SysMessageMapper;
import com.zdww.agro.portal.model.SysMessage;
import com.zdww.agro.portal.service.SysMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@Service("SysMessageServiceImp")
public class SysMessageServiceImp implements SysMessageService {
    @Autowired
    private SysMessageMapper sysMessageMapper;

    @Override
    public void save(SysMessage sysMessage) {
        sysMessageMapper.save(sysMessage);
    }

    @Override
    public SysMessage getUserMsg(String messageId) {
        return sysMessageMapper.getUserMsg(messageId);
    }

    @Override
    public void updateUserMsgStatus(SysMessage sysMessage) {
        sysMessageMapper.updateUserMsgStatus(sysMessage);
    }

    @Override
    public List<SysMessage> getMessageList(String loginAccount,String userAcctId,String agencyType,String status,int pageSize, int start) {
        return sysMessageMapper.getMessageList(loginAccount,userAcctId,agencyType,status,pageSize,start);
    }

    @Override
    public List<SysMessage> getMessageByUserId(String userAcctId,String loginAccount) {
        return sysMessageMapper.getMessageByUserId(userAcctId,loginAccount);
    }

    @Override
    public int getByInitMessageId(String initMessageId) {
        return sysMessageMapper.getByInitMessageId(initMessageId);
    }

    @Override
    public void updateStatusByInitMessageId(String initMessageId) {
        sysMessageMapper.updateStatusByInitMessageId(initMessageId);
    }

    @Override
    public List<SysMessage> getUnhandleList(String loginAccount,int start,int pageSize) {
        return sysMessageMapper.getUnhandleList(loginAccount,start,pageSize);
    }

    @Override
    public List<SysMessage> getUnReadList(String loginAccount,int start,int pageSize) {
        return sysMessageMapper.getUnReadList(loginAccount,start,pageSize);
    }

    @Async
    @Override
    public void insetOrUpdateMessageTotal(String loginAccount, int unhandleTotal,int handleTotal,int unreadTotal) {
        int num = sysMessageMapper.isUserExist(loginAccount);
        if(num > 0){
            sysMessageMapper.updateMessageTotal(loginAccount,unhandleTotal,handleTotal,unreadTotal);
        }else{
            sysMessageMapper.insetMessageTotal(loginAccount,unhandleTotal,handleTotal,unreadTotal);
        }

    }

    @Async
    @Override
    public void updateMailTotal(String loginAccount, int unreadMailTotal) {
        sysMessageMapper.updateMailTotal(loginAccount,unreadMailTotal);
    }

    @Override
    public void updateTodayHandleNum(String loginAccount, int todayHandleTotal) {
        sysMessageMapper.updateTodayHandleNum(loginAccount,todayHandleTotal);
    }

    @Override
    public String getLoginAccountById(String userId) {
        return sysMessageMapper.getLoginAccountById(userId);
    }

    @Override
    public Map<String, Object> getLabelMessageTotal(String loginAccount) {
        return sysMessageMapper.getLabelMessageTotal(loginAccount);
    }
}
