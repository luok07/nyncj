package com.zdww.agro.portal.mapper;

import com.zdww.agro.portal.model.PortalAccessApp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询应用信息
 *
 * @author zhuyd
 */
@Mapper
public interface PortalAccessAppMapper extends BaseMapper<PortalAccessApp> {

    List<Map<String, Object>> getAuthrizeApplication(@Param("userAcctId") String userAcctId,@Param("appType") String appType) throws Exception;

    /**
     * 根据用户Id查询所有APP
     *
     * @param accountId
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getAppAllByAccount(@Param("accountId") String accountId);

    /**
     * 根据用户Id查询所有APP
     *
     * @param appCode
     * @param state
     * @return
     * @throws Exception
     */
    void editAccessAppState(@Param("appCode") String appCode, @Param("state") String state, @Param("userActId") String userActId);

    /**
     * 根据code查询所有APP
     *
     * @param appCode
     * @return
     * @throws Exception
     */
    Map<String, Object> getAppByCode(@Param("appCode") String appCode, @Param("userActId") String userActId);

    void updateSort(@Param("appCode") String appCode, @Param("appSort") String appSort, @Param("userActId") String userActId);

    String getAccountByUserId(@Param("userActId") String userActId);
}
