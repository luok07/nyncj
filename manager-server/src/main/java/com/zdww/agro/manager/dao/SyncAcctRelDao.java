package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SyncAcctRel;
import com.zdww.agro.manager.model.SysAccount;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;


@Mapper
public interface SyncAcctRelDao extends BaseMapper<SyncAcctRel> {

    /**
     * 删除账号信息
     * @param userAcctId
     * @param syncUserAcctId
     * @throws Exception
     */
    public void delBindRel(@Param("userAcctId") String userAcctId,
                           @Param("syncUserAcctId") String syncUserAcctId) throws Exception;

}
