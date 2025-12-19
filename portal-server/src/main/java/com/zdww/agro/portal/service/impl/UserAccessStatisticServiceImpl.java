package com.zdww.agro.portal.service.impl;

import com.zdww.agro.portal.dao.UserAccessStatisticDao;
import com.zdww.agro.portal.model.UserAccessStatistic;
import com.zdww.agro.portal.service.UserAccessStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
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
@Service("UserAccessStatisticServiceImpl")
public class UserAccessStatisticServiceImpl implements UserAccessStatisticService {
    @Autowired
    private UserAccessStatisticDao userAccessStatisticDao;
    @Override
    public UserAccessStatistic getUserTotalHit(String appCode) {
        return userAccessStatisticDao.getUserTotalHit(appCode);
    }

    @Override
    public void insertUserHitNum(UserAccessStatistic userAccessStatistic) {
         userAccessStatisticDao.insertUserHitNum(userAccessStatistic);
    }

    @Override
    public void updateUserHitNum(UserAccessStatistic userAccessStatistic) {
         userAccessStatisticDao.updateUserHitNum(userAccessStatistic);
    }

    @Override
    public void insertUserLoginLog(String userAcctId,String loginTime) {
        userAccessStatisticDao.insertUserLoginLog(userAcctId,loginTime);
    }

    @Override
    public Map<String, Object> getUserNum() {
        return userAccessStatisticDao.getUserNum();
    }

    @Override
    public Map<String, Object> getLoginUserNum() {
        return userAccessStatisticDao.getLoginUserNum();
    }

    @Override
    public Map<String, Object> getLivenessUser() {
        return userAccessStatisticDao.getLivenessUser();
    }

    @Override
    public Map<String, Object> getLivenessLevelUser() {
        return userAccessStatisticDao.getLivenessLevelUser();
    }

    @Override
    public List<Map<String, Object>> getOperateLog(int start,int pageSize) {
        return userAccessStatisticDao.getOperateLog(start,pageSize);
    }

    @Override
    public List<Map<String, Object>> getSsoLoginLog(int start, int pageSize) {
        return userAccessStatisticDao.getSsoLoginLog(start,pageSize);
    }
}
