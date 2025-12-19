package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.entity.Members;

import java.util.List;

/**
 * @author Created by zcd on 2019/08/30.
 */
public interface MembersService {
    /**
     * 获取项目用户列表
     * @param projectId 项目id
     * @param userId 用户id
     * @return 成员列表
     */
    List<Members> findByProjectId(Long projectId, String userId);

    /**
     *  判断成员是否存在
     * @param id 成员id
     * @param userId 用户id
     * @param projectId 项目id
     * @return true->存在
     */
    boolean exists(Long id, List<String> userId, Long projectId) throws BusinessException;

    /**
     * 保存
     * @param members
     */
    void saveMembers(Members members);

    /**
     * 批量保存
     * @param list
     */
    void saveMembersList(List<Members> list);

    /**
     * 根据ID删除
     * @param id
     */
    void deleteMembers(Long id);

    /**
     * 更新数据
     * @param Members
     */
    void updateMembers(Members members);

    /**
     * 根据ID获取数据
     * @param id
     * @return
     */
    Members findById(Long id);

    /**
     * 分页查询
     * @param projectId
     * @param userId
     * @return
     */
    IPage<Members> findPage(Integer page, Integer size, Long projectId, String userId);
}
