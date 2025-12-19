package com.zdww.agro.portal.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


/**
 * @author fqc
 * @date 2021/8/12 10:31
 **/
@Mapper
public interface PortalDao {

    /**
     * 修改用户头像id
     * @param userAcctId
     * @param avatarId
     * @return
     */
    public void updateAvatarId(@Param("userAcctId") String userAcctId,
                               @Param("avatarId") String avatarId);
}
