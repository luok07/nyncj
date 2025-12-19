package com.zdww.agro.message.service;

import com.zdww.agro.message.entity.MessageQuota;

import java.util.List;

/**
 * 文件配额管理Service接口
 * 
 * @author wumh
 * @date 2021-08-06
 */
public interface IMessageQuotaService 
{
    /**
     * 查询文件配额管理
     * 
     * @param id 文件配额管理ID
     * @return 文件配额管理
     */
    public MessageQuota selectMessageQuotaById(Long id);

    /**
     * 查询文件配额管理列表
     * 
     * @param messageQuota 文件配额管理
     * @return 文件配额管理集合
     */
    public List<MessageQuota> selectMessageQuotaList(MessageQuota messageQuota);

    /**
     * 新增文件配额管理
     * 
     * @param messageQuota 文件配额管理
     * @return 结果
     */
    public int insertMessageQuota(MessageQuota messageQuota);

    /**
     * 修改文件配额管理
     * 
     * @param messageQuota 文件配额管理
     * @return 结果
     */
    public int updateMessageQuota(MessageQuota messageQuota);

    /**
     * 批量删除文件配额管理
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteMessageQuotaByIds(String ids);

    /**
     * 删除文件配额管理信息
     * 
     * @param id 文件配额管理ID
     * @return 结果
     */
    public int deleteMessageQuotaById(Long id);
}
