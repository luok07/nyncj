package com.zdww.agro.portal.dao;

import com.zdww.agro.portal.model.UserAccessStatistic;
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
public interface UserAccessStatisticDao {
    /**
     * 查询用户点击数
     * @param appCode
     * @return
     */
     UserAccessStatistic getUserTotalHit(@Param("appCode") String appCode);
    /**
     * 新增用户点击数
     * @param userAccessStatistic
     * @return
     */
     void insertUserHitNum(@Param("userAccessStatistic") UserAccessStatistic userAccessStatistic);
    /**
     * 修改用户点击数
     * @param userAccessStatistic
     * @return
     */
     void updateUserHitNum(@Param("userAccessStatistic") UserAccessStatistic userAccessStatistic);


     void insertUserLoginLog(@Param("userAcctId") String userAcctId,@Param("loginTime") String loginTime);

     Map<String, Object> getUserNum();


     Map<String, Object> getLoginUserNum();

     Map<String, Object> getLivenessUser();

     Map<String, Object> getLivenessLevelUser();

     List<Map<String, Object>> getOperateLog(@Param("start") int start,@Param("pageSize") int pageSize);

     List<Map<String, Object>> getSsoLoginLog(@Param("start") int start,@Param("pageSize") int pageSize);
}
