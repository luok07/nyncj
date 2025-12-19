package com.zdww.agro.message.service.impl;

import java.util.List;

import com.zdww.agro.message.core.utils.Convert;
import com.zdww.agro.message.entity.MessageQuota;
import com.zdww.agro.message.mapper.MessageQuotaMapper;
import com.zdww.agro.message.service.IMessageQuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 文件配额管理Service业务层处理
 * 
 * @author wumh
 * @date 2021-08-06
 */
@Service
public class MessageQuotaServiceImpl implements IMessageQuotaService
{
    @Autowired
    private MessageQuotaMapper messageQuotaMapper;

    /**
     * 查询文件配额管理
     * 
     * @param id 文件配额管理ID
     * @return 文件配额管理
     */
    @Override
    public MessageQuota selectMessageQuotaById(Long id)
    {
        return messageQuotaMapper.selectMessageQuotaById(id);
    }

    /**
     * 查询文件配额管理列表
     * 
     * @param messageQuota 文件配额管理
     * @return 文件配额管理
     */
    @Override
    public List<MessageQuota> selectMessageQuotaList(MessageQuota messageQuota)
    {
        return messageQuotaMapper.selectMessageQuotaList(messageQuota);
    }

    /**
     * 新增文件配额管理
     * 
     * @param messageQuota 文件配额管理
     * @return 结果
     */
    @Override
    public int insertMessageQuota(MessageQuota messageQuota)
    {
        return messageQuotaMapper.insertMessageQuota(messageQuota);
    }

    /**
     * 修改文件配额管理
     * 
     * @param messageQuota 文件配额管理
     * @return 结果
     */
    @Override
    public int updateMessageQuota(MessageQuota messageQuota)
    {
        return messageQuotaMapper.updateMessageQuota(messageQuota);
    }

    /**
     * 删除文件配额管理对象
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteMessageQuotaByIds(String ids)
    {
        return messageQuotaMapper.deleteMessageQuotaByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除文件配额管理信息
     * 
     * @param id 文件配额管理ID
     * @return 结果
     */
    @Override
    public int deleteMessageQuotaById(Long id)
    {
        return messageQuotaMapper.deleteMessageQuotaById(id);
    }
}
