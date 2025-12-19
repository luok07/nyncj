package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysAccountMappings;
import com.zdww.agro.manager.model.SysConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @author 张鑫周
 * @date 2019/10/28 15:07
 */
@Mapper
public interface SysAccountMappingsDao {
    /**
     * 新增用户映射信息
     * @param sysAccountMappings
     * @throws Exception
     */
    public void addAccountMapping(@Param("sysAccountMappings") SysAccountMappings sysAccountMappings) throws Exception;

    /**
     * 删除用户映射信息
     * @param userAcctId
     */
    public void deleteAccountMapping(@Param("userAcctId") String userAcctId)throws Exception;

    /**
     * 根据用户的ID去查询映射信息账号
     */

    public List<Map<String,Object>> selectAccountMapping(@Param("userAcctId") String userAcctId) throws Exception;
}
