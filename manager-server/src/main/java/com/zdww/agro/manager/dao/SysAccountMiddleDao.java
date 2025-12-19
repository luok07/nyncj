package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.model.SysAccountMiddle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysAccountMiddleDao extends BaseMapper<SysAccountMiddle> {

    List<SysAccountMiddle>  getMiddleAccount(@Param("start") int start, @Param("pageSize") int pageSize, @Param("loginAccount") String loginAccount, @Param("appCode") String appCode) throws Exception;

    Map<String, Object> getByAccountAndCode(@Param("loginAccount") String loginAccount,
                                                  @Param("appCode") String appCode) throws Exception;

    List<Map<String, Object>> findSyncByAppCode(@Param("appCode") String appCode) throws Exception;

    Map<String, Object> findSyncById(@Param("syncAcctId") String syncAcctId) throws Exception;

    List<Map<String, Object>> findBindSyncAcct(@Param("userAcctId") String userAcctId) throws Exception;

    SysAccountMiddle getAccountMiddle(@Param("userAcctId") String userAcctId) throws Exception;

    Map<String, Object> getAcctMiddle(@Param("userAcctId") String userAcctId) throws Exception;

    List<Map<String, Object>> getMiddleApplication(@Param("userAcctId") String userAcctId) throws Exception;

    List<Map<String, Object>> getAppByUserAcctId(@Param("userAcctId") String userAcctId) throws Exception;

    List<Map<String, Object>> getAccountOfApplication() throws Exception;

    Map<String, Object> getSyncAccountInfo(@Param("appCode") String appCode,@Param("loginAccount") String loginAccount);

    Map<String, Object> getByUserIdAndAppCode(@Param("userId") String userId,@Param("appCode") String appCode) throws Exception;

    Map<String, Object> getUserInfoOfBind(@Param("userAcctId") String userAcctId,@Param("appCode") String appCode)throws Exception;

    void updateSyncPersonal(@Param("sysAccountMiddle")SysAccountMiddle sysAccountMiddle)throws Exception;

    void saveUserAreaRel(@Param("uuid") String uuid,@Param("userAcctId") String userAcctId,@Param("areaId") String areaId)throws Exception;

    void deleteUserAreaRel(@Param("userAcctId") String userAcctId)throws Exception;

    List<Map<String, Object>> getMechanismByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    Map<String, Object> getAreaByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    List<String> getAppCodeByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    Map<String, Object> getBindUser(@Param("userAcctId") String userAcctId,@Param("syncUserId") String syncUserId)throws Exception;

    int getBindUserByAppCode(@Param("appCode") String appCode,@Param("userAcctId") String userAcctId)throws Exception;

    List<String> getRoleIdByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    List<String> getMechanismIdByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    void updateIsCovert(@Param("userAcctId") String userAcctId)throws Exception;

    void resetPwd(@Param("userAcctId") String userAcctId,@Param("pwd") String pwd)throws Exception;

    String getAreaCodeByUserId(@Param("userAcctId") String userAcctId)throws Exception;

    String getAppOfMechanism(@Param("userAcctId") String userAcctId)throws Exception;

    int isUserExistInApp(@Param("appCode") String appCode,@Param("loginAccount") String loginAccount)throws Exception;

    int existInBind(@Param("appCode") String appCode,@Param("loginAccount") String loginAccount)throws Exception;

    int isOldUser(@Param("loginAccount") String loginAccount,@Param("year") String year)throws Exception;

    List<Map<String, Object>> getUserByAppCode(@Param("appCode") String appCode)throws Exception;

    Map<String, Object> selectMiddleAccountByLoginAccount(@Param("loginAccount") String loginAccount,@Param("isSuzhoudao") String isSuzhoudao)throws Exception;

    void updateAccount(SysAccountMiddle sysAccountMiddle)throws Exception;

    SysAccountMiddle getMiddleAccountByLoginAccount(String loginAccount)throws Exception;


}
