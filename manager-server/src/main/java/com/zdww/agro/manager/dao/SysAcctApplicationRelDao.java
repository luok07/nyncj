package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysAcctApplicationRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户账号与应用关系Dao接口
 *
 * @author shiwh
 */
@Mapper
public interface SysAcctApplicationRelDao {

    void deleteByUserId(@Param("userAcctId") String userAcctId) throws Exception;

    void saveUserApplication(@Param("relList") List<SysAcctApplicationRel> relList) throws Exception;

    List<String> getAuthrizeApplication(@Param("userAcctId") String userAcctId) throws Exception;

    void insertUserInApp(@Param("appCodes") List<String> appCodes,@Param("userAcctId") String userAcctId,@Param("createTime") String createTime)throws Exception;
}
